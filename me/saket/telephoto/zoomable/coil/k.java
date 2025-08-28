package me.saket.telephoto.zoomable.coil;

import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.painter.Painter;
import j2.c;
import me.saket.telephoto.zoomable.u;

public final class k implements c {
    public final Resolver b;

    public k(Resolver resolver0) {
        this.b = resolver0;
        super();
    }

    @Override  // j2.c
    public void onError(Drawable drawable0) {
    }

    @Override  // j2.c
    public void onStart(Drawable drawable0) {
        u u0 = this.b.getResolved$coil_release();
        Painter painter0 = drawable0 == null ? null : Resolver.access$asPainter(this.b, drawable0);
        this.b.setResolved$coil_release(u.copy-8Mi8wO0$default(u0, null, 0L, painter0, 3, null));
    }

    @Override  // j2.c
    public void onSuccess(Drawable drawable0) {
    }
}

