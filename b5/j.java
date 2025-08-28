package b5;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

public interface j extends d {
    @Override  // b5.d
    void actualDraw(Canvas arg1);

    @Override  // b5.d
    boolean actualIsOpaque();

    void buildCircularRevealCache();

    void destroyCircularRevealCache();

    void draw(Canvas arg1);

    Drawable getCircularRevealOverlayDrawable();

    int getCircularRevealScrimColor();

    i getRevealInfo();

    boolean isOpaque();

    void setCircularRevealOverlayDrawable(Drawable arg1);

    void setCircularRevealScrimColor(int arg1);

    void setRevealInfo(i arg1);
}

