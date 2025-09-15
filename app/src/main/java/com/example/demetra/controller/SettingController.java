package com.example.demetra.controller;

import android.content.Intent;
import android.view.View;
import android.widget.Toast;

import com.example.demetra.activity.EditProfileActivity;
import com.example.demetra.configuration.Application;
import com.example.demetra.activity.ChangePasswordActivity;
import com.example.demetra.activity.MainActivity;

public class SettingController {

    private View.OnClickListener goToChangePassword = new goToChangePassword();
    private View.OnClickListener goToEditProfile = new goToEditProfile();

    public View.OnClickListener getGoToChangePassword() {
        return goToChangePassword;
    }

    public View.OnClickListener getGoToEditProfile() {
        return goToEditProfile;
    }

    public static class goToChangePassword implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            mainActivity.startActivity(new Intent(mainActivity, ChangePasswordActivity.class));
        }
    }

    public static class goToEditProfile implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            mainActivity.startActivity(new Intent(mainActivity, EditProfileActivity.class));
        }
    }

    public static class changePassword implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            mainActivity.startActivity(new Intent(mainActivity, ChangePasswordActivity.class));
        }
    }

    /**
     * Valida le password secondo le regole:
     * - almeno 8 caratteri
     * - almeno una lettera maiuscola
     * - le due password devono coincidere
     *
     * @param newPassword password scelta dall'utente
     * @param confirmPassword password di conferma
     * @return null se è valida, altrimenti un messaggio di errore
     */
    public String validatePasswords(String newPassword, String confirmPassword) {
        if (newPassword == null || confirmPassword == null
                || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            return "Please enter both password fields";
        }

        if (newPassword.length() < 8) {
            return "Password must be at least 8 characters long";
        }

        if (!newPassword.matches(".*[A-Z].*")) {
            return "Password must contain at least one uppercase letter";
        }

        if (!newPassword.equals(confirmPassword)) {
            return "Passwords do not match";
        }

        return null; // null = no error → valid password
    }

}
