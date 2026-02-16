package com.example.contactmanager;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.contactmanager.model.Contact;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ContactDetailsActivity extends AppCompatActivity {

    private TextView textViewName;
    private TextView textViewPhone;
    private TextView textViewEmail;
    private TextView textViewAddress;
    private Button buttonCall;
    private Button buttonEmail;
    private ProgressBar progressBar;

    private DatabaseReference databaseReference;
    private String contactId;
    private Contact currentContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_details);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Détails du contact");

        initViews();
        initFirebase();
        loadContactDetails();
    }

    private void initViews() {
        textViewName = findViewById(R.id.textViewName);
        textViewPhone = findViewById(R.id.textViewPhone);
        textViewEmail = findViewById(R.id.textViewEmail);
        textViewAddress = findViewById(R.id.textViewAddress);
        buttonCall = findViewById(R.id.buttonCall);
        buttonEmail = findViewById(R.id.buttonEmail);
        progressBar = findViewById(R.id.progressBar);

        buttonCall.setOnClickListener(v -> callContact());
        buttonEmail.setOnClickListener(v -> emailContact());
    }

    private void initFirebase() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        databaseReference = database.getReference("contacts");
    }

    private void loadContactDetails() {
        contactId = getIntent().getStringExtra("contactId");
        
        if (contactId == null) {
            Toast.makeText(this, "Erreur: ID du contact non trouvé", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        databaseReference.child(contactId).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                currentContact = snapshot.getValue(Contact.class);
                
                if (currentContact != null) {
                    currentContact.setId(snapshot.getKey());
                    displayContactDetails();
                } else {
                    Toast.makeText(ContactDetailsActivity.this, 
                            "Contact non trouvé", 
                            Toast.LENGTH_SHORT).show();
                    finish();
                }
                
                progressBar.setVisibility(View.GONE);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(ContactDetailsActivity.this, 
                        "Erreur: " + error.getMessage(), 
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayContactDetails() {
        textViewName.setText(currentContact.getName());
        textViewPhone.setText(currentContact.getPhone());
        
        if (currentContact.getEmail() != null && !currentContact.getEmail().isEmpty()) {
            textViewEmail.setText(currentContact.getEmail());
            buttonEmail.setEnabled(true);
        } else {
            textViewEmail.setText("Non renseigné");
            buttonEmail.setEnabled(false);
        }
        
        if (currentContact.getAddress() != null && !currentContact.getAddress().isEmpty()) {
            textViewAddress.setText(currentContact.getAddress());
        } else {
            textViewAddress.setText("Non renseignée");
        }
    }

    private void callContact() {
        if (currentContact != null && currentContact.getPhone() != null) {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + currentContact.getPhone()));
            startActivity(intent);
        }
    }

    private void emailContact() {
        if (currentContact != null && currentContact.getEmail() != null) {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:" + currentContact.getEmail()));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Contact depuis l'application");
            startActivity(Intent.createChooser(intent, "Envoyer un email"));
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
