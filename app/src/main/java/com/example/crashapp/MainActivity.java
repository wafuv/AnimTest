package com.example.crashapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Создаем простой layout программно
        android.widget.LinearLayout layout = new android.widget.LinearLayout(this);
        layout.setOrientation(android.widget.LinearLayout.VERTICAL);
        layout.setGravity(android.view.Gravity.CENTER);
        
        TextView textView = new TextView(this);
        textView.setText("Animation Test App");
        textView.setTextSize(24);
        textView.setGravity(android.view.Gravity.CENTER);
        
        Button closeButton = new Button(this);
        closeButton.setText("Close App");
        closeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        
        layout.addView(textView);
        layout.addView(closeButton);
        
        setContentView(layout);
    }
}
