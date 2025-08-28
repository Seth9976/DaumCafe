package androidx.compose.foundation.layout;

import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.runtime.snapshots.l;
import androidx.compose.ui.B;
import androidx.core.view.G0;
import androidx.core.view.K1;
import androidx.core.view.v;
import java.util.WeakHashMap;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import x0.f;

public final class s1 {
    public static final int $stable;
    public static final WindowInsetsHolder.Companion Companion;
    public final i a;
    public final i b;
    public final i c;
    public final i d;
    public final i e;
    public final i f;
    public final i g;
    public final i h;
    public final i i;
    public final m1 j;
    public final p1 k;
    public final p1 l;
    public final p1 m;
    public final m1 n;
    public final m1 o;
    public final m1 p;
    public final m1 q;
    public final m1 r;
    public final m1 s;
    public final m1 t;
    public final boolean u;
    public int v;
    public final F0 w;
    public static final WeakHashMap x;
    public static boolean y;

    static {
        s1.Companion = new WindowInsetsHolder.Companion(null);
        s1.$stable = 8;
        s1.x = new WeakHashMap();
    }

    public s1(K1 k10, View view0, s s0) {
        super();
        f f0;
        WindowInsetsHolder.Companion windowInsetsHolder$Companion0 = s1.Companion;
        this.a = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 4, "captionBar");
        i i0 = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 0x80, "displayCutout");
        this.b = i0;
        i i1 = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 8, "ime");
        this.c = i1;
        i i2 = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 0x20, "mandatorySystemGestures");
        this.d = i2;
        this.e = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 2, "navigationBars");
        this.f = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 1, "statusBars");
        i i3 = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 7, "systemBars");
        this.g = i3;
        i i4 = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 16, "systemGestures");
        this.h = i4;
        i i5 = WindowInsetsHolder.Companion.access$systemInsets(windowInsetsHolder$Companion0, k10, 0x40, "tappableElement");
        this.i = i5;
        if(k10 == null) {
            f0 = f.NONE;
        }
        else {
            v v0 = k10.getDisplayCutout();
            if(v0 == null) {
                f0 = f.NONE;
            }
            else {
                f0 = v0.getWaterfallInsets();
                if(f0 == null) {
                    f0 = f.NONE;
                }
            }
        }
        m1 m10 = w1.ValueInsets(f0, "waterfall");
        this.j = m10;
        p1 p10 = t1.union(t1.union(i3, i1), i0);
        this.k = p10;
        p1 p11 = t1.union(t1.union(t1.union(i5, i2), i4), m10);
        this.l = p11;
        this.m = t1.union(p10, p11);
        this.n = WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(windowInsetsHolder$Companion0, k10, 4, "captionBarIgnoringVisibility");
        this.o = WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(windowInsetsHolder$Companion0, k10, 2, "navigationBarsIgnoringVisibility");
        this.p = WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(windowInsetsHolder$Companion0, k10, 1, "statusBarsIgnoringVisibility");
        this.q = WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(windowInsetsHolder$Companion0, k10, 7, "systemBarsIgnoringVisibility");
        this.r = WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(windowInsetsHolder$Companion0, k10, 0x40, "tappableElementIgnoringVisibility");
        this.s = WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(windowInsetsHolder$Companion0, k10, 8, "imeAnimationTarget");
        this.t = WindowInsetsHolder.Companion.access$valueInsetsIgnoringVisibility(windowInsetsHolder$Companion0, k10, 8, "imeAnimationSource");
        ViewParent viewParent0 = view0.getParent();
        Boolean boolean0 = null;
        View view1 = viewParent0 instanceof View ? ((View)viewParent0) : null;
        Object object0 = view1 == null ? null : view1.getTag(B.consume_window_insets_tag);
        if(object0 instanceof Boolean) {
            boolean0 = (Boolean)object0;
        }
        this.u = boolean0 == null ? true : boolean0.booleanValue();
        this.w = new F0(this);
    }

    public static final WeakHashMap access$getViewMap$cp() {
        return s1.x;
    }

    public static final void access$setTestInsets$cp(boolean z) {
        s1.y = z;
    }

    public final void decrementAccessors(View view0) {
        int v = this.v - 1;
        this.v = v;
        if(v == 0) {
            G0.setOnApplyWindowInsetsListener(view0, null);
            G0.setWindowInsetsAnimationCallback(view0, null);
            view0.removeOnAttachStateChangeListener(this.w);
        }
    }

    public final i getCaptionBar() {
        return this.a;
    }

    public final m1 getCaptionBarIgnoringVisibility() {
        return this.n;
    }

    public final boolean getConsumes() {
        return this.u;
    }

    public final i getDisplayCutout() {
        return this.b;
    }

    public final i getIme() {
        return this.c;
    }

    public final m1 getImeAnimationSource() {
        return this.t;
    }

    public final m1 getImeAnimationTarget() {
        return this.s;
    }

    public final i getMandatorySystemGestures() {
        return this.d;
    }

    public final i getNavigationBars() {
        return this.e;
    }

    public final m1 getNavigationBarsIgnoringVisibility() {
        return this.o;
    }

    public final p1 getSafeContent() {
        return this.m;
    }

    public final p1 getSafeDrawing() {
        return this.k;
    }

    public final p1 getSafeGestures() {
        return this.l;
    }

    public final i getStatusBars() {
        return this.f;
    }

    public final m1 getStatusBarsIgnoringVisibility() {
        return this.p;
    }

    public final i getSystemBars() {
        return this.g;
    }

    public final m1 getSystemBarsIgnoringVisibility() {
        return this.q;
    }

    public final i getSystemGestures() {
        return this.h;
    }

    public final i getTappableElement() {
        return this.i;
    }

    public final m1 getTappableElementIgnoringVisibility() {
        return this.r;
    }

    public final m1 getWaterfall() {
        return this.j;
    }

    public final void incrementAccessors(View view0) {
        if(this.v == 0) {
            F0 f00 = this.w;
            G0.setOnApplyWindowInsetsListener(view0, f00);
            if(view0.isAttachedToWindow()) {
                view0.requestApplyInsets();
            }
            view0.addOnAttachStateChangeListener(f00);
            G0.setWindowInsetsAnimationCallback(view0, f00);
        }
        ++this.v;
    }

    public final void update(K1 k10, int v) {
        if(s1.y) {
            WindowInsets windowInsets0 = k10.toWindowInsets();
            A.checkNotNull(windowInsets0);
            k10 = K1.toWindowInsetsCompat(windowInsets0);
        }
        this.a.update$foundation_layout_release(k10, v);
        this.c.update$foundation_layout_release(k10, v);
        this.b.update$foundation_layout_release(k10, v);
        this.e.update$foundation_layout_release(k10, v);
        this.f.update$foundation_layout_release(k10, v);
        this.g.update$foundation_layout_release(k10, v);
        this.h.update$foundation_layout_release(k10, v);
        this.i.update$foundation_layout_release(k10, v);
        this.d.update$foundation_layout_release(k10, v);
        if(v == 0) {
            H0 h00 = w1.toInsetsValues(k10.getInsetsIgnoringVisibility(4));
            this.n.setValue$foundation_layout_release(h00);
            H0 h01 = w1.toInsetsValues(k10.getInsetsIgnoringVisibility(2));
            this.o.setValue$foundation_layout_release(h01);
            H0 h02 = w1.toInsetsValues(k10.getInsetsIgnoringVisibility(1));
            this.p.setValue$foundation_layout_release(h02);
            H0 h03 = w1.toInsetsValues(k10.getInsetsIgnoringVisibility(7));
            this.q.setValue$foundation_layout_release(h03);
            H0 h04 = w1.toInsetsValues(k10.getInsetsIgnoringVisibility(0x40));
            this.r.setValue$foundation_layout_release(h04);
            v v1 = k10.getDisplayCutout();
            if(v1 != null) {
                H0 h05 = w1.toInsetsValues(v1.getWaterfallInsets());
                this.j.setValue$foundation_layout_release(h05);
            }
        }
        l.Companion.sendApplyNotifications();
    }

    public static void update$default(s1 s10, K1 k10, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        s10.update(k10, v);
    }

    public final void updateImeAnimationSource(K1 k10) {
        H0 h00 = w1.toInsetsValues(k10.getInsets(8));
        this.t.setValue$foundation_layout_release(h00);
    }

    public final void updateImeAnimationTarget(K1 k10) {
        H0 h00 = w1.toInsetsValues(k10.getInsets(8));
        this.s.setValue$foundation_layout_release(h00);
    }
}

