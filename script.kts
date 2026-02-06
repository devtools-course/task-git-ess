#! /usr/bin/env kotlin

fun meow(msg : () -> String) {
    println(msg())
}

println("Quack!")
meow { "Meow?" }
meow { "..." }
meow { "Meow!" }

