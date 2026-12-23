package com.example.prakiraancuacabmkg;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class WeatherResponse {
    @SerializedName("lokasi")
    private Lokasi lokasi;

    @SerializedName("data")
    private List<DataItem> data;

    public Lokasi getLokasi() { return lokasi; }
    public List<DataItem> getData() { return data; }

    public static class Lokasi {
        @SerializedName("provinsi")
        private String provinsi;
        @SerializedName("kotkab")
        private String kotkab;
        @SerializedName("kecamatan")
        private String kecamatan;
        @SerializedName("desa")
        private String desa;

        public String getProvinsi() { return provinsi; }
        public String getKotkab() { return kotkab; }
        public String getKecamatan() { return kecamatan; }
        public String getDesa() { return desa; }
    }

    public static class DataItem {
        @SerializedName("cuaca")
        private List<List<Cuaca>> cuaca;

        public List<List<Cuaca>> getCuaca() { return cuaca; }
    }

    public static class Cuaca {
        @SerializedName("local_datetime")
        private String localDatetime;

        @SerializedName("t")
        private int suhu; // dalam derajat Celcius

        @SerializedName("hu")
        private int kelembapan; // dalam persen (%)

        @SerializedName("weather_desc")
        private String weatherDesc;

        @SerializedName("image")
        private String imageUrl;

        public String getLocalDatetime() { return localDatetime; }
        public int getSuhu() { return suhu; }
        public int getKelembapan() { return kelembapan; }
        public String getWeatherDesc() { return weatherDesc; }
        public String getImageUrl() { return imageUrl; }
    }
}