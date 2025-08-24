  

fun factorial(number: Int): Int{
    if(number == 0){
        return 1
    }
    return number * factorial(number -1)
}

fun fibonacci(n: Int): Int {
    return if (n <= 1) n else fibonacci(n - 1) + fibonacci(n - 2)
}

fun isPalindrome(n: Int): Boolean {
    var reverse = 0
    var x = n
    while (x != 0) {
        val rem = x % 10
        reverse = reverse * 10 + rem
        x /= 10
    }
    return n == reverse
}
fun sorting() {
    val arr = intArrayOf(8,4,5,2,6,9,10,1)
    for(i in arr.indices){
        for(j in 0 until arr.size-1-i){
            if(arr[j] > arr[j+1]){
                val t = arr[j]
                arr[j] = arr[j+1]
                arr[j+1] = t
            }
        }
    }
    println(arr.contentToString())
}

fun binarySearch(arr: IntArray, target: Int): Int {
    var start = 0
    var end = arr.size - 1
    while (start <= end) {
        val mid = (start + end) / 2
        if (arr[mid] == target) {
            return mid
        } else if (arr[mid] < target) {
            start = mid + 1
        } else {
            end = mid - 1
        }
    }
    return -1
}

fun mergeSortedArrays(arr1: IntArray, arr2: IntArray): IntArray {
    return (arr1 + arr2).sortedArray()
}

fun checkTheCharWithMoreCount() {
    val str = "hello world"
    val charCount = str.groupingBy { it }.eachCount()
    val maxChar = charCount.maxByOrNull {
        it.value
    }
}

fun stringReverse(){
    val name = "Arun Prasad"
    val reverse = name.split(" ").joinToString(" ") {it.reversed()}
    println(reverse)
}

fun stringReverse2() {
    val name = "Arun Prasad"
    val reverseName = StringBuilder()
    val splitNames = mutableListOf<String>()

    for(i in name.length - 1 downTo 0){
        if(name[i] == ' '){
            splitNames.add(reverseName.toString())
            reverseName.clear()
        }
        else{
            reverseName.append(name[i])
        }
    }
    splitNames.add(reverseName.toString())
    var newName = ""
    for(i in splitNames.size - 1 downTo 0){
        newName = "${newName.trim()} ${splitNames[i]}"
    }
    println(newName)
}

fun stringReverse3() {
    val name = "Kiran Kumar Karthik Udupa"
    var reverseName = ""
    var currentName = ""

    for(i in name.length-1 downTo 0){
        if(name[i] == ' '){
            reverseName = "$currentName $reverseName"
            currentName = ""
        }
        else{
            currentName += name[i]
        }
    }
    reverseName = "$currentName $reverseName"
    println(reverseName.trim())
}
fun reverse(x: Int): Int {
    var str = x.toString()
    var negVal = false
    if(str[0]== '-') negVal = true
    var revStr = str.substring(1, str.length).reversed()
    println(revStr)
    if(negVal){
        revStr = "-$revStr"
        return revStr.toInt()
    }
    return revStr.toInt()
}

fun reverse2(x: Int): Int {
    var num = x
    var reversed = 0

    while (num != 0) {
        val pop = num % 10
        num /= 10
        println("$pop and $reversed and $num")
        // Check for overflow and underflow conditions
        if (reversed > Int.MAX_VALUE / 10 || (reversed == Int.MAX_VALUE / 10 && pop > 7)) {
            return 0
        }
        if (reversed < Int.MIN_VALUE / 10 || (reversed == Int.MIN_VALUE / 10 && pop < -8)) {
            return 0
        }
        reversed = reversed * 10 + pop
    }

    return reversed
}

fun singleNumber(nums: IntArray): Int {
    var result = 0
    for (num in nums) {
        result = result xor num
    }
    return result
}


fun hasMap() {
    val map = mapOf('r' to 5,'q' to 6,'q' to 8)
    val hashMap = hashMapOf<Char, Int>('c' to 8)
    map.toMutableMap().putAll(hashMap)
    hashMap['a'] = 4
    hashMap.put('b' , 6)
    hashMap.replace('a',4,5)
    for((k,v) in hashMap){
        println("$k and $v")
    }
    hashMap.remove('b')
    hashMap.remove('c',8)
    hashMap.clear()
}

fun countString(){
    val name = "arunprasad"
    val hashMap = hashMapOf<Char, Int>()
    for(i in name){
        if(hashMap.containsKey(i))
            hashMap[i] = hashMap[i]!! + 1
        else
            hashMap[i] = 1
    }
    var maxCount = 0
    for((_, value) in hashMap){
        if(value>maxCount){
            maxCount = value
        }
    }
    val countList = mutableListOf<Char>()
    for((key, value) in hashMap){
        if(value == maxCount){
            countList.add(key)
        }
    }
    println("Key: $countList , Count: $maxCount")
}

fun plusOne(digits: IntArray): IntArray {
    for (i in digits.indices.reversed()) {
        if (digits[i] < 9) {
            digits[i]++
            return digits
        }
        digits[i] = 0
    }
    val result = IntArray(digits.size + 1)
    result[0] = 1
    return result
}

fun intersectWithoutBuiltIn(nums1: IntArray, nums2: IntArray): IntArray {
    val map = mutableMapOf<Int, Int>()
    val result = mutableListOf<Int>()
    for (num in nums1) {
        if (map.containsKey(num)) {
            map[num] = map[num]!! + 1
        } else {
            map[num] = 1
        }
    }
    for (num in nums2) {
        if (map.containsKey(num) && map[num]!! > 0) {
            result.add(num)
            map[num] = map[num]!! - 1
        }
    }
    val resultArray = IntArray(result.size)
    for (i in result.indices) {
        resultArray[i] = result[i]
    }
    return resultArray
}


fun main(){
    hasMap()
}