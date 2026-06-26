package com.apps.unitconverter;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class Home extends AppCompatActivity {

    EditText et_from;
    EditText et_to;
    Button btn_convert;
    Button btn_Weight;
    Button btn_Height;
    Button btn_Temp;
    Spinner s_from_unit;
    Spinner s_to_unit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btn_convert = findViewById(R.id.btn_convert);
        btn_Height = findViewById(R.id.btn_Height);
        btn_Temp = findViewById(R.id.btn_Temp);
        btn_Weight = findViewById(R.id.btn_Weight);
        et_from = findViewById(R.id.et_from);
        et_to = findViewById(R.id.et_to);
        s_from_unit = findViewById(R.id.s_from_unit);
        s_to_unit = findViewById(R.id.s_to_unit);

        btn_Weight.setOnClickListener( v -> {
            btn_Weight.setBackgroundResource(R.drawable.selectedbtn);
            btn_Weight.setTextColor(Color.WHITE);
            btn_Temp.setBackgroundResource(R.drawable.unselected);
            btn_Temp.setTextColor(Color.BLACK);
            btn_Height.setBackgroundResource(R.drawable.unselected);
            btn_Height.setTextColor(Color.BLACK);
            ArrayList<String> Weight = new ArrayList<>();
            Weight.add("kg");
            Weight.add("lb");
            setStringData(Weight);

            btn_convert.setOnClickListener(e->{
                String fromValue = et_from.getText().toString();

                if (!fromValue.isEmpty()) {
                    double input = Double.parseDouble(fromValue);
                    String fromUnit = s_from_unit.getSelectedItem().toString();
                    String toUnit = s_to_unit.getSelectedItem().toString();
                    double result = 0;

                    if (fromUnit.equals("kg") && toUnit.equals("lb")) {
                        result = input * 2.20462;
                    } else if (fromUnit.equals("lb") && toUnit.equals("kg")) {
                        result = input / 2.20462;
                    } else {
                        result = input;
                    }
                    et_to.setText(String.valueOf(result));
                }
            } );
        });

        btn_Height.setOnClickListener( v -> {
            btn_Height.setBackgroundResource(R.drawable.selectedbtn);
            btn_Height.setTextColor(Color.WHITE);
            btn_Weight.setBackgroundResource(R.drawable.unselected);
            btn_Weight.setTextColor(Color.BLACK);
            btn_Temp.setBackgroundResource(R.drawable.unselected);
            btn_Temp.setTextColor(Color.BLACK);
            ArrayList<String> Height = new ArrayList<>();
            Height.add("cm");
            Height.add("m");
            Height.add("ft");
            Height.add("in");
            setStringData(Height);

            btn_convert.setOnClickListener(e->{
                String fromValue = et_from.getText().toString();
                if (!fromValue.isEmpty()){
                    double input = Double.parseDouble(fromValue);
                    String fromUnit = s_from_unit.getSelectedItem().toString();
                    String toUnit = s_to_unit.getSelectedItem().toString();
                    double result = 0;


                    double meters = 0;
                    if (fromUnit.equals("cm")) meters = input / 100;
                    else if (fromUnit.equals("m")) meters = input;
                    else if (fromUnit.equals("ft")) meters = input * 0.3048;
                    else if (fromUnit.equals("in")) meters = input * 0.0254;


                    if (toUnit.equals("cm")) result = meters * 100;
                    else if (toUnit.equals("m")) result = meters;
                    else if (toUnit.equals("ft")) result = meters / 0.3048;
                    else if (toUnit.equals("in")) result = meters / 0.0254;

                    et_to.setText(String.valueOf(result));
                }


            });
        });

        btn_Temp.setOnClickListener( v -> {
            btn_Temp.setBackgroundResource(R.drawable.selectedbtn);
            btn_Temp.setTextColor(Color.WHITE);
            btn_Weight.setBackgroundResource(R.drawable.unselected);
            btn_Weight.setTextColor(Color.BLACK);
            btn_Height.setBackgroundResource(R.drawable.unselected);
            btn_Height.setTextColor(Color.BLACK);
            ArrayList<String> Temp = new ArrayList<>();
            Temp.add("°C");
            Temp.add("°F");
            setStringData(Temp);

            btn_convert.setOnClickListener(e->{
                String fromValue = et_from.getText().toString();
                if(!fromValue.isEmpty()){
                    double input = Double.parseDouble(fromValue);
                    String fromUnit = s_from_unit.getSelectedItem().toString();
                    String toUnit = s_to_unit.getSelectedItem().toString();
                    double result = 0;

                    if (fromUnit.equals("°C") && toUnit.equals("°F")) {
                        result = (input * 9 / 5) + 32;


                    } else if (fromUnit.equals("°F") && toUnit.equals("°C")) {
                        result = (input - 32) * 5 / 9;


                    } else {
                        result = input;
                    }

                    if(fromUnit.equals("°C") && toUnit.equals("°F")){
                        et_to.setText(String.valueOf(result + toUnit));
                        et_from.setText(String.valueOf(input + fromUnit));
                    }
                    else {
                        et_to.setText(String.valueOf(result + toUnit));
                        et_from.setText(String.valueOf(input + fromUnit));
                    }

                }
            });

        });

    }

   private void setStringData(ArrayList<String> list){
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,list);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        s_from_unit.setAdapter(adapter);
        s_to_unit.setAdapter(adapter);

   }









    }
