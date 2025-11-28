package tdung.com.btapt6;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ListSearchActivity extends AppCompatActivity {
    RecyclerView rcIcon;
    List<IconModel> arrayList1;
    IconAdapter iconAdapter;
    SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_search);

        rcIcon = findViewById(R.id.rcIcon);
        searchView = findViewById(R.id.searchView);

        arrayList1 = new ArrayList<>();

        arrayList1.add(new IconModel(R.drawable.ic_voucher, "Mã Giảm Giá"));
        arrayList1.add(new IconModel(R.drawable.ic_freeship, "Freeship Xtra")); // <-- Phải gọi đúng tên này
        arrayList1.add(new IconModel(R.drawable.ic_coin, "Hoàn Xu Xtra"));
        arrayList1.add(new IconModel(R.drawable.ic_brand, "Hàng Hiệu"));
        arrayList1.add(new IconModel(R.drawable.ic_voucher, "Nạp Thẻ"));
        arrayList1.add(new IconModel(R.drawable.ic_freeship, "Shopee Food"));


        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2, GridLayoutManager.HORIZONTAL, false);
        rcIcon.setLayoutManager(gridLayoutManager);

        iconAdapter = new IconAdapter(this, arrayList1);
        rcIcon.setAdapter(iconAdapter);


        searchView.clearFocus();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterListener(newText);
                return true;
            }
        });
    }

    private void filterListener(String text) {
        List<IconModel> list = new ArrayList<>();
        for (IconModel iconModel : arrayList1) {
            if (iconModel.getDesc().toLowerCase().contains(text.toLowerCase())) {
                list.add(iconModel);
            }
        }
        if (list.isEmpty()) {
            Toast.makeText(this, "Không có dữ liệu", Toast.LENGTH_SHORT).show();
        } else {
            iconAdapter.setListenerList(list);
        }
    }

}