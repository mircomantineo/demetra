package com.example.demetra.controller;

import static android.content.Context.MODE_PRIVATE;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;

import com.example.demetra.ApiService;
import com.example.demetra.Application;
import com.example.demetra.CallUtil;
import com.example.demetra.R;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.request.RegistrationRequest;
import com.example.demetra.response.RegistrationResponse;
import com.example.demetra.ResponseHandler;
import com.example.demetra.activity.LoginActivity;
import com.example.demetra.activity.RegistrationActivity;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.request.LoginRequest;
import com.example.demetra.response.LoginResponse;
import com.example.demetra.view.RegistrationView;
import com.example.demetra.view.LoginView;

import retrofit2.Call;

public class AuthenticationController {

    private View.OnClickListener loginAction = new LoginAction();

    private View.OnClickListener goToRegistrationAction = new GoToRegistrationAction();

    private View.OnClickListener RegistrationAction = new RegistrationAction();


    public View.OnClickListener getLoginAction() {
        return loginAction;
    }

    public View.OnClickListener getGoToRegistrationAction() {
        return goToRegistrationAction;
    }

    public View.OnClickListener getRegistrationAction() {
        return RegistrationAction;
    }

    private static class LoginAction implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            LoginActivity loginActivity = (LoginActivity) Application.getInstance().getCurrentActivity();
            LoginView loginView = loginActivity.getVistaLogin();
            String email = ((EditText) (loginActivity.findViewById(R.id.editTextEmailAddress))).getText().toString();
            String password = ((EditText) (loginActivity.findViewById(R.id.editTextPassword))).getText().toString();

            ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
            // Effettua la chiamata REST
            Call<LoginResponse> call = apiService.loginUser(new LoginRequest(email, password));
            CallUtil.startCall(call, new ResponseHandler<LoginResponse>() {
                @Override
                public void onSuccess(LoginResponse response) {
                    // SALVA LO STATO DEL LOGIN
                    SharedPreferences prefs = loginActivity.getSharedPreferences("UserPrefs", MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();
                    editor.putString("username", response.getName());  // Sostituisci con il nome effettivo
                    editor.putBoolean("isLoggedIn", true);  // Salva lo stato di login
                    editor.apply();
//                    new AlertDialog.Builder(Application.getInstance().getCurrentActivity())
//                            .setTitle("LOGGATO")
//                            .setMessage(response.getMessage())  // Messaggio di errore
//                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
//                                @Override
//                                public void onClick(DialogInterface dialog, int which) {
//                                    dialog.dismiss();
//                                }
//                            })
//                            .setCancelable(false)
//                            .show();
                    LoginActivity loginActivity = (LoginActivity) Application.getInstance().getCurrentActivity();
                    loginActivity.startActivity(new Intent(loginActivity, MainActivity.class));


                }

                public void onError(Exception e) {
                    // Errore: mostrare un popup con il messaggio di errore
                    new AlertDialog.Builder(Application.getInstance().getCurrentActivity())
                            .setTitle("Errore")
                            .setMessage(e.getMessage())  // Messaggio di errore
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            })
                            .setCancelable(false)
                            .show();
                }

                @Override
                public void onFailure(Throwable t) {
                    // Gestire un altro tipo di errore (ad esempio, connessione fallita)
                    new AlertDialog.Builder(Application.getInstance().getCurrentActivity())
                            .setTitle("Errore")
                            .setMessage(t.getMessage())  // Messaggio di errore
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            })
                            .setCancelable(false)
                            .show();
                }
            });
        }
    }

    private static class GoToRegistrationAction implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            LoginActivity loginActivity = (LoginActivity) Application.getInstance().getCurrentActivity();
            loginActivity.startActivity(new Intent(loginActivity, RegistrationActivity.class));

        }
    }

    private static class RegistrationAction implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            RegistrationActivity registrationActivity = (RegistrationActivity) Application.getInstance().getCurrentActivity();
            RegistrationView registrationView = registrationActivity.getRegistrationView();
            String name = ((EditText) (registrationActivity.findViewById(R.id.nameField))).getText().toString();
            String surname = ((EditText) (registrationActivity.findViewById(R.id.surnameField))).getText().toString();
            String email = ((EditText) (registrationActivity.findViewById(R.id.emailField))).getText().toString();
            String address = ((EditText) (registrationActivity.findViewById(R.id.addressField))).getText().toString();
            String password = ((EditText) (registrationActivity.findViewById(R.id.passwordField))).getText().toString();
            String location = "POINT(12.34 56.78)";
            Spinner spinner = registrationActivity.findViewById(R.id.profileSpinner);
            String profilo=  (String) spinner.getSelectedItem();
            int profileId = registrationView.getProfileMap().get(profilo);



            ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
            // Effettua la chiamata REST
            Call<RegistrationResponse> call = apiService.registerUser(new RegistrationRequest(name, surname, email, password, address, location, profileId));
            CallUtil.startCall(call, new ResponseHandler<RegistrationResponse>() {
                @Override
                public void onSuccess(RegistrationResponse response) {
                    new AlertDialog.Builder(Application.getInstance().getCurrentActivity())  // Usa il context qui
                            .setTitle("Successo")
                            .setMessage(response.getMessage())
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    RegistrationActivity registrationActivity = (RegistrationActivity) Application.getInstance().getCurrentActivity();
                                    registrationActivity.startActivity(new Intent(registrationActivity, LoginActivity.class));
                                }
                            })
                            .show();
                }

                @Override
                public void onError(Exception e) {
                    // Errore: mostrare un popup con il messaggio di errore
                    new AlertDialog.Builder(Application.getInstance().getCurrentActivity())
                            .setTitle("Errore")
                            .setMessage(e.getMessage())  // Messaggio di errore
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            })
                            .setCancelable(false)
                            .show();
                }

                @Override
                public void onFailure(Throwable t) {
                    // Gestire un altro tipo di errore (ad esempio, connessione fallita)
                    new AlertDialog.Builder(Application.getInstance().getCurrentActivity())
                            .setTitle("Errore")
                            .setMessage(t.getMessage())  // Messaggio di errore
                            .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            })
                            .setCancelable(false)
                            .show();
                }
            });
        }
    }
}