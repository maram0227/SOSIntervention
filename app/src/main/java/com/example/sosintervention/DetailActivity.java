package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// شاشة بطاقة التدخل: تعرض ملف الخبير كاملا
public class DetailActivity extends AppCompatActivity {

    // التوقيع في نهاية الرسالة
    private static final String SIGNATURE = "Maram Fridhi";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // استرجاع البيانات المرسلة من MainActivity
        Intent intent = getIntent();
        String nom = intent.getStringExtra(MainActivity.KEY_NOM);
        String specialite = intent.getStringExtra(MainActivity.KEY_SPECIALITE);
        double tarif = intent.getDoubleExtra(MainActivity.KEY_TARIF, 0);
        String tel = intent.getStringExtra(MainActivity.KEY_TEL);
        String email = intent.getStringExtra(MainActivity.KEY_EMAIL);
        double lat = intent.getDoubleExtra(MainActivity.KEY_LAT, 0);
        double lng = intent.getDoubleExtra(MainActivity.KEY_LNG, 0);
        boolean dispo = intent.getBooleanExtra(MainActivity.KEY_DISPO, false);
        int icone = intent.getIntExtra(MainActivity.KEY_ICONE, 0);
        int position = intent.getIntExtra(MainActivity.KEY_POSITION, 0);
        int total = intent.getIntExtra(MainActivity.KEY_TOTAL, 0);

        // ربط عناصر الواجهة
        TextView textRang = findViewById(R.id.textRang);
        ImageView imageDetail = findViewById(R.id.imageDetail);
        TextView textNom = findViewById(R.id.textNomDetail);
        TextView textSpecialite = findViewById(R.id.textSpecialiteDetail);
        TextView textTarif = findViewById(R.id.textTarifDetail);
        TextView textDispo = findViewById(R.id.textDispoDetail);
        TextView textTel = findViewById(R.id.textTelDetail);
        TextView textEmail = findViewById(R.id.textEmailDetail);
        TextView textGps = findViewById(R.id.textGpsDetail);

        // عرض المعلومات
        textRang.setText("Intervenant n°" + position + " sur " + total);
        imageDetail.setImageResource(icone);
        textNom.setText(nom);
        textSpecialite.setText(specialite);
        textTarif.setText("Tarif : " + tarif + " DT/h");
        textDispo.setText(dispo ? "Disponible" : "Indisponible");
        textTel.setText("Tél : " + tel);
        textEmail.setText("Email : " + email);
        textGps.setText("GPS : " + lat + ", " + lng);

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // زر الاتصال
        btnAppeler.setOnClickListener(v -> {

            Intent appel = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + tel));
            lancerIntent(appel, "Aucune application d'appel disponible");
        });

        // زر تحديد الموقع
        btnLocaliser.setOnClickListener(v -> {
            Uri geo = Uri.parse("geo:" + lat + "," + lng + "?q=" + lat + "," + lng + "(" + Uri.encode(nom) + ")");
            Intent carte = new Intent(Intent.ACTION_VIEW, geo);
            lancerIntent(carte, "Aucune application de cartographie disponible");
        });

        // زر طلب عرض سعر
        btnDevis.setOnClickListener(v -> {
            Intent mail = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            mail.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            mail.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + nom + ",\n\n"
                            + "Je souhaiterais obtenir un devis pour une intervention de type : "
                            + specialite + ".\n\n"
                            + "Cordialement,\n" + SIGNATURE);
            lancerIntent(mail, "Aucune application de messagerie disponible");
        });
    }

    // التحقق من وجود تطبيق مناسب قبل startActivity
    private void lancerIntent(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}