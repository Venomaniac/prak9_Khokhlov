class DetsPit : MolochIzd() {
    override fun printInfo() {
        super.printInfo()
        println("(Детское питание)")
        println("Возраст: ")
    }
    fun AgeCat(): String = when {
        name.contains("0+") -> "С рождения"
        name.contains("6+") -> "От 6 месяцев"
        name.contains("12+") -> "От 12 месяцев"
        else -> "От 1 года"
    }
    fun HypoAllergic(): Boolean = jir <= 2.5
}