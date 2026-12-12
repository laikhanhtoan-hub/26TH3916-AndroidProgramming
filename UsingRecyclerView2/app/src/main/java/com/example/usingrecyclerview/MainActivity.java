package com.example.usingrecyclerview;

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

public class MainActivity extends AppCompatActivity {
    LandScapeAdapter landScapeAdapter;
    ArrayList<LandScape> recylerViewDatas;
    RecyclerView recyclerViewLandScape;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recylerViewDatas = getDataForRecyclerView();

        recyclerViewLandScape=findViewById(R.id.rcvLand);

        //RecyclerView.LayoutManager LayoutLinear = new LinearLayoutManager(this);
        //recyclerViewLandScape.setLayoutManager(LayoutLinear);
        //RecyclerView.LayoutManager LayoutLinearHorizonal = new LinearLayoutManager(this,LinearLayoutManager.HORIZONTAL,false);
        //recyclerViewLandScape.setLayoutManager(LayoutLinearHorizonal);
        RecyclerView.LayoutManager LayoutGrid = new GridLayoutManager(this,2);
        recyclerViewLandScape.setLayoutManager(LayoutGrid);

        landScapeAdapter=new LandScapeAdapter(this,recylerViewDatas);

        recyclerViewLandScape.setAdapter(landScapeAdapter);


    }
    ArrayList<LandScape> getDataForRecyclerView(){
        ArrayList<LandScape> dsDuLieu=new ArrayList<LandScape>();
        dsDuLieu.add(new LandScape("",""));
        return dsDuLieu;
    }


}