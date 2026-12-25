package com.exe.music.di

import android.content.Context
import androidx.media3.database.DatabaseProvider
import androidx.media3.database.StandaloneDatabaseProvider
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor
import androidx.media3.datasource.cache.NoOpCacheEvictor
import androidx.media3.datasource.cache.SimpleCache
import com.exe.music.constants.MaxSongCacheSizeKey
import com.exe.music.db.DatabaseDao
import com.exe.music.db.InternalDatabase
import com.exe.music.db.MusicDatabase
import com.exe.music.eq.EqualizerService
import com.exe.music.eq.data.EQProfileRepository
import com.exe.music.history.HistoryLocalDataSource
import com.exe.music.history.DataStoreListenHistorySettingsRepository
import com.exe.music.history.ListenHistoryRepository
import com.exe.music.history.ListenHistorySettingsRepository
import com.exe.music.history.RoomHistoryLocalDataSource
import com.exe.music.library.LocalPlaylistSongDataSource
import com.exe.music.library.MusicLibraryRemoteDataSource
import com.exe.music.library.MusicPlaylistRemoteDataSource
import com.music.innertube.InnertubeRepository
import com.music.innertube.YouTube
import com.music.innertube.library.InnertubeMusicLibraryDataSource
import com.music.innertube.library.InnertubeMusicPlaylistDataSource
import com.exe.music.library.DataStorePlaylistDisplayPreferencesRepository
import com.exe.music.library.DataStorePendingPlaylistDeletionRepository
import com.exe.music.library.PendingPlaylistDeletionRepository
import com.exe.music.library.PlaylistDisplayPreferencesRepository
import com.exe.music.library.PlaylistRepository
import com.exe.music.library.RoomPlaylistRepository
import com.exe.music.search.RoomSearchHistoryRepository
import com.exe.music.search.SearchHistoryRepository
import com.exe.music.search.DataStoreSearchHistorySettingsRepository
import com.exe.music.search.SearchHistorySettingsRepository
import com.exe.music.jam.JamManager
import com.exe.music.listentogether.ListenTogetherClient
import com.exe.music.listentogether.ListenTogetherManager
import com.exe.music.listentogether.ListenTogetherPlayerConnectionBridge
import com.exe.music.lyrics.LyricsHelper
import com.exe.music.lyrics.LyricsProviderRepository
import com.exe.music.playback.DownloadUtil
import com.exe.music.playback.MediaLibrarySessionCallback
import com.exe.music.playback.PlaybackServiceConnector
import com.exe.music.utils.NetworkConnectivityObserver
import com.exe.music.utils.SyncUtils
import com.exe.music.utils.dataStore
import com.exe.music.utils.get
import com.exe.music.widget.ExEMusicWidgetManager
import com.exemusic.storage.data.EncryptedNetworkServerStore
import com.exemusic.storage.data.NetworkMusicRepository
import com.exemusic.storage.domain.NetworkServerStore
import com.exe.music.ui.screens.wrapped.WrappedAudioService
import com.exe.music.ui.screens.wrapped.WrappedManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import org.koin.android.ext.koin.androidContext
import org.koin.core.qualifier.named
import org.koin.dsl.module

val androidAppDependenciesModule = module {
    single<CoroutineScope> { CoroutineScope(SupervisorJob() + Dispatchers.Default) }
    single<MusicDatabase> { InternalDatabase.newInstance(androidContext()) }
    single<InternalDatabase> { get<MusicDatabase>().delegate }
    single<DatabaseDao> { get<InternalDatabase>().dao }
    // Must be the signed-in global client; a new instance has no session.
    single<InnertubeRepository> { YouTube }
    single<MusicLibraryRemoteDataSource> { InnertubeMusicLibraryDataSource(get()) }
    single<MusicPlaylistRemoteDataSource> { InnertubeMusicPlaylistDataSource(get()) }
    single<DatabaseProvider> { StandaloneDatabaseProvider(androidContext()) }
    single<SimpleCache>(named("playerCache")) {
        val context: Context = androidContext()
        val cacheSize = context.dataStore[MaxSongCacheSizeKey] ?: 1024
        SimpleCache(
            context.filesDir.resolve("exoplayer"),
            if (cacheSize == -1) NoOpCacheEvictor() else LeastRecentlyUsedCacheEvictor(cacheSize * 1024 * 1024L),
            get(),
        )
    }
    single<SimpleCache>(named("downloadCache")) {
        val context: Context = androidContext()
        SimpleCache(context.filesDir.resolve("download"), NoOpCacheEvictor(), get())
    }
    single<NetworkServerStore> { EncryptedNetworkServerStore(androidContext()) }
    single { NetworkMusicRepository(get()) }
    single { NetworkConnectivityObserver(androidContext()) }
    single { RoomHistoryLocalDataSource(get()) }
    single<HistoryLocalDataSource> { get<RoomHistoryLocalDataSource>() }
    single<ListenHistoryRepository> { get<RoomHistoryLocalDataSource>() }
    single<ListenHistorySettingsRepository> {
        DataStoreListenHistorySettingsRepository(androidContext())
    }
    single<RoomPlaylistRepository> { RoomPlaylistRepository(get()) }
    single<PlaylistRepository> { get<RoomPlaylistRepository>() }
    single<LocalPlaylistSongDataSource> { get<RoomPlaylistRepository>() }
    single<PlaylistDisplayPreferencesRepository> {
        DataStorePlaylistDisplayPreferencesRepository(androidContext())
    }
    single<PendingPlaylistDeletionRepository> {
        DataStorePendingPlaylistDeletionRepository(androidContext())
    }
    single<SearchHistoryRepository> { RoomSearchHistoryRepository(get()) }
    single<SearchHistorySettingsRepository> {
        DataStoreSearchHistorySettingsRepository(androidContext())
    }
    single { ListenTogetherPlayerConnectionBridge() }
    single { ListenTogetherClient(androidContext()) }
    single { ListenTogetherManager(get(), androidContext(), get()) }
    single { JamManager(androidContext(), get(), ValueProvider { getKoin().get() }) }
    single { LyricsProviderRepository(androidContext()) }
    single { LyricsHelper(androidContext(), get(), get()) }
    single { SyncUtils(androidContext(), get(), get(), get()) }
    single { EqualizerService() }
    single { EQProfileRepository(androidContext()) }
    single { WrappedManager(get(), androidContext()) }
    single { WrappedAudioService(androidContext()) }
    single {
        DownloadUtil(
            context = androidContext(),
            database = get(),
            databaseProvider = get(),
            downloadCache = get(named("downloadCache")),
            playerCache = get(named("playerCache")),
            lyricsHelper = get(),
        )
    }
    single { MediaLibrarySessionCallback(androidContext(), get(), get()) }
    single { ExEMusicWidgetManager(androidContext(), get()) }
    factory { PlaybackServiceConnector(ValueProvider { getKoin().get() }, get()) }
}
