package org.example.com.dantemarinho

import java.math.BigDecimal

fun main() {
    // --- Variáveis em Kotlin
    val teste1 = 1 // constante
    var teste2 = 2 // variável
    teste2 = 5
    println("Hellooo World!!!")
    println(teste1)
    println(teste2)

    // --- Tipos primitivos

    // Inteiros :: Byte, Short, Int, Long
    val byte: Byte = 127
    val short: Short = 32767
    val int: Int = 2147483647
    val long: Long = 9223372036854775807

    // Numérico com casas decimais :: Float e o Double
    val float: Float = 127.0f       // Precisa do "f" ao final
    val double: Double = 1.38423    // Não precisa do "f" ao final
    val bigDecimalZero: BigDecimal = BigDecimal.ZERO              // Importante para trabalhar com dados bancários
    val bigDecimal: BigDecimal = BigDecimal("1.38423")      // Importante para trabalhar com dados bancários

    // Boolean
    val boolean1: Boolean = true
    val boolean2: Boolean = false

    // Char
    val char: Char = 'A'

    // String
    val string: String = "Hellooo"

    // Array
    val array: Array<Int> = arrayOf(0, 2, 4, 6, 8, 10, 12, 14, 16, 18, 20)

    // --- Operadores (https://www.youtube.com/watch?v=UZln7KEaxgo&list=PLZDjneGuE1Qa5OU3KRBFSU6blg-1eAlC-&index=5)
}