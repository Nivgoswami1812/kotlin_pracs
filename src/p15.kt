fun main(){
    var num : Int = readln().toInt()
    println(
        when (num){
            1 -> "january"
            2 -> "feb"
            3 -> "march"
            4 -> "apr"
            5 -> "may"
            6 -> "june"
            7 ->"july"
            8 -> "aug"
            9 -> "sep"
            10 -> "oct"
            11 -> "nov"
            12 -> "dec"
            else -> "enter proprer num"
        }
    )

}