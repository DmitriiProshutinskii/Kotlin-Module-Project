data class Archive(override val text: String, val notes: MutableList<Note> = mutableListOf()) : TextedInterface
