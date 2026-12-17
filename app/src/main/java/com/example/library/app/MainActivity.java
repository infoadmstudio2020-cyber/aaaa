package com.example.library.app;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.library.Aaaa;
import com.example.library.AaaaConfig;

/**
 * Main Activity demonstrating Aaaa usage.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize the library
        AaaaConfig config = new AaaaConfig.Builder()
            .debugEnabled(true)
            .tag("App")
            .build();

        Aaaa.getInstance().init(getApplicationContext(), config);

        TextView statusView = findViewById(R.id.tv_status);
        boolean initialized = Aaaa.getInstance().isInitialized();
        statusView.setText("Aaaa initialized: " + initialized);
    }
}
