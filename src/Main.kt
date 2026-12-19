import kotlin.random.Random

fun spawnFruit(matrix: Array<CharArray>) {
    val emptyCells = mutableListOf<Pair<Int, Int>>()

    for (x in matrix.indices) {
        for (y in matrix[x].indices) {
            if (matrix[x][y] == ' ') {
                emptyCells.add(x to y)
            }
        }
    }

    if (emptyCells.isNotEmpty()) {
        val (x, y) = emptyCells.random()
        matrix[x][y] = '*'
    }
}

fun printField(matrix: Array<CharArray>) {
    for (i in 0..matrix.lastIndex) {
        for (j in 0..matrix[i].lastIndex) {
            if (i == 0 || j == 0 ||i == matrix.lastIndex || j == matrix[i].lastIndex) {
                print("#")
            } else {
                print(matrix[i][j])
            }
        }
        println()
    }
}

fun main() {
    val rows = 20
    val cols = 30
    val matrix = Array(rows) { CharArray(cols) { ' ' } }
    matrix[rows / 2][cols / 2] = 'W'

    while (true) {

    }
}