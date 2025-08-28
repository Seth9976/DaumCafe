package androidx.compose.material.ripple;

import O.i;
import U7.a;
import W7.d;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.compose.foundation.interaction.r;
import kotlin.jvm.internal.A;

public final class k extends View {
    public static final int $stable;
    public static final j Companion;
    public t b;
    public Boolean c;
    public Long d;
    public Ab.k e;
    public a f;
    public static final int[] g;
    public static final int[] h;

    static {
        k.Companion = new j(null);
        k.$stable = 8;
        k.g = new int[]{0x10100A7, 0x101009E};
        k.h = new int[0];
    }

    public k(Context context0) {
        super(context0);
    }

    public final void addRipple-KOepWvA(r r0, boolean z, long v, int v1, long v2, float f, a a0) {
        if(this.b == null || !A.areEqual(Boolean.valueOf(z), this.c)) {
            t t0 = new t(z);
            this.setBackground(t0);
            this.b = t0;
            this.c = Boolean.valueOf(z);
        }
        t t1 = this.b;
        A.checkNotNull(t1);
        this.f = a0;
        t1.trySetRadius(v1);
        this.setRippleProperties-07v42R4(v, v2, f);
        if(z) {
            t1.setHotspot(i.getX-impl(r0.getPressPosition-F1C5BW0()), i.getY-impl(r0.getPressPosition-F1C5BW0()));
        }
        else {
            t1.setHotspot(((float)t1.getBounds().centerX()), ((float)t1.getBounds().centerY()));
        }
        this.setRippleState(true);
    }

    public final void disposeRipple() {
        this.f = null;
        Ab.k k0 = this.e;
        if(k0 == null) {
            t t0 = this.b;
            if(t0 != null) {
                t0.setState(k.h);
            }
        }
        else {
            this.removeCallbacks(k0);
            Ab.k k1 = this.e;
            A.checkNotNull(k1);
            k1.run();
        }
        t t1 = this.b;
        if(t1 == null) {
            return;
        }
        t1.setVisible(false, false);
        this.unscheduleDrawable(t1);
    }

    @Override  // android.view.View
    public void invalidateDrawable(Drawable drawable0) {
        a a0 = this.f;
        if(a0 != null) {
            a0.invoke();
        }
    }

    @Override  // android.view.View
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        this.setMeasuredDimension(0, 0);
    }

    @Override  // android.view.View
    public void refreshDrawableState() {
    }

    public final void removeRipple() {
        this.setRippleState(false);
    }

    public final void setRippleProperties-07v42R4(long v, long v1, float f) {
        t t0 = this.b;
        if(t0 == null) {
            return;
        }
        t0.setColor-DxMtmZc(v1, f);
        Rect rect0 = new Rect(0, 0, d.roundToInt(O.r.getWidth-impl(v)), d.roundToInt(O.r.getHeight-impl(v)));
        this.setLeft(rect0.left);
        this.setTop(rect0.top);
        this.setRight(rect0.right);
        this.setBottom(rect0.bottom);
        t0.setBounds(rect0);
    }

    private final void setRippleState(boolean z) {
        long v = AnimationUtils.currentAnimationTimeMillis();
        Ab.k k0 = this.e;
        if(k0 != null) {
            this.removeCallbacks(k0);
            k0.run();
        }
        if(z || v - (this.d == null ? 0L : ((long)this.d)) >= 5L) {
            int[] arr_v = z ? k.g : k.h;
            t t0 = this.b;
            if(t0 != null) {
                t0.setState(arr_v);
            }
        }
        else {
            Ab.k k1 = new Ab.k(this, 12);
            this.e = k1;
            this.postDelayed(k1, 50L);
        }
        this.d = v;
    }

    private static final void setRippleState$lambda$2(k k0) {
        t t0 = k0.b;
        if(t0 != null) {
            t0.setState(k.h);
        }
        k0.e = null;
    }
}

