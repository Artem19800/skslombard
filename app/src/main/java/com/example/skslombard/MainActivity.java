package com.example.skslombard;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private LinearLayout navHome, navQuests, navCenter, navShop, navRating;
    private TextView navHomeText, navQuestsText, navShopText, navRatingText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initNavigation();
        initClicks();
    }

    private void initNavigation() {
        navHome = findViewById(R.id.nav_home);
        navQuests = findViewById(R.id.nav_quests);
        navCenter = findViewById(R.id.nav_center);
        navShop = findViewById(R.id.nav_shop);
        navRating = findViewById(R.id.nav_rating);

        navHomeText = findViewById(R.id.nav_home_text);
        navQuestsText = findViewById(R.id.nav_quests_text);
        navShopText = findViewById(R.id.nav_shop_text);
        navRatingText = findViewById(R.id.nav_rating_text);

        View.OnClickListener navListener = v -> {
            resetNavColors();

            if (v.getId() == R.id.nav_home) {
                navHomeText.setTextColor(Color.parseColor("#EE4B2B"));
                Toast.makeText(MainActivity.this, "Главная", Toast.LENGTH_SHORT).show();
            } else if (v.getId() == R.id.nav_quests) {
                navQuestsText.setTextColor(Color.parseColor("#EE4B2B"));
                Toast.makeText(MainActivity.this, "Квесты", Toast.LENGTH_SHORT).show();
            } else if (v.getId() == R.id.nav_center) {
                Toast.makeText(MainActivity.this, "Центральное действие", Toast.LENGTH_SHORT).show();
            } else if (v.getId() == R.id.nav_shop) {
                navShopText.setTextColor(Color.parseColor("#EE4B2B"));
                Toast.makeText(MainActivity.this, "Магазин", Toast.LENGTH_SHORT).show();
            } else if (v.getId() == R.id.nav_rating) {
                navRatingText.setTextColor(Color.parseColor("#EE4B2B"));
                Toast.makeText(MainActivity.this, "Рейтинг", Toast.LENGTH_SHORT).show();
            }
        };

        navHome.setOnClickListener(navListener);
        navQuests.setOnClickListener(navListener);
        navCenter.setOnClickListener(navListener);
        navShop.setOnClickListener(navListener);
        navRating.setOnClickListener(navListener);

        navHome.performClick();
    }

    private void resetNavColors() {
        int grayColor = Color.parseColor("#757575");
        navHomeText.setTextColor(grayColor);
        navQuestsText.setTextColor(grayColor);
        navShopText.setTextColor(grayColor);
        navRatingText.setTextColor(grayColor);
    }

    private void initClicks() {
        CardView freezeCard = findViewById(R.id.freeze_card);
        if (freezeCard != null) {
            freezeCard.setOnClickListener(v ->
                    Toast.makeText(MainActivity.this, "Заморозить бонусы", Toast.LENGTH_SHORT).show());
        }

        MaterialButton inviteBtn = findViewById(R.id.invite_btn);
        if (inviteBtn != null) {
            inviteBtn.setOnClickListener(v ->
                    Toast.makeText(MainActivity.this, "Пригласить друга", Toast.LENGTH_SHORT).show());
        }
    }
}