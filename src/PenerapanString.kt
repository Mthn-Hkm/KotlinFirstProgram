fun main(args: Array<String>) {
    // Analisis kemunculan karakter dalam kalimat
    // String yang ingin kita analisis (Dibutulkan: digabung menjadi satu baris atau pakai Raw String)
    var s = "A programmer gets stuck in the shower because the instructions on the shampoo were: Lather, Wash, and Repeat."
    println(s)

    // Mengubah ke huruf kecil agar cocok dengan daftar perbandingan
    s = s.lowercase() // Gunakan lowercase() untuk standar Kotlin terbaru

    // Inisialisasi penghitung
    var vowelCount = 0
    var consonantCount = 0

    // Definisi grup karakter
    val vowels = "aeiouy"
    val consonants = "bcdfghjklmnpqrstvwxz"

    // Loop utama
    for (c in s) {
        if (vowels.contains(c)) {
            vowelCount++
        } else if (consonants.contains(c)) {
            consonantCount++
        }
    }

    println("Vowels: $vowelCount")
    println("Consonants: $consonantCount")
    println("Other characters: ${s.length - (vowelCount + consonantCount)}")
}