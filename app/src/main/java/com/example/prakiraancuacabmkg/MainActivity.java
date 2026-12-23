package com.example.prakiraancuacabmkg;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private TextView tvLokasi;
    private ProgressBar progressBar;
    private RecyclerView rvCuaca;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvLokasi = findViewById(R.id.tvLokasi);
        progressBar = findViewById(R.id.progressBar);
        rvCuaca = findViewById(R.id.rvCuaca);
        rvCuaca.setLayoutManager(new LinearLayoutManager(this));

        // Modifikasi wajib: ganti ke kode adm4 kelurahan/desa tempat tinggal atau kos Anda
        ambilDataCuaca("35.78.03.1001");
    }

    private void ambilDataCuaca(String kodeAdm4) {
        progressBar.setVisibility(View.VISIBLE);

        RetrofitClient.getService().getPrakiraanCuaca(kodeAdm4).enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    WeatherResponse data = response.body();

                    // Null-check lokasi agar aman saat respons tidak lengkap / kode tidak valid
                    WeatherResponse.Lokasi lok = data.getLokasi();
                    if (lok != null) {
                        String desa = lok.getDesa() != null ? lok.getDesa() : "-";
                        String kecamatan = lok.getKecamatan() != null ? lok.getKecamatan() : "-";
                        String kotkab = lok.getKotkab() != null ? lok.getKotkab() : "-";
                        tvLokasi.setText(desa + ", " + kecamatan + "\n" + kotkab);
                    } else {
                        tvLokasi.setText("Lokasi tidak ditemukan");
                    }

                    // Ratakan (flatten) list cuaca harian menjadi satu list
                    List<WeatherResponse.Cuaca> semuaJadwal = new ArrayList<>();
                    if (data.getData() != null && !data.getData().isEmpty()
                            && data.getData().get(0).getCuaca() != null) {
                        for (List<WeatherResponse.Cuaca> hari : data.getData().get(0).getCuaca()) {
                            if (hari != null) {
                                semuaJadwal.addAll(hari);
                            }
                        }
                    }

                    rvCuaca.setAdapter(new CuacaAdapter(semuaJadwal));
                } else {
                    tvLokasi.setText("Gagal memuat lokasi");
                    Toast.makeText(
                            MainActivity.this,
                            "Gagal memuat data: " + response.code(),
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                tvLokasi.setText("Koneksi gagal");
                Toast.makeText(
                        MainActivity.this,
                        "Error koneksi: " + t.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}