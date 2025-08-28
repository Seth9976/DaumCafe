package coil.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.painter.Painter;
import j2.c;

public final class h implements c {
    public final AsyncImagePainter b;

    public h(AsyncImagePainter asyncImagePainter0) {
        this.b = asyncImagePainter0;
        super();
    }

    @Override  // j2.c
    public void onError(Drawable drawable0) {
    }

    @Override  // j2.c
    public void onStart(Drawable drawable0) {
        Painter painter0 = drawable0 == null ? null : this.b.e(drawable0);
        this.b.f(new d(painter0));
    }

    @Override  // j2.c
    public void onSuccess(Drawable drawable0) {
    }
}

