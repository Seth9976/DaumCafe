package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;

public class UploadUrlInfo extends RequestResult implements Serializable {
    private String hash;
    private String method;
    private String url;

    public UploadUrlInfo() {
        super();
    }

    public String getUrl() {
        return this.url;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("UploadUrlInfo{method=\'");
        stringBuilder0.append(this.method);
        stringBuilder0.append("\', url=\'");
        stringBuilder0.append(this.url);
        stringBuilder0.append("\', hash=\'");
        return j0.r(stringBuilder0, this.hash, "\'}");
    }
}

