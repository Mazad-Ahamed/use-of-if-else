fun  main(){
    println("=====FIND MOUNTH AND DAY NAME WITH A DAY NUMBER=====")
    print("GIVE THE YEAR NUMBER :  ")
    val year = readln().toInt()

    print("GIVE THE DAY NUMBER :  ")
    var Day = readln().toInt()

    val total=365*year

    var day =0
    if (Day <=0 || Day >=total){
        print("  INVALID NUMBER PLZ TRY AGAIN WITH A VALID NUMBER ")
        return
    }

    if (Day >365){
         day =Day - ((year-1)*365)

    }
  val month =  when {
        day<=31 ->  ("January")
        day<=59 ->  ("Fabruary")
        day<=90 ->  ("March")
        day<=120 ->  ("April")
        day<=151 ->  ("May")
        day<=181 ->  ("June")
        day<=212 ->  ("July")
        day<=243 ->  ("Augast")
        day<=273 ->  ("September")
        day<=304 -> ("October")
        day<=334 ->  ("November")
        day<=365 ->  ("December")
        else -> ("next year ")
    }
    Day=Day % 7
    val din = when (Day) {
        0 -> ("Friday")
        1 -> ("Saturday")
        2 -> ("Sunday")
        3 -> ("Monday")
        4 -> ("Tuesday")
        5 -> ("Wednesday")
        6 -> ("Thusday")
        else -> ("INVALID ")
    }

    print("Your MONTH is $month and DAY is $din")
}