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

    fun res(num : Int){
        init_dic()
        if (num == 0){
            var lst_prem = trois_prem()
            println(lst_prem)
            println(lst_prem[0] * lst_prem[1] * lst_prem[2])
        }else{
            var lst_der = trois_dern()
            println(lst_der)
            println(lst_der[0] * lst_der[1] * lst_der[2])
        }

    }

    fun sort(a : Int, b : Int, c: Int) : List<Int>{
        var lst = mutableListOf<Int>(a, b,c)
        return lst.sortedBy { dic[it] }
    }


    fun trois_dern() : List<Int>{
        if(!dic.isEmpty()){
            val allKey = dic.keys
            var lst = mutableListOf<Int>()
            for (i in allKey) {
                lst.add(i)
            }
            val lst_2 = sort(lst[0],lst[1],lst[2])
            var prem = lst_2[0]
            var deux = lst_2[1]
            var trois = lst_2[2]
            var cmp = 0
            for ((id, num) in dic){
                if (cmp < 3) {
                    cmp += 1
                }else{
                    when{
                        num < dic[prem]!! -> {
                            trois = deux
                            deux = prem
                            prem = id
                        }
                        num >= dic[prem]!! && num < dic[deux]!! ->{
                            trois = deux
                            deux = id
                        }
                        num >= dic[prem]!! && num >= dic[deux]!! && num < dic[trois]!! -> trois = id
                    }
                }

            }
            return listOf<Int>(prem, deux, trois)
        }
        return listOf()
    }


}