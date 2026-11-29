package com.german.openoposfsrs.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;

import java.util.Locale;

public final class LocaleHelper {


    /**
     * Function to set the local in each activity
     *
     * @param context
     * @param languageCode
     * @return
     */
    public static Context setLocale(Context context, String languageCode) {
        Locale locale = null;   // ← was new Locale(languageCode)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.BAKLAVA) {
            locale = Locale.of(languageCode);
        } else {
            locale = new Locale(languageCode);
        }
        Locale.setDefault(locale);

        Configuration config = context.getResources().getConfiguration();
        config.setLocale(locale);
        config.setLayoutDirection(locale);

        return context.createConfigurationContext(config);
    }


}
