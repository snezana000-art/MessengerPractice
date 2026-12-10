package com.example.user;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignActivity extends AppCompatActivity {

    private EditText LoginTextView, PasswordTextView;

    private static final String APP_PREFERENCES = "settings";
    private static final String LOGIN_KEY = "login";
    private static final String PASSWORD_KEY = "password";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign);
        Init();
        CheckSignInInfo();
    }

    private void Init() {
        LoginTextView    = findViewById(R.id.LoginTextView);
        PasswordTextView = findViewById(R.id.PasswordTextView);
    }

    private void CheckSignInInfo() {
        SharedPreferences sp = getSharedPreferences(APP_PREFERENCES, Context.MODE_PRIVATE);
        String login = sp.getString(LOGIN_KEY, "");
        String password = sp.getString(PASSWORD_KEY, "");

        LoginTextView.setText(login);
        PasswordTextView.setText(password);

        if (!login.isEmpty() && !password.isEmpty()) {
            SignIn();
        }
    }

    /** Обработчик нажатия на кнопку в XML */
    public void SignIn(View view) {
        SignIn();
    }

    /** Основной метод входа */
    public void SignIn() {
        // ВОТ ЗДЕСЬ МЫ ИСПОЛЬЗУЕМ НАШ НОВЫЙ МЕТОД ПРОВЕРКИ С АНИМАЦИЕЙ
        if (EditTextNoNullWithAnimation(LoginTextView) && EditTextNoNullWithAnimation(PasswordTextView)) {

            // Если оба поля не пустые — идем дальше
            final String login = LoginTextView.getText().toString().trim();
            final String password = PasswordTextView.getText().toString().trim();

            FirebaseDatabase database = FirebaseDatabase.getInstance();
            DatabaseReference myRef = database.getReference(UserStaticInfo.USERS_SIGN_IN_INFO);

            myRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    Object value = dataSnapshot.child(login).child(UserStaticInfo.PASSWORD).getValue();

                    if (value != null) {
                        if (value.toString().equals(password)) {
                            DataSnapshot profileIdSnapshot = dataSnapshot.child(login).child(UserStaticInfo.PROFILE_ID);
                            if (profileIdSnapshot.exists()) {
                                String profileId = profileIdSnapshot.getValue().toString();
                                goNext(profileId, login, password);
                            } else {
                                Toast.makeText(SignActivity.this, "Ошибка: profileId не найден", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            CantSignIn();
                        }
                    } else {
                        CantSignIn();
                    }
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    Toast.makeText(SignActivity.this, "Ошибка подключения к БД", Toast.LENGTH_SHORT).show();
                }
            });

        } else {
            // Если хотя бы одно поле пустое, показываем сообщение
            Toast.makeText(this, "Не все поля заполнены!", Toast.LENGTH_SHORT).show();
        }
    }

    private void goNext(String profileId, String login, String password) {
        SaveUser(getSharedPreferences(APP_PREFERENCES, Context.MODE_PRIVATE), login, password);
        UserStaticInfo.profileId = profileId;
        Toast.makeText(this, "Успешный вход!", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(this, LoadedUserDataActivity.class);
        startActivity(intent);
        finish();
    }

    private void SaveUser(SharedPreferences sp, String login, String password) {
        SharedPreferences.Editor editor = sp.edit();
        editor.putString(LOGIN_KEY, login);
        editor.putString(PASSWORD_KEY, password);
        editor.apply();
    }

    private void CantSignIn() {
        Toast.makeText(this, "Неверный логин или пароль", Toast.LENGTH_SHORT).show();
    }

    // =========================================================================
    // ВОТ ОН, ВАШ МЕТОД. ВСТАВЛЯЕТСЯ В САМЫЙ НИЗ КЛАССА.
    // =========================================================================

    /** Проверяет, не пустое ли поле. Если пустое — трясет его и возвращает false */
    private boolean EditTextNoNullWithAnimation(EditText editText) {
        if (editText.getText().toString().trim().isEmpty()) {
            // Загружаем анимацию из res/anim/shake.xml
            Animation shake = AnimationUtils.loadAnimation(this, R.anim.shake);
            editText.startAnimation(shake);
            return false;
        }
        return true;
    }
}