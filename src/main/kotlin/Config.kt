const val TRUNCATE_AT = 20


fun greetingText(state: AppStates): String {
    return when(state) {
        AppStates.ARCHIVES_LIST -> "Список архивов"
        AppStates.ARCHIVES_CREATE -> "Напишите название архива:"
        AppStates.NOTES_LIST -> "Список заметок:"
        AppStates.NOTES_CREATE -> "Напишите заметку:"
        AppStates.NOTE_REVIEW -> "Список действий с заметкой:"
        AppStates.NOTE_SHOW -> "Ваша заметка:"
    }
}

fun createText(state: AppStates): String? {
    return when(state) {
        AppStates.ARCHIVES_LIST -> "Создать архив"
        AppStates.ARCHIVES_CREATE -> null
        AppStates.NOTES_LIST -> "Создать заметку"
        AppStates.NOTES_CREATE -> null
        AppStates.NOTE_REVIEW -> "Прочитать заметку"
        AppStates.NOTE_SHOW -> null
    }
}

// In the path 0 is Create screen and 1-n (or other numbers) is screen of the AppStates
fun nextScreen(state: AppStates, path: Int): AppStates? {
    return when(state) {
        AppStates.ARCHIVES_LIST -> when(path) {
            0 -> AppStates.ARCHIVES_CREATE
            else -> AppStates.NOTES_LIST
        }
        AppStates.ARCHIVES_CREATE -> null
        AppStates.NOTES_LIST -> when(path) {
            0 -> AppStates.NOTES_CREATE
            else -> AppStates.NOTE_REVIEW
        }
        AppStates.NOTES_CREATE -> null
        AppStates.NOTE_REVIEW -> when(path) {
            0 -> AppStates.NOTE_SHOW
            else -> null
        }
        AppStates.NOTE_SHOW -> null
    }
}