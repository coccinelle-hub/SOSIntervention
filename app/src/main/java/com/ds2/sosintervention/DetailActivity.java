package com.ds2.sosintervention;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

// El activité thenya: t'affichi les détails mta3 l'expert w fiha 3 boutons
public class DetailActivity extends AppCompatActivity {

    private TextView tvRang, tvNom, tvSpec, tvTarif, tvDispo, tvTel, tvEmail, tvGps;
    private ImageView imgIcone;

    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;
    private boolean estDisponible;
    private int iconeResId, pos, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Nربطou les éléments mta3 l'interface bel variables
        tvRang = (TextView) findViewById(R.id.tvRang);
        imgIcone = (ImageView) findViewById(R.id.imgDetailIcone);
        tvNom = (TextView) findViewById(R.id.tvDetailNom);
        tvSpec = (TextView) findViewById(R.id.tvDetailSpecialite);
        tvTarif = (TextView) findViewById(R.id.tvDetailTarif);
        tvDispo = (TextView) findViewById(R.id.tvDetailDispo);
        tvTel = (TextView) findViewById(R.id.tvDetailTel);
        tvEmail = (TextView) findViewById(R.id.tvDetailEmail);
        tvGps = (TextView) findViewById(R.id.tvDetailGps);

        // Nرجعou les informations elli ba3athhom l'activité loula
        Intent j = getIntent();
        nom = j.getStringExtra(MainActivity.CLE_NOM);
        specialite = j.getStringExtra(MainActivity.CLE_SPEC);
        tarif = j.getDoubleExtra(MainActivity.CLE_TARIF, 0);
        telephone = j.getStringExtra(MainActivity.CLE_TEL);
        email = j.getStringExtra(MainActivity.CLE_EMAIL);
        latitude = j.getDoubleExtra(MainActivity.CLE_LAT, 0);
        longitude = j.getDoubleExtra(MainActivity.CLE_LON, 0);
        estDisponible = j.getBooleanExtra(MainActivity.CLE_DISPO, false);
        iconeResId = j.getIntExtra(MainActivity.CLE_ICONE, 0);
        pos = j.getIntExtra(MainActivity.CLE_POS, 0);
        total = j.getIntExtra(MainActivity.CLE_TOTAL, 0);

        // Naffichiw tarif sans ".0" ken el nombre entier (exemple: 45 DT/h)
        String tarifTexte = (tarif % 1 == 0) ? String.valueOf((long) tarif) : String.valueOf(tarif);

        // Naffichiw chnowa tartib mta3 l'expert fel liste (pos tebda men 0, donc nzidou 1)
        tvRang.setText(getString(R.string.fmt_rang, pos + 1, total));
        imgIcone.setImageResource(iconeResId);
        tvNom.setText(nom);
        tvSpec.setText(specialite);
        tvTarif.setText(getString(R.string.fmt_tarif, tarifTexte));
        tvDispo.setText(estDisponible ? R.string.disponible : R.string.indisponible);
        tvTel.setText(getString(R.string.fmt_tel, telephone));
        tvEmail.setText(getString(R.string.fmt_email, email));
        tvGps.setText(getString(R.string.fmt_gps, String.valueOf(latitude), String.valueOf(longitude)));
    }

    // El bouton 1: y7ell application téléphone w ya3mer numéro mta3 l'expert
    public void AppelerExpert(View v) {
        Intent i = new Intent();
        i.setAction(Intent.ACTION_DIAL);
        i.setData(Uri.parse("tel:" + telephone));

        // Nethabtou ken fama application téléphone 9bal ma n7ellouha
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(getApplicationContext(), R.string.err_appel, Toast.LENGTH_LONG).show();
        }
    }

    // El bouton 2: y7ell application cartes w ywarri blasa mta3 l'expert
    public void LocaliserExpert(View v) {
        Intent i = new Intent();
        i.setAction(Intent.ACTION_VIEW);
        i.setData(Uri.parse("geo:" + latitude + "," + longitude + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")"));

        // Ken ma famech application cartes, nwarriw message d'erreur
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(getApplicationContext(), R.string.err_carte, Toast.LENGTH_LONG).show();
        }
    }

    // El bouton 3: y7ell application mail bech nab3thou demande de devis
    public void DemanderDevis(View v) {
        Intent i = new Intent();
        i.setAction(Intent.ACTION_SENDTO);
        i.setData(Uri.parse("mailto:" + email));
        i.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.devis_objet, specialite));

        // N7ottou texte mta3 message w nekmlouh bel esm w el spécialité mta3 l'expert
        i.putExtra(Intent.EXTRA_TEXT, getString(R.string.devis_corps, nom, specialite));

        // Nethabtou ken fama application mail 9bal ma n7ellouha
        if (i.resolveActivity(getPackageManager()) != null) {
            startActivity(i);
        } else {
            Toast.makeText(getApplicationContext(), R.string.err_mail, Toast.LENGTH_LONG).show();
        }
    }
}