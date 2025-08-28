package net.daum.android.cafe.model;

public class DefaultBgInfo extends RequestResult {
    private DefaultImage defaultImage;

    public DefaultBgInfo() {
        super();
        this.defaultImage = new DefaultImage();
    }

    public DefaultImage getDefaultImage() {
        return this.defaultImage;
    }
}

