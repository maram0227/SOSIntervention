package com.example.sosintervention;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// الشاشة الرئيسية للتطبيق (دليل الخبراء)
public class MainActivity extends AppCompatActivity {

    // القائمة الكاملة لجميع الخبراء (لا تتغير أبدا)
    private ArrayList<Expert> listeExperts;
    // القائمة التي يتم عرضها حاليا (تتغير حسب الفلتر)
    private ArrayList<Expert> listeAffichee;
    // المحول (ننشئه مرة واحدة فقط)
    private ExpertAdapter adapter;

    private CheckBox checkDisponibles;
    private ListView listViewExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط عناصر الواجهة
        checkDisponibles = findViewById(R.id.checkDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // تحميل قائمة الخبراء عند بدء التطبيق
        listeExperts = chargerExperts();

        // في البداية نعرض كل الخبراء
        listeAffichee = new ArrayList<>(listeExperts);

        // إنشاء المحول مرة واحدة فقط وربطه بالقائمة
        adapter = new ExpertAdapter(this, listeAffichee);
        listViewExperts.setAdapter(adapter);

        // عند تفعيل أو إلغاء الفلتر نحدث المحول الموجود دون إنشاء محول جديد
        checkDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> filtrerListe(isChecked));
    }

    // دالة التصفية: تحدث المحول الموجود
    private void filtrerListe(boolean seulementDisponibles) {
        // نبني القائمة الجديدة من القائمة الكاملة
        ArrayList<Expert> resultat = new ArrayList<>();
        for (Expert e : listeExperts) {
            if (!seulementDisponibles || e.isEstDisponible()) {
                resultat.add(e);
            }
        }
        // نفرغ المحول ونضيف النتيجة (التحديث يتم تلقائيا)
        adapter.clear();
        adapter.addAll(resultat);
    }

    // دالة تقوم بتحميل 12 خبيرا في الذاكرة
    private ArrayList<Expert> chargerExperts() {
        ArrayList<Expert> liste = new ArrayList<>();

        liste.add(new Expert("Ahmed Ben Salah", "Plombier", 45, "+21671000001", "ahmed.bensalah@sos.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        liste.add(new Expert("Sami Trabelsi", "Serrurier", 60, "+21671000002", "sami.trabelsi@sos.tn", 36.8190, 10.1658, false, R.drawable.ic_serrurier));
        liste.add(new Expert("Mohamed Gharbi", "Électricien", 55, "+21671000003", "mohamed.gharbi@sos.tn", 36.8442, 10.1950, true, R.drawable.ic_electricien));
        liste.add(new Expert("Karim Jlassi", "Réparateur Telecom", 40, "+21671000004", "karim.jlassi@sos.tn", 36.7948, 10.1432, true, R.drawable.ic_telecom));
        liste.add(new Expert("Leila Mansouri", "Réparateur machine à café", 35, "+21671000005", "leila.mansouri@sos.tn", 36.8320, 10.2210, false, R.drawable.ic_cafe));
        liste.add(new Expert("Youssef Ayari", "Plombier", 70, "+21671000006", "youssef.ayari@sos.tn", 36.8601, 10.1893, false, R.drawable.ic_plombier));
        liste.add(new Expert("Walid Hamdi", "Serrurier", 50, "+21671000007", "walid.hamdi@sos.tn", 36.8050, 10.1700, false, R.drawable.ic_serrurier));
        liste.add(new Expert("Hichem Bouazizi", "Électricien", 48, "+21671000008", "hichem.bouazizi@sos.tn", 36.8118, 10.0863, true, R.drawable.ic_electricien));
        liste.add(new Expert("Sonia Khelifi", "Réparateur Telecom", 65, "+21671000009", "sonia.khelifi@sos.tn", 36.8530, 10.3080, false, R.drawable.ic_telecom));
        liste.add(new Expert("Nizar Cherif", "Réparateur machine à café", 42, "+21671000010", "nizar.cherif@sos.tn", 36.7650, 10.2310, true, R.drawable.ic_cafe));
        liste.add(new Expert("Rania Dridi", "Plombier", 52, "+21671000011", "rania.dridi@sos.tn", 36.8780, 10.3250, true, R.drawable.ic_plombier));
        liste.add(new Expert("Fares Mejri", "Électricien", 58, "+21671000012", "fares.mejri@sos.tn", 36.8240, 10.1100, false, R.drawable.ic_electricien));

        return liste;
    }
}