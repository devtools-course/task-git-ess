#! /usr/bin/env kotlin

fun meow(msg : () -> String) {
    println(msg())
}

meow { "Quack!" }
meow { "Meow?" }
meow { "..." }
meow { "Meow!" }
