package androidx.fragment.app;

import android.util.Log;
import androidx.activity.G;
import androidx.activity.d;
import androidx.navigation.fragment.o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;

public final class f0 extends G {
    public final A0 a;

    public f0(A0 a00) {
        this.a = a00;
        super(false);
    }

    @Override  // androidx.activity.G
    public void handleOnBackCancelled() {
        boolean z = A0.isLoggingEnabled(3);
        A0 a00 = this.a;
        if(z) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + A0.U + " fragment manager " + a00);
        }
        if(A0.U) {
            a00.getClass();
            if(A0.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "cancelBackStackTransition for transition " + a00.h);
            }
            a a0 = a00.h;
            if(a0 != null) {
                a0.u = false;
                a0.e();
                a a1 = a00.h;
                n n0 = new n(a00, 4);
                if(a1.s == null) {
                    a1.s = new ArrayList();
                }
                a1.s.add(n0);
                a00.h.commit();
                a00.i = true;
                a00.executePendingTransactions();
                a00.i = false;
                a00.h = null;
            }
        }
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        boolean z = A0.isLoggingEnabled(3);
        A0 a00 = this.a;
        if(z) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + A0.U + " fragment manager " + a00);
        }
        a00.i = true;
        a00.y(true);
        a00.i = false;
        f0 f00 = a00.j;
        if(!A0.U || a00.h == null) {
            if(f00.isEnabled()) {
                if(A0.isLoggingEnabled(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                a00.popBackStackImmediate();
                return;
            }
            if(A0.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
            }
            a00.g.onBackPressed();
        }
        else {
            ArrayList arrayList0 = a00.o;
            if(!arrayList0.isEmpty()) {
                LinkedHashSet linkedHashSet0 = new LinkedHashSet(A0.D(a00.h));
                for(Object object0: arrayList0) {
                    u0 u00 = (u0)object0;
                    for(Object object1: linkedHashSet0) {
                        ((o)u00).onBackStackChangeCommitted(((J)object1), true);
                    }
                }
            }
            for(Object object2: a00.h.c) {
                J j0 = ((P0)object2).b;
                if(j0 != null) {
                    j0.mTransitioning = false;
                }
            }
            for(Object object3: a00.f(new ArrayList(Collections.singletonList(a00.h)), 0, 1)) {
                ((l1)object3).completeBack();
            }
            for(Object object4: a00.h.c) {
                J j1 = ((P0)object4).b;
                if(j1 != null && j1.mContainer == null) {
                    a00.g(j1).k();
                }
            }
            a00.h = null;
            a00.b0();
            if(A0.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "Op is being set to null");
                Log.d("FragmentManager", "OnBackPressedCallback enabled=" + f00.isEnabled() + " for  FragmentManager " + a00);
            }
        }
    }

    @Override  // androidx.activity.G
    public void handleOnBackProgressed(d d0) {
        boolean z = A0.isLoggingEnabled(2);
        A0 a00 = this.a;
        if(z) {
            Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + A0.U + " fragment manager " + a00);
        }
        if(a00.h != null) {
            for(Object object0: a00.f(new ArrayList(Collections.singletonList(a00.h)), 0, 1)) {
                ((l1)object0).processProgress(d0);
            }
            for(Object object1: a00.o) {
                ((o)(((u0)object1))).onBackStackChangeProgressed(d0);
            }
        }
    }

    @Override  // androidx.activity.G
    public void handleOnBackStarted(d d0) {
        boolean z = A0.isLoggingEnabled(3);
        A0 a00 = this.a;
        if(z) {
            Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + A0.U + " fragment manager " + a00);
        }
        if(A0.U) {
            a00.v();
            a00.getClass();
            a00.w(new x0(a00), false);
        }
    }
}

