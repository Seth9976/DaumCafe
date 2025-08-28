package J7;

import K7.a;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.view.G0;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.z1;
import java.util.ArrayList;

public abstract class l extends C1 {
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public final ArrayList m;
    public final ArrayList n;
    public final ArrayList o;
    public final ArrayList p;
    public final ArrayList q;
    public final ArrayList r;
    public Interpolator s;

    public l() {
        super();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new DecelerateInterpolator();
        this.setSupportsChangeAnimations(false);
    }

    @Override  // androidx.recyclerview.widget.C1
    public boolean animateAdd(z1 z10) {
        this.endAnimation(z10);
        a.clear(z10.itemView);
        this.j(z10);
        this.i.add(z10);
        return true;
    }

    @Override  // androidx.recyclerview.widget.C1
    public boolean animateChange(z1 z10, z1 z11, int v, int v1, int v2, int v3) {
        float f = G0.getTranslationX(z10.itemView);
        float f1 = G0.getTranslationY(z10.itemView);
        float f2 = G0.getAlpha(z10.itemView);
        this.endAnimation(z10);
        G0.setTranslationX(z10.itemView, f);
        G0.setTranslationY(z10.itemView, f1);
        G0.setAlpha(z10.itemView, f2);
        if(z11 != null && z11.itemView != null) {
            this.endAnimation(z11);
            G0.setTranslationX(z11.itemView, ((float)(-((int)(((float)(v2 - v)) - f)))));
            G0.setTranslationY(z11.itemView, ((float)(-((int)(((float)(v3 - v1)) - f1)))));
            G0.setAlpha(z11.itemView, 0.0f);
        }
        g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g0.oldHolder = z10;
        g0.newHolder = z11;
        g0.fromX = v;
        g0.fromY = v1;
        g0.toX = v2;
        g0.toY = v3;
        this.k.add(g0);
        return true;
    }

    @Override  // androidx.recyclerview.widget.C1
    public boolean animateMove(z1 z10, int v, int v1, int v2, int v3) {
        View view0 = z10.itemView;
        int v4 = (int)(G0.getTranslationX(view0) + ((float)v));
        int v5 = (int)(G0.getTranslationY(z10.itemView) + ((float)v1));
        this.endAnimation(z10);
        int v6 = v2 - v4;
        int v7 = v3 - v5;
        if(v6 == 0 && v7 == 0) {
            this.dispatchMoveFinished(z10);
            return false;
        }
        if(v6 != 0) {
            G0.setTranslationX(view0, ((float)(-v6)));
        }
        if(v7 != 0) {
            G0.setTranslationY(view0, ((float)(-v7)));
        }
        j j0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        j0.holder = z10;
        j0.fromX = v4;
        j0.fromY = v5;
        j0.toX = v2;
        j0.toY = v3;
        this.j.add(j0);
        return true;
    }

    @Override  // androidx.recyclerview.widget.C1
    public boolean animateRemove(z1 z10) {
        this.endAnimation(z10);
        a.clear(z10.itemView);
        this.h.add(z10);
        return true;
    }

    public abstract void b(z1 arg1);

    public abstract void c(z1 arg1);

    public final void d(ArrayList arrayList0) {
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            G0.animate(((z1)arrayList0.get(v)).itemView).cancel();
        }
    }

    public final void e() {
        if(!this.isRunning()) {
            this.dispatchAnimationsFinished();
        }
    }

    @Override  // androidx.recyclerview.widget.Y0
    public void endAnimation(z1 z10) {
        View view0 = z10.itemView;
        G0.animate(view0).cancel();
        ArrayList arrayList0 = this.j;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            if(((j)arrayList0.get(v)).holder == z10) {
                G0.setTranslationY(view0, 0.0f);
                G0.setTranslationX(view0, 0.0f);
                this.dispatchMoveFinished(z10);
                arrayList0.remove(v);
            }
        }
        this.f(this.k, z10);
        if(this.h.remove(z10)) {
            a.clear(z10.itemView);
            this.dispatchRemoveFinished(z10);
        }
        if(this.i.remove(z10)) {
            a.clear(z10.itemView);
            this.dispatchAddFinished(z10);
        }
        ArrayList arrayList1 = this.n;
        for(int v1 = arrayList1.size() - 1; v1 >= 0; --v1) {
            ArrayList arrayList2 = (ArrayList)arrayList1.get(v1);
            this.f(arrayList2, z10);
            if(arrayList2.isEmpty()) {
                arrayList1.remove(v1);
            }
        }
        ArrayList arrayList3 = this.m;
        for(int v2 = arrayList3.size() - 1; v2 >= 0; --v2) {
            ArrayList arrayList4 = (ArrayList)arrayList3.get(v2);
            for(int v3 = arrayList4.size() - 1; v3 >= 0; --v3) {
                if(((j)arrayList4.get(v3)).holder == z10) {
                    G0.setTranslationY(view0, 0.0f);
                    G0.setTranslationX(view0, 0.0f);
                    this.dispatchMoveFinished(z10);
                    arrayList4.remove(v3);
                    if(arrayList4.isEmpty()) {
                        arrayList3.remove(v2);
                    }
                    break;
                }
            }
        }
        ArrayList arrayList5 = this.l;
        for(int v4 = arrayList5.size() - 1; v4 >= 0; --v4) {
            ArrayList arrayList6 = (ArrayList)arrayList5.get(v4);
            if(arrayList6.remove(z10)) {
                a.clear(z10.itemView);
                this.dispatchAddFinished(z10);
                if(arrayList6.isEmpty()) {
                    arrayList5.remove(v4);
                }
            }
        }
        this.q.remove(z10);
        this.o.remove(z10);
        this.r.remove(z10);
        this.p.remove(z10);
        this.e();
    }

    @Override  // androidx.recyclerview.widget.Y0
    public void endAnimations() {
        ArrayList arrayList0 = this.j;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            j j0 = (j)arrayList0.get(v);
            View view0 = j0.holder.itemView;
            G0.setTranslationY(view0, 0.0f);
            G0.setTranslationX(view0, 0.0f);
            this.dispatchMoveFinished(j0.holder);
            arrayList0.remove(v);
        }
        ArrayList arrayList1 = this.h;
        for(int v1 = arrayList1.size() - 1; v1 >= 0; --v1) {
            this.dispatchRemoveFinished(((z1)arrayList1.get(v1)));
            arrayList1.remove(v1);
        }
        ArrayList arrayList2 = this.i;
        for(int v2 = arrayList2.size() - 1; v2 >= 0; --v2) {
            z1 z10 = (z1)arrayList2.get(v2);
            a.clear(z10.itemView);
            this.dispatchAddFinished(z10);
            arrayList2.remove(v2);
        }
        ArrayList arrayList3 = this.k;
        for(int v3 = arrayList3.size() - 1; v3 >= 0; --v3) {
            g g0 = (g)arrayList3.get(v3);
            z1 z11 = g0.oldHolder;
            if(z11 != null) {
                this.g(g0, z11);
            }
            z1 z12 = g0.newHolder;
            if(z12 != null) {
                this.g(g0, z12);
            }
        }
        arrayList3.clear();
        if(!this.isRunning()) {
            return;
        }
        ArrayList arrayList4 = this.m;
        for(int v4 = arrayList4.size() - 1; v4 >= 0; --v4) {
            ArrayList arrayList5 = (ArrayList)arrayList4.get(v4);
            for(int v5 = arrayList5.size() - 1; v5 >= 0; --v5) {
                j j1 = (j)arrayList5.get(v5);
                View view1 = j1.holder.itemView;
                G0.setTranslationY(view1, 0.0f);
                G0.setTranslationX(view1, 0.0f);
                this.dispatchMoveFinished(j1.holder);
                arrayList5.remove(v5);
                if(arrayList5.isEmpty()) {
                    arrayList4.remove(arrayList5);
                }
            }
        }
        ArrayList arrayList6 = this.l;
        for(int v6 = arrayList6.size() - 1; v6 >= 0; --v6) {
            ArrayList arrayList7 = (ArrayList)arrayList6.get(v6);
            for(int v7 = arrayList7.size() - 1; v7 >= 0; --v7) {
                z1 z13 = (z1)arrayList7.get(v7);
                G0.setAlpha(z13.itemView, 1.0f);
                this.dispatchAddFinished(z13);
                if(v7 < arrayList7.size()) {
                    arrayList7.remove(v7);
                }
                if(arrayList7.isEmpty()) {
                    arrayList6.remove(arrayList7);
                }
            }
        }
        ArrayList arrayList8 = this.n;
        for(int v8 = arrayList8.size() - 1; v8 >= 0; --v8) {
            ArrayList arrayList9 = (ArrayList)arrayList8.get(v8);
            for(int v9 = arrayList9.size() - 1; v9 >= 0; --v9) {
                g g1 = (g)arrayList9.get(v9);
                z1 z14 = g1.oldHolder;
                if(z14 != null) {
                    this.g(g1, z14);
                }
                z1 z15 = g1.newHolder;
                if(z15 != null) {
                    this.g(g1, z15);
                }
                if(arrayList9.isEmpty()) {
                    arrayList8.remove(arrayList9);
                }
            }
        }
        this.d(this.q);
        this.d(this.p);
        this.d(this.o);
        this.d(this.r);
        this.dispatchAnimationsFinished();
    }

    public final void f(ArrayList arrayList0, z1 z10) {
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            g g0 = (g)arrayList0.get(v);
            if(this.g(g0, z10) && g0.oldHolder == null && g0.newHolder == null) {
                arrayList0.remove(g0);
            }
        }
    }

    public final boolean g(g g0, z1 z10) {
        boolean z = false;
        if(g0.newHolder == z10) {
            g0.newHolder = null;
        }
        else if(g0.oldHolder == z10) {
            g0.oldHolder = null;
            z = true;
        }
        else {
            return false;
        }
        G0.setAlpha(z10.itemView, 1.0f);
        G0.setTranslationX(z10.itemView, 0.0f);
        G0.setTranslationY(z10.itemView, 0.0f);
        this.dispatchChangeFinished(z10, z);
        return true;
    }

    public final long h(z1 z10) {
        return Math.abs(this.getAddDuration() * ((long)z10.getAdapterPosition()) / 4L);
    }

    public final long i(z1 z10) {
        return Math.abs(this.getRemoveDuration() * ((long)z10.getOldPosition()) / 4L);
    }

    // 去混淆评级： 中等(110)
    @Override  // androidx.recyclerview.widget.Y0
    public boolean isRunning() {
        return !this.i.isEmpty() || !this.k.isEmpty() || !this.j.isEmpty() || !this.h.isEmpty() || !this.p.isEmpty() || !this.q.isEmpty() || !this.o.isEmpty() || !this.r.isEmpty() || !this.m.isEmpty() || !this.l.isEmpty() || !this.n.isEmpty();
    }

    public void j(z1 z10) {
    }

    @Override  // androidx.recyclerview.widget.Y0
    public void runPendingAnimations() {
        ArrayList arrayList0 = this.h;
        boolean z = arrayList0.isEmpty();
        ArrayList arrayList1 = this.j;
        boolean z1 = arrayList1.isEmpty();
        ArrayList arrayList2 = this.k;
        boolean z2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.i;
        boolean z3 = arrayList3.isEmpty();
        if(z && z1 && z3 && z2) {
            return;
        }
        for(Object object0: arrayList0) {
            this.c(((z1)object0));
            this.q.add(((z1)object0));
        }
        arrayList0.clear();
        if(!z1) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(arrayList1);
            this.m.add(arrayList4);
            arrayList1.clear();
            J7.a a0 = new J7.a(this, arrayList4);
            if(z) {
                a0.run();
            }
            else {
                G0.postOnAnimationDelayed(((j)arrayList4.get(0)).holder.itemView, a0, this.getRemoveDuration());
            }
        }
        if(!z2) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList2);
            this.n.add(arrayList5);
            arrayList2.clear();
            b b0 = new b(this, arrayList5);
            if(z) {
                b0.run();
            }
            else {
                G0.postOnAnimationDelayed(((g)arrayList5.get(0)).oldHolder.itemView, b0, this.getRemoveDuration());
            }
        }
        if(!z3) {
            long v = 0L;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(arrayList3);
            this.l.add(arrayList6);
            arrayList3.clear();
            c c0 = new c(this, arrayList6);
            if(z && z1 && z2) {
                c0.run();
                return;
            }
            long v1 = z ? 0L : this.getRemoveDuration();
            long v2 = z1 ? 0L : this.getMoveDuration();
            if(!z2) {
                v = this.getChangeDuration();
            }
            G0.postOnAnimationDelayed(((z1)arrayList6.get(0)).itemView, c0, Math.max(v2, v) + v1);
        }
    }

    public void setInterpolator(Interpolator interpolator0) {
        this.s = interpolator0;
    }
}

