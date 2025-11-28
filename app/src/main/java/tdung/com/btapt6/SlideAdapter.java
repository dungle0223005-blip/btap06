package tdung.com.btapt6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class SlideAdapter extends RecyclerView.Adapter<SlideAdapter.SlideViewHolder> {
    private List<ImagesSlider> mList;

    public SlideAdapter(List<ImagesSlider> mList) { this.mList = mList; }

    @NonNull
    @Override
    public SlideViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_images, parent, false);
        return new SlideViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SlideViewHolder holder, int position) {

        Glide.with(holder.itemView.getContext())
                .load(mList.get(position).getAvatar())
                .override(1080, 600)
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_launcher_background)
                .into(holder.imgView);
    }

    @Override
    public int getItemCount() { return mList != null ? mList.size() : 0; }

    public static class SlideViewHolder extends RecyclerView.ViewHolder {
        ImageView imgView;
        public SlideViewHolder(@NonNull View itemView) {
            super(itemView);
            imgView = itemView.findViewById(R.id.imgView);
        }
    }
}