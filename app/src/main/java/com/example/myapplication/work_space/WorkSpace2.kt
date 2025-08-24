import java.util.Scanner
import kotlin.math.sqrt

fun main() {
    getSecondLargestNumber()
    val charArr = charArrayOf('a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j')
    getFirstTenPrimeNumber()
    rotateArrayOnce(charArr)
    rotateArrayFromIndex(charArr, 5)
    rotateArrayNTimes(charArr, 3)
}
fun thirdLargest(n: IntArray): Int{
    var lar = Int.MIN_VALUE
    var secLar = 0
    var thr = 0
    for(i in n){
        if(i>lar){
            thr = secLar
            secLar = lar
            lar = i
        }
        else if(i>secLar && i!=lar){
            thr = secLar
            secLar = i
        }
        else if(i>thr && i!= lar && i!= secLar){
            thr = i
        }
    }
    return thr
}
fun getSecondLargestNumber() {
    val scanner = Scanner(System.`in`)
    var largest = 0
    var secondLargest = 0
    while (true) {
        print("Enter a number: ")
        val number = scanner.nextInt()
        if (number < 0) {
            break
        }
        if (number > largest) {
            secondLargest = largest
            largest = number
        } else if (number > secondLargest && number != largest) {
            secondLargest = number
        }
    }
    if (secondLargest == 0) {
        println("No second Largest number")
    } else {
        println("Second Largest number: $secondLargest")
    }
}
fun getFirstTenPrimeNumber() {
    var num = 2
    var count = 0
    while (count < 10) {
        if (isPrimeNumber(num)) {
            println(num)
            count++
        }
        num++
    }
}
fun isPrimeNumber(number: Int): Boolean {
    var isPrime = 1
    val sqR = sqrt(number.toDouble())
    if (number % 2 == 0) {
        return false
    }
    for (j in 3..sqR.toInt() step 2) {
        if (number % j == 0) {
            isPrime = 0
            break
        }
    }
    return isPrime == 1
}
fun rotateArrayFromIndex(charArray: CharArray, num: Int) {
    val temp = charArray[num - 1]
    for (i in num - 2 downTo 0) {
        charArray[i + 1] = charArray[i]
    }
    charArray [0] = temp
    println(charArray)
}
fun rotateArrayNTimes(charArr: CharArray, num: Int) {
    for (count in 0..<num) {
        val temp = charArr[charArr.size - 1]
        for (i in charArr.size - 2 downTo 0) {
            charArr[i + 1] = charArr[i]
        }
        charArr[0] = temp
    }
    println (charArr)
}
fun rotateArrayOnce(charArr: CharArray) {
    val lastChar = charArr.last()
    for(i in charArr.size-2 downTo 0){
        charArr[i+1] = charArr[i]
    }
    charArr[0] = lastChar
    println(charArr)
}
fun findSubArrayWithSum(arr: IntArray, target: Int): IntArray {
    for (i in arr.indices) {
        var sum = 0
        for (j in i until arr.size) {
            sum += arr[j]
            if (sum == target) {
                return intArrayOf(i + 1, j + 1)
            }
        }
    }
    return intArrayOf(-1)
}