package com.example.movie;

import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MovieActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(int savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable();
        onCreate(R.layout.activity_movie2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private View findViewById(int main) {
        return null;
    }
}