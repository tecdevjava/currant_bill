package com.some_feeling.currantbill;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button button;
    TextView tvdisplay;
    EditText edunit;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        tvdisplay = findViewById(R.id.tvdisplay);
        edunit = findViewById(R.id.edunit);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String mystring = edunit.getText().toString();

                if (mystring.isEmpty()){
                    edunit.setError("Enter unit");
                } else {
                    float myflot = Float.parseFloat(mystring);
                    float bill;

                    if (myflot <= 50){
                        bill = (float) (myflot * 0.50);
                    } else if (myflot <= 150) {
                        bill = (float) (25 + (myflot - 50) * 0.75);
                    } else if (myflot <= 250) {
                        bill = (float) (25 + 75 + (myflot - 150) * 1.20);
                    } else {
                        bill = (float) (25 + 75 + 120 + (myflot - 250) * 1.50);
                        // নোট: আপনার আগের কোডে এখানে ১৫০ যোগ করা ছিল, কিন্তু ৩য় ধাপে ১০০ ইউনিটের দাম ১২০ টাকা হয়।
                    }

                    // এই লাইনটি এখন সব কন্ডিশনের জন্যই কাজ করবে
                    tvdisplay.setText("আপনার ব্যবহৃত বিদ্যুৎ বিল: " + bill + " টাকা");
                }
            }
        });


    }
}