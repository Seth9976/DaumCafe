package androidx.compose.material.ripple;

import android.content.Context;
import android.view.ViewGroup;
import androidx.compose.ui.B;
import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.collections.n0;

public final class g extends ViewGroup {
    public static final int $stable = 8;
    public final int b;
    public final ArrayList c;
    public final ArrayList d;
    public final i e;
    public int f;

    public g(Context context0) {
        super(context0);
        this.b = 5;
        ArrayList arrayList0 = new ArrayList();
        this.c = arrayList0;
        ArrayList arrayList1 = new ArrayList();
        this.d = arrayList1;
        this.e = new i();
        this.setClipChildren(false);
        k k0 = new k(context0);
        this.addView(k0);
        arrayList0.add(k0);
        arrayList1.add(k0);
        this.f = 1;
        this.setTag(B.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void disposeRippleIfNeeded(h h0) {
        h0.onResetRippleHostView();
        i i0 = this.e;
        k k0 = i0.get(h0);
        if(k0 != null) {
            k0.disposeRipple();
            i0.remove(h0);
            this.d.add(k0);
        }
    }

    public final k getRippleHostView(h h0) {
        i i0 = this.e;
        k k0 = i0.get(h0);
        if(k0 != null) {
            return k0;
        }
        k k1 = (k)n0.removeFirstOrNull(this.d);
        if(k1 == null) {
            ArrayList arrayList0 = this.c;
            if(this.f > h0.getLastIndex(arrayList0)) {
                k1 = new k(this.getContext());
                this.addView(k1);
                arrayList0.add(k1);
            }
            else {
                k1 = (k)arrayList0.get(this.f);
                h h1 = i0.get(k1);
                if(h1 != null) {
                    h1.onResetRippleHostView();
                    i0.remove(h1);
                    k1.disposeRipple();
                }
            }
            int v = this.f;
            this.f = v < this.b - 1 ? v + 1 : 0;
        }
        i0.set(h0, k1);
        return k1;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        this.setMeasuredDimension(0, 0);
    }

    @Override  // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }
}

