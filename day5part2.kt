import java.io.File

// Yeah I know this is clumsy but it was quick
fun performOperationP2(operation: String, incomingValue: Int): Int {
    val output = if (operation.all { it in '0'..'9' }) {
        (incomingValue * 10) + operation[0].digitToInt()
    } else if (operation[0] == '*') {
        incomingValue * operation[1].digitToInt()
    } else if (operation[0] == '/') {
        incomingValue / operation[1].digitToInt()
    } else if (operation == "oct") {
        incomingValue.toString(8).toInt()
    } else if (operation == "bksp") {
        incomingValue.floorDiv(10)
    } else if (operation[2] == '>') {
        incomingValue.toString().replace(operation[0], operation[3]).toInt()
    } else {
        0
    }

    return if (output > 9999) {
        incomingValue
    } else {
        output
    }
}

fun main() {
    println("started")
    val instructions = File("src/day5Part1Input.txt").readLines()[0].split(" ").map { it.removeSurrounding("[", "]") }

    var totalComparisons = 0

    val iterationCount = 100
    mutableSetOf<Int>(0).let { uniqueNumbers -> // Init value of 0 required to function
        for (i in 0..iterationCount) {
            val temporarySet = uniqueNumbers.toMutableSet()
            for (value in uniqueNumbers) {
                for (instruction in instructions) {
                    temporarySet.add(performOperationP2(instruction, value))
                    totalComparisons++
                }
            }
            if (!uniqueNumbers.addAll(temporarySet)) {
                println("$totalComparisons comparisons over $i iterations")
                break
            }
        }
        var uniqueSum = 0
        for (number in uniqueNumbers) {
            uniqueSum += number
        }
        println(uniqueSum)
    }
    println("completed")
}
