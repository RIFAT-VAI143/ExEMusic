package com.exemusic.music.di

import android.content.Context
import androidx.media3.database.DatabaseProvider
import androidx.media3.database.StandaloneDatabaseProvider
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor
import androidx.media3.datasource.cache.NoOpCacheEvictor
import androidx.media3.datasource.cache.SimpleCache
import com.exemusic.music.constants.MaxSongCacheSizeKey
import com.exemusic.music.db.DatabaseDao
import com.exemusic.music.db.InternalDatabase
import com.exemusic.music.db.MusicDatabase
import com.exemusic.music.eq.EqualizerService
import com.exemusic.music.eq.data.EQProfileRepository
import com.exemusic.music.history.HistoryLocalDataSource
import com.exemusic.music.history.DataStoreListenHistorySettingsRepository
import com.exemusic.music.history.ListenHistoryRepository
import com.exemusic.music.history.ListenHistorySettingsRepository
import com.exemusic.music.history.RoomHistoryLocalDataSource
import com.exemusic.music.library.LocalPlaylistSongDataSource
import com.exemusic.music.library.MusicLibraryRemoteDataSource
import com.exemusic.music.library.MusicPlaylistRemoteDataSource
import com.music.innertube.InnertubeRepository
import com.music.innertube.YouTube
import com.music.innertube.library.InnertubeMusicLibraryDataSource
import com.music.innertube.library.InnertubeMusicPlaylistDataSource
import com.exemusic.music.library.DataStorePlaylistDisplayPreferencesRepository
import com.exemusic.music.library.DataStorePendingPlaylistDeletionRepository
import com.exemusic.music.library.PendingPlaylistDeletionRepository
import com.exemusic.music.library.PlaylistDisplayPreferencesRepository
import com.exemusic.music.library.PlaylistRepository
import com.exemusic.music.library.RoomPlaylistRepository
import com.exemusic.music.search.RoomSearchHistoryRepository
import com.exemusic.music.search.SearchHistoryRepository
import com.exemusic.music.search.DataStoreSearchHistorySettingsRepository
import com.exemusic.music.search.SearchHistorySettingsRepository
import com.exemusic.music.jam.JamManager
import com.exemusic.music.listentogether.ListenTogetherClient
import com.exemusic.music.listentogether.ListenTogetherManager
import com.exemusic.music.listentogether.ListenTogetherPlayerConnectionBridge
import com.exemusic.music.lyrics.LyricsHelper
import com.exemusic.music.lyrics.LyricsProviderRepository
import com.exemusic.music.playback.DownloadUtil
import com.exemusic.music.playback.MediaLibrarySessionCallback
import com.exemusic.music.playback.PlaybackServiceConnector
import com.exemusic.music.utils.NetworkConnectivityObserver
import com.exemusic.music.utils.SyncUtils
import com.exemusic.music.utils.dataStore
import com.exemusic.music.utils.get
import com.exemusic.music.widget.ExEMusicWidgetManager
import com.exemusic.storage.data.EncryptedNetworkServerStore
import com.exemusic.storage.data.NetworkMusicRepository
import com.exemusic.storage.domain.NetworkServerStore
import com.exemusic.music.ui.screens.wrapped.WrappedAudioService
import com.exemusic.music.ui.screens.wrapped.WrappedManager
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
