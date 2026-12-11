package com.example.user;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class UserActivity extends AppCompatActivity {

    private EditText NameTextView, StateTextView, AgeTextView;
    private User activeUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        // Получаем позицию из Intent
        int position = getIntent().getIntExtra("position", 0);
        activeUser = UserStaticInfo.users.get(position);

        Init();
        setUserInfo();
    }

    private void Init() {
        NameTextView  = findViewById(R.id.NameTextView);
        StateTextView = findViewById(R.id.StateTextView);
        AgeTextView   = findViewById(R.id.AgeTextView);
    }

    private void setUserInfo() {
        NameTextView.setText(activeUser.getName());
        StateTextView.setText(activeUser.getState());
        AgeTextView.setText(String.valueOf(activeUser.getAge()));
    }

    public void Save(View view) {
        activeUser.setName(NameTextView.getText().toString());
        activeUser.setState(StateTextView.getText().toString());

        String ageStr = AgeTextView.getText().toString().trim();
        if (!ageStr.isEmpty()) {
            activeUser.setAge(Integer.parseInt(ageStr));
        }

        MainActivity.UpdateList();
        finish();
    }

    public void Back(View view) {
        finish();
    }
}