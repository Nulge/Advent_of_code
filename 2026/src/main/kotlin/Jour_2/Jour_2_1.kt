package aventofcode.Jour_2

import aventofcode.ReadFile.ReadFile

class Jour_2_1(private val file : String) {

    var mess = ReadFile(file).read_String()

    fun convert_lettre(lettre : String) : Int{
        return when (lettre){
            "r" -> 0
            "o" -> 1
            "y" -> 2
            "g" -> 3
            "b" -> 4
            else -> 5
        }
    }


    private fun distance_neg(l_sec : Int, l_input : Int) : Int{
        val dist = l_sec - l_input
        return when (dist){
            5 -> 1
            4 -> 2
            3 -> 3
            2 -> 4
            else -> 5
        }
    }

    private fun distance_pos(l_sec : Int, l_input : Int) : Int{
        val dist = l_input - l_sec
        return  dist
    }

    fun distance(l_sec : Int, l_input : Int) : Int {
        if (l_sec == l_input){
            return 6
        }else{
            if (l_sec < l_input){
                return distance_pos(l_sec, l_input)
            }else{
                return distance_neg(l_sec, l_input)
            }
        }
    }

    fun full_distance() : Int{
        var sec = 0
        var res = 0
        if(mess == null){
            println("dans full_distance y'a pas l'input")
            return -1
        }
        for (i in mess){
            val intput = convert_lettre(i.toString())
            val dist = distance(sec, intput)
            res += dist
            if (dist != 6){
                sec = intput
            }
        }
        return res
    }

}