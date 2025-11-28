package tdung.com.btapt6;

import java.util.List;
import java.io.Serializable;

public class MessageModel implements Serializable {
    private boolean success;
    private String message;
    private List<ImagesSlider> result;

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public List<ImagesSlider> getResult() { return result; }
}