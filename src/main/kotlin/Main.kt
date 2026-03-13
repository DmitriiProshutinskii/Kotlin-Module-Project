import java.util.Scanner
import java.util.concurrent.Future

fun main(args: Array<String>) {
    val scanner = Scanner(System.`in`)
    val stack = MutableList(1) { AppStates.ARCHIVES_LIST }
    val archives: MutableList<Archive> = mutableListOf()
    var currentArchiveIndex: Int = -1
    var currentNoteIndex: Int = -1

    fun currentArchive(): Archive {
        if (currentArchiveIndex >= archives.size || currentArchiveIndex < 0) {
            throw Exception("Произошла ошибка! Такого архива не существует. Попробуйте перезапустить приложение или вернуться на главный экран")
        }
        return archives[currentArchiveIndex]
    }

    fun currentNote(archive: Archive): Note {
        if (currentArchiveIndex >= archives.size || currentArchiveIndex < 0) {
            throw Exception("Произошла ошибка! Такой заметки не существует. Попробуйте перезапустить приложение или вернуться на главный экран")
        }
        return archive.notes[currentNoteIndex]
    }

    fun getResult(): Int {
        var result = scanner.nextLine().trim().toIntOrNull()
        while (result == null) {
            println("Напишите номер (Например, '12')")
            result = scanner.nextLine().toIntOrNull()
        }
        if (result > (archives.size + 1) && result < 0) {
            println("Такого номера нет в списке. Напишите номер, который представлен выше")
        }
        return result
    }

    fun getText() : String {
        var result = scanner.nextLine()
        while (result.isEmpty()) {
            print("Здесь пусто... Введите какой-нибудь текст")
            result = scanner.nextLine()
        }
        return result
    }

    fun showScreen(
        values: List<TextedInterface>,
        changingIndex: (Int) -> Unit,
    ) {
        val currentState = stack[stack.size-1]
        println(greetingText(currentState))
        println("0. ${createText(currentState)}")
        for (i in 0 until values.size) {
            val value = values[i].text
            val name = if(value.length > TRUNCATE_AT) "${value.take(TRUNCATE_AT)}..." else value
            println("${i + 1}. $name")
        }
        println("${values.size + 1}. Выход")
        when (val result = getResult()) {
            0 -> stack.add(nextScreen(currentState, result) ?: currentState)
            values.size + 1 -> {
                stack.removeAt(stack.lastIndex)
                changingIndex(-1)
            }
            in 1..values.size -> {
                stack.add(nextScreen(currentState, result) ?: currentState)
                changingIndex(result -1)
            }
        }
    }

    fun createScreen(creating: (String) -> Unit) {
        val state = stack[stack.size - 1]
        println(greetingText(state))
        val content = getText()
        creating(content)
        stack.removeAt(stack.lastIndex)
    }

    fun showNote() {
        println()
        println(greetingText(stack[stack.size-1]))
        println("================")
        println(currentNote(currentArchive()).text)
        println("================")
        println()
        Thread.sleep(2000)
        stack.removeAt(stack.lastIndex)
    }

    while (true) {
        when (stack.last()) {
            AppStates.ARCHIVES_LIST -> showScreen(archives) { currentArchiveIndex = it }
            AppStates.ARCHIVES_CREATE -> createScreen {archives.add(Archive(it)) }
            AppStates.NOTES_LIST -> showScreen(currentArchive().notes) { currentNoteIndex = it }
            AppStates.NOTES_CREATE -> createScreen { currentArchive().notes.add(Note(it )) }
            AppStates.NOTE_REVIEW -> showScreen(emptyList()) {}
            AppStates.NOTE_SHOW -> showNote()
        }
        if (stack.isEmpty()) {
            return
        }
    }
}