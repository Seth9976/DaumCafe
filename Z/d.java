package z;

import android.content.Context;
import android.content.res.ColorStateList;

public interface d {
    ColorStateList getBackgroundColor(c arg1);

    float getElevation(c arg1);

    float getMaxElevation(c arg1);

    float getMinHeight(c arg1);

    float getMinWidth(c arg1);

    float getRadius(c arg1);

    void initStatic();

    void initialize(c arg1, Context arg2, ColorStateList arg3, float arg4, float arg5, float arg6);

    void onCompatPaddingChanged(c arg1);

    void onPreventCornerOverlapChanged(c arg1);

    void setBackgroundColor(c arg1, ColorStateList arg2);

    void setElevation(c arg1, float arg2);

    void setMaxElevation(c arg1, float arg2);

    void setRadius(c arg1, float arg2);

    void updatePadding(c arg1);
}

