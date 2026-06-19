package com.example.pr23nemitko24106;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.button.MaterialButton;

import java.util.Arrays;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private MaterialButton btnNext;
    private View dot1;
    private View dot2;
    private View dot3;
    private List<OnboardingItem> onboardingItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        onboardingItems = Arrays.asList(
                new OnboardingItem(
                        R.drawable.menzura,
                        getString(R.string.onboarding_title_1),
                        getString(R.string.onboarding_desc_1)
                ),
                new OnboardingItem(
                        R.drawable.notifications,
                        getString(R.string.onboarding_title_2),
                        getString(R.string.onboarding_desc_2)
                ),
                new OnboardingItem(
                        R.drawable.doctor,
                        getString(R.string.onboarding_title_3),
                        getString(R.string.onboarding_desc_3)
                )
        );

        viewPager = findViewById(R.id.viewPager);
        btnNext = findViewById(R.id.btnNext);
        TextView tvSkip = findViewById(R.id.tvSkip);
        dot1 = findViewById(R.id.dot1);
        dot2 = findViewById(R.id.dot2);
        dot3 = findViewById(R.id.dot3);

        OnboardingAdapter adapter = new OnboardingAdapter(onboardingItems);
        viewPager.setAdapter(adapter);

        tvSkip.setOnClickListener(v -> openAuthScreen());
        btnNext.setOnClickListener(v -> handleNextClick());

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateDots(position);
                updateButtonText(position);
            }
        });
    }

    private void handleNextClick() {
        int currentItem = viewPager.getCurrentItem();
        if (currentItem < onboardingItems.size() - 1) {
            viewPager.setCurrentItem(currentItem + 1, true);
        } else {
            openAuthScreen();
        }
    }

    private void openAuthScreen() {
        startActivity(new Intent(this, AuthActivity.class));
        finish();
    }

    private void updateDots(int position) {
        resetDot(dot1);
        resetDot(dot2);
        resetDot(dot3);

        View activeDot;
        switch (position) {
            case 1:
                activeDot = dot2;
                break;
            case 2:
                activeDot = dot3;
                break;
            default:
                activeDot = dot1;
                break;
        }

        activeDot.getLayoutParams().width = dpToPx(10);
        activeDot.getLayoutParams().height = dpToPx(10);
        activeDot.setBackgroundResource(R.drawable.dot_active);
        activeDot.requestLayout();
    }

    private void resetDot(View dot) {
        dot.getLayoutParams().width = dpToPx(8);
        dot.getLayoutParams().height = dpToPx(8);
        dot.setBackgroundResource(R.drawable.dot_inactive);
        dot.requestLayout();
    }

    private void updateButtonText(int position) {
        if (position == onboardingItems.size() - 1) {
            btnNext.setText(R.string.get_started);
        } else {
            btnNext.setText(R.string.next);
        }
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }
}
