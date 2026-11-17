package com.example.blackhole;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.blackhole.databinding.ActivityBotGameBinding;
import com.example.blackhole.databinding.ActivityGameForTwoPageBinding;

public class BotGameActivity extends AppCompatActivity {

    Button[] board = new Button[21];
    int currentNumber = 1 ;
    @NonNull
    ActivityBotGameBinding binding;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityBotGameBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



    /// המשתנה מצד ה- XML שאנחנו קושרים לצד שלנו
    LinearLayout gameBoard = binding.gameBoard;
    /// המספורים לאריי אחר כך
    int position = 0;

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

            /// Make the button circular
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

            // Save the button in its position
            board[position] = btn;

            btn.setOnClickListener(v -> {

                if (btn.getText().toString().equals("")) {

                    btn.setText(String.valueOf(currentNumber));

                    currentNumber++;

                }

            });
            /// הוספנו את הכפתור לתוך הלוך בצד של ה- XML
            rowLayout.addView(btn);

            position++;
        }
/// סןף הסבב תוסיף את שורה לצד ה-XML
        gameBoard.addView(rowLayout);
    }

}

}