package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;

public class Event implements Serializable {
    private String current;
    private String enddt;
    private Integer id;
    private String name;
    private String permlink;
    private String regdttm;
    private String startdt;
    private String type;
    private String version;

    public Event() {
        super();
        this.type = "";
    }

    public Integer getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getPermlink() {
        return this.permlink;
    }

    public String getRegdttm() {
        return this.regdttm;
    }

    public String getType() {
        return this.type;
    }

    public WebBrowserType getTypeForWebBrowser() {
        if("N".equals(this.type.toUpperCase())) {
            return WebBrowserType.NotOpenForever;
        }
        return "D".equals(this.type.toUpperCase()) ? WebBrowserType.NotOpenToday : WebBrowserType.Default;
    }

    public String getVersion() {
        return this.version;
    }

    public boolean isOutterWebBrowser() {
        return "O".equals(this.type);
    }

    public void setId(Integer integer0) {
        this.id = integer0;
    }

    public void setName(String s) {
        this.name = s;
    }

    public void setPermlink(String s) {
        this.permlink = s;
    }

    public void setRegdttm(String s) {
        this.regdttm = s;
    }

    public void setType(String s) {
        this.type = s;
    }

    public void setVersion(String s) {
        this.version = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Event{permlink=\'");
        stringBuilder0.append(this.permlink);
        stringBuilder0.append("\', regdttm=\'");
        stringBuilder0.append(this.regdttm);
        stringBuilder0.append("\', current=\'");
        stringBuilder0.append(this.current);
        stringBuilder0.append("\', startdt=\'");
        stringBuilder0.append(this.startdt);
        stringBuilder0.append("\', enddt=\'");
        stringBuilder0.append(this.enddt);
        stringBuilder0.append("\', name=\'");
        stringBuilder0.append(this.name);
        stringBuilder0.append("\', id=");
        stringBuilder0.append(this.id);
        stringBuilder0.append(", type=\'");
        stringBuilder0.append(this.type);
        stringBuilder0.append("\', version=\'");
        return j0.r(stringBuilder0, this.version, "\'}");
    }
}

