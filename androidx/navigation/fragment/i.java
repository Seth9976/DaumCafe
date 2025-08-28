package androidx.navigation.fragment;

import android.util.Log;
import androidx.fragment.app.A0;
import androidx.fragment.app.G0;
import androidx.fragment.app.J;
import androidx.navigation.B0;
import androidx.navigation.s;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.A;

public final class i implements G0 {
    public final B0 b;
    public final FragmentNavigator c;

    public i(B0 b00, FragmentNavigator fragmentNavigator0) {
        super();
        this.b = b00;
        this.c = fragmentNavigator0;
    }

    @Override  // androidx.fragment.app.G0
    public final void onAttachFragment(A0 a00, J j0) {
        Object object0 = null;
        B0 b00 = this.b;
        A.checkNotNullParameter(b00, "$state");
        FragmentNavigator fragmentNavigator0 = this.c;
        A.checkNotNullParameter(fragmentNavigator0, "this$0");
        A.checkNotNullParameter(a00, "<anonymous parameter 0>");
        A.checkNotNullParameter(j0, "fragment");
        List list0 = (List)b00.getBackStack().getValue();
        ListIterator listIterator0 = list0.listIterator(list0.size());
        while(listIterator0.hasPrevious()) {
            Object object1 = listIterator0.previous();
            if(A.areEqual(((s)object1).getId(), j0.getTag())) {
                object0 = object1;
                break;
            }
        }
        fragmentNavigator0.getClass();
        if(FragmentNavigator.d(2)) {
            Log.v("FragmentNavigator", "Attaching fragment " + j0 + " associated with entry " + ((s)object0) + " to FragmentManager " + fragmentNavigator0.d);
        }
        if(((s)object0) != null) {
            j0.getViewLifecycleOwnerLiveData().observe(j0, new p(new FragmentNavigator.attachObservers.1(fragmentNavigator0, j0, ((s)object0))));
            j0.getLifecycle().addObserver(fragmentNavigator0.h);
            fragmentNavigator0.attachClearViewModel$navigation_fragment_release(j0, ((s)object0), b00);
        }
    }
}

