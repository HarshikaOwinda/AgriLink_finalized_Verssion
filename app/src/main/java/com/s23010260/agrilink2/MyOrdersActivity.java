package com.s23010260.agrilink2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MyOrdersActivity extends AppCompatActivity {

    EditText titleInput, noteInput;
    Button saveBtn;
    LinearLayout notesContainer;

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_orders);

        titleInput = findViewById(R.id.titleInput);
        noteInput = findViewById(R.id.noteInput);
        saveBtn = findViewById(R.id.saveBtn);
        notesContainer = findViewById(R.id.notesContainer);

        sharedPreferences =
                getSharedPreferences("BuyerNotes", MODE_PRIVATE);

        loadNotes();

        saveBtn.setOnClickListener(v -> {

            String title =
                    titleInput.getText().toString().trim();

            String note =
                    noteInput.getText().toString().trim();

            if (title.isEmpty() || note.isEmpty()) {

                Toast.makeText(
                        this,
                        "Enter title and note",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            saveNote(title, note);

            addNoteCard(title, note);

            titleInput.setText("");
            noteInput.setText("");

            Toast.makeText(
                    this,
                    "Note Saved",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    private void saveNote(String title, String note) {

        String existingNotes =
                sharedPreferences.getString("notes", "");

        String newNote =
                title + "###" + note + "|||";

        sharedPreferences.edit()
                .putString(
                        "notes",
                        existingNotes + newNote
                )
                .apply();
    }

    private void loadNotes() {

        String savedNotes =
                sharedPreferences.getString("notes", "");

        if (!savedNotes.isEmpty()) {

            String[] notes =
                    savedNotes.split("\\|\\|\\|");

            for (String n : notes) {

                if (!n.isEmpty()) {

                    String[] parts =
                            n.split("###");

                    if (parts.length == 2) {

                        addNoteCard(
                                parts[0],
                                parts[1]
                        );
                    }
                }
            }
        }
    }

    private void addNoteCard(
            String title,
            String note
    ) {

        LinearLayout card =
                new LinearLayout(this);

        card.setOrientation(
                LinearLayout.VERTICAL
        );

        card.setPadding(40, 40, 40, 40);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 25);

        card.setLayoutParams(params);

        card.setBackgroundResource(
                R.drawable.card_bg
        );

        card.setElevation(8f);

        // TITLE
        TextView titleView =
                new TextView(this);

        titleView.setText(title);
        titleView.setTextSize(20);
        titleView.setTextColor(
                getResources().getColor(
                        android.R.color.black
                )
        );

        titleView.setGravity(Gravity.START);

        // NOTE
        TextView noteView =
                new TextView(this);

        noteView.setText(note);
        noteView.setTextSize(16);
        noteView.setPadding(0, 15, 0, 0);

        noteView.setTextColor(
                getResources().getColor(
                        android.R.color.darker_gray
                )
        );

        card.addView(titleView);
        card.addView(noteView);

        notesContainer.addView(card);
    }
}