open class MolochIzd {
    var name: String = ""
    var ves: Double = 0.0
    var jir: Double = 0.0
    var proiz: String = ""
    var price: Double = 0.0

    open fun priceKG() : Double = price / ves

    open fun printInfo()
    {
        println("Название: $name," +
                "\nВес: $ves" +
                "\n% жира: $jir%" +
                "\nПроизводитель: $proiz" +
                "\nЦена: $price" +
                "\nЦена за кг: ${priceKG()}")
    }

}
