package com.example.lab3;

import android.app.Dialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button button1 = findViewById(R.id.button1);
        Button button2 = findViewById(R.id.button2);
        Button button3 = findViewById(R.id.button3);
        Button button4 = findViewById(R.id.button4);

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CharSequence text = "Кнопка номер 1 нажата";
                onClickToast(v, text, Toast.LENGTH_SHORT);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CharSequence text = "Кнопка номер 2 нажата";
                onClickToast(v, text, Toast.LENGTH_LONG);
            }
        });

        final Dialog dialogButton3 = new Dialog(MainActivity.this);
        dialogButton3.setContentView(R.layout.dialog_layout_but3);
        dialogButton3.setCancelable(false);

        Button confirmButton = dialogButton3.findViewById(R.id.yes);
        Button cancelButton = dialogButton3.findViewById(R.id.cancel);

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogButton3.show();
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogButton3.dismiss();
            }
        });

        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                button1.setTextColor(Color.RED);
                button2.setTextColor(Color.RED);
                button3.setTextColor(Color.RED);
                button4.setTextColor(Color.RED);
                dialogButton3.dismiss();
            }
        });

        Dialog dialogButton4 = new Dialog(MainActivity.this);
        dialogButton4.setContentView(R.layout.dialog_layout_but4);

        Button check = dialogButton4.findViewById(R.id.button);
        check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CheckBox cow = dialogButton4.findViewById(R.id.checkBox);
                CheckBox gepard = dialogButton4.findViewById(R.id.checkBox2);
                CheckBox rabbit = dialogButton4.findViewById(R.id.checkBox3);
                CheckBox elephant = dialogButton4.findViewById(R.id.checkBox4);
                CheckBox tiger = dialogButton4.findViewById(R.id.checkBox5);

                if (cow.isChecked() && !gepard.isChecked() && rabbit.isChecked() && elephant.isChecked() && !tiger.isChecked()) {
                    onClickToast(v, "Правильный ответ", Toast.LENGTH_SHORT);
                }
                else {
                    button1.setVisibility(View.GONE);
                    button2.setVisibility(View.GONE);
                    button3.setVisibility(View.GONE);
                    button4.setVisibility(View.GONE);
                    check.setVisibility(View.GONE);
                }
            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialogButton4.show();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void onClickToast(View v, CharSequence text, int toastLength) {
        Toast toast = Toast.makeText(this, text, toastLength);
        toast.show();
    }
}