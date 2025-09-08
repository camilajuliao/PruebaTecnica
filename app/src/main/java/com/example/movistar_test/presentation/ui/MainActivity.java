package com.example.movistar_test.presentation.ui;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import com.example.movistar_test.R;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.ViewModelProvider;
import com.example.movistar_test.data.model.User;
import com.example.movistar_test.presentation.viewModels.UserViewModel;
import java.util.List;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {

    private UserViewModel viewModel;
    private ProgressBar progressBar;
    private TextView errorTextView;

    private static final String URL_CLUB_MOVISTAR = "https://www.movistar.com.ve/Particulares/Antesala_club_movistar.html";
    private static final String URL_AUTOGESTION = "https://www.movistar.com.ve/Particulares/Autogestion.html";
    private static final String URL_TIENDA = "https://tienda.movistar.com.ve/linea-nueva";
    private static final String URL_PLANES = "https://www.movistar.com.ve/Particulares/planes-movistar-plus.html";

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        window.setStatusBarColor(Color.parseColor("#008EDD"));
        window.getDecorView().setSystemUiVisibility(0);

        setContentView(R.layout.activity_cupo_detail);

        progressBar = findViewById(R.id.progressBar);
        errorTextView = findViewById(R.id.errorTextView);

        viewModel = new ViewModelProvider(this).get(UserViewModel.class);

        setupObservers();
        loadUsers();
    }

    private void setupObservers() {
        viewModel.users.observe(this, users -> {
            if (users != null && !users.isEmpty()) {
                hideLoading();
                hideError();
                updateUIWithUserData(users);
            }
        });

        viewModel.error.observe(this, error -> {
            if (error != null) {
                hideLoading();
                showError(error);
            }
        });

        viewModel.loading.observe(this, loading -> {
            if (loading != null && loading) {
                showLoading();
            } else {
                hideLoading();
            }
        });
    }

    private void loadUsers() {
        viewModel.loadUsers();
    }

    private void showLoading() {
        if (progressBar != null) {
            progressBar.setVisibility(View.VISIBLE);
        }
    }

    private void hideLoading() {
        if (progressBar != null) {
            progressBar.setVisibility(View.GONE);
        }
    }

    private void showError(String error) {
        if (errorTextView != null) {
            errorTextView.setText(error);
            errorTextView.setVisibility(View.VISIBLE);
        }
        Toast.makeText(this, "Error: " + error, Toast.LENGTH_SHORT).show();
    }

    private void hideError() {
        if (errorTextView != null) {
            errorTextView.setVisibility(View.GONE);
        }
    }

    private void updateUIWithUserData(List<User> users) {
        if (users != null && !users.isEmpty()) {
            User firstUser = users.get(0);

            TextView tvSaludo = findViewById(R.id.tvSaludo);
            TextView tvNumeroMovil = findViewById(R.id.tvNumeroMovil);
            TextView tvTipoLinea = findViewById(R.id.tvTipoLinea);

            if (tvSaludo != null) {
                tvSaludo.setText("¡Hola, " + firstUser.getName() + "!");
            }

            if (tvNumeroMovil != null && firstUser.getNumero_movil() != null) {
                tvNumeroMovil.setText(firstUser.getNumero_movil());
            }
        }
    }

    private void openUrlInBrowser(String url) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show();
        }
    }

    public void onPlanesClick(View view) {
        openUrlInBrowser(URL_PLANES);
    }

    public void onContactoClick(View view) {
        openUrlInBrowser(URL_AUTOGESTION);
    }

    public void onTiendaClick(View view) {
        openUrlInBrowser(URL_TIENDA);
    }

    public void onClubClick(View view) {
        openUrlInBrowser(URL_CLUB_MOVISTAR);
    }

}
