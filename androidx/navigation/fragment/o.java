package androidx.navigation.fragment;

import android.util.Log;
import androidx.activity.d;
import androidx.fragment.app.J;
import androidx.fragment.app.u0;
import androidx.navigation.B0;
import androidx.navigation.s;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class o implements u0 {
    public final B0 a;
    public final FragmentNavigator b;

    public o(B0 b00, FragmentNavigator fragmentNavigator0) {
        super();
        this.a = b00;
        this.b = fragmentNavigator0;
    }

    @Override  // androidx.fragment.app.u0
    public void onBackStackChangeCancelled() {
        u0.super.onBackStackChangeCancelled();
    }

    @Override  // androidx.fragment.app.u0
    public void onBackStackChangeCommitted(J j0, boolean z) {
        Object object1;
        Object object0 = null;
        A.checkNotNullParameter(j0, "fragment");
        B0 b00 = this.a;
        List list0 = s0.plus(((Collection)b00.getBackStack().getValue()), ((Iterable)b00.getTransitionsInProgress().getValue()));
        ListIterator listIterator0 = list0.listIterator(list0.size());
        while(true) {
            object1 = null;
            if(!listIterator0.hasPrevious()) {
                break;
            }
            Object object2 = listIterator0.previous();
            if(A.areEqual(((s)object2).getId(), j0.getTag())) {
                object0 = object2;
                break;
            }
        }
        boolean z1 = true;
        FragmentNavigator fragmentNavigator0 = this.b;
        boolean z2 = z && fragmentNavigator0.getPendingOps$navigation_fragment_release().isEmpty() && j0.isRemoving();
        for(Object object3: fragmentNavigator0.getPendingOps$navigation_fragment_release()) {
            if(A.areEqual(((Pair)object3).getFirst(), j0.getTag())) {
                object1 = object3;
                break;
            }
            if(false) {
                break;
            }
        }
        if(((Pair)object1) != null) {
            fragmentNavigator0.getPendingOps$navigation_fragment_release().remove(((Pair)object1));
        }
        if(!z2 && FragmentNavigator.access$isLoggingEnabled(fragmentNavigator0, 2)) {
            Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + j0 + " associated with entry " + ((s)object0));
        }
        if(((Pair)object1) == null || !((Boolean)((Pair)object1).getSecond()).booleanValue()) {
            z1 = false;
        }
        if(!z && !z1 && ((s)object0) == null) {
            throw new IllegalArgumentException(("The fragment " + j0 + " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager.").toString());
        }
        if(((s)object0) != null) {
            fragmentNavigator0.attachClearViewModel$navigation_fragment_release(j0, ((s)object0), b00);
            if(z2) {
                if(FragmentNavigator.access$isLoggingEnabled(fragmentNavigator0, 2)) {
                    Log.v("FragmentNavigator", "OnBackStackChangedCommitted for fragment " + j0 + " popping associated entry " + ((s)object0) + " via system back");
                }
                b00.popWithTransition(((s)object0), false);
            }
        }
    }

    @Override  // androidx.fragment.app.u0
    public void onBackStackChangeProgressed(d d0) {
        u0.super.onBackStackChangeProgressed(d0);
    }

    @Override  // androidx.fragment.app.u0
    public void onBackStackChangeStarted(J j0, boolean z) {
        A.checkNotNullParameter(j0, "fragment");
        if(z) {
            Object object0 = null;
            B0 b00 = this.a;
            List list0 = (List)b00.getBackStack().getValue();
            ListIterator listIterator0 = list0.listIterator(list0.size());
            while(listIterator0.hasPrevious()) {
                Object object1 = listIterator0.previous();
                if(A.areEqual(((s)object1).getId(), j0.getTag())) {
                    object0 = object1;
                    break;
                }
            }
            if(FragmentNavigator.access$isLoggingEnabled(this.b, 2)) {
                Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + j0 + " associated with entry " + ((s)object0));
            }
            if(((s)object0) != null) {
                b00.prepareForTransition(((s)object0));
            }
        }
    }

    @Override  // androidx.fragment.app.u0
    public void onBackStackChanged() {
    }
}

