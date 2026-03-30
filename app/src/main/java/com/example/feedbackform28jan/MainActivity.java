package com.example.feedbackform28jan;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.feedbackform28jan.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Submit button logic
        binding.btnSubmit.setOnClickListener(v -> {
            String name = binding.etName.getText().toString();
            String email = binding.etEmail.getText().toString();
            String number = binding.etNumber.getText().toString();
            String feedback = binding.etFeedback.getText().toString();

            Toast.makeText(this,
                    "Feedback Submitted Successfully!",
                    Toast.LENGTH_SHORT).show();
        });

        // Clear button logic
        binding.btnClear.setOnClickListener(v -> {
            binding.etName.setText("");
            binding.etEmail.setText("");
            binding.etNumber.setText("");
            binding.etFeedback.setText("");
            binding.rgRating.clearCheck();
        });
    }
}