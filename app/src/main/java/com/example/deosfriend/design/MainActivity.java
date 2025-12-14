package com.example.deosfriend.design;

import android.content.Intent;
import android.database.Cursor;
import android.support.v7.app.ActionBarActivity;
import android.os.Bundle;
import android.support.v7.widget.Toolbar;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.EditText;
import Controller.Child;
import Controller.Message;
import database.DBAdapter;
import database.IntervalDBAdapter;
import database.NewGradingDB;
import database.SessionDBAdapter;



public class MainActivity extends ActionBarActivity {

    //Declare widgets
    Button create, view;
    TextView inName, inPriDi, inSecDi, inRemarks, inInspector, inNoAdults, inNoChildren, testTimer;
    RadioButton male, female, primary, secondary;
    CheckBox cbSession1, cbSession2, cbSession3, cbSession4;
    EditText inVenue, inActivity;
    RadioButton f;


    //Declare adapters/database
    DBAdapter myDB;
    SessionDBAdapter mySessionDB;
    IntervalDBAdapter myIntervalDB;
    NewGradingDB myNewGradingDB;


    //Declare toolbar
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        myNewGradingDB = new NewGradingDB(getApplicationContext());

        toolbar = (Toolbar) findViewById(R.id.app_bar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        toolbar.setNavigationIcon(R.drawable.home);
        toolbar.setNavigationOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Intent intent = new Intent(MainActivity.this, ListView_Database.class);
                        MainActivity.this.startActivity(intent);
                    }
                }
        );

        create = (Button) findViewById(R.id.btnCreate);
        view = (Button) findViewById(R.id.btnView);

        openDB();
        openIntervalDB();
        openSessionDB();



    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        closeDB();
    }

    private void openDB() {
        myDB = new DBAdapter(this);
        myDB.open();
    }

    private void openIntervalDB() {
        myIntervalDB = new IntervalDBAdapter(this);
        myIntervalDB.open();
    }

    public void closeIntervalDB() {
        myIntervalDB.close();
    }

    private void openSessionDB() {
        mySessionDB = new SessionDBAdapter(this);
        mySessionDB.open();
    }

    public void closeDB() {
        myDB.close();
    }

    // Create record and insert into database
    // =================================================
    public void onClick_Create(View v) {

        //Reference widgets
        inName = (TextView) findViewById(R.id.tbName);
        inPriDi = (TextView) findViewById(R.id.tbPriDi);
        inSecDi = (TextView) findViewById(R.id.tbSecDi);
        inRemarks = (TextView) findViewById(R.id.tbRemarks);
        inInspector = (TextView) findViewById(R.id.tbInspector);
        inNoAdults = (TextView) findViewById(R.id.tbNoAdults);
        inNoChildren = (TextView) findViewById(R.id.tbNoChildren);
        female = (RadioButton) findViewById(R.id.rbFemale);
        male = (RadioButton) findViewById(R.id.rbMale);
        primary = (RadioButton)findViewById(R.id.rbPrimary);
        secondary = (RadioButton)findViewById(R.id.rbSecondary);
        inActivity = (EditText)findViewById(R.id.tbActivity);
        inVenue = (EditText)findViewById(R.id.tbVenue);

        //Retrieve values
        String name = inName.getText().toString();
        String priDi = inPriDi.getText().toString();
        String secDi = inSecDi.getText().toString();
        String remarks = inRemarks.getText().toString();
        String inspector = inInspector.getText().toString();
        String noOfAdults = inNoAdults.getText().toString();
        String noOfChildren = inNoChildren.getText().toString();
        String venueSelected = inVenue.getText().toString();
        String activitySelected = inActivity.getText().toString();


        String gender = "";
        String errorMsg = "";
        String coder = "";

        /********************* Validations ********************/

        // gender
        if (male.isChecked())
            gender = male.getText().toString();
        if (female.isChecked())
            gender = female.getText().toString();

        //primary/secondary coder, retrieve either value based on what is selected

        if (primary.isChecked()){
            coder = "Primary";
        }

        if (secondary.isChecked()){
            coder = "Secondary";
        }

        //If remarks have no input, set it as an empty string (not the same as null value)
        if (remarks.isEmpty()){
            remarks = "NIL";
        }

        // textfields - update removed remarks validation, made optional, added validation for venue & actity edittext
        if ( name.isEmpty() || priDi.isEmpty() || secDi.isEmpty() || inspector.isEmpty() || noOfAdults.isEmpty() || noOfChildren.isEmpty() || venueSelected.isEmpty() || activitySelected.isEmpty()) {
            errorMsg = "Please fill in fields";
            Message.message(this, errorMsg);
        }

        if (female.isChecked() == false && male.isChecked() == false) {
            errorMsg = "Select gender";
            Message.message(this, errorMsg);
        }

        if (primary.isChecked() == false && secondary.isChecked() == false) {
            errorMsg = "Select coder";
            Message.message(this,errorMsg);
        }


        //===================================================================

        // if there are no errors,insert data into database

        if (errorMsg == "" && female.isChecked()) {


            //Based on constructor in Child controller class -
            //String childName , String gender, String priDi, String secDi, String remarks,
            //String inspector, String venue, String activity, String noAdults, String noChildren, int icon, String status, int sessionNo

            long newID = myDB.insertRow(name, gender, priDi, secDi, remarks, inspector, coder, venueSelected, activitySelected,
                    noOfAdults, noOfChildren, R.drawable.female_user, "Not observed", 1);

            long newID2 = myDB.insertRow(name, gender, priDi, secDi, remarks, inspector,coder, venueSelected, activitySelected,
                    noOfAdults, noOfChildren, R.drawable.female_user, "Not observed", 2);

            long newID3 = myDB.insertRow(name, gender, priDi, secDi, remarks, inspector,coder,venueSelected, activitySelected,
                    noOfAdults, noOfChildren, R.drawable.female_user, "Not observed", 3);

            long newID4 = myDB.insertRow(name, gender, priDi, secDi, remarks, inspector,coder,venueSelected, activitySelected,
                    noOfAdults, noOfChildren, R.drawable.female_user, "Not observed", 4);
/*            Message.message(this, "Female Child added");
            displayRecordSet(cursor);*/
            //***** Export
            String Session = "1";
            Child newChild = new Child(name, gender, secDi, priDi ,remarks, inspector,coder,
                    venueSelected, activitySelected,noOfAdults, noOfChildren, R.drawable.female_user, "Not observed", Session);
            int status = myNewGradingDB.addPersonDataChild(newChild);
            if (status == 1){
                Toast.makeText(getApplicationContext(), "Data inserted successfully", Toast.LENGTH_LONG).show();
            }
        }


        if (errorMsg == "" && male.isChecked()) {
            long newID = myDB.insertRow(name, gender, priDi, secDi, remarks, inspector,coder,
                    venueSelected, activitySelected,
                    noOfAdults, noOfChildren, R.drawable.male_user, "Not observed", 1);
            long newID2 = myDB.insertRow(name, gender, priDi, secDi, remarks, inspector,coder, venueSelected, activitySelected,
                    noOfAdults, noOfChildren, R.drawable.male_user, "Not observed", 2);

            long newID3 = myDB.insertRow(name, gender, priDi, secDi, remarks, inspector,coder,venueSelected, activitySelected,
                    noOfAdults, noOfChildren, R.drawable.male_user, "Not observed", 3);

            long newID4 = myDB.insertRow(name, gender, priDi, secDi, remarks, inspector,coder,venueSelected, activitySelected,
                    noOfAdults, noOfChildren, R.drawable.male_user, "Not observed", 4);
            //***** Export
            String SessionNumber = "1";
            Child newChild = new Child(name, gender, secDi, priDi, remarks, inspector,coder,
                    venueSelected, activitySelected,noOfAdults, noOfChildren, R.drawable.male_user, "Not observed", SessionNumber);
            int status = myNewGradingDB.addPersonDataChild(newChild);
            if (status == 1){
                Toast.makeText(getApplicationContext(), "Data inserted successfully", Toast.LENGTH_LONG).show();
            }
        }



        if ( errorMsg == "" ) {
            Intent intent = new Intent(MainActivity.this, ListView_Database.class);
            MainActivity.this.startActivity(intent);
        }

    }

    // View Database
    // =================================================
    public void onClick_View(View v) {
        //    Message.message(this, "View clicked");
        //  Cursor cursor = myDB.getAllRowsIncomplete("Not observed");
        //  displayRecordSet(cursor);
    }

    // Wipe Database
    // =================================================
    public void onClick_Delete(View v) {
        //    Message.message(this, "Delete clicked");
        myDB.deleteAll();
        myNewGradingDB.deleteAllPerson();
        myNewGradingDB.deleteAllPersonChild();
        myNewGradingDB.deleteAllPersonInterval();
        myNewGradingDB.deleteAllPersonSession();
        myIntervalDB.deleteAll();
        mySessionDB.deleteAll();
        Toast.makeText(this, "Data delete successfully", Toast.LENGTH_LONG).show();
    }

    // Go to View List
    // =================================================
    public void onClick_List(View v) {
        Intent intent = new Intent(MainActivity.this, ListView_Database.class);
        MainActivity.this.startActivity(intent);
    }

    // Radio Buttons
    // =================================================
    public void onClick_rbMale(View v) {
        female = (RadioButton) findViewById(R.id.rbFemale);
        female.setChecked(false);
    }

    public void onClick_rbFemale(View v) {
        male = (RadioButton) findViewById(R.id.rbMale);
        male.setChecked(false);
    }

    public void onRBPrimary(View v) {
        primary = (RadioButton) findViewById(R.id.rbPrimary);
    }

    public void onRBSecondary(View v){
        secondary = (RadioButton) findViewById(R.id.rbSecondary);
    }

    // Retreive Database
    private void displayRecordSet(Cursor cursor) {

        String message = "";

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String name = cursor.getString(1);
                String age = cursor.getString(2);
                String gender = cursor.getString(3);
                String image = cursor.getString(4);

                message += "ID: " + id
                        + ", Name: " + name
                        + ", Age: " + age
                        + ", Gender: " + gender
                        + ", Image is: " + image
                        + "\n";
            } while (cursor.moveToNext());
        }

        cursor.close();
        Message.message(this, message);

    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

/*    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }*/

}
