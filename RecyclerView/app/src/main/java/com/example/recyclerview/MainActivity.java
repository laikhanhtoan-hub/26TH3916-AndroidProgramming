package com.example.recyclerview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView rcvSentai;
    private LandScapeAdapter adapter;
    private List<LandScape> listSentai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rcvSentai = findViewById(R.id.rcvSentai);

        // Cách 1: Danh sách dọc 1 cột (Ảnh trên - Chữ dưới)
        rcvSentai.setLayoutManager(new LinearLayoutManager(this));

        // Cách 2: Nếu muốn chia 2 cột song song, mở comment dòng dưới và khóa dòng trên lại:
        // rcvSentai.setLayoutManager(new GridLayoutManager(this, 2));

        listSentai = new ArrayList<>();
        themDuLieuSentai();

        adapter = new LandScapeAdapter(listSentai);
        rcvSentai.setAdapter(adapter);
    }

    private void themDuLieuSentai() {

        listSentai.add(new LandScape(R.mipmap.ic_launcher, "35. Kaizoku Sentai Gokaiger (2011)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "36. Tokumei Sentai Go-Busters (2012)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "37. Zyuden Sentai Kyoryuger (2013)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "38. Ressha Sentai ToQger (2014)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "39. Shuriken Sentai Ninninger (2015)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "40. Doubutsu Sentai Zyuohger (2016)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "41. Uchu Sentai Kyuranger (2017)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "42. Kaitou Sentai Lupinranger (2018)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "43. Keisatsu Sentai Patranger (2018)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "44. Kishiryu Sentai Ryusoulger (2019)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "45. Mashin Sentai Kiramager (2020)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "46. Kikai Sentai Zenkaiger (2021)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "47. Avataro Sentai Donbrothers (2022)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "48. Ohsama Sentai King-Ohger (2023)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "49. Bakuage Sentai Boonboomger (2024)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "50. No.1 Sentai Gozyuger (2025)"));
        listSentai.add(new LandScape(R.mipmap.ic_launcher, "Super Sentai 50th Anniversary"));
    }
}