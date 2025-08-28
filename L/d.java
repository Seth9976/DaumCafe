package l;

import android.graphics.drawable.Drawable;
import android.view.View;

public abstract class d {
    public static final int INVALID_POSITION = -1;

    public d() {
        super();
    }

    public abstract CharSequence getContentDescription();

    public abstract View getCustomView();

    public abstract Drawable getIcon();

    public abstract int getPosition();

    public abstract Object getTag();

    public abstract CharSequence getText();

    public abstract void select();

    public abstract d setContentDescription(int arg1);

    public abstract d setContentDescription(CharSequence arg1);

    public abstract d setCustomView(int arg1);

    public abstract d setCustomView(View arg1);

    public abstract d setIcon(int arg1);

    public abstract d setIcon(Drawable arg1);

    public abstract d setTabListener(e arg1);

    public abstract d setTag(Object arg1);

    public abstract d setText(int arg1);

    public abstract d setText(CharSequence arg1);
}

