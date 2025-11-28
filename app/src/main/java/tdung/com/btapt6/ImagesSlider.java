package tdung.com.btapt6;

import java.io.Serializable;

public class ImagesSlider implements Serializable {
    private int id;
    private int position;
    private String avatar;

    public String getAvatar() { return avatar; }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
}
