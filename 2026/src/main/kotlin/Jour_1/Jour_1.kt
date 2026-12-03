package aventofcode.Jour_1

import aventofcode.ReadFile.ReadFile
import java.util.Dictionary

class Jour_1 (private var file : String) {

    var read = ReadFile(file)
    var lst_itn = read.read_int()
    var dic = mutableMapOf<Int, Int>()




    fun init_dic(){
        if (lst_itn != null){
            for (i in lst_itn){
                if(dic[i] == null){
                    dic.put(i,1)
                }else{
                    dic[i] = dic[i]!! + 1
                }
            }
        }
    }

    fun trois_prem() : List<Int>{

        if(!dic.isEmpty()){
            var prem = -1
            var deux = -1
            var trois = -1
            var cmp = 0
            for ((id, num) in dic){
                if (cmp < 3){
                    when(cmp) {
                        0 -> prem = id
                        1 -> deux = id
                        2 -> trois = id
                    }
                    cmp += 1
                }else{
                    when{
                        num > dic[prem]!! -> {
                            trois = deux
                            deux = prem
                            prem = id
                        }
                        num <= dic[prem]!! && num > dic[deux]!! ->{
                            trois = deux
                            deux = id
                        }
                        num <= dic[prem]!! && num <= dic[deux]!! && num > dic[trois]!! -> trois = id
                    }
                }
            }
            return listOf<Int>(prem, deux, trois)
        }
        return listOf()
    }

    fun res(){
        init_dic()
        var lst_prem = trois_prem()
        println(lst_prem)
        println(lst_prem[0] * lst_prem[1] * lst_prem[2])
    }

}