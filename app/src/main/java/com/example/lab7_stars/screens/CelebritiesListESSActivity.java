package com.example.lab7_stars.screens;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ShareCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab7_stars.R;
import com.example.lab7_stars.manager.CelebrityManagerESS;
import com.example.lab7_stars.viewadapter.CelebrityCardAdapterESS;

public class CelebritiesListESSActivity extends AppCompatActivity {

    private RecyclerView mainRecyclerESS;
    private CelebrityCardAdapterESS celebrityCardAdapterESS;
    private Toolbar topToolbarESS;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_celebrities_ess);

        topToolbarESS = findViewById(R.id.topToolbarESS);
        setSupportActionBar(topToolbarESS);

        mainRecyclerESS = findViewById(R.id.mainRecyclerESS);
        mainRecyclerESS.setLayoutManager(new LinearLayoutManager(this));

        celebrityCardAdapterESS = new CelebrityCardAdapterESS(
                this,
                CelebrityManagerESS.getInstanceESS().findAllESS()
        );

        mainRecyclerESS.setAdapter(celebrityCardAdapterESS);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu_ess, menu);

        MenuItem searchItemESS = menu.findItem(R.id.menuSearchESS);
        SearchView searchViewESS = (SearchView) searchItemESS.getActionView();

        if (searchViewESS != null) {
            searchViewESS.setQueryHint("Rechercher une personnalité");

            searchViewESS.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    celebrityCardAdapterESS.getFilter().filter(query);
                    return true;
                }

                @Override
                public boolean onQueryTextChange(String newText) {
                    celebrityCardAdapterESS.getFilter().filter(newText);
                    return true;
                }
            });
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menuShareESS) {
            ShareCompat.IntentBuilder
                    .from(this)
                    .setType("text/plain")
                    .setChooserTitle("Partager l'application")
                    .setText("Découvrez Moroccan Excellence, une galerie de personnalités marocaines d'exception.")
                    .startChooser();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}