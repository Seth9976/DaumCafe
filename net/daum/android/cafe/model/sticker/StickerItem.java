package net.daum.android.cafe.model.sticker;

import B.e;

public class StickerItem {
    private String image;
    private String originalUrl;
    private String pack;
    private int thumbnailUrl;
    private String urlPrefix;

    public StickerItem() {
        super();
        this.pack = "";
        this.image = "";
        this.urlPrefix = "";
        this.originalUrl = "";
        this.thumbnailUrl = -1;
    }

    public StickerItem(String s, String s1, String s2) {
        super();
        this.originalUrl = "";
        this.thumbnailUrl = -1;
        this.pack = s;
        this.image = s1;
        this.urlPrefix = s2;
    }

    public String getImage() {
        return this.image;
    }

    public String getPack() {
        return this.pack;
    }

    public String getUrlPrefix() {
        return this.urlPrefix;
    }

    public void setPack(String s, String s1) {
        this.pack = s;
        this.urlPrefix = s1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("StickerItem{pack=\'");
        stringBuilder0.append(this.pack);
        stringBuilder0.append("\', image=\'");
        stringBuilder0.append(this.image);
        stringBuilder0.append("\', originalUrl=\'");
        stringBuilder0.append(this.originalUrl);
        stringBuilder0.append("\', thumbnailUrl=\'");
        return e.l(this.thumbnailUrl, "\'}", stringBuilder0);
    }
}

