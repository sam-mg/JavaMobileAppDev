package com.jd_s4nd_b0x.padmashali;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Final_Result extends AppCompatActivity {
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_final_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView scoreTextView = findViewById(R.id.scoreTextView);
        TextView rollNumberTextView = findViewById(R.id.rollNumberTextView);
        TextView flagTextView = findViewById(R.id.flagTextView);
        TextView messageTextView = findViewById(R.id.messageTextView);
        Button retryButton = findViewById(R.id.retryButton);

        int score = getIntent().getIntExtra("SCORE", -1);
        int totalQuestions = getIntent().getIntExtra("TOTAL_QUESTIONS", -1);

        // Debug logging
        Log.d("Final_Result", "Score received: " + score);
        Log.d("Final_Result", "Total questions: " + totalQuestions);

        // Retrieve user name from SharedPreferences
        sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        String userNameValue = sharedPreferences.getString("user_name", "Unknown");
        Log.d("Final_Result", "User name: " + userNameValue);

        // Always reset all views first
        scoreTextView.setVisibility(View.GONE);
        rollNumberTextView.setVisibility(View.GONE);
        flagTextView.setVisibility(View.GONE);
        messageTextView.setVisibility(View.GONE);
        retryButton.setVisibility(View.GONE);

        // TEMPORARY: Force display for testing
        if (true) { // Change this to test both scenarios
            // Show success scenario for testing
            Log.d("Final_Result", "TESTING: Showing success scenario");
            
            scoreTextView.setText("Your score: " + score + "/" + totalQuestions);
            scoreTextView.setVisibility(View.VISIBLE);
            
            rollNumberTextView.setText("Name: " + userNameValue);
            rollNumberTextView.setVisibility(View.VISIBLE);

            // Generate and display the flag based on score
            String flag = generateFlag(score);
            Log.d("Final_Result", "Generated flag: " + flag);
            
            if (!flag.isEmpty()) {
                flagTextView.setText(flag);
                flagTextView.setVisibility(View.VISIBLE);
            } else {
                // Show a test flag if generation fails
                flagTextView.setText("{test_flag_for_score_" + score + "}");
                flagTextView.setVisibility(View.VISIBLE);
                Log.d("Final_Result", "Showing test flag for score: " + score);
            }
        } else if (score <= 0 || score == -1) {
            // Show retry scenario
            Log.d("Final_Result", "Showing retry message");
            messageTextView.setText("Your score is very low. Retry?");
            messageTextView.setVisibility(View.VISIBLE);
            retryButton.setVisibility(View.VISIBLE);
        } else {
            // Show success scenario
            Log.d("Final_Result", "Showing success scenario");
            
            scoreTextView.setText("Your score: " + score + "/" + totalQuestions);
            scoreTextView.setVisibility(View.VISIBLE);
            
            rollNumberTextView.setText("Name: " + userNameValue);
            rollNumberTextView.setVisibility(View.VISIBLE);

            // Generate and display the flag based on score
            String flag = generateFlag(score);
            Log.d("Final_Result", "Generated flag: " + flag);
            
            if (!flag.isEmpty()) {
                flagTextView.setText(flag);
                flagTextView.setVisibility(View.VISIBLE);
            } else {
                Log.d("Final_Result", "Flag is empty for score: " + score);
            }
        }
    }

    private String generateFlag(int score) {
        switch (score) {
            case 1:
                return "{1_r3c0m3nd_u_t0_r3try}";
            case 2:
                return "{p4y_m0re_4tt3nt10n_n3xt_t1m3}";
            case 3:
                return "{u_pr3f3rr3d_t0_st4y_4v3r4g3}";
            case 4:
                return "{u_4ll_g0t_3v3ryth1ng_c0rr3ct}";
            case 5:
                return "{W0w_u_g0t_it_4ll_c0rr3ct!!!}";
            default:
                return "";
        }
    }

    public void retry(View view) {
        // Clear SharedPreferences
        sharedPreferences.edit().clear().apply();

        // Restart the main activity
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();
    }
}