import javax.print.DocFlavor
import kotlin.contracts.Returns

fun main(){
    val n1 : Int = readln().toInt()
    val n2 : Int = readln().toInt()
    println(add(n1,n2))
    println(sub(n1,n2))
    println(mul(n1,n2))
    println(div(n1,n2))
}
fun add(n1: Int,n2: Int): Int{
    return n1 + n2
}
fun sub(n1: Int,n2: Int): Int{
    return n1 - n2
}fun mul(n1: Int,n2: Int): Int{
    return n1 * n2
}
fun div(n1: Int,n2: Int): Int{
    return n1 / n2
}

