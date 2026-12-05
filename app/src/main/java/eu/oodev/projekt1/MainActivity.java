package eu.oodev.projekt1;

import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;

public class MainActivity extends AppCompatActivity {

    private final String[] teksty = {"Witaj w aplikacji", "Android Studio", "Personalizator tekstu", "Java jest super"};
    private final int[] kolory = {Color.RED, Color.BLUE, Color.parseColor("#2E7D32"), Color.MAGENTA, Color.parseColor("#EF6C00")};
    private final int[] tla = {R.drawable.tlo1, R.drawable.tlo2, R.drawable.tlo3};

    private int indeksTekstu = 0;
    private int indeksKoloru = 0;
    private static int indeksTla = 0;

    private TextView tvText;
    private TextView tvOpacity;
    private LinearLayout rootLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rootLayout = findViewById(R.id.rootLayout);
        tvText = findViewById(R.id.tvText);
        tvOpacity = findViewById(R.id.tvOpacity);
        Button btnChangeText = findViewById(R.id.btnChangeText);
        Button btnChangeColor = findViewById(R.id.btnChangeColor);
        Button btnChangeBg = findViewById(R.id.btnChangeBg);
        SwitchCompat switchNight = findViewById(R.id.switchNight);
        SeekBar seekOpacity = findViewById(R.id.seekOpacity);

        rootLayout.setBackgroundResource(tla[indeksTla]);

        int tryb = getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
        switchNight.setChecked(tryb == Configuration.UI_MODE_NIGHT_YES);

        btnChangeText.setOnClickListener(v -> {
            indeksTekstu = (indeksTekstu + 1) % teksty.length;
            tvText.setText(teksty[indeksTekstu]);
        });

        btnChangeColor.setOnClickListener(v -> {
            tvText.setTextColor(kolory[indeksKoloru]);
            indeksKoloru = (indeksKoloru + 1) % kolory.length;
        });

        btnChangeBg.setOnClickListener(v -> {
            indeksTla = (indeksTla + 1) % tla.length;
            rootLayout.setBackgroundResource(tla[indeksTla]);
        });

        switchNight.setOnCheckedChangeListener((buttonView, isChecked) ->
                AppCompatDelegate.setDefaultNightMode(
                        isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO));

        seekOpacity.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvText.setAlpha(progress / 100f);
                tvOpacity.setText("Przezroczystość tekstu: " + progress + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }
}
