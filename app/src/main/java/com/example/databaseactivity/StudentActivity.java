package com.example.databaseactivity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.*;
import android.widget.*;

import java.util.ArrayList;


public class StudentActivity extends AppCompatActivity {
    EditText edtid,edtname;
    Button btninsert,btnread;
    ListView lstview;
    ArrayList stdarr=new ArrayList<>(20);
    ArrayAdapter adpt;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student);

        edtid=(EditText) findViewById(R.id.edtid);
        edtname=(EditText) findViewById(R.id.edtname);
        btninsert=(Button) findViewById(R.id.btninsert);
        btnread=(Button) findViewById(R.id.btnread);
        lstview=(ListView) findViewById(R.id.lstview);

    }

    public void insert(View v)
    {
        databaseActivity ob=new databaseActivity(this);
        ob.insert(edtid.getText().toString(),edtname.getText().toString());
        Toast.makeText(this,"Record inserted",Toast.LENGTH_SHORT).show();
        edtname.setText("");

    }
    public void read(View v)
    {
        databaseActivity ob1=new databaseActivity(this);
        stdarr=ob1.view();
        adpt=new ArrayAdapter(this,android.R.layout.simple_list_item_1,stdarr);
        lstview.setAdapter(adpt);

    }
}