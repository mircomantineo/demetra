package com.example.demetra.controller;

import android.content.Intent;
import android.view.View;
import android.widget.Toast;

import com.example.demetra.Application;
import com.example.demetra.activity.ChangePasswordActivity;
import com.example.demetra.activity.LoginActivity;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.activity.RegistrationActivity;

public class SettingController {

    private View.OnClickListener changePassword = new changePassword();
    private View.OnClickListener editProfile = new editProfile();

    public View.OnClickListener getChangePassword() {
        return changePassword;
    }

    public View.OnClickListener getEditProfile() {
        return editProfile;
    }

    public static class changePassword implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            mainActivity.startActivity(new Intent(mainActivity, ChangePasswordActivity.class));
        }
    }

    public static class editProfile implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            Toast.makeText(mainActivity, "CardView 1 clicked!", Toast.LENGTH_SHORT).show();
        }
    }
}
