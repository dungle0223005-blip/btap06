package tdung.com.btapt6;

import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

public class TabPagerActivity extends AppCompatActivity {
    private TabLayout tabLayout;
    private ViewPager2 viewPager2;
    private FloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tab_pager);

        tabLayout = findViewById(R.id.tabLayout);
        viewPager2 = findViewById(R.id.viewPager2Tab);
        fab = findViewById(R.id.fabAction);


        ViewPager2Adapter adapter = new ViewPager2Adapter(this);
        viewPager2.setAdapter(adapter);


        tabLayout.addTab(tabLayout.newTab().setText("New Order"));
        tabLayout.addTab(tabLayout.newTab().setText("Pickup"));
        tabLayout.addTab(tabLayout.newTab().setText("Delivery"));
        tabLayout.addTab(tabLayout.newTab().setText("Review"));
        tabLayout.addTab(tabLayout.newTab().setText("Cancel"));


        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager2.setCurrentItem(tab.getPosition());
                changeFabIcon(tab.getPosition()); // Gọi hàm đổi icon
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                tabLayout.selectTab(tabLayout.getTabAt(position));
            }
        });
    }

    private void changeFabIcon(final int index) {
        fab.hide();
        new Handler().postDelayed(new Runnable() {
            @Override           public void run() {
                switch (index) {
                    case 0:
                        fab.setImageResource(android.R.drawable.ic_dialog_email);
                        break;
                    case 1:
                        fab.setImageResource(android.R.drawable.ic_menu_camera);
                        break;
                    case 2:
                        fab.setImageResource(android.R.drawable.ic_menu_call);
                        break;
                    default:
                        fab.setImageResource(android.R.drawable.ic_menu_help);
                        break;
                }
                fab.show();
            }
        }, 2000); // Delay 2000ms = 2 giây
    }
}