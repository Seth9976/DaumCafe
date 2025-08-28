package androidx.fragment.app;

import android.util.Log;
import androidx.navigation.fragment.o;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import net.daum.android.cafe.widget.errorlayout.d;

public final class x0 implements v0 {
    public final A0 a;

    public x0(A0 a00) {
        super();
        this.a = a00;
    }

    @Override  // androidx.fragment.app.v0
    public boolean generateOps(ArrayList arrayList0, ArrayList arrayList1) {
        boolean z;
        A0 a00 = this.a;
        a00.getClass();
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + a00.a);
        }
        if(a00.d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            z = false;
        }
        else {
            a a0 = (a)d.b(a00.d, 1);
            a00.h = a0;
            for(Object object0: a0.c) {
                J j0 = ((P0)object0).b;
                if(j0 != null) {
                    j0.mTransitioning = true;
                }
            }
            z = a00.O(arrayList0, arrayList1, null, -1, 0);
        }
        if(!a00.o.isEmpty() && arrayList0.size() > 0) {
            boolean z1 = ((Boolean)arrayList1.get(arrayList0.size() - 1)).booleanValue();
            LinkedHashSet linkedHashSet0 = new LinkedHashSet();
            for(Object object1: arrayList0) {
                linkedHashSet0.addAll(A0.D(((a)object1)));
            }
            for(Object object2: a00.o) {
                u0 u00 = (u0)object2;
                for(Object object3: linkedHashSet0) {
                    ((o)u00).onBackStackChangeStarted(((J)object3), z1);
                }
            }
        }
        return z;
    }
}

