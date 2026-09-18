package com.example.crashapp;

import android.app.Activity;
import android.os.Bundle;

public class MainActivity extends Activity {
    // Конструктор - выполняется ДО onCreate
    public MainActivity() {
        // Мгновенный краш при создании объекта
        throw new RuntimeException("INSTANT CRASH");
    }
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
}
