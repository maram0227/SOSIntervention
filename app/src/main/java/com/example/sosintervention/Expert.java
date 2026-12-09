package com.example.sosintervention;

// صنف يمثل العامل أو الخبير
public class Expert {

    // اسم الخبير
    private String nom;
    // الاختصاص
    private String specialite;
    // سعر الساعة بالدينار التونسي
    private double tarifHoraire;
    // رقم الهاتف
    private String telephone;
    // البريد الإلكتروني
    private String email;
    // خط العرض
    private double latitude;
    // خط الطول
    private double longitude;
    // هل الخبير متاح ؟
    private boolean estDisponible;
    // رقم الصورة في مجلد drawable
    private int iconeResId;

    // المنشئ
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email, double latitude,
                  double longitude, boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // دوال الحصول على القيم
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
    public double getTarifHoraire() { return tarifHoraire; }
    public String getTelephone() { return telephone; }
    public String getEmail() { return email; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public boolean isEstDisponible() { return estDisponible; }
    public int getIconeResId() { return iconeResId; }
}