package org.baltimorecityschool.trueorfalse;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {










    TextView questionTV;

    Button trueBTN,falseBTN,doneBTN;

    String greeting, name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
            questionTV = (TextView) findViewById(R.id.questionTV);
            trueBTN = (Button) findViewById(R.id.trueBTN);
            falseBTN = (Button) findViewById(R.id.falseBTN);
            doneBTN = (Button) findViewById(R.id.doneBTN);
            name = "";
            greeting = "is water wet?";
            //3. make interactive & do what needs to be done
            //3a. app neds to recognize that button gets pressed
            trueBTN.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(MainActivity.this, "good job", Toast.LENGTH_SHORT).show();


                }
            });


            doneBTN.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent leaveIntent = new Intent(MainActivity.this, ScoreActivity.class);
                    startActivity(leaveIntent);

                }
            });




    }
}