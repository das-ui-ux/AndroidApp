package androidmads.example;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class GenGymPassDataActivity extends AppCompatActivity {
    EditText nameValue, addressValue, phoneValue, emailValue, tokenValue;
    Button btnGenerate;

    private static final String TAG = "MainActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gen_gympass_data);

        nameValue = findViewById(R.id.name);
        addressValue = findViewById(R.id.address);
        phoneValue = findViewById(R.id.phone);
        emailValue = findViewById(R.id.email);
        tokenValue = findViewById(R.id.token);
        btnGenerate = findViewById(R.id.btnGenerateGymPass);

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //keys in bundle correspond to the fields in the ContactsContract.class
                Intent intent = new Intent(getApplicationContext(), ProfileActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("name", nameValue.getText().toString());
                bundle.putString("address", addressValue.getText().toString());
                bundle.putString("phone", phoneValue.getText().toString());
                bundle.putString("email", emailValue.getText().toString());
                bundle.putString("token", tokenValue.getText().toString());
                intent.putExtras(bundle);
                startActivity(intent);
            }
        });

    }
}
