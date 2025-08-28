package androidx.navigation.fragment;

import android.util.Log;
import androidx.fragment.app.J;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.navigation.s;
import kotlin.jvm.internal.A;

public final class h implements C {
    public final FragmentNavigator b;

    public h(FragmentNavigator fragmentNavigator0) {
        super();
        this.b = fragmentNavigator0;
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        FragmentNavigator fragmentNavigator0 = this.b;
        A.checkNotNullParameter(fragmentNavigator0, "this$0");
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
            Object object0 = null;
            for(Object object1: ((Iterable)fragmentNavigator0.a().getTransitionsInProgress().getValue())) {
                if(A.areEqual(((s)object1).getId(), ((J)f0).getTag())) {
                    object0 = object1;
                }
            }
            if(((s)object0) != null) {
                if(FragmentNavigator.d(2)) {
                    Log.v("FragmentNavigator", "Marking transition complete for entry " + ((s)object0) + " due to fragment " + f0 + " lifecycle reaching DESTROYED");
                }
                fragmentNavigator0.a().markTransitionComplete(((s)object0));
            }
        }
    }
}

