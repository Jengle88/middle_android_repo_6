package ru.yandexpraktikum.all_notes.domain.interactors

import kotlinx.coroutines.flow.Flow
import ru.yandexpraktikum.core.domain.model.Note
import ru.yandexpraktikum.core.domain.repository.NotesRepository
import javax.inject.Inject

class FetchAllNotesUseCaseImpl @Inject constructor(
    private val repository: NotesRepository
): FetchAllNotesUseCase {
    override fun invoke(): Flow<List<Note>> {
        return repository.getAllNotes()
    }
}