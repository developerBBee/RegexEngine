package academy.kt.app

import regex.Character
import regex.Concat
import regex.Dot
import regex.Or
import regex.Star

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    // Regex("ab")
    val regex = Concat(Star(Character('a')), Character('b'))
    val textA = "aaab"
    val textB = "aaaba"
    val isMatchA = regex.isMatch(textA)
    val isMatchB = regex.isMatch(textB)
    println("$regex, $textA -> $isMatchA")
    println("$regex, $textB -> $isMatchB")

    val regex2 = Or(
        Concat(Character('a'), Character('b')),
        Concat(Character('b'), Character('a'))
    )
    val text2A = "ab"
    val text2B = "ba"
    val text2C = "aba"
    val isMatch2A = regex2.isMatch(text2A)
    val isMatch2B = regex2.isMatch(text2B)
    val isMatch2C = regex2.isMatch(text2C)
    println("$regex2, $text2A -> $isMatch2A")
    println("$regex2, $text2B -> $isMatch2B")
    println("$regex2, $text2C -> $isMatch2C")

    val regex3 = Dot
    val text3A = "a"
    val text3B = "aa"
    val isMatch3A = regex3.isMatch(text3A)
    val isMatch3B = regex3.isMatch(text3B)
    println("$regex3, $text3A -> $isMatch3A")
    println("$regex3, $text3B -> $isMatch3B")
}
