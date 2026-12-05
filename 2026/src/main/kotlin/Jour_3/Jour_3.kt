package aventofcode.Jour_3

import aventofcode.ReadFile.ReadFile
import kotlin.math.abs

class Jour_3(private var file : String) {

    private var mat = ReadFile(file).read_String_lst()
    private var cmp = 0
    private var nb_ligne = mat.size
    private var nb_collone = mat[0].length

    fun is_caree(collone1 : Int, collone2 : Int, ligne : Int) : Boolean {
        val dist = abs(collone1 - collone2) + ligne
        if (dist < nb_ligne) {
            if (mat[dist][collone1] == '#' && mat[dist][collone2] == '#' && ligne != dist){
                return true
            }
        }
        return false
    }

    fun carree_ligne(ligne : Int, collone : Int){
        for (collone_v2 in collone + 1 until nb_collone){
            if (mat[ligne][collone_v2] == '#'){
                if (is_caree(collone_v2, collone, ligne)){
                    cmp++
                }
            }
        }
    }

    fun init_cmp(){
        for (ligne in 0 until nb_ligne){
            for (collone in 0 until nb_collone){
                if (mat[ligne][collone] == '#'){
                    carree_ligne(ligne,collone)
                }
            }
        }
    }

    fun rep() : Int {
        init_cmp()
        return cmp
    }





}