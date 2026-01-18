package com.example.asynctaskimagegallery;

import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView textView;
    private ImageView imageView;

    ImgItem items[] = {
            new ImgItem(R.drawable.img1, "Image 1"),
            new ImgItem(R.drawable.img2, "Image 2"),
            new ImgItem(R.drawable.img3, "Image 3"),
            new ImgItem(R.drawable.img4, "Image 4"),
            new ImgItem(R.drawable.img5, "Image 5"),
            new ImgItem(R.drawable.img6, "Image 6"),
            new ImgItem(R.drawable.img7, "Image 7"),
            new ImgItem(R.drawable.img8, "Image 8"),
            new ImgItem(R.drawable.img9, "Image 9"),
            new ImgItem(R.drawable.img0, "Image 0"),
            new ImgItem(R.drawable.imga, "Image A"),
            new ImgItem(R.drawable.imgb, "Image B"),
            new ImgItem(R.drawable.joker, "Joker")
    };
    int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView = findViewById(R.id.imageName);
        imageView = findViewById(R.id.imageView);

        textView.setText(items[currentIndex].name);
        imageView.setImageResource(items[currentIndex].image);
        new GalleryTask().execute();
    }

    private class GalleryTask extends AsyncTask<Void, Integer, String>{
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            imageView.setImageResource(R.drawable.loading);
            textView.setText("Loading images...");
            currentIndex = 0;
        }

        @Override
        protected String doInBackground(Void... voids) {
            while (true){
                try{
                    Thread.sleep(1000);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }

                if(currentIndex == items.length) break;

                publishProgress(currentIndex);
                currentIndex++;
            }
            return "Done";
        }

        @Override
        protected void onProgressUpdate(Integer... values) {
            super.onProgressUpdate(values);
            textView.setText(items[values[0]].name);
            imageView.setImageResource(items[values[0]].image);
        }

        @Override
        protected void onPostExecute(String s) {
            super.onPostExecute(s);
            imageView.setImageResource(R.drawable.check);
            textView.setText(s);
            currentIndex = 0;
        }
    }
}