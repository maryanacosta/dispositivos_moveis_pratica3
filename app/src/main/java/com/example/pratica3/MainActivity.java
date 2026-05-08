package com.example.pratica3;

import android.app.ListActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class MainActivity extends ListActivity {

    // Itens do menu conforme o roteiro
    String[] opcoes = {
            "Minha casa na cidade SJN",
            "Minha casa em Viçosa",
            "Meu departamento",
            "Relatório",
            "Fechar aplicação"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // O ListActivity não precisa obrigatoriamente de setContentView
        // se você quiser apenas a lista pura na tela.
        setListAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, opcoes));
    }

    @Override
    protected void onListItemClick(ListView l, View v, int position, long id) {
        super.onListItemClick(l, v, position, id);

        switch (position) {
            case 0: // Casa Natal
            case 1: // Viçosa
            case 2: // Departamento
                Intent itMapa = new Intent(this, MapActivity.class);
                itMapa.putExtra("ponto_id", position);
                startActivity(itMapa);
                break;

            case 3: // Relatório
                Intent itRelatorio = new Intent(this, Report.class);
                startActivity(itRelatorio);
                break;

            case 4: // Fechar
                finish();
                break;
        }
    }
}