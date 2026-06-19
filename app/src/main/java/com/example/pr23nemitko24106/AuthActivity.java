package com.example.pr23nemitko24106;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import android.widget.TextView;

public class AuthActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private TextView tvSubtitle;
    private TextInputLayout tilName;
    private MaterialButton btnSubmit;
    private boolean isLoginMode = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        tabLayout = findViewById(R.id.tabLayout);
        tvSubtitle = findViewById(R.id.tvSubtitle);
        tilName = findViewById(R.id.tilName);
        btnSubmit = findViewById(R.id.btnSubmit);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                isLoginMode = tab.getPosition() == 0;
                updateAuthMode();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });

        updateAuthMode();
    }

    private void updateAuthMode() {
        if (isLoginMode) {
            tvSubtitle.setText(R.string.welcome_back);
            tilName.setVisibility(View.GONE);
            btnSubmit.setText(R.string.login_button);
        } else {
            tvSubtitle.setText(R.string.create_account);
            tilName.setVisibility(View.VISIBLE);
            btnSubmit.setText(R.string.register_button);
        }
    }
}
