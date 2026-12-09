package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

// المحول الذي يعرض كل خبير في سطر من القائمة
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // المنشئ: نمرر السياق وقائمة الخبراء
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        // إذا لم يكن السطر موجودا نقوم بإنشائه من ملف item_expert.xml
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // الخبير الموجود في هذا الموضع
        Expert expert = getItem(position);

        // ربط عناصر التصميم
        ImageView imageIcone = convertView.findViewById(R.id.imageIcone);
        TextView textNom = convertView.findViewById(R.id.textNom);
        TextView textSpecialite = convertView.findViewById(R.id.textSpecialite);
        TextView textTarif = convertView.findViewById(R.id.textTarif);
        View pastille = convertView.findViewById(R.id.pastille);

        // عرض المعلومات
        imageIcone.setImageResource(expert.getIconeResId());
        textNom.setText(expert.getNom());
        textSpecialite.setText(expert.getSpecialite());

        // كتابة السعر، مثلا 45 DT/h
        double tarif = expert.getTarifHoraire();
        if (tarif == Math.floor(tarif)) {
            textTarif.setText((int) tarif + " DT/h");
        } else {
            textTarif.setText(tarif + " DT/h");
        }

        // النقطة: خضراء إذا كان متاحا وحمراء إذا لم يكن
        if (expert.isEstDisponible()) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // القاعدة: غير متاح وسعره أكبر تماما من 50 دينارا
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            // خلفية رمادية فاتحة
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));
            // السعر بالأحمر ومشطوب
            textTarif.setTextColor(Color.RED);
            textTarif.setPaintFlags(textTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // الحالة العادية: نعيد الأسلوب الافتراضي (مهم لأن الأسطر يعاد استعمالها)
            convertView.setBackgroundColor(Color.TRANSPARENT);
            textTarif.setTextColor(textSpecialite.getCurrentTextColor());
            textTarif.setPaintFlags(textTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}