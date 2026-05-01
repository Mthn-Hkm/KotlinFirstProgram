fun main(args: Array<String>) {
    // split() and joinToString()
    // Morse code decoder

    // String yang ingin didekode (.. -.-. - ... --- -.-. .. .- .-..)
    val s = ".. -.-. - ... --- -.-. .. .- .-.."
    println("The original message: $s")

    var message = ""

    // Definisi array alfabet
    val alphabetChars = "abcdefghijklmnopqrstuvwxyz"

    // Definisi array Morse (Diperbaiki: Tidak ada baris yang terputus di tengah string)
    val morseChars = arrayOf(
        ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..", ".---", "-.-",
        ".-..", "--", "-.", "---", ".--.", "--.-", ".-.", "...", "-", "..-", "...-",
        ".--", "-..-", "-.--", "--.."
    )

    // Memecah string berdasarkan spasi untuk mendapatkan karakter Morse individu
    val characters = s.split(" ")

    // Iterasi setiap karakter Morse
    for (morseChar in characters) {
        // Mencari indeks karakter Morse di dalam array morseChars
        val index = morseChars.indexOf(morseChar)

        // Jika karakter ditemukan (indeks tidak -1)
        if (index != -1) {
            message += alphabetChars[index]
        }
    }

    println("The decoded message: $message")
}