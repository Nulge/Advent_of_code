package aventofcode.Jour_2

import aventofcode.ReadFile.ReadFile
import java.io.File
import kotlin.text.iterator

class Jour_2_2(private val file: String) {

    var dic = hashMapOf<String, Int>(
        "r" to 0,
        "o" to 0,
        "y" to 0,
        "g" to 0,
        "b" to 0,
        "v" to 0)
    var input = ReadFile(file).read_String()
    var lst_ordonee = mutableListOf<String>()

    fun init_dic(){
        for (key in input){
            dic[key.toString()] = dic[key.toString()]!! + 1
        }
    }

    fun init_lst(){
        for (i in 0..<dic["r"]!!){
            lst_ordonee.add("r")
        }
        for (i in 0..<dic["v"]!!){
            lst_ordonee.add("v")
        }
        for (i in 0..<dic["b"]!!){
            lst_ordonee.add("b")
        }
        for (i in 0..<dic["g"]!!){
            lst_ordonee.add("g")
        }
        for (i in 0..<dic["y"]!!){
            lst_ordonee.add("y")
        }
        for (i in 0..<dic["o"]!!){
            lst_ordonee.add("o")
        }

    }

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
        if(lst_ordonee == null){
            println("dans full_distance y'a pas l'input")
            return -1
        }
        for (i in lst_ordonee){
            val intput = convert_lettre(i.toString())
            val dist = distance(sec, intput)
            res += dist
            if (dist != 6){
                sec = intput
            }
        }
        return res
    }

    fun rep() : Int {
        init_dic()
        init_lst()
        val rep = full_distance()
        println(rep)
        return rep
    }
}