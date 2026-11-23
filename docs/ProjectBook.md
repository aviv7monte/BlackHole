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

//gehadHSHFE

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




