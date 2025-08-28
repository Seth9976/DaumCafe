package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.Lifecycle.State;
import java.io.PrintWriter;
import java.util.ArrayList;

public final class a extends Q0 implements o0, v0 {
    public final A0 t;
    public boolean u;
    public int v;
    public boolean w;

    public a(A0 a00) {
        super(a00.getFragmentFactory(), (a00.getHost() == null ? null : a00.getHost().getContext().getClassLoader()));
        this.v = -1;
        this.w = false;
        this.t = a00;
    }

    public a(a a0) {
        super(a0.t.getFragmentFactory(), (a0.t.getHost() == null ? null : a0.t.getHost().getContext().getClassLoader()));
        for(Object object0: a0.c) {
            P0 p00 = new P0();  // 初始化器: Ljava/lang/Object;-><init>()V
            p00.a = ((P0)object0).a;
            p00.b = ((P0)object0).b;
            p00.c = ((P0)object0).c;
            p00.d = ((P0)object0).d;
            p00.e = ((P0)object0).e;
            p00.f = ((P0)object0).f;
            p00.g = ((P0)object0).g;
            p00.h = ((P0)object0).h;
            p00.i = ((P0)object0).i;
            this.c.add(p00);
        }
        this.d = a0.d;
        this.e = a0.e;
        this.f = a0.f;
        this.g = a0.g;
        this.h = a0.h;
        this.i = a0.i;
        this.j = a0.j;
        this.k = a0.k;
        this.n = a0.n;
        this.o = a0.o;
        this.l = a0.l;
        this.m = a0.m;
        if(a0.p != null) {
            ArrayList arrayList0 = new ArrayList();
            this.p = arrayList0;
            arrayList0.addAll(a0.p);
        }
        if(a0.q != null) {
            ArrayList arrayList1 = new ArrayList();
            this.q = arrayList1;
            arrayList1.addAll(a0.q);
        }
        this.r = a0.r;
        this.v = -1;
        this.w = false;
        this.t = a0.t;
        this.u = a0.u;
        this.v = a0.v;
        this.w = a0.w;
    }

    @Override  // androidx.fragment.app.Q0
    public final void c(int v, J j0, String s, int v1) {
        super.c(v, j0, s, v1);
        j0.mFragmentManager = this.t;
    }

    @Override  // androidx.fragment.app.Q0
    public int commit() {
        return this.f(false, true);
    }

    @Override  // androidx.fragment.app.Q0
    public int commitAllowingStateLoss() {
        return this.f(true, true);
    }

    @Override  // androidx.fragment.app.Q0
    public void commitNow() {
        this.disallowAddToBackStack();
        this.t.z(this, false);
    }

    @Override  // androidx.fragment.app.Q0
    public void commitNowAllowingStateLoss() {
        this.disallowAddToBackStack();
        this.t.z(this, true);
    }

    public final void d(int v) {
        if(!this.i) {
            return;
        }
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Bump nesting in " + this + " by " + v);
        }
        ArrayList arrayList0 = this.c;
        int v1 = arrayList0.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            P0 p00 = (P0)arrayList0.get(v2);
            J j0 = p00.b;
            if(j0 != null) {
                j0.mBackStackNesting += v;
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "Bump nesting of " + p00.b + " to " + p00.b.mBackStackNesting);
                }
            }
        }
    }

    @Override  // androidx.fragment.app.Q0
    public Q0 detach(J j0) {
        if(j0.mFragmentManager != null && j0.mFragmentManager != this.t) {
            throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + j0.toString() + " is already attached to a FragmentManager.");
        }
        return super.detach(j0);
    }

    public void dump(String s, PrintWriter printWriter0) {
        this.dump(s, printWriter0, true);
    }

    public void dump(String s, PrintWriter printWriter0, boolean z) {
        String s1;
        if(z) {
            printWriter0.print(s);
            printWriter0.print("mName=");
            printWriter0.print(this.k);
            printWriter0.print(" mIndex=");
            printWriter0.print(this.v);
            printWriter0.print(" mCommitted=");
            printWriter0.println(this.u);
            if(this.h != 0) {
                printWriter0.print(s);
                printWriter0.print("mTransition=#");
                printWriter0.print(Integer.toHexString(this.h));
            }
            if(this.d != 0 || this.e != 0) {
                printWriter0.print(s);
                printWriter0.print("mEnterAnim=#");
                printWriter0.print(Integer.toHexString(this.d));
                printWriter0.print(" mExitAnim=#");
                printWriter0.println(Integer.toHexString(this.e));
            }
            if(this.f != 0 || this.g != 0) {
                printWriter0.print(s);
                printWriter0.print("mPopEnterAnim=#");
                printWriter0.print(Integer.toHexString(this.f));
                printWriter0.print(" mPopExitAnim=#");
                printWriter0.println(Integer.toHexString(this.g));
            }
            if(this.l != 0 || this.m != null) {
                printWriter0.print(s);
                printWriter0.print("mBreadCrumbTitleRes=#");
                printWriter0.print(Integer.toHexString(this.l));
                printWriter0.print(" mBreadCrumbTitleText=");
                printWriter0.println(this.m);
            }
            if(this.n != 0 || this.o != null) {
                printWriter0.print(s);
                printWriter0.print("mBreadCrumbShortTitleRes=#");
                printWriter0.print(Integer.toHexString(this.n));
                printWriter0.print(" mBreadCrumbShortTitleText=");
                printWriter0.println(this.o);
            }
        }
        ArrayList arrayList0 = this.c;
        if(!arrayList0.isEmpty()) {
            printWriter0.print(s);
            printWriter0.println("Operations:");
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                P0 p00 = (P0)arrayList0.get(v1);
                switch(p00.a) {
                    case 0: {
                        s1 = "NULL";
                        break;
                    }
                    case 1: {
                        s1 = "ADD";
                        break;
                    }
                    case 2: {
                        s1 = "REPLACE";
                        break;
                    }
                    case 3: {
                        s1 = "REMOVE";
                        break;
                    }
                    case 4: {
                        s1 = "HIDE";
                        break;
                    }
                    case 5: {
                        s1 = "SHOW";
                        break;
                    }
                    case 6: {
                        s1 = "DETACH";
                        break;
                    }
                    case 7: {
                        s1 = "ATTACH";
                        break;
                    }
                    case 8: {
                        s1 = "SET_PRIMARY_NAV";
                        break;
                    }
                    case 9: {
                        s1 = "UNSET_PRIMARY_NAV";
                        break;
                    }
                    case 10: {
                        s1 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    }
                    default: {
                        s1 = "cmd=" + p00.a;
                    }
                }
                printWriter0.print(s);
                printWriter0.print("  Op #");
                printWriter0.print(v1);
                printWriter0.print(": ");
                printWriter0.print(s1);
                printWriter0.print(" ");
                printWriter0.println(p00.b);
                if(z) {
                    if(p00.d != 0 || p00.e != 0) {
                        printWriter0.print(s);
                        printWriter0.print("enterAnim=#");
                        printWriter0.print(Integer.toHexString(p00.d));
                        printWriter0.print(" exitAnim=#");
                        printWriter0.println(Integer.toHexString(p00.e));
                    }
                    if(p00.f != 0 || p00.g != 0) {
                        printWriter0.print(s);
                        printWriter0.print("popEnterAnim=#");
                        printWriter0.print(Integer.toHexString(p00.f));
                        printWriter0.print(" popExitAnim=#");
                        printWriter0.println(Integer.toHexString(p00.g));
                    }
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList0 = this.c;
        for(int v = arrayList0.size() - 1; v >= 0; --v) {
            P0 p00 = (P0)arrayList0.get(v);
            if(p00.c) {
                if(p00.a == 8) {
                    p00.c = false;
                    arrayList0.remove(v - 1);
                    --v;
                }
                else {
                    int v1 = p00.b.mContainerId;
                    p00.a = 2;
                    p00.c = false;
                    for(int v2 = v - 1; v2 >= 0; --v2) {
                        P0 p01 = (P0)arrayList0.get(v2);
                        if(p01.c && p01.b.mContainerId == v1) {
                            arrayList0.remove(v2);
                            --v;
                        }
                    }
                }
            }
        }
    }

    public final int f(boolean z, boolean z1) {
        if(this.u) {
            throw new IllegalStateException("commit already called");
        }
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter0 = new PrintWriter(new b1());
            this.dump("  ", printWriter0);
            printWriter0.close();
        }
        this.u = true;
        A0 a00 = this.t;
        this.v = this.i ? a00.k.getAndIncrement() : -1;
        if(z1) {
            a00.w(this, z);
        }
        return this.v;
    }

    @Override  // androidx.fragment.app.v0
    public boolean generateOps(ArrayList arrayList0, ArrayList arrayList1) {
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList0.add(this);
        arrayList1.add(Boolean.FALSE);
        if(this.i) {
            this.t.d.add(this);
        }
        return true;
    }

    @Override  // androidx.fragment.app.o0
    public CharSequence getBreadCrumbShortTitle() {
        return this.n == 0 ? this.o : this.t.getHost().getContext().getText(this.n);
    }

    @Override  // androidx.fragment.app.o0
    public int getBreadCrumbShortTitleRes() {
        return this.n;
    }

    @Override  // androidx.fragment.app.o0
    public CharSequence getBreadCrumbTitle() {
        return this.l == 0 ? this.m : this.t.getHost().getContext().getText(this.l);
    }

    @Override  // androidx.fragment.app.o0
    public int getBreadCrumbTitleRes() {
        return this.l;
    }

    @Override  // androidx.fragment.app.o0
    public int getId() {
        return this.v;
    }

    @Override  // androidx.fragment.app.o0
    public String getName() {
        return this.k;
    }

    @Override  // androidx.fragment.app.Q0
    public Q0 hide(J j0) {
        if(j0.mFragmentManager != null && j0.mFragmentManager != this.t) {
            throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + j0.toString() + " is already attached to a FragmentManager.");
        }
        return super.hide(j0);
    }

    @Override  // androidx.fragment.app.Q0
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override  // androidx.fragment.app.Q0
    public Q0 remove(J j0) {
        if(j0.mFragmentManager != null && j0.mFragmentManager != this.t) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + j0.toString() + " is already attached to a FragmentManager.");
        }
        return super.remove(j0);
    }

    public void runOnCommitRunnables() {
        if(this.s != null) {
            for(int v = 0; v < this.s.size(); ++v) {
                ((Runnable)this.s.get(v)).run();
            }
            this.s = null;
        }
    }

    @Override  // androidx.fragment.app.Q0
    public Q0 setMaxLifecycle(J j0, Lifecycle.State lifecycle$State0) {
        A0 a00 = this.t;
        if(j0.mFragmentManager != a00) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + a00);
        }
        if(lifecycle$State0 == Lifecycle.State.INITIALIZED && j0.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + lifecycle$State0 + " after the Fragment has been created");
        }
        if(lifecycle$State0 == Lifecycle.State.DESTROYED) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + lifecycle$State0 + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        }
        return super.setMaxLifecycle(j0, lifecycle$State0);
    }

    @Override  // androidx.fragment.app.Q0
    public Q0 setPrimaryNavigationFragment(J j0) {
        if(j0 != null && (j0.mFragmentManager != null && j0.mFragmentManager != this.t)) {
            throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + j0.toString() + " is already attached to a FragmentManager.");
        }
        return super.setPrimaryNavigationFragment(j0);
    }

    @Override  // androidx.fragment.app.Q0
    public Q0 show(J j0) {
        if(j0.mFragmentManager != null && j0.mFragmentManager != this.t) {
            throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + j0.toString() + " is already attached to a FragmentManager.");
        }
        return super.show(j0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(0x80);
        stringBuilder0.append("BackStackEntry{");
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
        if(this.v >= 0) {
            stringBuilder0.append(" #");
            stringBuilder0.append(this.v);
        }
        if(this.k != null) {
            stringBuilder0.append(" ");
            stringBuilder0.append(this.k);
        }
        stringBuilder0.append("}");
        return stringBuilder0.toString();
    }
}

