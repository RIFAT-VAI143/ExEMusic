package com.exe.music.di

import com.exe.music.core.updater.ApkVerifier
import com.exe.music.core.updater.GitHubReleaseSource
import com.exe.music.core.updater.UpdateInstaller
import com.exe.music.core.updater.UpdateRepository
import com.exe.music.core.updater.UpdateStore
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val updaterDataModule = module {
    factoryOf(::ApkVerifier)
    singleOf(::GitHubReleaseSource)
    singleOf(::UpdateStore)
    singleOf(::UpdateInstaller)
    singleOf(::UpdateRepository)
}
