package coil.request;

import U7.l;
import android.graphics.drawable.Drawable;
import j2.c;

public final class j implements c {
    public final l b;
    public final l c;
    public final l d;

    public j(l l0, l l1, l l2) {
        this.b = l0;
        this.c = l1;
        this.d = l2;
        super();
    }

    @Override  // j2.c
    public void onError(Drawable drawable0) {
        this.c.invoke(drawable0);
    }

    @Override  // j2.c
    public void onStart(Drawable drawable0) {
        this.b.invoke(drawable0);
    }

    @Override  // j2.c
    public void onSuccess(Drawable drawable0) {
        this.d.invoke(drawable0);
    }
}

