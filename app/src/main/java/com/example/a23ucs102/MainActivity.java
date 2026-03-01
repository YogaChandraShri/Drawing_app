package com.example.a23ucs102;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView i;

    Button b;
    Spinner s1, s2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        i =  findViewById(R.id.imageView4);
        b =  findViewById(R.id.button4);
        s1 = findViewById(R.id.spinner);
        s2 =  findViewById(R.id.spinner2);
        Bitmap bg = Bitmap.createBitmap(352, 496, Bitmap.Config.ARGB_8888);
        i.setBackgroundDrawable(new BitmapDrawable(bg));
        Canvas c = new Canvas(bg);
        Paint p = new Paint();
        p.setTextSize(20);
            b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    switch (s2.getSelectedItem().toString()) {
                        case "BLUE":
                            p.setColor(Color.BLUE);
                            shapes(s1.getSelectedItem().toString());
                            break;
                        case "RED":
                            p.setColor(Color.RED);
                            shapes(s1.getSelectedItem().toString());
                            break;
                        case "YELLOW":
                            p.setColor(Color.YELLOW);
                            shapes(s1.getSelectedItem().toString());
                            break;
                        case "GREEN":
                            p.setColor(Color.GREEN);
                            shapes(s1.getSelectedItem().toString());
                            break;
                    }
                }

                public void shapes(String s) {
                    if ("Rectangle".equals(s)) {
                        c.drawText("Rectangle", 120, 150, p);
                        c.drawRect(100, 300, 600, 800, p);
                    } else if ("Oval".equals(s)) {
                        c.drawText("Oval", 120, 150, p);
                        c.drawOval(100, 188, 200, 288, p);
                    } else if ("Square".equals(s)) {
                        c.drawText("Square", 120, 150, p);
                        c.drawRect(126, 188, 226, 288, p);
                    } else if ("Circle".equals(s)) {
                        c.drawText("CIRCLE", 120, 150, p);
                        c.drawCircle(150, 250, 100, p);
                    }
                }

            });
        }

    }
