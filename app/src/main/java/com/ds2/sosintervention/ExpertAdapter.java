package com.ds2.sosintervention;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

// El Adapter: yraبط liste mta3 les experts bel design mta3 kol ligne (item_expert)
public class ExpertAdapter extends ArrayAdapter<Expert> {

    Activity context;
    ArrayList<Expert> items;

    ExpertAdapter(Activity c, ArrayList<Expert> a) {
        super(c, R.layout.item_expert, a);
        this.context = c;
        this.items = a;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater i = context.getLayoutInflater();
        View element = i.inflate(R.layout.item_expert, null);

        // Nربطou les éléments mta3 kol ligne
        ImageView img = (ImageView) element.findViewById(R.id.imgSpecialite);
        TextView nom = (TextView) element.findViewById(R.id.tvNom);
        TextView specialite = (TextView) element.findViewById(R.id.tvSpecialite);
        TextView tarif = (TextView) element.findViewById(R.id.tvTarif);
        ImageView imgDispo = (ImageView) element.findViewById(R.id.imgDispo);

        // Njibou l'expert elli mawjoud fi el position hedhi
        Expert e = items.get(position);

        // Naffichiw tarif sans ".0" ken el nombre entier (exemple: 45 DT/h)
        double t = e.getTarifHoraire();
        String tarifTexte = (t % 1 == 0) ? String.valueOf((long) t) : String.valueOf(t);

        // Naffichiw les informations mta3 l'expert
        img.setImageResource(e.getIconeResId());
        nom.setText(e.getNom());
        specialite.setText(e.getSpecialite());
        tarif.setText(context.getString(R.string.fmt_tarif, tarifTexte));

        // Pastille khadhra ken l'expert disponible w 7amra ken mech disponible
        if (e.isEstDisponible()) {
            imgDispo.setImageResource(R.drawable.pastille_verte);
        } else {
            imgDispo.setImageResource(R.drawable.pastille_rouge);
        }

        // Ken l'expert mech disponible w tarif mte3ou akber men 50 => fond gris w tarif a7mer w mamchout
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            element.setBackgroundColor(Color.LTGRAY);
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        // Fi les autres cas, n5alliou el design kif ma howa

        return element;
    }
}