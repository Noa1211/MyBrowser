package com.example.mybrowser;

import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText urlInput;
    Button goButton, backButton;
    WebView myWebView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        urlInput = findViewById(R.id.urlInput);
        goButton = findViewById(R.id.goButton);
        backButton = findViewById(R.id.backButton);
        myWebView = findViewById(R.id.myWebView);

        myWebView.setWebViewClient(new WebViewClient());

        goButton.setOnClickListener(v -> {
            String url = urlInput.getText().toString().trim();

            if (!url.isEmpty()) {

                if (!url.startsWith("http://") &&
                        !url.startsWith("https://")) {
                    url = "https://" + url;
                }

                myWebView.loadUrl(url);
            }
        });

        backButton.setOnClickListener(v -> {
            if (myWebView.canGoBack()) {
                myWebView.goBack();
            }
        });
    }
}
