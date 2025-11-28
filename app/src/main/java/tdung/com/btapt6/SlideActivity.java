package tdung.com.btapt6;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import me.relex.circleindicator.CircleIndicator3;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class SlideActivity extends AppCompatActivity {
    ViewPager2 viewPager2;
    CircleIndicator3 indicator;
    SlideAdapter adapter;
    List<ImagesSlider> mList;

    private Handler handler = new Handler(Looper.getMainLooper());
    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (mList == null || mList.isEmpty()) return;
            int currentPosition = viewPager2.getCurrentItem();
            if (currentPosition == mList.size() - 1) {
                viewPager2.setCurrentItem(0);
            } else {
                viewPager2.setCurrentItem(currentPosition + 1);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slide);

        // Đã bỏ code nút Back ở đây

        viewPager2 = findViewById(R.id.viewPager2);
        indicator = findViewById(R.id.indicator);

        mList = new ArrayList<>();
        adapter = new SlideAdapter(mList);
        viewPager2.setAdapter(adapter);
        indicator.setViewPager(viewPager2);

        callApiGetImages();

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, 3000);
            }
        });
    }

    private void callApiGetImages() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("http://app.iotstar.vn/appfoods/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        APIService apiService = retrofit.create(APIService.class);

        apiService.LoadImageSlider(1).enqueue(new Callback<MessageModel>() {
            @Override
            public void onResponse(Call<MessageModel> call, Response<MessageModel> response) {
                if(response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    List<ImagesSlider> data = response.body().getResult();
                    updateUI(data);
                } else {
                    loadMockData();
                }
            }

            @Override
            public void onFailure(Call<MessageModel> call, Throwable t) {
                loadMockData();
            }
        });
    }

    private void loadMockData() {
        List<ImagesSlider> mockList = new ArrayList<>();
        mockList.add(createImage("https://img.freepik.com/free-photo/delicious-vietnamese-food-composition_23-2148821748.jpg"));
        mockList.add(createImage("https://img.freepik.com/free-photo/top-view-pepperoni-pizza-with-mushroom-sausages-bell-pepper-olive-corn-black-wooden_141793-2158.jpg"));
        mockList.add(createImage("https://img.freepik.com/free-photo/cup-coffee-with-heart-shape-foam_140725-1015.jpg"));
        updateUI(mockList);
    }

    private void updateUI(List<ImagesSlider> data) {
        if (data != null && !data.isEmpty()) {
            mList.clear();
            mList.addAll(data);
            adapter.notifyDataSetChanged();
            indicator.setViewPager(viewPager2);
        }
    }

    private ImagesSlider createImage(String url) {
        ImagesSlider img = new ImagesSlider();
        img.setAvatar(url);
        return img;
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(runnable);
    }

    @Override
    protected void onResume() {
        super.onResume();
        handler.postDelayed(runnable, 3000);
    }
}