package p;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;

public abstract class c {
    public Object b;
    public boolean c;

    public c() {
        super();
    }

    public abstract void finish();

    public abstract View getCustomView();

    public abstract Menu getMenu();

    public abstract MenuInflater getMenuInflater();

    public abstract CharSequence getSubtitle();

    public Object getTag() {
        return this.b;
    }

    public abstract CharSequence getTitle();

    public boolean getTitleOptionalHint() {
        return this.c;
    }

    public abstract void invalidate();

    public boolean isTitleOptional() {
        return false;
    }

    public boolean isUiFocusable() {
        return true;
    }

    public abstract void setCustomView(View arg1);

    public abstract void setSubtitle(int arg1);

    public abstract void setSubtitle(CharSequence arg1);

    public void setTag(Object object0) {
        this.b = object0;
    }

    public abstract void setTitle(int arg1);

    public abstract void setTitle(CharSequence arg1);

    public void setTitleOptionalHint(boolean z) {
        this.c = z;
    }
}

