fun main() {
    var opcao: Int

    do {
        println("\n=== Calculadora de Custo de Hábitos ===")
        println("1 - Calcular custo de um hábito")
        println("2 - Sair")
        print("Escolha uma opção: ")

        opcao = readLine()!!.toInt()

        when (opcao) {
            1 -> calcularHabito()
            2 -> println("Encerrando o programa...")
            else -> println("Opção inválida!")
        }

    } while (opcao != 2)
}

fun calcularHabito() {
    print("\nQual é o hábito? (ex: lanche, café): ")
    val habito = readLine()!!

    print("Quanto você gasta por dia (R$): ")
    val gastoDiario = readLine()!!.toDouble()

    val semanal = gastoDiario * 7
    val mensal = gastoDiario * 30
    val anual = gastoDiario * 365

    println("\n=== Resultado ===")
    println("Você gasta com $habito:")
    println("Por semana: R$ %.2f".format(semanal))
    println("Por mês: R$ %.2f".format(mensal))
    println("Por ano: R$ %.2f".format(anual))

    println("\nSe você parar com esse hábito por 1 ano:")
    println("Economia: R$ %.2f".format(anual))
}
