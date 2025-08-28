package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build.VERSION;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class k0 {
    public k0(s s0) {
        super();
    }

    public final void dispatch$lifecycle_runtime_release(Activity activity0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(activity0 instanceof F) {
            y y0 = ((F)activity0).getLifecycle();
            if(y0 instanceof J) {
                ((J)y0).handleLifecycleEvent(lifecycle$Event0);
            }
        }
    }

    public final n0 get(Activity activity0) {
        A.checkNotNullParameter(activity0, "<this>");
        Fragment fragment0 = activity0.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
        A.checkNotNull(fragment0, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
        return (n0)fragment0;
    }

    public static void get$annotations(Activity activity0) {
    }

    public final void injectIfNeededIn(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        if(Build.VERSION.SDK_INT >= 29) {
            m0.Companion.registerIn(activity0);
        }
        FragmentManager fragmentManager0 = activity0.getFragmentManager();
        if(fragmentManager0.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager0.beginTransaction().add(new n0(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager0.executePendingTransactions();
        }
    }
}

