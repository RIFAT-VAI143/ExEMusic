package com.exemusic.music.di

import com.exemusic.music.core.updater.ApkVerifier
import com.exemusic.music.core.updater.GitHubReleaseSource
import com.exemusic.music.core.updater.UpdateInstaller
import com.exemusic.music.core.updater.UpdateRepository
import com.exemusic.music.core.updater.UpdateStore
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
