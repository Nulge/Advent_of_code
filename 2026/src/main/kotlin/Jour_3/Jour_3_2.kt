package aventofcode.Jour_3

import aventofcode.ReadFile.ReadFile
import java.io.File

class Jour_3_2(private val file : String) {

    private var mat = ReadFile(file).read_String_lst()
    private var nb_ligne = mat.size
    private var nb_coll = mat[0].length
    private var point = hashSetOf<Pair<Int, Int>>()
    private var counter = 0

    fun init_point(){
        for (ligne in 0 until nb_ligne){
            for(collone in 0 until nb_coll){
                if (mat[ligne][collone] == '#'){
                    point.add(Pair(ligne,collone))
                }
            }
        }
    }

    fun dedans(l1 : Int, l2 : Int, c1 : Int, c2 : Int) : Boolean{
        if ((l1 in 0..nb_ligne - 1)
            && (l2 in 0..nb_ligne - 1)
            && (c1 in 0..nb_coll - 1)
            && (c2 in 0..nb_coll - 1)){
            return true
        }
        return false
    }

    fun init_counter(){
        for(point_A in point){
            for (point_B in point){
                if (!point_A.equals(point_B)){
                    var vect_ligne = point_B.first - point_A.first
                    var vect_coll = point_B.second - point_A.second
                    var c_lig = point_A.first - vect_coll
                    var c_col = point_A.second + vect_ligne
                    var d_lig = point_B.first - vect_coll
                    var d_col = point_B.second + vect_ligne
                    if (dedans(c_lig, d_lig, c_col, d_col)){
                        var c = Pair(c_lig, c_col)
                        var d = Pair(d_lig, d_col)
                        if (point.contains(c) && point.contains(d)){
                            counter++
                        }
                    }
                }
            }
        }
    }


    fun rep(): Int {
        init_point()
        init_counter()
        println(counter / 4)
        return counter / 4
    }
}