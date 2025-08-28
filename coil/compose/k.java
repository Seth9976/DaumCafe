package coil.compose;

import android.graphics.drawable.Drawable;
import android.view.View;
import l2.h;

public final class k implements h {
    @Override  // l2.h
    public Drawable getDrawable() {
        return null;
    }

    @Override  // l2.h
    public View getView() {
        return (View)this.getView();
    }

    public Void getView() {
        throw new UnsupportedOperationException();
    }

    @Override  // l2.h
    public void onError(Drawable drawable0) {
        super.onError(drawable0);
    }

    @Override  // l2.h
    public void onStart(Drawable drawable0) {
        super.onStart(drawable0);
    }

    @Override  // l2.h
    public void onSuccess(Drawable drawable0) {
        super.onSuccess(drawable0);
    }
}

