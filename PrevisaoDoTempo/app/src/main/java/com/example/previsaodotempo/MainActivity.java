package com.example.previsaodotempo;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

public class MainActivity extends AppCompatActivity {

    private PrevisaoFragment previsaoFragment;
    private MapaFragment mapaFragment;
    private ActivityResultLauncher<ScanOptions> barcodeLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        previsaoFragment = new PrevisaoFragment();
        mapaFragment = new MapaFragment();

        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, previsaoFragment)
                .commit();

        TabLayout tabLayout = findViewById(R.id.tab_layout);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                Fragment selectedFragment = (tab.getPosition() == 0) ? previsaoFragment : mapaFragment;
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Inicializa o launcher do scanner de QR Code
        barcodeLauncher = registerForActivityResult(new ScanContract(), result -> {
            if (result.getContents() != null && previsaoFragment != null) {
                // Passa a cidade lida para o fragmento de previsão
                previsaoFragment.carregarDados(result.getContents());
                Toast.makeText(this, "Atualizando para " + result.getContents(), Toast.LENGTH_SHORT).show();
            }
        });

        // Encontra o botão e define a ação de clique
        FloatingActionButton fab = findViewById(R.id.fab_scan_qrcode);
        if (fab != null) {
            fab.setOnClickListener(v -> {
                ScanOptions options = new ScanOptions();
                options.setDesiredBarcodeFormats(ScanOptions.QR_CODE);
                options.setPrompt("Aponte para o QR Code da cidade");
                barcodeLauncher.launch(options);
            });
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_sobre) {
            startActivity(new Intent(this, SobreActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
