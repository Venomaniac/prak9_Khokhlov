fun main()
{
    val korzina = mutableListOf<MolochIzd>()
    while (true)
    {
        println("Выберите тип продукта:")
        println("1 - Обычный моломчный продукт")
        println("2 - Кисломолочный продукт")
        println("3 - Детское питание")
        println("0 - Выйти и показать результат")
        val choice = readln()!!.toInt()
        when (choice)
        {
            1 -> {
                val product = MolochIzd()
                println("Название продукта")
                product.name = readln()
                println("Вес в кг")
                product.ves = readln()!!.toDouble()
                println("Жир в %")
                product.jir = readln()!!.toDouble()
                println("Производитель")
                product.proiz = readln()
                println("Цена")
                product.price = readln()!!.toDouble()
                korzina.add(product)
            }
            2 -> {
                val product = KislMoloch()
                println("Название продукта")
                product.name = readln()
                println("Вес в кг")
                product.ves = readln()!!.toDouble()
                println("Жир в %")
                product.jir = readln()!!.toDouble()
                println("Производитель")
                product.proiz = readln()
                println("Цена")
                product.price = readln()!!.toDouble()
                korzina.add(product)
            }
            3 -> {
                val product = DetsPit()
                println("Название продукта (добавьте 0+, 6+ или 12+ для возраста)")
                product.name = readln()
                println("Вес в кг")
                product.ves = readln()!!.toDouble()
                println("Жир в %")
                product.jir = readln()!!.toDouble()
                println("Производитель")
                product.proiz = readln()
                println("Цена")
                product.price = readln()!!.toDouble()
                korzina.add(product)
            }
            0 -> break
            else -> println("Неверный выбор")
        }
    }
    if (korzina.isEmpty()){
        println("\nПродукты не добавлены")
    }
    for (i in 0..korzina.count()-1)
    {
        println("Продукт №${i + 1}")
        korzina[i].printInfo()
        when (korzina[i])
        {
            is KislMoloch -> {
                val produkt = korzina[i] as KislMoloch
                println("Пробиотики: ${if (produkt.hasProbio()) "Да" else "Нет"}")}
            is DetsPit -> {
                val produkt = korzina[i] as DetsPit
                println("Гипоаллергенный: ${if (produkt.HypoAllergic()) "Да" else "Нет"}")
            }
        }
    }
}