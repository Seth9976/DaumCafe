package net.daum.android.cafe.model.legacy;

import java.io.Serializable;

public class ImageInfo implements Serializable {
    private int currentAngle;
    private String id;
    private String imageName;
    private int imageSize;
    private String imageURL;
    private static final long serialVersionUID = 0x7E2046BBEFB22EC0L;
    private String updateYn;

    public ImageInfo() {
        super();
    }

    public int getCurrentAngle() {
        return this.currentAngle;
    }

    public String getId() {
        return this.id;
    }

    public String getImageName() {
        return this.imageName;
    }

    public int getImageSize() {
        return this.imageSize;
    }

    public String getImageURL() {
        return this.imageURL;
    }

    public String getUpdateYn() {
        return this.updateYn;
    }

    public void setCurrentAngle(int v) {
        this.currentAngle = v;
    }

    public void setId(String s) {
        this.id = s;
    }

    public void setImageName(String s) {
        this.imageName = s;
    }

    public void setImageSize(int v) {
        this.imageSize = v;
    }

    public void setImageURL(String s) {
        this.imageURL = s;
    }

    public void setUpdateYn(boolean z) {
        this.updateYn = z ? "Y" : "N";
    }
}

