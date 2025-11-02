fun main() {
println("=========== A BANK SYSTERM ============")

var account = 1000
print(" If you want CASH IN money press 1\n" +
        "If you want CASH OUT money press 2\n" +
        "If you want CHECK money press 3\n"
)
print("PRESS THE NUMBER :  ")
    val num = readln().toInt()

   if (num==1){
       print("Give the amount  : ")
       val a = readln().toInt()
       account=account+a
       print("The amount in your account  : $account TAKA ")
   } else if (num==2){
       print("Give the amount  : ")
       val a = readln().toInt()
       if (a<=account){
           account=account-a
           print("The amount in your account  : $account TAKA ")
       }else{
           println("Insuficient balance")
           print("The amount in your account  : $account TAKA  ")
       }
   } else if (num==3) {
       print("The amount in your account  : $account TAKA ")
   }else{
       print("Choose a valid number")
   }
}