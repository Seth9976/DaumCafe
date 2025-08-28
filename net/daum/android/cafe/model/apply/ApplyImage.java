package net.daum.android.cafe.model.apply;

import java.io.Serializable;

public class ApplyImage implements Serializable {
    private String imageId;
    private String url;

    public ApplyImage() {
        super();
    }

    public String getImageId() {
        return this.imageId;
    }

    public String getUrl() {
        return this.url;
    }

    public void setImageId(String s) {
        this.imageId = s;
    }

    public void setUrl(String s) {
        this.url = s;
    }
}

