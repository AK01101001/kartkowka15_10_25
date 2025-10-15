package com.example.kartkowka;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import com.example.kartkowka.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        binding.oblicz.setOnClickListener(view1 -> oblicz());
    }

    private void oblicz() {
        if (binding.liczba.getText().toString().equals("")){
            Toast.makeText(this, "podaj coś", Toast.LENGTH_SHORT).show();
            return;
        }
        int liczba = Integer.parseInt(binding.liczba.getText().toString());
        int output =0;

        switch (binding.group.getCheckedRadioButtonId())
         {
             case R.id.radioButton:
                 output =1;
                 for (int i = 1; i <= liczba; i++) {
                     output *=i;
                 }
                 Toast.makeText(this, String.valueOf(output) , Toast.LENGTH_SHORT).show();

                 break;
             case R.id.radioButton2:
                 String cyfry = binding.liczba.getText().toString();
                 for (int i = 0; i < cyfry.length(); i++) {
                     output += Integer.parseInt(String.valueOf(cyfry.charAt(i)));
                 }
                 Toast.makeText(this, String.valueOf(output) , Toast.LENGTH_SHORT).show();

                 break;
             default:
                 Toast.makeText(this, "nie wybrano", Toast.LENGTH_SHORT).show();
                 break;
         }
    }
}