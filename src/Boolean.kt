fun main(args: Array<String>) {
    var varBool : Boolean = true
    if(varBool)
        println("varBool bernilai " + varBool) // Ini benar karena varBool adalah Boolean

    var varInt : Int = 1

    // Perbaikan: Tambahkan operator perbandingan agar menghasilkan Boolean
    if(varInt == 1)
        println("varInt bernilai " + varInt)
}