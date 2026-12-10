//Simple board generation
val blackbackrank = intArrayOf(-4,-2,-3,-5,-6,-3,-2,-4)
val blackpawns = intArrayOf(-1,-1,-1,-1,-1,-1,-1,-1)

val whitebackrank = intArrayOf(4,2,3,5,6,3,2,4)
val whitepawns = intArrayOf(1,1,1,1,1,1,1,1)

val board = Array(8) { IntArray(8) }

var color = 1
var posnum = 1
var poslet = "e"
var testauslesung = 1
fun board() {
    if (color == 1) {

                for (posnum in 8 downTo 1) {
                    for (poslet in 1..8) {
                        print("$posnum$poslet")
                    }
                    println()
                }
    }
    initializeBoard()
}

fun initializeBoard() {
    if (color == 1) {
for (i in 0..7) {
    board[7][i] = whitebackrank[i]
    board[6][i] = whitepawns[i]
    board[2][i] = blackpawns[i]
    board[1][i] = blackbackrank[i]
}


    }
}