package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    ImageView kosc1, kosc2, kosc3, kosc4, kosc5;
    TextView wynikLosowania, wynikGry;
    Button przyciskRzut, przyciskReset;

    int sumaPunktow = 0;
    Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        kosc1 = findViewById(R.id.kosc1);
        kosc2 = findViewById(R.id.kosc2);
        kosc3 = findViewById(R.id.kosc3);
        kosc4 = findViewById(R.id.kosc4);
        kosc5 = findViewById(R.id.kosc5);

        wynikLosowania = findViewById(R.id.wynikLosowania);
        wynikGry = findViewById(R.id.wynikGry);

        przyciskRzut = findViewById(R.id.przyciskRzut);
        przyciskReset = findViewById(R.id.przyciskReset);

        przyciskRzut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rzucKoscmi();
            }
        });

        przyciskReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetujGre();
            }
        });
    }

    private void rzucKoscmi() {
        int[] kosci = new int[5];

        for (int i = 0; i < 5; i++) {
            kosci[i] = random.nextInt(6) + 1;
        }

        ustawObrazek(kosc1, kosci[0]);
        ustawObrazek(kosc2, kosci[1]);
        ustawObrazek(kosc3, kosci[2]);
        ustawObrazek(kosc4, kosci[3]);
        ustawObrazek(kosc5, kosci[4]);

        int punktyZaRzut = 0;

        for (int oczka = 1; oczka <= 6; oczka++) {
            int ileRazy = 0;
            for (int i = 0; i < 5; i++) {
                if (kosci[i] == oczka) {
                    ileRazy++;
                }
            }
            if (ileRazy >= 2) {
                punktyZaRzut = punktyZaRzut + (oczka * ileRazy);
            }
        }

        sumaPunktow = sumaPunktow + punktyZaRzut;

        wynikLosowania.setText("Wynik tego losowania: " + punktyZaRzut);
        wynikGry.setText("Wynik gry: " + sumaPunktow);
    }

    private void ustawObrazek(ImageView obrazek, int wartosc) {
        if (wartosc == 1) {
            obrazek.setImageResource(R.drawable.k1);
        } else if (wartosc == 2) {
            obrazek.setImageResource(R.drawable.k2);
        } else if (wartosc == 3) {
            obrazek.setImageResource(R.drawable.k3);
        } else if (wartosc == 4) {
            obrazek.setImageResource(R.drawable.k4);
        } else if (wartosc == 5) {
            obrazek.setImageResource(R.drawable.k5);
        } else if (wartosc == 6) {
            obrazek.setImageResource(R.drawable.k6);
        }
    }

    private void resetujGre() {
        sumaPunktow = 0;

        wynikLosowania.setText("Wynik tego losowania: 0");
        wynikGry.setText("Wynik gry: 0");

        kosc1.setImageResource(R.drawable.question);
        kosc2.setImageResource(R.drawable.question);
        kosc3.setImageResource(R.drawable.question);
        kosc4.setImageResource(R.drawable.question);
        kosc5.setImageResource(R.drawable.question);
    }
}