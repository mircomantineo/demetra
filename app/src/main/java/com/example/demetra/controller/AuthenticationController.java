package com.example.demetra.controller;

import android.content.Intent;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;

import com.example.demetra.ApiService;
import com.example.demetra.Application;
import com.example.demetra.CallUtil;
import com.example.demetra.R;
import com.example.demetra.request.RegistrationRequest;
import com.example.demetra.response.RegistrationResponse;
import com.example.demetra.ResponseHandler;
import com.example.demetra.activity.MainActivity;
import com.example.demetra.activity.RegistrationActivity;
import com.example.demetra.configuration.RetrofitClient;
import com.example.demetra.request.LoginRequest;
import com.example.demetra.response.LoginResponse;
import com.example.demetra.vista.RegistrationView;
import com.example.demetra.vista.LoginView;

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
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            LoginView loginView = mainActivity.getVistaLogin();
            String email = ((EditText) (mainActivity.findViewById(R.id.editTextEmailAddress))).getText().toString();
            String password = ((EditText) (mainActivity.findViewById(R.id.editTextPassword))).getText().toString();

            ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
            // Effettua la chiamata REST
            Call<LoginResponse> call = apiService.loginUser(new LoginRequest(email, password));
            CallUtil.startCall(call, new ResponseHandler<LoginResponse>() {
                @Override
                public void onSuccess(LoginResponse response) {
                    System.out.println(response.getMessage());
                }

                @Override
                public void onError(Exception e) {

                }

                @Override
                public void onFailure(Throwable t) {

                }
            });
        }
    }

    private static class GoToRegistrationAction implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            MainActivity mainActivity = (MainActivity) Application.getInstance().getCurrentActivity();
            mainActivity.startActivity(new Intent(mainActivity, RegistrationActivity.class));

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
            String location = "";
            Spinner spinner = registrationActivity.findViewById(R.id.profileSpinner);
            String profilo=  (String) spinner.getSelectedItem();
            int profileId = registrationView.getProfileMap().get(profilo);



            ApiService apiService = RetrofitClient.getClient().create(ApiService.class);
            // Effettua la chiamata REST
            Call<RegistrationResponse> call = apiService.registerUser(new RegistrationRequest(name, surname, email, password, address, location, profileId));
            CallUtil.startCall(call, new ResponseHandler<RegistrationResponse>() {
                @Override
                public void onSuccess(RegistrationResponse response) {
                    System.out.println(response.getMessage());
                }

                @Override
                public void onError(Exception e) {

                }

                @Override
                public void onFailure(Throwable t) {

                }
            });
        }
    }
}