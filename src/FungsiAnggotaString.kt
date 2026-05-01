fun main(args: Array<String>) {
    val s = "Rhinopotamus"
    // startsWith bersifat case-sensitive, jadi "rhin" akan menghasilkan false jika teksnya "Rhino"
    println(s.startsWith("rhin"))
    println(s.endsWith("tamus"))
    println(s.contains("pot"))
    println(s.contains("lol"))

    // toLowerCase() sudah deprecated (usang), disarankan pakai lowercase()
    var config = "Fullscreen shaDows autosave"
    config = config.lowercase()
    println("Will the game run in fullscreen?")
    println(config.contains("fullscreen"))
    println("Will shadows be turned on?")
    println(config.contains("shadows"))
    println("Will sound be turned off?")
    println(config.contains("nosound"))
    println("Would the player like to use autosave?")
    println(config.contains("autosave"))

    // Perbaikan Logika: Sebelumnya kamu mencetak println(s),
    // seharusnya mencetak strJava yang sudah di-replace
    var strJava = "Java is the best!"
    strJava = strJava.replace("Java", "Kotlin")
    println(strJava) // Diperbaiki dari println(s) agar menampilkan "Kotlin is the best!"
    println("$strJava is ${strJava.length} characters long.")

    // substring(start, end) -> mengambil karakter dari indeks 2 sampai sebelum 7
    println("I would not banish all of these Internets.".substring(2, 7))

    // compareTo() membandingkan urutan leksikografis (kamus)
    // "alpha" vs "bravo" akan menghasilkan nilai negatif karena 'a' sebelum 'b'
    println("alpha".compareTo("bravo"))
}