fun main(args: Array<String>) {
    var charA : Char = 'A'

    // println(charA == 65) // Ini akan error karena Char tidak bisa dibanding langsung dengan Int tanpa konversi

    println(charA.isUpperCase()) // Mengecek apakah huruf kapital
    println(charA.isLowerCase()) // Mengecek apakah huruf kecil
    println(charA.isDigit())     // Mengecek apakah angka[cite: 1]

    // Gunakan lowercaseChar() karena toLowerCase() sudah deprecated di Kotlin terbaru[cite: 1]
    println(charA.lowercaseChar())

    val strA: String = charA.toString()
    println("Kini charA sudah menjadi String = " + strA)
}