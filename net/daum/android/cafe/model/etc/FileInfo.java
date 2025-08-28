package net.daum.android.cafe.model.etc;

import java.io.Serializable;

public class FileInfo implements Serializable {
    private String mimeType;
    private String viewType;

    public FileInfo(String s, String s1) {
        super();
        this.mimeType = s;
        this.viewType = s1;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public String getViewType() {
        return this.viewType;
    }

    public void setMimeType(String s) {
        this.mimeType = s;
    }

    public void setViewType(String s) {
        this.viewType = s;
    }
}

