package tdung.com.btapt6;

import java.io.Serializable;

public class IconModel implements Serializable {
    private int imgId;
    private String desc;

    public IconModel(int imgId, String desc) {
        this.imgId = imgId;
        this.desc = desc;
    }
    public int getImgId() { return imgId; }
    public String getDesc() { return desc; }
}
