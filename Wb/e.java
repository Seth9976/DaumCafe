package wb;

import U7.v;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.kakao.common.view.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import vb.c;

public final class e {
    public static final int $stable;
    public static final d Companion;
    public final View a;
    public boolean b;
    public final int c;
    public int d;
    public v e;
    public final Rect f;
    public final Rect g;
    public final a h;
    public ViewTreeObserver i;

    static {
        e.Companion = new d(null);
        e.$stable = 8;
    }

    public e(View view0, s s0) {
        super();
        this.a = view0;
        Context context0 = view0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        int v = c.dp2pxRoundDown(240.0f, context0);
        this.c = v;
        this.d = v;
        Rect rect0 = new Rect();
        this.f = rect0;
        this.g = new Rect();
        this.h = new a(this, 1);
        view0.addOnAttachStateChangeListener(new wb.c(this));
        if(view0.isAttachedToWindow()) {
            this.a(view0.getViewTreeObserver());
        }
        f.getSoftInputWindowFrame(view0, rect0);
    }

    public final void a(ViewTreeObserver viewTreeObserver0) {
        ViewTreeObserver viewTreeObserver1 = this.i;
        a a0 = this.h;
        if(viewTreeObserver1 != null && viewTreeObserver1.isAlive()) {
            viewTreeObserver1.removeOnGlobalLayoutListener(a0);
        }
        this.i = viewTreeObserver0;
        if(viewTreeObserver0 != null && viewTreeObserver0.isAlive()) {
            viewTreeObserver0.addOnGlobalLayoutListener(a0);
        }
    }

    public static final void access$setVto(e e0, ViewTreeObserver viewTreeObserver0) {
        e0.a(viewTreeObserver0);
    }

    public final int getBottom() {
        return this.f.bottom;
    }

    public final v getFrameChangeListener() {
        return this.e;
    }

    public final boolean getHasValidFrame() {
        return this.getRight() > this.getLeft() && this.b;
    }

    public final int getKeyboardHeight() {
        return this.d;
    }

    public final int getLeft() {
        return this.f.left;
    }

    public final int getRight() {
        return this.f.right;
    }

    public final int getTop() {
        return this.f.top;
    }

    public final boolean isKeyboardOpen() {
        return this.b;
    }

    public final void setFrameChangeListener(v v0) {
        this.e = v0;
    }

    public final void setKeyboardHeight(int v) {
        this.d = v;
    }

    public final void setKeyboardOpen(boolean z) {
        this.b = z;
    }
}

