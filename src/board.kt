//Simple board generation
var color = 1
var posnum = 1
var poslet = "e"
fun board() {
    if (color == 1) {
        for (row in 1..8)

            {

                    for (posnum in 1..8)
                        print("$poslet$posnum")
                println()



            }
        }
    }