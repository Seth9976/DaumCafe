package net.daum.android.cafe.model.write;

import java.io.Serializable;

public class ImageInfo implements Serializable {
    private String imageUrl;
    private String link;

    public ImageInfo(String s) {
        super();
        this.link = "";
        this.imageUrl = s;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getLink() {
        return this.link;
    }

    public void setImageUrl(String s) {
        this.imageUrl = s;
    }

    public void setLink(String s) {
        this.link = s;
    }
}

