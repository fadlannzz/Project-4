package com.example.project4;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.net.Uri;
import android.widget.EditText;
import android.content.Intent;
import android.view.View;

public class MainActivity extends AppCompatActivity {


    Button btnWebsite, btnMaps, btnSend;
    EditText editTextText, editTextText2, editTextText3;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnWebsite = findViewById(R.id.btnWebsite);
        btnMaps = findViewById(R.id.btnMaps);
        btnSend = findViewById(R.id.btnSend);

        editTextText3 = findViewById(R.id.editTextText3);

        //  Buka Website
        btnWebsite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editTextText = findViewById(R.id.editTextText);
                String url = editTextText.getText().toString();
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        //  Buka Maps
        btnMaps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editTextText2 = findViewById(R.id.editTextText2);
                String location = editTextText2.getText().toString();
                // Format URI untuk Google Maps
                Uri gmmIntentUri = Uri.parse("geo:0,0?q=" + location);

                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                mapIntent.setPackage("com.google.android.apps.maps"); // buka di Google Maps

                startActivity(mapIntent);
            }
        });

        // Share Intent
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sendIntent = new Intent();
                sendIntent.setAction(Intent.ACTION_SEND);
                sendIntent.putExtra(Intent.EXTRA_TEXT, "editTextText3.getText().toString()");
                sendIntent.setType("text/plain");
                startActivity(sendIntent);
            }
        });
    }
}