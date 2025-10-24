package com.example.davaleba1

open class Account(val accountNumber: String, var onwerName: String) {
    private var balance: Double = 0.0

    fun getBalance(): Double {
        return balance;
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit is successful: $amount. New Balance: $balance")
        } else {
            println("Amount is less than 1")
        }
    }

    open fun withdraw(amount: Double){
        if (amount >0 && balance >= amount){
            balance -= amount
        } else {
            println("Operation could not be confirmed")
        }
    }

    fun printInfo(){
        println("Account: $accountNumber | Owner: $onwerName | Balance: $balance")
    }

}

class SavingsAccount(accountNumber: String,
                     ownerName: String):
    Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        if (amount > 500) {
            println("Amount is more than 500")
        } else {
            super.withdraw(amount)
        }
    }
}


class VIPAccount(accountNumber: String,
                 ownerName: String,
                 val transactionFee: Double = 2.0):
    Account(accountNumber,ownerName){


    override fun withdraw(amount: Double) {

        var totalAmount = amount + transactionFee

        var balance = getBalance();

        if (balance >= totalAmount){
            balance -= totalAmount
        } else {
            println("Operation could not be confirmed")
        }
    }
}

fun main() {
    val acc1 = SavingsAccount("S101", "Giorgi G.")
    val acc2 = VIPAccount("V202", "Mariami A.")

    println("SavingsAccount Test")
    acc1.deposit(1000.0)
    acc1.withdraw(300.0)
    acc1.withdraw(600.0)
    println("-------------------------------------------------------------------------------------------------")

    println("VIPAccount Test")
    acc2.deposit(1000.0)
    acc2.withdraw(50.0)
    acc2.printInfo()
    println("-------------------------------------------------------------------------------------------------")

    val accounts: List<Account> = listOf(acc1, acc2)
    for (account in accounts){
        account.deposit(50.0)
        account.printInfo()
    }
}