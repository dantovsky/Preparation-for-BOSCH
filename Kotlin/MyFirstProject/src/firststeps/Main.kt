package firststeps

import java.util.Scanner

fun main() {
    println("Hello Kotlin")

    // Variáveis

    // val => Variável imutável (não pode ser reatribuída)
    // var => Variável mutável (pode ser reatribuída)

    var counter: Int
    counter = 0

    var counter_2: Int = 2
    var counter_3 = 3 // Type inference (Int)

    // Variável imutável (não pode ser reatribuída)
    val counter_4 = 4
    // counter_4 = 5 // Erro: Val cannot be reassigned

    // --- Tipos numéricos

    // Inteiros :: Byte, Short, Int, Long
    val byte: Byte = 127
    val short: Short = 32767
    val int: Int = 2147483647
    val long: Long = 9223372036854775807

    // Decimais

    /*
    Float: 4 bytes - 32 bits
    Double: 8 bytes - 64 bits
     */

    val d1 = 14.5           // Assume Double
    val d2: Double = 5.0
    val f1 = 14.5F          // A letra "F" indica que é Float
    val f2: Float = 32.5F   // Precisa explicitamente colocar o "F"

    // --- Conversão entre tipos numéricos

    val int_from_d2 = d2.toInt()
    println(int_from_d2)

    // --- O tipo String

    val s1 = "abc"
    val s2 = "def"

    // Concatenação
    // val s1s2 = "Soma: " + (s1 + s12)
    val s1s2 = "Soma: $s1$s2. O tamanho da string s1s2 é ${(s1 + s2).length}"
    println(s1s2)

    // String literals

    /*
    O rato roeu
    a $roupa do
    rei de "Roma".
     */

    val s_roma = "O rato roeu\na \$roupa do\nrei de \"Roma\"."
    println(s_roma)

    println()

    // Raw string (string com 3 aspas

    val s_roma2 = """
        O rato roeu
      a roupa do 
        rei de "Roma".
    """.trimIndent()
    println(s_roma2)

    println()

    val s_roma3 = """
        | O rato roeu
        |  a roupa do 
        |   rei de "Roma".
    """.trimMargin()
    println(s_roma3)

    // Aula 18 - Usando o modificador const
    println(msgConstVal)

    // Aula 19. Lendo dados via teclado: readln
//    println("Digite o seu nome:")
//    val nome = readln() // Lê uma linha do teclado e retorna como String
//    println("Olá, $nome! O seu nome invertido é ${nome.reversed()}.")

    // Aula 20. Lendo dados via teclado: Scanner
    print("> ")
    val n1 = readln().toInt() // Lê uma linha do teclado e converte para Int
    print("> ")
    val n2 = readln().toInt() // Lê uma linha do teclado e converte para Int

    println("Result: ${n1 + n2}")

    // Usando Scanner :: Recebe o dado já convertido para Int
    val scanner = Scanner(System.`in`)
    print("> ")
    val n1Scanner = scanner.nextInt()
    print("> ")
    val n2Scanner = scanner.nextInt()

    println("Result: ${n1Scanner + n2Scanner}")

    // Aula 21. Exercício: montando uma frase com dados do user

    // Solicitar 3 infos ao user. nome, idade e peseo.
    // Depois imprimir usando string templares.

    print("Nome: ")
    val nome = readln()
    print("Idade: ")
    val idade = readln().toInt()
    print("Peso: ")
    val peso = readln().toDouble()

    println("Olá, $nome! Você tem $idade anos e pesa $peso kg.")

    // Aula 22. Exercício: truncando um valor fornecido pelo user

    print("> Digite um valor decimal para truncar: ")
    val x = readln().toDouble()
    val t = x.toInt() // Truncando o valor
    println("O valor truncado de $x é $t.")

    // ------------------------------------------------------
    // OPERADORES
    // ------------------------------------------------------

    // Operadores aritméticos
    // + - * / % ++ --

    // % (módulo)  resto da divisão

    // Ao fazer 14 % 3, o resultado é 2, pois 14 dividido por 3 é 4 com resto 2.
    // Ao fazer 10 / 3, o resultado é 3, pois 10 dividido por 3 é 3 com resto 1.
    // Ao fazer 10.0 / 3.0, o resultado é 3.3333333333333335, pois 10.0 dividido por 3.0 é 3.3333333333333335 com resto 0.0.

    // Operadores relacionais
    // == != > < >= <=
    // Retorna um valor booleano (true ou false)

    // Operadores lógicos
    // São baseados na tabela-verdade, e são usados para combinar expressões booleanas.
    // Usam operadores lógicos e também retornam um valor lógigi (true ou false)-

    // AND
    println("T AND T = ${true && true}")   // true
    println("T AND F = ${true && false}") // false
    println("F AND T = ${false && true}") // false
    println("F AND F = ${false && false}") // false

    // OR
    println("T OR T = ${true || true}")   // true
    println("T OR F = ${true || false}") // true
    println("F OR T = ${false || true}") // true
    println("F OR F = ${false || false}") // false

    // NOT :: Operador unário, ou seja, opera sobre um único valor booleano
    println("NOT T = ${!true}")   // false
    println("NOT F = ${!false}") // true

    // Operadores de atribuição
    var x5 = 5
    x5 += 3 // x5 = x5 + 3
    x5 -= 2 // x5 = x5 - 2
    x5 *= 4 // x5 = x5 * 4
    x5 /= 3 // x5 = x5 / 3

    // Pré e pós incremento de operadores
    var y = 5
    println("y = $y")       // 5
    println("y++ = ${y++}") // 5 Pós-incremento: retorna o valor atual de y e depois incrementa y em 1
    println("y = $y")       // 6

    y = 5 // Resetando y para 5
    println("y = $y")       // 5
    println("++y = ${++y}") // 6 Pré-incremento: incrementa y em 1 e depois retorna o valor atual de y
    println("y = $y")       // 6
}

// Aula 18 - Usando o modificador const
// Faz o inline da variável, ou seja, substitui a variável pelo valor dela no momento da compilação
// Ou seja, tem ganho de performance, pois não precisa alocar memória para a variável
const val msgConstVal = "Hi const val"