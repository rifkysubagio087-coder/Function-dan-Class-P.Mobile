import kotlin.math.sqrt
import kotlin.math.pow

fun hitungJarak(x1: Double, y1: Double, x2: Double, y2: Double): Double {
    return sqrt((x2 - x1).pow(2) + (y2 - y1).pow(2))
}

inline fun pangkat(basis: Int, eksponen: Int): Int {
    var hasil = 1
    for (i in 1..eksponen) {
        hasil *= basis
    }
    return hasil
}

class Barang(
    val nama: String = "Produk Default",
    val harga: Double = 0.0,
    val jumlah: Int = 1,
    val diskon: Double = 1.0
) {
    fun tampil() {
        println("Detail Barang")
        println("Nama    : $nama")
        println("Harga   : Rp $harga")
        println("Jumlah  : $jumlah")
        println("Diskon  : ${((1 - diskon) * 100).toInt()}%")
    }

    fun hitungTotal(): Double {
        return harga * jumlah * diskon
    }
}

fun main() {
    // Soal 1
    println("Hitung Jarak")
    println("Jarak t1(2,3) & t2(8,7)    = ${hitungJarak(2.0, 3.0, 8.0, 7.0)}")
    println("Jarak t1(5,3) & t2(-8,-4)  = ${hitungJarak(5.0, 3.0, -8.0, -4.0)}")

    println()

    // Soal 2
    println("Fungsi Pangkat")
    println("4 pangkat 3 = ${pangkat(4, 3)}")

    println()

    // Soal 3
    println("Kelas Barang")
    val barang = Barang("Laptop", 8000000.0, 2, 0.9)
    barang.tampil()
    println("Total Harga : Rp ${barang.hitungTotal()}")
}