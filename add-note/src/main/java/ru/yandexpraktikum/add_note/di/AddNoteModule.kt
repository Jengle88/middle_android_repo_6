package ru.yandexpraktikum.add_note.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import ru.yandexpraktikum.add_note.domain.interactors.AddNoteUseCase
import ru.yandexpraktikum.add_note.domain.interactors.AddNoteUseCaseImpl

@Module
@InstallIn(ViewModelComponent::class)
interface AddNoteModule {

    @Binds
    fun bindAddNoteUseCase(impl: AddNoteUseCaseImpl): AddNoteUseCase
}