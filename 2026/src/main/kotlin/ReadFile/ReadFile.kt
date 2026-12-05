package aventofcode.ReadFile

import java.io.File

class ReadFile(private var file : String) {

    fun read_String_lst() : List<String>{
        try {
            return File(file).useLines { it.toList() }
        }catch (e : Exception){
            println(e.message)
        }
        return listOf()
    }

    fun read_int() : List<Int>{
        try {
            return File(file).readLines().map { it.toInt() }
        }catch (e : Exception){
            println(e.message)
        }
        return listOf()
    }

    fun read_String() : String{
        try {
            return File(file).useLines { it.joinToString("") }
        }catch (e : Exception){
            println(e.message)
        }
        return "Le fichier n'a pas été trouver"

    }
}