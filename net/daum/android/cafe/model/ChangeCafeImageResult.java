package net.daum.android.cafe.model;

import androidx.compose.animation.j0;

public class ChangeCafeImageResult extends RequestResult {
    private String homeImage;
    private String iconImage;

    public ChangeCafeImageResult() {
        super();
        this.iconImage = "";
        this.homeImage = "";
    }

    public String getHomeImage() {
        return this.homeImage;
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public void setIconImage(String s) {
        this.iconImage = s;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(" ChangeCafeImageResult{iconImage=\'");
        stringBuilder0.append(this.iconImage);
        stringBuilder0.append("\', homeImage=\'");
        return j0.r(stringBuilder0, this.homeImage, "\'}");
    }
}

