fun main() {
    println("=========== A BANK SYSTERM ============")
val pin1 = 123456789 // 1st account
    var account1 = 1000
    val pin2 = 987654321 // 2nd account
    var account2 = 1000000
    print("Give your account number :  ")
    val a = readln().toInt()
    if (a==pin1) {
        print("Wellcome sir Hasib\n"+
            "If you want CASH IN money press 1\n" +
                    "If you want CASH OUT money press 2\n" +
                    "If you want CHECK money press 3\n"
        )
        print("PRESS THE NUMBER :  ")
        val num = readln().toInt()

        if (num == 1) {
            print("Give the amount  : ")
            val a = readln().toInt()
            account1 = account1 + a
            print("The current amount in your account  : $account1 TAKA ")
        } else if (num == 2) {
            print("Give the amount  : ")
            val a = readln().toInt()
            if (a <= account1) {
                account1 = account1 - a
                print("The current amount in your account  : $account1 TAKA ")
            } else {
                println("Insuficient balance")
                print("The current amount in your account  : $account1 TAKA  ")
            }
        } else if (num == 3) {
            print("The current amount in your account  : $account1 TAKA ")
        } else {
            print("Choose a valid number")
        }
    }else if (a==pin2){
        print("Wellcome Sir Mazad\n"+
            "If you want CASH IN money press 1\n" +
                    "If you want CASH OUT money press 2\n" +
                    "If you want CHECK money press 3\n"
        )
        print("PRESS THE NUMBER :  ")
        val num = readln().toInt()

        if (num == 1) {
            print("Give the amount  : ")
            val a = readln().toInt()
            account2 = account2 + a
            print("The current amount in your account  : $account2 TAKA ")
        } else if (num == 2) {
            print("Give the amount  : ")
            val a = readln().toInt()
            if (a <= account2) {
                account2 = account2 - a
                print("The current amount in your account  : $account2 TAKA ")
            } else {
                println("Insuficient balance")
                print("The current amount in your account  : $account2 TAKA  ")
            }
        } else if (num == 3) {
            print("The current amount in your account  : $account2 TAKA ")
        } else {
            print("Choose a valid number")
        }

    }else{
        print(" Wrong Account No Try Again Later ")
    }
}