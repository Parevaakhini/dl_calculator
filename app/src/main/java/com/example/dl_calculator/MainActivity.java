package com.example.dl_calculator;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    Button btn_one, btn_two, btn_three, btn_four, btn_five, btn_six, btn_seven, btn_eight, btn_nine, btn_zero;
    Button btn_add, btn_sub, btn_mul, btn_div;
    Button btn_clear, btn_equal;
    EditText et_input;
    Button tv_history, clearHistory;
    int mValueOne, mValueTwo;
    boolean Addition, Subtract, Multiplication, Division;
    List<String> history = new ArrayList<>();
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    private static final String HISTORY_KEY = "history";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btn_one = findViewById(R.id.btn_one);
        btn_two = findViewById(R.id.btn_two);
        btn_three = findViewById(R.id.btn_three);
        btn_four = findViewById(R.id.btn_four);
        btn_five = findViewById(R.id.btn_five);
        btn_six = findViewById(R.id.btn_six);
        btn_seven = findViewById(R.id.btn_seven);
        btn_eight = findViewById(R.id.btn_eight);
        btn_nine = findViewById(R.id.btn_nine);
        btn_zero = findViewById(R.id.btn_zero);
        btn_add = findViewById(R.id.btn_add);
        btn_sub = findViewById(R.id.btn_sub);
        btn_mul = findViewById(R.id.btn_mul);
        btn_div = findViewById(R.id.btn_div);
        btn_clear = findViewById(R.id.btn_clear);
        btn_equal = findViewById(R.id.btn_equal);
        et_input = findViewById(R.id.et_input);
        tv_history = findViewById(R.id.tv_history);
        clearHistory = findViewById(R.id.tv_clear_history);

        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = sharedPreferences.edit();
        loadHistory();

        btn_one.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "1");
            }
        });

        btn_two.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "2");
            }
        });

        btn_three.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "3");
            }
        });

        btn_four.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "4");
            }
        });

        btn_five.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "5");
            }
        });
        btn_six.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "6");
            }
        });
        btn_seven.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "7");
            }
        });
        btn_eight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "8");
            }
        });
        btn_nine.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "9");
            }
        });
        btn_zero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText(et_input.getText() + "0");
            }
        });
        btn_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!et_input.getText().toString().isEmpty()) {
                    mValueOne = Integer.parseInt(et_input.getText().toString());
                    Addition = true;
                    et_input.setText(""); // Clear input field for the next input
                }
            }
        });
        btn_sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!et_input.getText().toString().isEmpty()) {
                    mValueOne = Integer.parseInt(et_input.getText().toString());
                    Subtract = true;
                    et_input.setText("");
                }
            }
        });
        btn_mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!et_input.getText().toString().isEmpty()) {
                    mValueOne = Integer.parseInt(et_input.getText().toString());
                    Multiplication = true;
                    et_input.setText("");
                }
            }
        });
        btn_div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!et_input.getText().toString().isEmpty()) {
                    mValueOne = Integer.parseInt(et_input.getText().toString());
                    Division = true;
                    et_input.setText("");
                }
            }
        });
        btn_clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                et_input.setText("");
            }
        });

        btn_equal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!et_input.getText().toString().isEmpty()) {
                    mValueTwo = Integer.parseInt(et_input.getText().toString());
                    double res = 0;
                    String inputVal = et_input.getText().toString();
                    String et_displayText = "";
                    if (Addition) {
                        res = mValueOne + mValueTwo;
                        et_displayText = inputVal + " + " + mValueTwo + " = " + res;
                        Addition = false;
                    } else if (Subtract) {
                        res = mValueOne - mValueTwo;
                        et_displayText = inputVal + " - " + mValueTwo + " = " + res;
                        Subtract = false;
                    } else if (Multiplication) {
                        res = mValueOne * mValueTwo;
                        et_displayText = inputVal + " * " + mValueTwo + " = " + res;
                        Multiplication = false;
                    } else if (Division) {
                        if (mValueTwo != 0) {
                            res = (double) mValueOne / mValueTwo;
                            et_displayText = inputVal + " / " + mValueTwo + " = " + res;
                        } else {
                            Toast.makeText(MainActivity.this, "Division by zero not allowed", Toast.LENGTH_SHORT).show();
                            return; // Exit onClick if division by zero
                        }
                        Division = false;
                    }
                    et_input.setText(et_displayText);
                    mValueOne = (int) res;
                    mValueTwo = 0;
                    history.add(et_displayText);
                    saveHistory();
                }
            }
        });
        tv_history.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Calculation History");

                // Convert history list to array for display
                String[] historyArray = history.toArray(new String[history.size()]);

                // Set items in the dialog list from history array
                builder.setItems(historyArray, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        // Handle item click if needed
                    }
                });

                builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });


        clearHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                history.clear();
                saveHistory();
                Toast.makeText(MainActivity.this, "History cleared", Toast.LENGTH_SHORT).show();

            }
        });
    }

    private void loadHistory() {
        // Load history from SharedPreferences
        if (sharedPreferences.contains(HISTORY_KEY)) {
            String historyJson = sharedPreferences.getString(HISTORY_KEY, null);
            if (historyJson != null) {
                history = new Gson().fromJson(historyJson, new TypeToken<ArrayList<String>>() {
                }.getType());
            }
        }
    }

    private void saveHistory() {
        // Save history to SharedPreferences
        String historyJson = new Gson().toJson(history);
        editor.putString(HISTORY_KEY, historyJson);
        editor.apply();
    }
}