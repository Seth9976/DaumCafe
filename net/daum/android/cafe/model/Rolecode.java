package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;

public class Rolecode implements Serializable {
    private String code;
    private String customName;
    private String name;
    private static final long serialVersionUID = 0xA41D289F1965C548L;

    public Rolecode() {
        super();
        this.name = "";
        this.customName = "";
        this.code = "";
    }

    public String getCode() {
        return this.code;
    }

    public String getCustomName() {
        return this.customName;
    }

    public String getName() {
        return this.name;
    }

    public void setCode(String s) {
        this.code = s;
    }

    public void setName(String s) {
        this.name = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Rolecode{name=\'");
        stringBuilder0.append(this.name);
        stringBuilder0.append("\', customName=\'");
        stringBuilder0.append(this.customName);
        stringBuilder0.append("\', code=\'");
        return j0.r(stringBuilder0, this.code, "\'}");
    }
}

