package com.example.androidsample.work_space

import kotlin.math.pow
import kotlin.math.sqrt


fun reverseNumberAndPalindrome() {
    var n = 15151
    val ori = n
    var rev = 0
    while (n != 0) {
        val rem = n % 10
        rev = rev * 10 + rem
        n /= 10
    }
    println(ori == rev)
}

fun mergeSortedArrays(arr1: IntArray, arr2: IntArray): IntArray {
    return (arr1 + arr2).sorted().toIntArray()
}

fun fibonacciWithFor(n: Int) {
    var n1 = 0
    var n2 = 1
    var sum: Int
    print("Fibonacci of first $n numbers:")
    for ( i in 1..n){
        sum = n1 + n2
        print(" $n1")
        n1 = n2
        n2 = sum
    }
}
fun fibonacciWithWhileUntilNumber(n: Int) {
    var n1 = 0
    var n2 = 1
    var sum: Int
    print("Fibonacci of first $n numbers:")
    while(n1 < n){
        sum = n1 + n2
        print(" $n1")
        n1 = n2
        n2 = sum
    }
}
fun fibonacciRecursion(n: Int): Int {
    if(n<=1) {
        return n
    }
    else{
        return fibonacciRecursion(n-1) + fibonacciRecursion(n-2)
    }
}
fun fibonacciRecursionMain() {
    val n  = 15
    print("Fibonacci Numbers: ")
    for(i in 0..n){
        print("${fibonacciRecursion(i)} ")
    }
}

fun factorial(n: Int) {
    var sum = 1
    for(i in 1..n){
        sum *= i
    }
    println(sum)
}
fun factorialRecursion(n: Int): Int {
    if(n<=1) return 1
    else return n * factorialRecursion(n-1)
}
fun factorialRecursionMain() {
    val n = 5
    println("Factorial of  $n: ${factorialRecursion(5)}")
}
fun gcd(a: Int, b: Int): Int {
    var n1 = a
    var n2 = b
    while(n2 != 0){
        val rem = n1 % n2
        n1 = n2
        n2 = rem
    }
    return n1
}

fun gcdAndLcmMain() {
    val a = 54
    val b = 48
    println(gcd(a,b))
    val lcm = (a*b)/gcd(a,b)
    println(lcm)
}

fun anagram(s1: String, s2: String): Boolean{
    var str1 = ""
    var str2 = ""
    for(i in s1){
        if(i != ' '){
            str1 += i.lowercaseChar()
        }
    }
    for(i in s2){
        if(i != ' '){
            str2 += i.lowercaseChar()
        }
    }
    if(str1.length != str2.length){
        return false
    }
    else{
        return str1.toCharArray().sort().equals(str2.toCharArray().sort())
    }
}
fun anagram(){
    val s1 = "listen"
    val s2 = "silent"
    var str1 = ""
    var str2 = ""
    for (i in s1) {
        if (i != ' ') {
            str1 = str1 + i.lowercaseChar()
        }
    }
    for (i in s2) {
        if (i != ' ') {
            str2 = str2 + i.lowercaseChar()
        }
    }
    if (str1.length != str2.length) {
        println("false")
    } else {
        val isAnagram =
            str1.toCharArray().sortedArray().contentEquals(str2.toCharArray().sortedArray())
        if (isAnagram) println("true")
        else println("false")
    }
}

fun leapYear() {
    print("Enter a year: ")
    val input = readLine()
    val year = input?.toIntOrNull()

    if (year != null) {
        if (isLeapYear(year)) {
            println("$year is a leap year.")
        } else {
            println("$year is not a leap year.")
        }
    } else {
        println("Invalid input. Please enter a valid year.")
    }
}

fun isLeapYear(year: Int): Boolean {
    return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
}

fun isArmstrong(number: Int): Boolean {
    val digits = number.toString().length // Get the number of digits
    var sum = 0
    var temp = number

    while (temp > 0) {
        val digit = temp % 10  // Extract the last digit
        println("$digit and $sum")
        sum += digit.toDouble().pow(digits).toInt() // Add digit^number_of_digits to sum
        temp /= 10 // Remove the last digit
    }

    return sum == number // Compare sum with the original number
}

// Example usage
fun isArmstrongMain() {
    print("Enter a number: ")
    val input = readLine()?.toIntOrNull()
    if (input != null) {
        if (isArmstrong(input)) {
            println("$input is an Armstrong number.")
        } else {
            println("$input is not an Armstrong number.")
        }
    } else {
        println("Invalid input. Please enter a valid number.")
    }
}


fun primeNumber(){
    val num =  4
    if(num <2) {
        print("false")
        return
    }
    for(i in 2..sqrt(num.toDouble()).toInt()){
        if(num % i == 0) {
            print("false")
            return
        }
    }
    print("true")
}

fun getVowels(input: String): String {
    val vowels = "aeiouAEIOU"
    var result = ""
    for (char in input) {
        if (char in vowels) {
            result += char
        }
    }
    return result
}
fun countFormations(str1: String, str2: String): Int {
    // Step 1: Count frequency of each character in str1
    val freq1 = mutableMapOf<Char, Int>()
    for (ch in str1) {
        if (freq1.containsKey(ch)) {
            freq1[ch] = freq1[ch]!! + 1
        } else {
            freq1[ch] = 1
        }
    }

    // Step 2: Count frequency of each character in str2
    val freq2 = mutableMapOf<Char, Int>()
    for (ch in str2) {
        if (freq2.containsKey(ch)) {
            freq2[ch] = freq2[ch]!! + 1
        } else {
            freq2[ch] = 1
        }
    }

    // Step 3: Find the minimum times we can form str2
    var minCount = Int.MAX_VALUE
    for ((ch, count) in freq2) {
        if (!freq1.containsKey(ch)) {
            return 0 // If any character in str2 is missing in str1, return 0
        }
        minCount = minOf(minCount, freq1[ch]!! / count)
    }

    return minCount
}
fun commonPrefix(strs: ArrayList<String>): String{
    var pre = strs.first()
    for(i in 1 until strs.size){
        while(strs[i].indexOf(pre) != 0){
            pre = pre.substring(0, pre.length - 1)
            if(pre.isEmpty()) return ""
        }
    }
    return pre
}

fun longestCommonPrefix(strings: Array<String>): String {
    if (strings.isEmpty()) return ""
    var prefix = ""
    val first = strings[0]
    for (i in first.indices) { // Loop through each character of the first word
        val char = first[i]
        for (word in strings) {
            if (i >= word.length || word[i] != char) {
                return prefix // Stop when mismatch occurs
            }
        }
        prefix += char // Append matching character
    }
    return prefix
}

fun main(){
    println(quickSort(listOf(5,6,7,1,3)))
}
fun quickSort(nums: List<Int>): List<Int>{
    if (nums.size < 2) return nums
    val first = nums[0]
    val less = nums.drop(1).filter{
        it <= first
    }
    val great = nums.drop(1).filter{
        it>first
    }
    println("$less and $great")
    return quickSort(less) + first + quickSort(great)
}

fun String.removeSpace(): String{
    return this.replace(" ","")
}
