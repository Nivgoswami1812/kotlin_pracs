fun main() {

    val array1 = arrayOf(10, 90, 60, 80, 100)
    println("Create Array-1 by using arrayOf() method:")
    println(array1.contentToString())

    val array2 = Array(5) { 0 }
    println("Create Array-2 by using Array<>():")
    println(array2.contentToString())

    val array3 = Array(8) { it }
    println("Create Array-3 by using Array<> and lambda function:")
    println(array3.contentToString())

    val array4 = IntArray(5)
    println("Create Array-4 by using IntArray():")
    println(array4.joinToString(", "))

    val array5 = intArrayOf(12, 10, 1, 5, 18, 19)
    println("Create Array-5 by using intArrayOf():")
    println(array5.joinToString(", "))

    val array6 = arrayOf(
        intArrayOf(1, 3),
        intArrayOf(4, 5),
        intArrayOf(6, 7)
    )

    println("Create 2D Array-6 by using arrayOf() and intArrayOf():")
    println(array6.contentDeepToString())

    val a = IntArray(5)

    println("Please enter Array Value:")

    for (i in 0 until a.size) {
        print("a[$i]=")
        a[i] = readLine()!!.toInt()
    }

    println("Entered Array:")
    println(a.joinToString(", "))

    println("************With Built-in Function************")

    val builtInArray = a.copyOf()
    builtInArray.sort()

    println("After sorting by built-in function:")
    println(builtInArray.joinToString(", "))

    println()
    println("************Without Built-in Function************")

    val manualArray = a.copyOf()

    println("Before Sorting:")
    println(manualArray.joinToString(", "))

    for (i in 0 until manualArray.size - 1) {
        for (j in 0 until manualArray.size - i - 1) {
            if (manualArray[j] > manualArray[j + 1]) {
                val temp = manualArray[j]
                manualArray[j] = manualArray[j + 1]
                manualArray[j + 1] = temp
            }
        }
    }

    println()
    println("After Sorting without built-in function:")
    println(manualArray.joinToString(", "))
}