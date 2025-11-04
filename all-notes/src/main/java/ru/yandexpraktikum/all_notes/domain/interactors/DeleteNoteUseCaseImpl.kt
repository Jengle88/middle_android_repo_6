package ru.yandexpraktikum.all_notes.domain.interactors

import ru.yandexpraktikum.core.domain.model.Note
import ru.yandexpraktikum.core.domain.repository.NotesRepository
import javax.inject.Inject

class DeleteNoteUseCaseImpl @Inject constructor(
    private val repository: NotesRepository
): DeleteNoteUseCase {
    override suspend fun invoke(note: Note) {
        repository.deleteNote(note)
    }
}