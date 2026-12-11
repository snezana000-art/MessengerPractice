package com.example.user;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private RecyclerView recyclerView;
    private ChatAdapter adapter;
    private List<Message> messageList = new ArrayList<>();
    private EditText messageEditText;
    private DatabaseReference chatReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        recyclerView = findViewById(R.id.recyclerView);
        messageEditText = findViewById(R.id.messageEditText);
        ImageButton attachButton = findViewById(R.id.attachButton);
        Button sendButton = findViewById(R.id.sendButton);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ChatAdapter(this, messageList);
        recyclerView.setAdapter(adapter);

        chatReference = FirebaseDatabase.getInstance().getReference("Chats").child("test_chat_id");
        chatReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                messageList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Message message = data.getValue(Message.class);
                    if (message != null) messageList.add(message);
                }
                adapter.notifyDataSetChanged();
                if (!messageList.isEmpty()) recyclerView.scrollToPosition(messageList.size() - 1);
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        attachButton.setOnClickListener(v -> openGallery());
        sendButton.setOnClickListener(v -> sendTextMessage());
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            processImageAndSend(data.getData());
        }
    }

    private void processImageAndSend(Uri imageUri) {
        try {
            InputStream inputStream = getContentResolver().openInputStream(imageUri);
            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
            Bitmap scaledBitmap = Bitmap.createScaledBitmap(bitmap, 400, 400, true);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            scaledBitmap.compress(Bitmap.CompressFormat.JPEG, 50, outputStream); // Качество 50%

            byte[] bytes = outputStream.toByteArray();
            String base64Image = Base64.encodeToString(bytes, Base64.DEFAULT);

            sendMessageToDatabase("image", base64Image);
            Toast.makeText(this, "Фото отправлено!", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Ошибка при обработке фото: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void sendMessageToDatabase(String type, String content) {
        String messageId = chatReference.push().getKey();
        Message message = new Message("myUserId", type, content, System.currentTimeMillis());
        if (messageId != null) {
            chatReference.child(messageId).setValue(message);
        }
    }

    private void sendTextMessage() {
        String text = messageEditText.getText().toString().trim();
        if (!text.isEmpty()) {
            sendMessageToDatabase("text", text);
            messageEditText.setText("");
        }
    }
}