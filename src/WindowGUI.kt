import java.awt.Component
import javax.swing.JPanel
import javax.swing.JButton
import javax.swing.JFrame
import java.awt.Graphics
import java.awt.Color
import javax.swing.SwingConstants

var fieldcolor = java.awt.Color(255,65, 65)

class ChessBoard : JPanel() {
    override fun paintComponent(g: Graphics) {
        super.paintComponent(g)
        g.color = fieldcolor
        g.fillRect(62, 62, 62, 62)
            for (col in 0..7) {
                for (row in 0 downTo 7) {
                    if (row % col == 2) {
                        fieldcolor = Color(230, 230, 230)
                    }
                }
        }
    }
}
        fun chessgui() {


            var pvpbutton = JButton("1v1")
            var botbutton = JButton("Bot")
            val frame = JFrame("Chess")
            var startpanel = JPanel()
            val chessboard = ChessBoard()
            JFrame("Chess")


            chessboard.isVisible = false
            chessboard.setSize(500, 500)
            startpanel.alignmentY = Component.CENTER_ALIGNMENT
            frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
            startpanel = JPanel()
            startpanel.isEnabled = true
            startpanel.add(pvpbutton)
            startpanel.add(botbutton)
            startpanel.setSize(300, 300)
            frame.setSize(500, 500)
            frame.isVisible = true
            frame.add(startpanel)
            pvpbutton.isEnabled = true
            pvpbutton.isVisible = true
            pvpbutton.setSize(100, 100)
            pvpbutton.addActionListener {
                println("1v1!!!")
                startpanel.isVisible = false
                chessboard.isVisible = true
                frame.add(chessboard)
            }
            botbutton.isEnabled = true
            botbutton.isVisible = true
            botbutton.setSize(100, 100)
            botbutton.addActionListener {
                println("BOT!!!")
                startpanel.isVisible = false
                chessboard.isVisible = true
                frame.add(chessboard)
            }

        }

        fun bot() {

            for (row in 0..7) {
                for (col in 0..7) {
                    Color(255, 65, 65)

                }
            }
        }

