class p20 {
    fun main() {

        val a = ArrayList<Int>()

        for (i in 0 until 5) {
            print("a[$i]=")
            a.add(readln().toInt())
        }

        var largest = a[0]

        for (i in 1 until a.size) {
            if (a[i] > largest) {
                largest = a[i]
            }
        }

        println("Largest element =$largest")
    }
}