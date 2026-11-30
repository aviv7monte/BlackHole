### projects name
initial story about how I found the idea .

## V0.1:
I took a class thinking how I want to go about this project and decided to try my luck desighning the front pages (reletvely fast and unestetic ) and then spend my time adding the mechanics in the back . my end goal was to have a semy functoning game for two and a home page - both working acurding to my plan and then add the the opption for 3 players and a bot to play against .

I made a front page in like 25 min ( for the first time !) and was in the middle of desghining a play boerd for 2 players


my initial idea was to menualy place each block for the game , but then i had to think on how to call the buttens from the java side as well and how to collect info about the surraonding game places as well. so the teacher introduced me to a new way of writing arrey in java that could
been thinking of the behind the scenes algorithem for the game, under this is the new way java guy showed me :
```cs
int[][] views = new int[4][];
for (int i = 0;i<views.Length; i++)
{
    views[i] = new int[4];
    for (int j = 0; j < views[i].Length; j++)
    {
        views[i]= new int[i+1];
    }
}
```
I think i am going to adopt that logic and make a 2 dimention arrey in the shepe of a triengle made of objects that ill have an easy time to approch from the java side of things .


## V0.2:

ok.. didnt work as planed , but i manged to pull through .
i had a harder time then expected connecting the pages to one another from the main one ... had to the fact that its my first time doing it without help - but then i got over it and found a way :
```cs


 binding.btn2play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MainPageActivity.this, GameForTwoPageActivity.class);
                startActivity(intent);

            }
        });

```
i learnd something new - i made a window on the xml side , connected it to the java side and there created a pyramid of buttons and gave them a circler shape!

it was hard but i even menaged to replacet and edit it to suit my other multy player page .

i have this line that binds an element from the xml side into jave :
```cs
  LinearLayout gameBoard = binding.gameBoard;
```
then i have this part :
```cs
  for (int row = 1; row <= 6; row++) {

            //יוצר אובייקט של שורה , ואומר לה לרוחב ובעמצע
            LinearLayout rowLayout = new LinearLayout(this);
            rowLayout.setOrientation(LinearLayout.HORIZONTAL);
            rowLayout.setGravity(Gravity.CENTER);

            for (int col = 0; col < row; col++) {
                /// חדש יצרנו כפתור
                Button btn = new Button(this);

                // הגדרות כפתור
                btn.setText("");
                btn.setTextSize(20);

```
what happense here is a loop that will creat the row of buttons that we will bind to the xml side .

then we have the inere loop where we'll create every indevigual button .
the idea is that we will have at the end a pyramid that is equal between the row number and size.

like this :

![img_1.png](img_1.png)

then we have :
```cs
// Make the button circular
                GradientDrawable shape = new GradientDrawable();
                shape.setShape(GradientDrawable.OVAL);
                shape.setColor(Color.WHITE);
                shape.setStroke(5, Color.BLACK);
                // כפתור הפך לצורה העגולה שיצרנו
                btn.setBackground(shape);

                // Give every circle the same size - הצורה היא אליפסה היא עיגול כי יש לזה אותו אורך ורוחב
                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(170, 170);

                params.setMargins(5, 5, 5, 5);

                /// כל הפרמטרים שהגדרנו מיקודם אנחנו מגדירים בתוך הכפתור
                btn.setLayoutParams(params);
                
           
```
there we make the object( button ) that we made cicler

and then we just put it in the arry after giving it a position :


```cs

 // Save the button in its position
                board[position] = btn;
                /// הוספנו את הכפתור לתוך הלוך בצד של ה- XML
                rowLayout.addView(btn);

                position++;
            }
/// סןף הסבב תוסיף את שורה לצד ה-XML
            gameBoard.addView(rowLayout);
        }

```



## valume 3 

so i did some new stuff to better the visual and place the numbers on click 

```cs


                // saves position in another wat for the helper function that calculates the end result 
                boardRow[position] = row - 1;
                boardCol[position] = col;
                    
                // if the button is clicked 
                btn.setOnClickListener(v -> {

                    // checks that the game aint finished 
                            if (btn.getText().toString().equals("") && currentNumber <= 10) {
                                // puts in the value of the current play 
                                btn.setText(String.valueOf(currentNumber));

                                
                                // colors the button acurrding to the player 
                                if (currentPlayer == 1) {
                                    btn.setBackgroundTintList(ColorStateList.valueOf(  binding.getRoot().getContext().getColor(R.color.player1)));
                                } else if (currentPlayer == 2) {
                                    btn.setBackgroundTintList(ColorStateList.valueOf( binding.getRoot().getContext().getColor(R.color.player2)));
                                }

                                // changes players to the next one in turn 
                                if (currentPlayer == 1) {
                                    currentPlayer = 2;
                                } else {
                                    currentPlayer = 1;
                                    currentNumber++;
                                }
         
                                // finishing the game - in the end the massege wont appare beacuse the winner massege overrides it 
                                if (currentNumber > 10) {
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



```

its long so lets get into it ... 
```cs
// saves position in another wat for the helper function that calculates the end result 
                boardRow[position] = row - 1;
                boardCol[position] = col;
                    
                // if the button is clicked 
                btn.setOnClickListener(v -> {
```

first we save the current position in new veriables that are relevent to the helper functions .
later  when we try and clculate the winner it eill become relevent  .

after that we beging the on click actions : 

first we`ll check that the button is empty and that we didnt finish the game by reaching a number greater then 10 . 

```cs

  // checks that the game aint finished 
                            if (btn.getText().toString().equals("") && currentNumber <= 10) {
                                // puts in the value of the current play 
                                btn.setText(String.valueOf(currentNumber));
  ```


after that we get into the customazation : 
```cs

 // colors the button acurrding to the player 
                                if (currentPlayer == 1) {
                                    btn.setBackgroundTintList(ColorStateList.valueOf(  binding.getRoot().getContext().getColor(R.color.player1)));
                                } else if (currentPlayer == 2) {
                                    btn.setBackgroundTintList(ColorStateList.valueOf( binding.getRoot().getContext().getColor(R.color.player2)));
                                }
```
those lines color the buttons acurdingly .


after that we change the player to the other ones turn : 
```cs

// changes players to the next one in turn 
                                if (currentPlayer == 1) {
                                    currentPlayer = 2;
                                } else {
                                    currentPlayer = 1;
                                    currentNumber++;
                                }
         
```


then there are the functions we do ones the game is over : 

```cs

                                // finishing the game - in the end the massege wont appare beacuse the winner massege overrides it 
                                if (currentNumber > 10) {
                                    binding.txtTurn.setText("Game Over!");

                                    // helper function to locate and colore the remainng hole black 
                                    findBlackHole();

                                    // helper funcrion that gives the winner massege 
                                    calculateScores();
                                }

```
the helper functions are coming later . 


then - if the game aint finished , we display the next players turn : 

```cs 


  // if the game aint finished tells wich player turn it is 
                                else {
                                    binding.txtTurn.setText("Player " + currentPlayer +
                                            " - Place number " + currentNumber);
                                }
                            }
                        });
```








# .b 

then in the end we put everything in the array and pleace the array inside  : 

```cs

   /// הוספנו את הכפתור לתוך הלוך בצד של ה- XML
                rowLayout.addView(btn);
            // מקדם את המקום בארי של כל הכפתורים 
                position++;
            }
/// סןף הסבב תוסיף את שורה לצד ה-XML
            gameBoard.addView(rowLayout);
        }
```

next time - helper funciton . 


# valume 4 - helper functions 

first helper function is : "find blackhole"
and it goes as follow :
```cs

  private void findBlackHole() {
         
         
         // goes over the entire arry
          // of the buttons to find the empty one 
        for (int i = 0; i < board.length; i++) {
                
                
                // if found : 
            if (board[i].getText().toString().equals("")) {
                blackHoleRow = boardRow[i]; // save row 
                blackHoleCol = boardCol[i]; // save collum 
                    
                    // dye it black ( for blackhole )
                board[i].setBackgroundTintList(
                        ColorStateList.valueOf(Color.BLACK));
                    
                        //and say that you found it -
                        // do notice that the message about who won overrides it 
                        // so its more or less useless...            
                        binding.txtTurn.setText("Black Hole found!");

            }

        }
    }

```
second helper is : calculateScores

it very long and still a little bugy - i still need to fix it 

```cs
 private void calculateScores() {
  // will save later the sum of the players score to calculate who won 
  int player1Score = 0;
        int player2Score = 0;


        int player1Color = binding.getRoot().getContext()
                .getColor(R.color.player1);

        int player2Color = binding.getRoot().getContext()
                .getColor(R.color.player2);

        for (int j = 0; j < 6; j++) {

            int row = neighborRows[j];
            int col = neighborCols[j];

            if (row >= 0 && row < 6 &&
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
                            }
                        }

                    }
                }

            }
        }

        if (player1Score < player2Score) {
            binding.txtTurn.setText("Player 1 wins!");
        } else if (player2Score < player1Score) {
            binding.txtTurn.setText("Player 2 wins!");
        } else {
            binding.txtTurn.setText("It's a tie!");
        }

    }
```

instad of giving every number an "id" to tell if its player one or two 
i decided to go by matching the colors i alredy gave them !
```cs

        int player1Color = binding.getRoot().getContext()
                .getColor(R.color.player1);

        int player2Color = binding.getRoot().getContext()
                .getColor(R.color.player2);

```

basicly i took the colors and saved them to compèr them later on .

this will go over all the rows and coloms of the buttons ( I made it this way so it will bw easier to find the black hole naighbors )

```cs
 for (int j = 0; j < 6; j++) {

            int row = neighborRows[j];
            int col = neighborCols[j];
            
            // as long as the button exisit within the bonds of the
             // naighbors we programed at the begining 
            if (row >= 0 && row < 6 &&
                    col >= 0 && col <= row) {
                    
                    // chack all of the 21 one buttons to find the nighbor we are looking for 
                for (int i = 0; i < board.length; i++) {      
```

then we take the action - after we found the right cordoneits 

```cs

// if we found the naighbor we were looking for
  if (boardRow[i] == row && boardCol[i] == col) {
  
                        // get its number
                        int number = Integer.parseInt(
                                board[i].getText().toString()
                        );
                        
                        // make a coutenery cheack to see that its not empty ( the color at least ) 
                        if (board[i].getBackgroundTintList() != null) {
                                // get the number for the check later 
                            int buttonColor = board[i].getBackgroundTintList()
                                    .getDefaultColor();
                            // now check by color whos number is on the button and add it to the currect sum 
                            if (buttonColor == player1Color) {
                                player1Score += number;
                            } else if (buttonColor == player2Color) {
                                player2Score += number;
                            }
                        }

                    }
```


Last part is right before the end and its about getting the winner :
```cs
        // if player2 sum is greater :
        if (player1Score < player2Score) {
        
        // player 1 wins 
            binding.txtTurn.setText("Player 1 wins!");
        } 
        // else maybe  player 2 wins 
        else if (player2Score < player1Score) {
          binding.txtTurn.setText("Player 2 wins!");
        }
         
         // is not the two of them - then its prbobly a tie 
         else {
            binding.txtTurn.setText("It's a tie!");
        }

```




and thats it for the main players activity page ! 

now i am going to do it again for the play against the bot - and then the 3 players game 

# valume 5 - the 3 player page 

i had some unexpected problems in dconverting the 2 player code in to three .

first thing first - i had to change all of the arreys and loops becuase the board and play turn numbers changed .

soo : 
```cs
Button[] board = new Button[28];
    int[] boardRow = new int[28];
    int[] boardCol = new int[28];
```
insted of 21 buttons we have 9 for each player plus a black hole (9x3 + 1=) so 28 buttons organized in a 7 layers triangle
.

the loops change as well from 6 to 7 rows : 
```cs 
for (int row = 1; row <= 7; row++) {

```
next big change is that i changed it so on the third players turn it would dye the button a 
differnt color . 

```cs


                        // colors the button acurrding to the player
                        if (currentPlayer == 1) {
                            btn.setBackgroundTintList(ColorStateList.valueOf(  binding.getRoot().getContext().getColor(R.color.player1)));
                        } else if (currentPlayer == 2) {
                            btn.setBackgroundTintList(ColorStateList.valueOf( binding.getRoot().getContext().getColor(R.color.player2)));
                        }
                        else if (currentPlayer == 3 )
                        { btn.setBackgroundTintList(ColorStateList.valueOf( binding.getRoot().getContext().getColor(R.color.player3)));}


```
that and the algorithem for the change between the first the second and third player : 

```cs
 // changes players to the next one in turn
                        if (currentPlayer == 1) {
                            currentPlayer = 2;
                        }
                         else if (currentPlayer == 2) {
                            currentPlayer = 3;
                        }
                        else   {
                            currentPlayer = 1;
                            currentNumber++;
                        }
```

also the game ends when you reach your 9th turn nand not 10th :
```cs   
                            if (currentNumber > 9) {
                            binding.txtTurn.setText("Game Over!");
```


the helper functions were the hardest to change .
 
it took me a long time to fix them so they'll work .
### in calculateScores

first i had to adapt everything to the new player :

```cs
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
```

then i had a problam about the arreys to find the naighbors so i had to move them into the function .



the hardest part eas the winner calculetion after that . 
it was long and confusing .

there are a lot of possible ending in comperison to the 2 player version - there you will have only 3 possible endings .

here we have a tie between two of the players a tie between them all and a winner posibilities .

first part is getting the lowest sum :

```cs
 int minScore = Math.min(player1Score, player2Score);
        minScore = Math.min(minScore, player3score);
```
after that we have a lot of chacks and ending messages :

```cs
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
```