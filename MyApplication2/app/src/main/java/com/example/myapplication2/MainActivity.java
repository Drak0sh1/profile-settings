package com.example.myapplication2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup radioGroupGender;
    private RadioButton radioMale, radioFemale, radioOther;
    private CheckBox checkNews, checkOffers, checkSurveys;
    private Button buttonSave, buttonReset;
    private TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroupGender = findViewById(R.id.radioGroupGender);
        radioMale = findViewById(R.id.radioMale);
        radioFemale = findViewById(R.id.radioFemale);
        radioOther = findViewById(R.id.radioOther);

        checkNews = findViewById(R.id.checkNews);
        checkOffers = findViewById(R.id.checkOffers);
        checkSurveys = findViewById(R.id.checkSurveys);

        buttonSave = findViewById(R.id.buttonSave);
        buttonReset = findViewById(R.id.buttonReset);
        textResult = findViewById(R.id.textResult);

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int selectedGenderId = radioGroupGender.getCheckedRadioButtonId();
                String gender = "Не выбран";
                if (selectedGenderId == R.id.radioMale) {
                    gender = "Мужчина";
                } else if (selectedGenderId == R.id.radioFemale) {
                    gender = "Женщина";
                } else if (selectedGenderId == R.id.radioOther) {
                    gender = "Другой";
                }

                StringBuilder subscriptions = new StringBuilder();
                if (checkNews.isChecked()) {
                    subscriptions.append("Рассылка новостей, ");
                }
                if (checkOffers.isChecked()) {
                    subscriptions.append("Спецпредложения, ");
                }
                if (checkSurveys.isChecked()) {
                    subscriptions.append("Участие в опросах, ");
                }

                String subsText = subscriptions.length() > 0 ? subscriptions.substring(0, subscriptions.length() - 2) : "Нет подписок";

                String result = "Пол: " + gender + "\nПодписки: " + subsText;

                textResult.setText(result);
            }
        });

        buttonReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                radioGroupGender.clearCheck();

                checkNews.setChecked(false);
                checkOffers.setChecked(false);
                checkSurveys.setChecked(false);

                textResult.setText("");
            }
        });
    }
}
