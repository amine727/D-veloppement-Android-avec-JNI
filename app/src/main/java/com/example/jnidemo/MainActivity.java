package com.example.jnidemo;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    public native String helloFromJNI();
    public native int factorial(int n);
    public native String reverseString(String s);
    public native int sumArray(int[] values);

    static {
        System.loadLibrary("native-lib");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvHello = findViewById(R.id.tvHello);
        TextView tvFact = findViewById(R.id.tvFact);
        TextView tvReverse = findViewById(R.id.tvReverse);
        TextView tvSum = findViewById(R.id.tvSum);

        tvHello.setText(helloFromJNI());

        int f = factorial(10);
        tvFact.setText("Factoriel de 10 = " + f);

        String reversed = reverseString("JNI is powerful!");
        tvReverse.setText("Texte inverse : " + reversed);

        int[] values = {10, 20, 30, 40, 50};
        int total = sumArray(values);
        tvSum.setText("Somme du tableau = " + total);
    }
}