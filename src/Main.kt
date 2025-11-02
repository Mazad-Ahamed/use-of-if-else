fun  main(){
    print("Give a number : ")
    val num = readlnOrNull()?.toIntOrNull()?:0

    if (num%2==0 && num%4==0){
        print("$num is a Spacial even Number")
    }else if (num%2==0 && num%4!=0){
        print("$num is an even ")
    }else(
        print("$num is a odd Number")
    )


}