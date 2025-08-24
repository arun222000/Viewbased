import java.util.LinkedList

fun longestCommonPrefix(strs: Array<String>): String {
    if (strs.isEmpty()) return ""
    var prefix = strs[0]

    for (i in 1 until strs.size) {
        println("i = $i and pref = $prefix and strs[i] = ${strs[i]} and strs[i].indexOf(prefix) = ${strs[i].indexOf(prefix)}")
        while (strs[i].indexOf(prefix) != 0) {
            println("while $prefix")
            prefix = prefix.substring(0, prefix.length - 1)
            if (prefix.isEmpty()) return ""
        }
    }

    return prefix
}
fun main() {
    linkedList()
}

fun linkedList(){
    val list = LinkedList<String>()
    val array = arrayListOf("Kiran")
    list.add("Money")
    list.addFirst("Kishore")
    list.addLast("Arun")
    list.addAll(array)
    list.add(2,"Karthik")
    list.remove()
    list.removeLast()
    list.removeFirst()
    list.clear()
    list.push("Arun")
    list.push("Karthik")
    list.push("Kiran")
    list.push("rohit")
    list.pop()
    println("$list and ${list.peek()} and ${list.peekFirst()} and ${list.peekLast()}")
    list.clear()
    list.offer("Task 1")
    list.offer("Task 2")
    list.offer("Task 3")
    list.poll()
    list.offer("Task 4")
    list.sort()
    println("$list and ${list.peek()}")
    val revlist = LinkedList<String>()
    for(i in list){
        revlist.addFirst(i)
    }
    println("$revlist")
}


class CircularLinkedList<T> {
    private var head: Node<T>? = null
    private var tail: Node<T>? = null

    fun add(value: T) {
        val newNode = Node(value)
        if (head == null) {

            head = newNode
            tail = newNode
            tail?.next = head
        } else {
            tail?.next = newNode
            tail = newNode
            tail?.next = head
        }
    }

    fun printList(limit: Int = 10) {
        var current = head
        var count = 0
        while (current != null && count < limit) {
            print("${current.data} -> ")
            current = current.next
            count++
        }
        println("...")
    }
}

class Node<T>(val data: T) {
    var next: Node<T>? = null
}

fun mainn() {
    val clist = SinglyLinkedList<Int>()
    clist.add(10)
    clist.add(20)
    clist.add(30)
    clist.println()  // 10 -> 20 -> 30 -> 10 -> 20 -> ... (limited)
}

class SinglyLinkedList<T> {
    var head: Node<T>? = null

    fun add(value: T){

        println("add")
        val item = Node(value)
        if(head == null){
            println("if ${item.data}")
            head = item
        }
        else{
            var current = head
            while (current?.next != null) {
                println("${current.data} and ${current.next?.data}")
                current = current.next
            }
            current?.next = item
        }
    }

    fun println(){
        var current = head
        while(current != null){
            print("${current.data} -> ")
            current = current.next
        }
    }
}
