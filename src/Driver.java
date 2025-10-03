/**
 * For Junior Developer Application
 * Question 1. Code TicTacToe with a usable interface in a language of your choice.
 * 
 * Driver: A game of tic tac toe
 * @author (Danelle Folliet)
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Driver implements ActionListener
{
    static JFrame gameFrame;
    static JPanel boardPan, buttonPan;
    static JButton[][] boardButt = new JButton[3][3];
    static JButton resetButt, quitButt;
    static JLabel turnLabel;
    static String turn = "X"; // x starts
    static int spotsLeft = 9; // the amount of spaces left on the board

    public Driver() 
    {
        System.out.println("Running Tic Tac Toe!");
        
        gameFrame = new JFrame("Tic Tac Toe");

        // game board
        turnLabel = new JLabel("Turn: Player '" + turn + "'");
        boardPan = new JPanel(new GridLayout(3, 3));
        for (int r = 0; r < 3; r++) 
        {
            for (int c = 0; c < 3; c++) 
            {
                boardButt[r][c] = new JButton("");
                boardButt[r][c].setFont(new Font("Arial", Font.BOLD, 60));
                boardButt[r][c].addActionListener(this);
                boardPan.add(boardButt[r][c]);
            }
        }

        // buttons
        buttonPan = new JPanel();
        resetButt = new JButton("Reset Game");
        quitButt = new JButton("Quit Game");
        resetButt.addActionListener(this);
        quitButt.addActionListener(this);
        buttonPan.add(resetButt);
        buttonPan.add(quitButt);

        // layout of frame
        gameFrame.setSize(500, 500);
        gameFrame.add(turnLabel, BorderLayout.NORTH);
        gameFrame.add(boardPan, BorderLayout.CENTER);
        gameFrame.add(buttonPan, BorderLayout.SOUTH);
        gameFrame.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae)
    {
        //find the source of the mouse click, Which button was clicked?
        JButton source = (JButton) ae.getSource();
       
        
        if (gameFrame != null) //wont even have access to button without a gameframe but make sure these only work with one
        {
            if (source == resetButt) 
            {    
                if (JOptionPane.showConfirmDialog(gameFrame, "Are you sure you want to reset the current game?", "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) 
                {
                    resetBoard();
                }   
            }
            if (source == quitButt) 
            { 
                if (JOptionPane.showConfirmDialog(gameFrame, "Are you sure you want to quit the current game?", "Confirmation", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) 
                {
                    System.exit(0);
                }   
            }
            // game board buttons
            for (int r = 0; r < 3; r++) 
            {
                for (int c = 0; c < 3; c++) 
                {
                    if (source == boardButt[r][c] && boardButt[r][c].getText().equals("")) //dont let them if taken
                    {
                        boardButt[r][c].setText(turn);
                        spotsLeft--;
                        if (checkWin()) // is there chicken dinner? aka is there a winner
                        {
                            if (JOptionPane.showConfirmDialog(gameFrame, "Player '" + turn + "' won! Want to play again?", "Winner!", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
                            {
                                resetBoard();
                            } 
                            else 
                            {   
                                System.exit(0);
                            }
                        }  
                        if (spotsLeft <= 0) // when the board is full
                        {
                            if (JOptionPane.showConfirmDialog(gameFrame, "It's a tie... Want to play again?", "Draw", JOptionPane.YES_NO_OPTION) == JOptionPane.NO_OPTION)
                            {
                                System.exit(0);
                            }
                            resetBoard();
                        }
                        turn = (turn.equals("X"))? "O": "X"; // next player
                        turnLabel.setText("Turn: Player '" + turn + "'");
                    }
                }
            }
        }
    }
    public static void main(String[] args)
    {
        new Driver(); //calls the constructor to doing the stuff we would usually put into there
    }

    // ~~~ Game Functions ~~~
    private void resetBoard() //clear the board
    {
        for (int r = 0; r < 3; r++)
        {
            for (int c = 0; c < 3; c++)
            {
                boardButt[r][c].setText("");
            }
        }
        turn = "X";
        turnLabel.setText("Turn: Player 'X'");
        spotsLeft = 9;
    }
    private Boolean checkWin() // return true if current turn is the winner
    {
        // rows
        for (int r = 0; r < 3; r++)
        {
            if (boardButt[r][0].getText().equals(turn) && 
                boardButt[r][1].getText().equals(turn) &&
                boardButt[r][2].getText().equals(turn))
            {
                return true;
            } 
        } 
        // columns
        for (int c  = 0; c < 3; c++)
        {
            if (boardButt[0][c].getText().equals(turn) && 
                boardButt[1][c].getText().equals(turn) &&
                boardButt[2][c].getText().equals(turn))
            {
                return true;
            } 
        }
        // diagonals
        if (boardButt[0][0].getText().equals(turn) && 
            boardButt[1][1].getText().equals(turn) && 
            boardButt[2][2].getText().equals(turn)) 
        {
            return true;
        }
        if (boardButt[0][2].getText().equals(turn) && 
            boardButt[1][1].getText().equals(turn) && 
            boardButt[2][0].getText().equals(turn)) 
        {
            return true;
        }
        return(false);
    }
}

// Sadbunny was here