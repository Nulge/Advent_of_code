package aventofcode.ReadFile

import java.io.File

class ReadFile(private var file : String) {

    fun read_String() : List<String>?{
        try {
            return File(file).useLines { it.toList() }
        }catch (e : Exception){
            println(e.message)
        }
        return null
    }

    fun read_int() : List<Int>?{
        try {
            return File(file).readLines().map { it.toInt() }
        }catch (e : Exception){
            println(e.message)
        }
        return null
    }
}