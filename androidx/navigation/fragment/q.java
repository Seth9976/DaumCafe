package androidx.navigation.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.J;
import androidx.fragment.app.v;
import androidx.navigation.NavController;
import androidx.navigation.w0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class q {
    public q(s s0) {
        super();
    }

    public final NavHostFragment create(int v) {
        return q.create$default(this, v, null, 2, null);
    }

    public final NavHostFragment create(int v, Bundle bundle0) {
        Bundle bundle1;
        if(v == 0) {
            bundle1 = null;
        }
        else {
            bundle1 = new Bundle();
            bundle1.putInt("android-support-nav:fragment:graphId", v);
        }
        if(bundle0 != null) {
            if(bundle1 == null) {
                bundle1 = new Bundle();
            }
            bundle1.putBundle("android-support-nav:fragment:startDestinationArgs", bundle0);
        }
        NavHostFragment navHostFragment0 = new NavHostFragment();
        if(bundle1 != null) {
            navHostFragment0.setArguments(bundle1);
        }
        return navHostFragment0;
    }

    public static NavHostFragment create$default(q q0, int v, Bundle bundle0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            bundle0 = null;
        }
        return q0.create(v, bundle0);
    }

    public final NavController findNavController(J j0) {
        A.checkNotNullParameter(j0, "fragment");
        for(J j1 = j0; j1 != null; j1 = j1.getParentFragment()) {
            if(j1 instanceof NavHostFragment) {
                return ((NavHostFragment)j1).getNavHostController$navigation_fragment_release();
            }
            J j2 = j1.getParentFragmentManager().getPrimaryNavigationFragment();
            if(j2 instanceof NavHostFragment) {
                return ((NavHostFragment)j2).getNavHostController$navigation_fragment_release();
            }
        }
        View view0 = null;
        View view1 = j0.getView();
        if(view1 != null) {
            return w0.findNavController(view1);
        }
        v v0 = j0 instanceof v ? ((v)j0) : null;
        if(v0 != null) {
            Dialog dialog0 = v0.getDialog();
            if(dialog0 != null) {
                Window window0 = dialog0.getWindow();
                if(window0 != null) {
                    view0 = window0.getDecorView();
                }
            }
        }
        if(view0 == null) {
            throw new IllegalStateException("Fragment " + j0 + " does not have a NavController set");
        }
        return w0.findNavController(view0);
    }
}

