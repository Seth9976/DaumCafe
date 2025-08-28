package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;

public class AndroidVersionInfo implements Serializable {
    private String availableMarkets;
    private Boolean criticalUpdate;
    private Integer criticalVersionCode;
    private String lastestVersionCode;
    private String lastestVersionString;
    private String updateUrl;
    private String updateWebUrl;
    private String versionstring;

    public AndroidVersionInfo() {
        super();
    }

    public String getAvailableMarkets() {
        return this.availableMarkets;
    }

    public Boolean getCriticalUpdate() {
        return this.criticalUpdate;
    }

    public String getLastestVersionCode() {
        return this.lastestVersionCode;
    }

    public String getLastestVersionString() {
        return this.lastestVersionString;
    }

    public String getUpdateUrl() {
        return this.updateUrl;
    }

    public String getUpdateWebUrl() {
        return this.updateWebUrl;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AndroidVersionInfo{criticalUpdate=");
        stringBuilder0.append(this.criticalUpdate);
        stringBuilder0.append(", availableMarkets=\'");
        stringBuilder0.append(this.availableMarkets);
        stringBuilder0.append("\', criticalVersionCode=");
        stringBuilder0.append(this.criticalVersionCode);
        stringBuilder0.append(", lastestVersionString=\'");
        stringBuilder0.append(this.lastestVersionString);
        stringBuilder0.append("\', updateUrl=\'");
        stringBuilder0.append(this.updateUrl);
        stringBuilder0.append("\', updateWebUrl=\'");
        stringBuilder0.append(this.updateWebUrl);
        stringBuilder0.append("\', lastestVersionCode=\'");
        stringBuilder0.append(this.lastestVersionCode);
        stringBuilder0.append("\', versionstring=\'");
        return j0.r(stringBuilder0, this.versionstring, "\'}");
    }
}

