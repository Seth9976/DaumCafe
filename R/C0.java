package r;

import android.graphics.drawable.Drawable;
import android.widget.ListAdapter;

public interface c0 {
    void dismiss();

    Drawable getBackground();

    CharSequence getHintText();

    int getHorizontalOffset();

    int getHorizontalOriginalOffset();

    int getVerticalOffset();

    boolean isShowing();

    void setAdapter(ListAdapter arg1);

    void setBackgroundDrawable(Drawable arg1);

    void setHorizontalOffset(int arg1);

    void setHorizontalOriginalOffset(int arg1);

    void setPromptText(CharSequence arg1);

    void setVerticalOffset(int arg1);

    void show(int arg1, int arg2);
}

