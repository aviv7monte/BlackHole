package com.example.blackhole;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.blackhole.databinding.ActivityGameForThreeBinding;

public class GameForThreeActivity extends AppCompatActivity {
    private ActivityGameForThreeBinding binding;

    Button[] board = new Button[28];
    int[] boardRow = new int[28];
    int[] boardCol = new int[28];

    int currentNumber = 1;
    int currentPlayer = 1;


    int blackHoleRow = -1;
    int blackHoleCol = -1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityGameForThreeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });









        LinearLayout gameBoard = binding.gameBoard;

        int position = 0;

        for (int row = 1; row <= 7; row++) {

            //יוצר אובייקט של שורה , ואומר לה לרוחב ובעמצע
            LinearLayout rowLayout = new LinearLayout(this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            rowLayout.setGravity(Gravity.CENTER);

            for (int col = 0; col < row; col++) {
                ///יצרנו כפתור
                Button btn = new Button(this);

                btn.setText("");
                btn.setTextSize(20);

                /// Make the button circular
                GradientDrawable shape = new GradientDrawable();
                shape.setShape(GradientDrawable.OVAL);
                shape.setColor(Color.WHITE);
                shape.setStroke(5, Color.BLACK);
                // כפתור הפך לצורה העגולה שיצרנו
                btn.setBackground(shape);

                // Give every circle the same size - הצורה היא אליפסה היא עיגול כי יש לזה אותו אורך ורוחב
                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(130, 130);

                params.setMargins(5, 5, 5, 5);

                /// כל הפרמטרים שהגדרנו מיקודם אנחנו מגדירים בתוך הכפתור
                btn.setLayoutParams(params);

                // Save the button in its position
                board[position] = btn;
                // saves position in another wat for the helper function that calculates the end result
                boardRow[position] = row - 1;
                boardCol[position] = col;

                // if the button is clicked
                btn.setOnClickListener(v -> {

                    // checks that the game aint finished
                    if (btn.getText().toString().equals("") && currentNumber <= 9) {
                        // puts in the value of the current play
                        btn.setText(String.valueOf(currentNumber));


                        // colors the button acurrding to the player
                        if (currentPlayer == 1) {
                            btn.setBackgroundTintList(ColorStateList.valueOf(  binding.getRoot().getContext().getColor(R.color.player1)));
                        } else if (currentPlayer == 2) {
                            btn.setBackgroundTintList(ColorStateList.valueOf( binding.getRoot().getContext().getColor(R.color.player2)));
                        }
                        else if (currentPlayer == 3 )
                        { btn.setBackgroundTintList(ColorStateList.valueOf( binding.getRoot().getContext().getColor(R.color.player3)));}




                        // changes players to the next one in turn
                        if (currentPlayer == 1) {
                            currentPlayer = 2;
                        } else if (currentPlayer == 2) {
                            currentPlayer = 3;

                        }
                        else   {
                            currentPlayer = 1;
                            currentNumber++;
                        }

                        // finishing the game - in the end the massege wont appare beacuse the winner massege overrides it
                        if (currentNumber > 9) {
                            binding.txtTurn.setText("Game Over!");

                            // helper function to locate and colore the remainng hole black
                            findBlackHole();

                            // helper funcrion that gives the winner massege
                            calculateScores();
                        }
                        // if the game aint finished tells wich player turn it is
                        else {
                            binding.txtTurn.setText("Player " + currentPlayer +
                                    " - Place number " + currentNumber);
                        }
                    }
                });



                ;


                /// הוספנו את הכפתור לתוך הלוך בצד של ה- XML
                rowLayout.addView(btn);

                position++;
            }
/// סןף הסבב תוסיף את שורה לצד ה-XML
            gameBoard.addView(rowLayout);
        }

    }// end of onCreat


    private void findBlackHole() {

        for (int i = 0; i < board.length; i++) {

            if (board[i].getText().toString().equals("")) {
                blackHoleRow = boardRow[i];
                blackHoleCol = boardCol[i];

                board[i].setBackgroundTintList(
                        ColorStateList.valueOf(Color.BLACK));

                binding.txtTurn.setText("Black Hole found!");
                break; // Stop after finding the first empty space
            }

        }
    }


    private void calculateScores() {

        int player1Score = 0;
        int player2Score = 0;
        int player3score = 0;

        int[] neighborRows = {
                blackHoleRow,
                blackHoleRow - 1,
                blackHoleRow - 1,
                blackHoleRow,
                blackHoleRow + 1,
                blackHoleRow + 1
        };

        int[] neighborCols = {
                blackHoleCol - 1,
                blackHoleCol - 1,
                blackHoleCol,
                blackHoleCol + 1,
                blackHoleCol,
                blackHoleCol + 1
        };


        int player1Color = binding.getRoot().getContext()
                .getColor(R.color.player1);

        int player2Color = binding.getRoot().getContext()
                .getColor(R.color.player2);

        int player3Color = binding.getRoot().getContext()
                .getColor(R.color.player3);
            // goes over the arrys for the naighbors
        for (int j = 0; j < 6; j++) {

            int row = neighborRows[j];
            int col = neighborCols[j];

            if (row >= 0 && row < 7 &&
                    col >= 0 && col <= row) {

                for (int i = 0; i < board.length; i++) {

                    if (boardRow[i] == row && boardCol[i] == col) {

                        int number = Integer.parseInt(
                                board[i].getText().toString()
                        );

                        if (board[i].getBackgroundTintList() != null) {

                            int buttonColor = board[i].getBackgroundTintList()
                                    .getDefaultColor();

                            if (buttonColor == player1Color) {
                                player1Score += number;
                            } else if (buttonColor == player2Color) {
                                player2Score += number;
                            } else if (buttonColor == player3Color) {

                                player3score += number ;


                            }
                        }

                    }
                }

            }
        }

        int minScore = Math.min(player1Score, player2Score);
        minScore = Math.min(minScore, player3score);


        // every one is tied for the lowst
        if (player1Score == minScore &&
                player2Score == minScore &&
                player3score == minScore) {

            binding.txtTurn.setText("It's a three-way tie!");

        }
        // plyer 1 & 2 are tied
        else if (player1Score == minScore &&
                player2Score == minScore) {

            binding.txtTurn.setText("It's a tie between Player 1 and Player 2!");

        }
        // player 1 & 3 are tied
        else if (player1Score == minScore &&
                player3score == minScore) {

            binding.txtTurn.setText("It's a tie between Player 1 and Player 3!");

        } // player 2 & 3 are tied
        else if (player2Score == minScore &&
                player3score == minScore) {

            binding.txtTurn.setText("It's a tie between Player 2 and Player 3!");

        }
        // player one won
        else if (player1Score == minScore) {

            binding.txtTurn.setText("Player 1 wins!");

        }
        // player 2 won
        else if (player2Score == minScore) {

            binding.txtTurn.setText("Player 2 wins!");

        }
        //  player 3  won
        else {

            binding.txtTurn.setText("Player 3 wins!");

        }

    }
}