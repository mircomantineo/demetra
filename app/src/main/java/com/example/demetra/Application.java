package com.example.demetra;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.demetra.controller.AuthenticationController;
import com.example.demetra.controller.CropsController;
import com.example.demetra.controller.SettingController;

/**
 * Classe che si occupa di gestire le configurazioni dell'applicazione.
 * In particolare gestisce le activity tramite l'activity manager.
 */
public class Application extends android.app.Application {

    public static final String TAG = Application.class.getSimpleName();

    private static Application singleton = new Application();

    public static Application getInstance() {
        return singleton;
    }

    /**
     * Assegna il contesto globale dell'applicazione a una variabile singleton
     */
    public void onCreate(){
        super.onCreate();
        singleton = (Application) getApplicationContext();
        singleton.registerActivityLifecycleCallbacks(new ActivityManager());
    }

    Activity currentActivity = null;

    public Activity getCurrentActivity() {
        return currentActivity;
    }

    public void setCurrentActivity(Activity activity) {
        this.currentActivity = activity;
    }

    AuthenticationController authenticationController = new AuthenticationController();
    SettingController settingController = new SettingController();
    CropsController cropsController = new CropsController();
    public AuthenticationController getAuthenticationController() {
        return authenticationController;
    }

    public SettingController getSettingController() {
        return settingController;
    }

    public CropsController getCropsController() {
        return cropsController;
    }

    private class ActivityManager implements ActivityLifecycleCallbacks {
        @Override
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Log.i(TAG, "onActivityCreated: " + activity);
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            Log.i(TAG, "onActivityDestroyed: " + activity);
        }

        @Override
        public void onActivityStarted(Activity activity) {
            Log.d(TAG, "onActivityStarted: " + activity);
        }

        @Override
        public void onActivityResumed(Activity activity) {
            Log.d(TAG, "currentActivity initialized: " + activity);
            currentActivity = activity;
        }

        @Override
        public void onActivityPaused(Activity activity) {
            Log.d(TAG, "onActivityPaused: " + activity);
        }

        @Override
        public void onActivityStopped(Activity activity) {
            if (currentActivity == activity) {
                Log.d(TAG, "currentActivity stopped: " + activity);
                currentActivity = null;
            }
        }

        @Override
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Log.d(TAG, "onActivitySaveInstanceState: " + activity);
        }
      
    }

}
