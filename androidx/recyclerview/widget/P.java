package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import java.util.ArrayList;

public final class p {
    public final N0 a;
    public final n b;
    public final ArrayList c;
    public int d;
    public View e;

    public p(N0 n00) {
        super();
        this.d = 0;
        this.a = n00;
        this.b = new n();
        this.c = new ArrayList();
    }

    public final void a(View view0, int v, boolean z) {
        N0 n00 = this.a;
        int v1 = v >= 0 ? this.e(v) : n00.getChildCount();
        this.b.e(v1, z);
        if(z) {
            this.c.add(view0);
            n00.onEnteredHiddenState(view0);
        }
        n00.addView(view0, v1);
    }

    public final void b(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0, boolean z) {
        N0 n00 = this.a;
        int v1 = v >= 0 ? this.e(v) : n00.getChildCount();
        this.b.e(v1, z);
        if(z) {
            this.c.add(view0);
            n00.onEnteredHiddenState(view0);
        }
        n00.attachViewToParent(view0, v1, viewGroup$LayoutParams0);
    }

    public final View c(int v) {
        int v1 = this.e(v);
        return this.a.getChildAt(v1);
    }

    public final int d() {
        return this.a.getChildCount() - this.c.size();
    }

    public final int e(int v) {
        if(v < 0) {
            return -1;
        }
        int v1 = this.a.getChildCount();
        for(int v2 = v; v2 < v1; v2 += v3) {
            n n0 = this.b;
            int v3 = v - (v2 - n0.b(v2));
            if(v3 == 0) {
                while(n0.d(v2)) {
                    ++v2;
                }
                return v2;
            }
        }
        return -1;
    }

    public final int f(View view0) {
        int v = this.a.indexOfChild(view0);
        if(v == -1) {
            return -1;
        }
        return this.b.d(v) ? -1 : v - this.b.b(v);
    }

    public final void g(int v) {
        N0 n00 = this.a;
        switch(this.d) {
            case 1: {
                throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
            }
            case 2: {
                throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
            }
            default: {
                try {
                    int v1 = this.e(v);
                    View view0 = n00.getChildAt(v1);
                    if(view0 != null) {
                        this.d = 1;
                        this.e = view0;
                        if(this.b.f(v1)) {
                            this.h(view0);
                        }
                        n00.removeViewAt(v1);
                        this.d = 0;
                        this.e = null;
                        return;
                    }
                    this.d = 0;
                    this.e = null;
                    return;
                }
                catch(Throwable throwable0) {
                }
                this.d = 0;
                this.e = null;
                throw throwable0;
            }
        }
    }

    public final void h(View view0) {
        if(this.c.remove(view0)) {
            this.a.onLeftHiddenState(view0);
        }
    }

    @Override
    public String toString() {
        return this.b.toString() + ", hidden list:" + this.c.size();
    }
}

