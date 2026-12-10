package com.ds2.sosintervention;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;

import java.util.ArrayList;

// El activité loula: t'affichi liste mta3 les 12 experts w tnajjem tsaffiha 7asb disponibilité
public class MainActivity extends AppCompatActivity {

    // Les 11 clés (yebdew b OK) bech na3mlou bihom transfert lel ma3loumet lel activité thenya
    public static final String CLE_NOM = "OK_EXPERT_NOM";
    public static final String CLE_SPEC = "OK_EXPERT_SPECIALITE";
    public static final String CLE_TARIF = "OK_EXPERT_TARIF";
    public static final String CLE_TEL = "OK_EXPERT_TEL";
    public static final String CLE_EMAIL = "OK_EXPERT_EMAIL";
    public static final String CLE_LAT = "OK_EXPERT_LAT";
    public static final String CLE_LON = "OK_EXPERT_LON";
    public static final String CLE_DISPO = "OK_EXPERT_DISPO";
    public static final String CLE_ICONE = "OK_EXPERT_ICONE";
    public static final String CLE_POS = "OK_EXPERT_POSITION";
    public static final String CLE_TOTAL = "OK_EXPERT_TOTAL";

    private ListView lst;
    private CheckBox cbDispo;

    private ArrayList<Expert> allExperts;
    private ArrayList<Expert> displayedExperts;
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Nربطou les éléments mta3 l'interface bel variables
        this.lst = (ListView) this.findViewById(R.id.lstExperts);
        this.cbDispo = (CheckBox) this.findViewById(R.id.cbDisponibles);

        // N7ottou les 12 experts fel liste principale
        allExperts = new ArrayList<>();
        allExperts.add(new Expert("Sami Ben Ali", "Plombier", 45.0, "21111222", "sami@sos.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        allExperts.add(new Expert("Amine Trabelsi", "Serrurier", 65.0, "50222333", "amine@sos.tn", 36.8190, 10.1658, false, R.drawable.ic_serrurier));
        allExperts.add(new Expert("Sara Gharbi", "Réparateur machine à café", 40.0, "98333444", "sara@sos.tn", 36.8420, 10.1970, true, R.drawable.ic_cafe));
        allExperts.add(new Expert("Youssef Mansouri", "Réparateur Telecom", 55.0, "22444555", "youssef@sos.tn", 36.7980, 10.1750, false, R.drawable.ic_telecom));
        allExperts.add(new Expert("Nabil Jaziri", "Électricien", 35.0, "55555666", "nabil@sos.tn", 36.8310, 10.2100, false, R.drawable.ic_electricien));
        allExperts.add(new Expert("Mouna Khelifi", "Plombier", 60.0, "99666777", "mouna@sos.tn", 36.8500, 10.1500, true, R.drawable.ic_plombier));
        allExperts.add(new Expert("Karim Bouazizi", "Serrurier", 70.0, "23777888", "karim@sos.tn", 36.8120, 10.1890, false, R.drawable.ic_serrurier));
        allExperts.add(new Expert("Ines Mejri", "Électricien", 50.0, "52888999", "ines@sos.tn", 36.8250, 10.1600, false, R.drawable.ic_electricien));
        allExperts.add(new Expert("Walid Ayari", "Réparateur machine à café", 80.0, "97999000", "walid@sos.tn", 36.8010, 10.1920, true, R.drawable.ic_cafe));
        allExperts.add(new Expert("Hela Dridi", "Réparateur Telecom", 30.0, "24000111", "hela@sos.tn", 36.8390, 10.1720, true, R.drawable.ic_telecom));
        allExperts.add(new Expert("Tarek Hammami", "Plombier", 75.0, "53111333", "tarek@sos.tn", 36.8150, 10.1450, false, R.drawable.ic_plombier));
        allExperts.add(new Expert("Rania Oueslati", "Électricien", 48.0, "96222444", "rania@sos.tn", 36.8280, 10.2050, true, R.drawable.ic_electricien));

        // Na3mlou copie mel liste principale bech nesta3mlouha fel affichage, w na3mlou adapter marra bark
        displayedExperts = new ArrayList<>(allExperts);
        adapter = new ExpertAdapter(MainActivity.this, displayedExperts);
        lst.setAdapter(adapter);

        // Ki yetbadel état mta3 CheckBox, n7addthou liste sans ma na3mlou adapter jdid
        cbDispo.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {

                displayedExperts.clear();

                // N3addiw fel liste ken les experts disponibles, wala lkol ken CheckBox mech coché
                for (Expert exp : allExperts) {
                    if (!isChecked || exp.isEstDisponible()) {
                        displayedExperts.add(exp);
                    }
                }

                // N3awdou n7addthou l'affichage mta3 liste
                adapter.notifyDataSetChanged();
            }
        });

        // Ki nenzelou 3la expert, nemchiw lel activité thenya w nab3thoulha les ma3loumet mte3ou
        lst.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v, int i, long id) {

                // N7adddou chnowa l'expert elli ikhtarnah
                Expert selected = displayedExperts.get(i);

                // N7adhrou Intent bech n7ellou DetailActivity
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);

                // Nab3thou les informations mta3 l'expert lel activité thenya
                intent.putExtra(CLE_NOM, selected.getNom());
                intent.putExtra(CLE_SPEC, selected.getSpecialite());
                intent.putExtra(CLE_TARIF, selected.getTarifHoraire());
                intent.putExtra(CLE_TEL, selected.getTelephone());
                intent.putExtra(CLE_EMAIL, selected.getEmail());
                intent.putExtra(CLE_LAT, selected.getLatitude());
                intent.putExtra(CLE_LON, selected.getLongitude());
                intent.putExtra(CLE_DISPO, selected.isEstDisponible());
                intent.putExtra(CLE_ICONE, selected.getIconeResId());
                intent.putExtra(CLE_POS, i);
                intent.putExtra(CLE_TOTAL, displayedExperts.size());

                // N7ellou l'activité thenya
                startActivity(intent);
            }
        });
    }
}