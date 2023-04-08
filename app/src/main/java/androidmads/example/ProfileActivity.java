package androidmads.example;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import androidmads.library.qrgenearator.QRGContents;
import androidmads.library.qrgenearator.QRGEncoder;

public class ProfileActivity extends AppCompatActivity {

    ImageView imageQR;
    Bitmap bitmap;

    private static final String TAG = "ProfileActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        imageQR = findViewById(R.id.imageQrCode);

        final Bundle bundle = getIntent().getExtras();

        //setting the data as null and bundle of data from the previous activity because of the type of the QR
        QRGEncoder qrgEncoder = new QRGEncoder(null, bundle, QRGContents.Type.TEXT, 500);
        try {
            // Getting QR-Code as Bitmap
            bitmap = qrgEncoder.getBitmap();
            // Setting Bitmap to ImageView
            System.out.println(bitmap);
            imageQR.setImageBitmap(bitmap);
        } catch (Exception e) {
            Log.v(TAG, e.toString());
        }
    }

    public void QrCodeActivity(View view){
        Intent intent = new Intent(ProfileActivity.this, QrCodeMainActivity.class);
        startActivity(intent);
    }
    public void GenGymPassActivity(View view){
        Intent intent = new Intent(ProfileActivity.this, GenGymPassDataActivity.class);
        startActivity(intent);
    }


}
