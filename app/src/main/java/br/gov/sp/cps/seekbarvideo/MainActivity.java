package br.gov.sp.cps.seekbarvideo;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private VideoView videoView;
    private SeekBar videoSeekBar;
    private TextView textTempo;
    private ImageView imagePlay;
    private ImageView imagePause;
    private Handler handler = new Handler();

    private int[] videos = {R.raw.videoa, R.raw.videob, R.raw.videoc};
    private int indiceVideoAtual = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imagePlay  = findViewById(R.id.imagePlay);
        imagePause = findViewById(R.id.imagePause);
        videoView = findViewById(R.id.videoView);
        videoSeekBar = findViewById(R.id.videoSeekBar);
        textTempo = findViewById(R.id.textTempo);

        // Configuração
        int videoId = getIntent().getIntExtra("videoId", R.raw.videoa);
        String videoNome = getIntent().getStringExtra("videoNome");

        // Descobrir o índice inicial
        for (int i = 0; i < videos.length; i++) {
            if (videos[i] == videoId) {
                indiceVideoAtual = i;
                break;
            }
        }

        carregarVideo();


        if (videoNome != null) {
            setTitle(videoNome);
        }

        // Listener
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            @Override
            public void onPrepared(MediaPlayer mp) {
                videoSeekBar.setMax(videoView.getDuration());
                handler.post(atualizaSeekBar);
                videoView.start();
                imagePlay.setVisibility(View.GONE);     // ← adicione
                imagePause.setVisibility(View.VISIBLE); // ← adicione
            }
        });

        // Listener seekBar
        videoSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if(fromUser){
                    videoView.seekTo(progress);
                }
                atualizarTextTempo();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    private Runnable atualizaSeekBar = new Runnable() {
        @Override
        public void run() {
            if (videoView.isPlaying()){
                videoSeekBar.setProgress(videoView.getCurrentPosition());
                atualizarTextTempo();
            }
            handler.postDelayed(this, 1000);
        }
    };
    private  void atualizarTextTempo(){
        int tempoAtual = videoView.getCurrentPosition();
        int tempoTotal = videoView.getDuration();

        String tempoFormatado = formataTempo(tempoAtual) + "/" + formataTempo(tempoTotal);
        textTempo.setText(tempoFormatado);
    }

    // Formatar tempo
    private String formataTempo(int tempo){
        int min = (tempo / 1000) / 60;
        int sec = (tempo/ 1000) % 60;

        return String.format("%02d:%02d", min, sec);
    }

    public void startVideo(View view) {
        videoView.start();
        imagePlay.setVisibility(View.GONE);
        imagePause.setVisibility(View.VISIBLE);
    }

    public void pauseVideo(View view) {
        videoView.pause();
        imagePause.setVisibility(View.GONE);
        imagePlay.setVisibility(View.VISIBLE);
    }

    public void nextVideo(View view) {
        if (indiceVideoAtual < videos.length - 1) {
            indiceVideoAtual++;
            carregarVideo();
        }
    }

    public void previousVideo(View view) {
        if (indiceVideoAtual > 0) {
            indiceVideoAtual--;
            carregarVideo();
        }
    }

    private void carregarVideo() {
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + '/' + videos[indiceVideoAtual]);
        videoView.setVideoURI(videoUri);
    }

    public void voltarSelecao(View view) {
        videoView.stopPlayback();
        handler.removeCallbacks(atualizaSeekBar);
        finish();
    }
}