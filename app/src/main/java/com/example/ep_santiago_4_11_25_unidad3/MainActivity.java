package com.example.ep_santiago_4_11_25_unidad3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity implements AcelerometroFragment.OnMovimientoListener {
    private MapaFragment mapaFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        if (savedInstanceState == null) {
            FragmentManager fm = getSupportFragmentManager();
            mapaFragment = new MapaFragment();
            FragmentTransaction ft = fm.beginTransaction();
            ft.replace(R.id.fragment_acelerometro, new AcelerometroFragment());
            ft.replace(R.id.fragment_mapa, mapaFragment);
            ft.commit();
        } else {
            mapaFragment = (MapaFragment) getSupportFragmentManager().findFragmentById(R.id.fragment_mapa);
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public void onMovimientoDetectado() {
        if (mapaFragment != null) {
            mapaFragment.notificarMovimiento();
        }
    }
}