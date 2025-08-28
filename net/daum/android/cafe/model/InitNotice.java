package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;

public class InitNotice implements Serializable {
    private String permlink;
    private String title;
    private boolean topsheet;
    private String type;
    private String version;

    public InitNotice() {
        super();
    }

    public String getPermlink() {
        return this.permlink;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isOutterWebBrowser() {
        return "O".equals(this.type.toUpperCase());
    }

    public boolean isTopsheet() {
        return this.topsheet;
    }

    public void setPermlink(String s) {
        this.permlink = s;
    }

    public void setTitle(String s) {
        this.title = s;
    }

    public void setType(String s) {
        this.type = s;
    }

    public void setVersion(String s) {
        this.version = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("InitNotice{permlink=\'");
        stringBuilder0.append(this.permlink);
        stringBuilder0.append("\', type=\'");
        stringBuilder0.append(this.type);
        stringBuilder0.append("\', title=\'");
        stringBuilder0.append(this.title);
        stringBuilder0.append("\', version=\'");
        return j0.r(stringBuilder0, this.version, "\'}");
    }
}

