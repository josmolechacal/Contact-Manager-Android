package com.example.contactmanager;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.contactmanager.model.Contact;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class AddEditContactActivity extends AppCompatActivity {

    private EditText editTextName;
    private EditText editTextPhone;
    private EditText editTextEmail;
    private EditText editTextAddress;
    private Button buttonSave;
    private ProgressBar progressBar;

    private DatabaseReference databaseReference;
    private String contactId;
    private boolean isEditMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_contact);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        initViews();
        initFirebase();
        checkEditMode();
    }

    private void initViews() {
        editTextName = findViewById(R.id.editTextName);
        editTextPhone = findViewById(R.id.editTextPhone);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextAddress = findViewById(R.id.editTextAddress);
        buttonSave = findViewById(R.id.buttonSave);
        progressBar = findViewById(R.id.progressBar);

        buttonSave.setOnClickListener(v -> saveContact());
    }

    private void initFirebase() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        databaseReference = database.getReference("contacts");
    }

    private void checkEditMode() {
        contactId = getIntent().getStringExtra("contactId");
        
        if (contactId != null) {
            isEditMode = true;
            getSupportActionBar().setTitle("Modifier le contact");
            buttonSave.setText("Mettre à jour");
            loadContactData();
        } else {
            getSupportActionBar().setTitle("Nouveau contact");
        }
    }

    private void loadContactData() {
        progressBar.setVisibility(View.VISIBLE);
        
        databaseReference.child(contactId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Contact contact = snapshot.getValue(Contact.class);
                if (contact != null) {
                    editTextName.setText(contact.getName());
                    editTextPhone.setText(contact.getPhone());
                    editTextEmail.setText(contact.getEmail());
                    editTextAddress.setText(contact.getAddress());
                }
                progressBar.setVisibility(View.GONE);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(AddEditContactActivity.this, 
                        "Erreur: " + error.getMessage(), 
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveContact() {
        String name = editTextName.getText().toString().trim();
        String phone = editTextPhone.getText().toString().trim();
        String email = editTextEmail.getText().toString().trim();
        String address = editTextAddress.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            editTextName.setError("Le nom est requis");
            editTextName.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(phone)) {
            editTextPhone.setError("Le téléphone est requis");
            editTextPhone.requestFocus();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        buttonSave.setEnabled(false);

        Contact contact = new Contact(name, phone, email, address);

        if (isEditMode) {
            updateContact(contact);
        } else {
            addNewContact(contact);
        }
    }

    private void addNewContact(Contact contact) {
        String key = databaseReference.push().getKey();
        
        if (key != null) {
            databaseReference.child(key).setValue(contact)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(this, "Contact ajouté avec succès", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> {
                        progressBar.setVisibility(View.GONE);
                        buttonSave.setEnabled(true);
                        Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        }
    }

    private void updateContact(Contact contact) {
        databaseReference.child(contactId).setValue(contact)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Contact mis à jour avec succès", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    progressBar.setVisibility(View.GONE);
                    buttonSave.setEnabled(true);
                    Toast.makeText(this, "Erreur: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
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
