package br.gov.sp.cps.seekbarvideo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class VideoSelectorActivity extends AppCompatActivity {
    private String[] nomes = {"Vídeo 1", "Vídeo 2", "Vídeo 3"};
    private int[] recursos = {R.raw.videoa, R.raw.videob, R.raw.videoc};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_selector);

        ListView listView = findViewById(R.id.listVideos);

        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, R.layout.item_video, R.id.textNomeVideo, nomes);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(VideoSelectorActivity.this, MainActivity.class);
                intent.putExtra("videoId", recursos[position]);
                intent.putExtra("videoNome", nomes[position]);
                startActivity(intent);
            }
        });
    }
}