
class KislMoloch : MolochIzd(){

    override fun printInfo() {
        super.printInfo()
        println("(Кисломолочный продукт)")
    }
    fun hasProbio(): Boolean = jir > 2.5
}