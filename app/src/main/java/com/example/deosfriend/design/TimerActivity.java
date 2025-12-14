package com.example.deosfriend.design;


import android.app.ProgressDialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.media.Image;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.support.v4.view.ViewPager;
import android.support.v7.app.ActionBarActivity;
import android.support.v7.widget.Toolbar;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RatingBar;
import android.widget.TabHost;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import Controller.Child;
import Controller.Grade_Child;
import Controller.Interval;
import Controller.Message;
import Controller.Session;
import au.com.bytecode.opencsv.CSVWriter;
import database.DBAdapter;
import database.NewGradingDB;
import database.SessionDBAdapter;
import database.gradingDB;

/**
 * Created by Deo's Friend on 3/15/2015.
 */
public class TimerActivity extends ActionBarActivity {


    Toolbar toolbar;
    TextView obText, snapText, recordText, intervalText, overallValue, tv,tv2,tv3,minuted;
    ImageButton obPlus, obMinus, snapPlus, snapMinus, recordPlus, recordMinus, intervalMinus, intervalPlus;
    Button btnUpdate,resetBtn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        final int totalSum = 0;

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        toolbar = (Toolbar) findViewById(R.id.app_bar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        //home
        toolbar.setNavigationIcon(R.drawable.home);
        toolbar.setNavigationOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        //top
                        Intent intent = new Intent(TimerActivity.this, ListView_Database.class);
                        TimerActivity.this.startActivity(intent);
                    }
                }
        );


        obText = (TextView) findViewById(R.id.obValue);
        snapText = (TextView) findViewById(R.id.snapValue);
        recordText = (TextView) findViewById(R.id.recordValue);
        intervalText = (TextView) findViewById(R.id.intervalValue);
        obPlus = (ImageButton) findViewById(R.id.btnPlusOb);
        obMinus = (ImageButton) findViewById(R.id.btnMinusOb);
        snapMinus = (ImageButton) findViewById(R.id.btnSnapMinus);
        snapPlus = (ImageButton) findViewById(R.id.btnSnapPlus);
        recordPlus = (ImageButton) findViewById(R.id.btnRecordingPlus);
        recordMinus = (ImageButton) findViewById(R.id.btnRecordingMinus);
        intervalMinus = (ImageButton) findViewById(R.id.btnNoOfIntervalMinus);
        intervalPlus = (ImageButton) findViewById(R.id.btnNoOfIntervalPlus);
        overallValue = (TextView) findViewById(R.id.overallValue);
        btnUpdate = (Button) findViewById(R.id.btnUpdate);
        minuted = (TextView)findViewById(R.id.textMinutes);
        resetBtn = (Button)findViewById(R.id.resetButton);




        obMinus.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        int currentNum = Integer.parseInt(obText.getText().toString());

                        if (currentNum > 0) {
                            //1,2,3
                            currentNum = currentNum - 1;

                            obText.setText(String.valueOf(currentNum));
                        } else {
                            currentNum = 0;
                            obText.setText(String.valueOf(currentNum));
                        }

                    }
                }
        );

        obPlus.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        int currentNum = Integer.parseInt(obText.getText().toString());

                        if (currentNum >= 0) {
                            //0,1,2,3
                            currentNum = currentNum + 1;

                            obText.setText(String.valueOf(currentNum));
                        } else {
                            obText.setText("0");
                        }
                    }
                }
        );

        snapMinus.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        int currentNum = Integer.parseInt(snapText.getText().toString());

                        if (currentNum > 0) {
                            //1,2,3
                            currentNum = currentNum - 1;

                            snapText.setText(String.valueOf(currentNum));
                        } else {
                            currentNum = 0;
                            snapText.setText(String.valueOf(currentNum));
                        }

                    }
                }
        );

        snapPlus.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        int currentNum = Integer.parseInt(snapText.getText().toString());


                        if (currentNum >= 0) {
                            //0,1,2,3
                            currentNum = currentNum + 1;

                            snapText.setText(String.valueOf(currentNum));
                        } else {
                            snapText.setText("0");
                        }
                    }
                }
        );


        recordMinus.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        int currentNum = Integer.parseInt(recordText.getText().toString());

                        if (currentNum > 0) {
                            //1,2,3
                            currentNum = currentNum - 1;

                            recordText.setText(String.valueOf(currentNum));
                        } else {
                            currentNum = 0;
                            recordText.setText(String.valueOf(currentNum));
                        }

                    }
                }
        );

        recordPlus.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        int currentNum = Integer.parseInt(recordText.getText().toString());

                        if (currentNum >= 0) {
                            //0,1,2,3
                            currentNum = currentNum + 1;

                            recordText.setText(String.valueOf(currentNum));
                        } else {
                            recordText.setText("0");
                        }
                    }
                }
        );


        intervalMinus.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        int currentNum = Integer.parseInt(intervalText.getText().toString());

                        if (currentNum > 0) {
                            //1,2,3
                            currentNum = currentNum - 1;

                            intervalText.setText(String.valueOf(currentNum));
                        } else {
                            currentNum = 0;
                            intervalText.setText(String.valueOf(currentNum));
                        }

                    }
                }
        );

        intervalPlus.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        int currentNum = Integer.parseInt(intervalText.getText().toString());

                        if (currentNum >= 0) {
                            //0,1,2,3
                            currentNum = currentNum + 1;

                            intervalText.setText(String.valueOf(currentNum));
                        } else {
                            intervalText.setText("0");
                        }
                    }
                }
        );

        resetBtn.setOnClickListener(
                new View.OnClickListener() {
                    public void onClick(View v) {

                        SharedPreferences prefs = getSharedPreferences("temp", MODE_PRIVATE);


                        obText.setText("8");
                        snapText.setText("2");
                        recordText.setText("5");
                        intervalText.setText("5");
                        overallValue.setText("75");
                        minuted.setText("(" + "1 minute" + ")");

                            /*String ob = prefs.getString("observe", "8");//"No name defined" is the default value.
                            String sn = prefs.getString("snap", "2");
                            String re = prefs.getString("record", "5");
                            String in = prefs.getString("interval", "5");
                            String tot = prefs.getString("total","75");
                            String mins = prefs.getString("totalMins","");

                            obText.setText(ob);
                            snapText.setText(sn);
                            recordText.setText(re);
                            intervalText.setText(in);
                            overallValue.setText(tot);
                            minuted.setText(mins);
                            */
                        }


                    }
        );


        int total = 0;


        obText.addTextChangedListener(new TextWatcher() {


            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int score1 = Integer.parseInt(obText.getText().toString());
                int score2 = Integer.parseInt(snapText.getText().toString());
                int score3 = Integer.parseInt(recordText.getText().toString());
                int noInterval = Integer.parseInt(intervalText.getText().toString());

                overallValue.setText((String.valueOf((score1 + score2 + score3) * noInterval)));


            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });


        snapText.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                int score1 = Integer.parseInt(obText.getText().toString());
                int score2 = Integer.parseInt(snapText.getText().toString());
                int score3 = Integer.parseInt(recordText.getText().toString());
                int noInterval = Integer.parseInt(intervalText.getText().toString());


                overallValue.setText((String.valueOf((score1 + score2 + score3) * noInterval)));


            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        recordText.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                int score1 = Integer.parseInt(obText.getText().toString());
                int score2 = Integer.parseInt(snapText.getText().toString());
                int score3 = Integer.parseInt(recordText.getText().toString());
                int noInterval = Integer.parseInt(intervalText.getText().toString());


                overallValue.setText((String.valueOf((score1 + score2 + score3) * noInterval)));

            }

            @Override
            public void afterTextChanged(Editable s) {


            }
        });

        intervalText.addTextChangedListener(new TextWatcher() {


            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                int score1 = Integer.parseInt(obText.getText().toString());
                int score2 = Integer.parseInt(snapText.getText().toString());
                int score3 = Integer.parseInt(recordText.getText().toString());
                int noInterval = Integer.parseInt(intervalText.getText().toString());


                overallValue.setText((String.valueOf((score1 + score2 + score3) * noInterval)));


            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });


        overallValue.addTextChangedListener(new TextWatcher() {


            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int num = Integer.parseInt(overallValue.getText().toString()) / 60;
                String finalMinuteConversion = String.valueOf(num);

                minuted.setText(" (" + num + " mins" + ") ");

            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        //Update button on click
            btnUpdate.setOnClickListener(
                    new View.OnClickListener()

                    {
                        public void onClick(View v) {

                            //Update values in edittext - shared preferences, so when you go back to this screen, the value of edittext will be saved
                            SharedPreferences preferences = getSharedPreferences("temp", getApplicationContext().MODE_PRIVATE);
                            SharedPreferences.Editor editor = preferences.edit();
                            editor.putString("observe", obText.getText().toString());
                            editor.putString("snap", snapText.getText().toString());
                            editor.putString("record", recordText.getText().toString());
                            editor.putString("interval", intervalText.getText().toString());
                            editor.putString("total", overallValue.getText().toString());
                            editor.putString("totalMins", minuted.getText().toString());
                            editor.commit();


                            //Update timer value

                            //Update in database
                        }
                    }
            );








    }
}