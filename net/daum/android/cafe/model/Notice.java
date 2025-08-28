package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;

public class Notice implements Serializable {
    private String desc;
    private String link;
    private String node;
    private String status;

    public Notice() {
        super();
        this.desc = "";
        this.link = "";
        this.status = "";
        this.node = "";
    }

    public String getDesc() {
        return this.desc;
    }

    public String getLink() {
        return this.link;
    }

    public String getNode() {
        return this.node;
    }

    public String getStatus() {
        return this.status;
    }

    public void setDesc(String s) {
        this.desc = s;
    }

    public void setLink(String s) {
        this.link = s;
    }

    public void setNode(String s) {
        this.node = s;
    }

    public void setStatus(String s) {
        this.status = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Notice{desc=\'");
        stringBuilder0.append(this.desc);
        stringBuilder0.append("\', link=\'");
        stringBuilder0.append(this.link);
        stringBuilder0.append("\', status=\'");
        stringBuilder0.append(this.status);
        stringBuilder0.append("\', node=\'");
        return j0.r(stringBuilder0, this.node, "\'}");
    }
}

