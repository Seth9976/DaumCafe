package coil.size;

import android.view.ViewTreeObserver.OnPreDrawListener;
import android.view.ViewTreeObserver;
import kotlinx.coroutines.s;

public final class m implements ViewTreeObserver.OnPreDrawListener {
    public boolean b;
    public final ViewSizeResolver c;
    public final ViewTreeObserver d;
    public final s e;

    public m(ViewSizeResolver viewSizeResolver0, ViewTreeObserver viewTreeObserver0, s s0) {
        super();
        this.c = viewSizeResolver0;
        this.d = viewTreeObserver0;
        this.e = s0;
    }

    @Override  // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        ViewSizeResolver viewSizeResolver0 = this.c;
        j j0 = viewSizeResolver0.getSize();
        if(j0 != null) {
            ViewSizeResolver.access$removePreDrawListenerSafe(viewSizeResolver0, this.d, this);
            if(!this.b) {
                this.b = true;
                this.e.resumeWith(j0);
            }
        }
        return true;
    }
}

