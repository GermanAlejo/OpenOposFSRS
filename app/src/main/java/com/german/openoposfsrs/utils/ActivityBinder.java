package com.german.openoposfsrs.utils;

import android.app.Activity;
import android.content.Intent;
import android.widget.Button;
import androidx.lifecycle.LifecycleOwner;
import timber.log.Timber;

import java.io.Serializable;
import java.util.Map;
import java.util.function.Supplier;

import static android.content.Intent.FLAG_ACTIVITY_NEW_TASK;

/**
 * Class to abstract common bindings and listeners to the Activity classes
 */
public final class ActivityBinder {
    private static final String TAG = "ActivityBinder";
    private final Activity activity;
    private final LifecycleOwner lifecycleOwner;

    public ActivityBinder(Activity activity, LifecycleOwner lifecycleOwner) {
        this.activity = activity;
        this.lifecycleOwner = lifecycleOwner;
    }

    /**
     * Abstracted function to open a view from a button with an untermined number of variables passed <br>
     * uses setOnClickListener
     *
     * @param view Button to set the event on
     * @param targetClass class implementing the activity view
     * @param updater function that updates needed values in the viewModel if needed
     * @param valueMap map representing the name as key as the name to set up and the value as the actual value to put
     * @param <T> Class type of the target
     */
    public <T> void openNewViewListener(Button view, Class<T> targetClass, Runnable updater,
                                         Map<String , Supplier<Serializable>> valueMap) {
        Timber.tag(TAG).i("Loading new view to: %s", targetClass.getName());
        view.setOnClickListener(v -> {
            if(updater != null) {
                updater.run();
            }

            Intent intent = new Intent(activity.getApplicationContext(), targetClass);
            intent.addFlags(FLAG_ACTIVITY_NEW_TASK);
            if(valueMap != null && !valueMap.isEmpty()) {
                valueMap.forEach((name, serializableSupplier) ->
                        intent.putExtra(name, serializableSupplier.get()));

            }
            activity.getApplicationContext().startActivity(intent);
        });
    }
}
