package com.german.openoposfsrs.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.EdgeToEdge;
import androidx.annotation.LayoutRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.german.openoposfsrs.utils.LocaleHelper;
import timber.log.Timber;

import java.util.Locale;

public class BaseActivity extends AppCompatActivity {
    private static final String TAG = "BaseActivity";

    @Override
    protected void attachBaseContext(Context newBase) {
        // Read saved language (e.g. from SharedPreferences)
        String lang = newBase.getSharedPreferences("prefs", MODE_PRIVATE)
                .getString("language", Locale.getDefault().getLanguage());
        super.attachBaseContext(LocaleHelper.setLocale(newBase, lang));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        EdgeToEdge.enable(this);
        super.onCreate(savedInstanceState);
    }

    @Override
    public void setContentView(@LayoutRes int layoutResID) {
        super.setContentView(layoutResID);
        applyInsets();
    }

    @Override
    public void setContentView(View view) {
        super.setContentView(view);
        applyInsets();
    }

    /**
     * Method to apply by java code some insets and ensure the app window margins
     */
    private void applyInsets() {
        Timber.tag(TAG).i("Appying insets from base activity");
        View content = findViewById(android.R.id.content);
        View root = ((ViewGroup) content).getChildAt(0);   // your layout's root

        // Read your own XML padding ONCE
        final int pl = root.getPaddingLeft(), pt = root.getPaddingTop();
        final int pr = root.getPaddingRight(), pb = root.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                            | WindowInsetsCompat.Type.displayCutout()
                            | WindowInsetsCompat.Type.ime());          // keyboard
            v.setPadding(pl + bars.left, pt + bars.top, pr + bars.right, pb + bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }
}
