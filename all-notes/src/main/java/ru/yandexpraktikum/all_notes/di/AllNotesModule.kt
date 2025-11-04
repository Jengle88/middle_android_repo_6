package ru.yandexpraktikum.all_notes.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import ru.yandexpraktikum.all_notes.domain.interactors.DeleteNoteUseCase
import ru.yandexpraktikum.all_notes.domain.interactors.DeleteNoteUseCaseImpl
import ru.yandexpraktikum.all_notes.domain.interactors.FetchAllNotesUseCase
import ru.yandexpraktikum.all_notes.domain.interactors.FetchAllNotesUseCaseImpl

@Module
@InstallIn(ViewModelComponent::class)
interface AllNotesModule {

    @Binds
    fun bindFetchAllNotesUseCase(impl: FetchAllNotesUseCaseImpl): FetchAllNotesUseCase

    @Binds
    fun bindDeleteNoteUseCase(impl: DeleteNoteUseCaseImpl): DeleteNoteUseCase
}