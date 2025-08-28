package l;

import android.content.Context;
import android.graphics.drawable.Drawable;

public interface g {
    Context getActionBarThemedContext();

    Drawable getThemeUpIndicator();

    boolean isNavigationVisible();

    void setActionBarDescription(int arg1);

    void setActionBarUpIndicator(Drawable arg1, int arg2);
}

