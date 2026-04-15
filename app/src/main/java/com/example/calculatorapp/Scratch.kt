fun taskA2() {
    val name: String = "Alex"
    var age: Int     = 20
    age += 1

    println("My name is $name and I am $age years old.")
}

fun greetUser(name: String): String {
    return "Hello, $name! Welcome to the Kotlin Calculator App."
}

fun taskB2() {
    val greeting = greetUser("Maria")
    println(greeting)
}

fun taskC2() {
    var nickname: String? = null
    println(nickname?.length)
    nickname = "Ace"
    println(nickname?.length)
    println(nickname?.length ?: 0)
}
fun taskD2() {
    // Inclusive range: 1..5 yields 1, 2, 3, 4, 5
    for (i in 1..5) {
        println(i)
    }
}
data class User(val username: String, var score: Int)

fun taskE1() {
    val users: List<User> = listOf(
        User("alice", 95),
        User("bob",   82),
        User("carol", 77)
    )
    for (user in users) {
        println("User: ${user.username}, Score: ${user.score}")
    }
}

fun main() {
    println("=== Task A2: Variables ===")
    taskA2()

    println("\n=== Task B2: Functions ===")
    taskB2()

    println("\n=== Task C2: Null Safety ===")
    taskC2()

    println("\n=== Task D2: Control Flow ===")
    taskD2()

    println("\n=== Task E1: Collections & Data Classes ===")
    taskE1()
}