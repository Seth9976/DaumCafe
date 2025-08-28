package net.daum.android.cafe.model;

import java.io.Serializable;

public class ThemeColor implements Serializable {
    private int badgeColor;
    private String bgResource;
    private int chipDrawable;
    private int chipSubDrwable;
    private String colorName;
    private boolean isEnabled;
    private boolean isSelected;
    private int sampleColor;
    private int subColor;

    public ThemeColor(String s, String s1, int v, int v1, int v2, int v3, int v4) {
        super();
        this.isSelected = false;
        this.isEnabled = true;
        this.colorName = s;
        this.bgResource = s1;
        this.badgeColor = v;
        this.sampleColor = v1;
        this.subColor = v2;
        this.chipDrawable = v3;
        this.chipSubDrwable = v4;
    }

    public int getBadgeColor() {
        return this.badgeColor;
    }

    public String getBgResource() {
        return this.bgResource;
    }

    public int getChipDrawable() {
        return this.chipDrawable;
    }

    public int getChipSubDrwable() {
        return this.chipSubDrwable;
    }

    public String getColorName() {
        return this.colorName;
    }

    public int getSampleColor() {
        return this.sampleColor;
    }

    public boolean getSelected() {
        return this.isSelected;
    }

    public int getSubColor() {
        return this.subColor;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public void setEnabled(boolean z) {
        this.isEnabled = z;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }
}

