package androidx.navigation.fragment;

import android.util.Log;
import androidx.fragment.app.v;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.navigation.s;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public final class e implements C {
    public final f b;

    public e(f f0) {
        super();
        this.b = f0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        Object object0 = null;
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        int v = d.$EnumSwitchMapping$0[lifecycle$Event0.ordinal()];
        f f1 = this.b;
        if(v == 1) {
            Iterable iterable0 = (Iterable)f.access$getState(f1).getBackStack().getValue();
            if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                for(Object object3: iterable0) {
                    if(A.areEqual(((s)object3).getId(), ((v)f0).getTag())) {
                        return;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            ((v)f0).dismiss();
        }
        else {
            switch(v) {
                case 2: {
                    for(Object object2: ((Iterable)f.access$getState(f1).getTransitionsInProgress().getValue())) {
                        if(A.areEqual(((s)object2).getId(), ((v)f0).getTag())) {
                            object0 = object2;
                        }
                    }
                    if(((s)object0) != null) {
                        f.access$getState(f1).markTransitionComplete(((s)object0));
                        return;
                    }
                    break;
                }
                case 3: {
                    if(!((v)f0).requireDialog().isShowing()) {
                        int v1 = -1;
                        List list0 = (List)f.access$getState(f1).getBackStack().getValue();
                        ListIterator listIterator0 = list0.listIterator(list0.size());
                        while(listIterator0.hasPrevious()) {
                            if(A.areEqual(((s)listIterator0.previous()).getId(), ((v)f0).getTag())) {
                                v1 = listIterator0.nextIndex();
                                break;
                            }
                        }
                        s s0 = (s)s0.getOrNull(list0, v1);
                        if(!A.areEqual(s0.lastOrNull(list0), s0)) {
                            Log.i("DialogFragmentNavigator", "Dialog " + ((v)f0) + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
                        }
                        if(s0 != null) {
                            f.access$popWithTransition(f1, v1, s0, false);
                            return;
                        }
                    }
                    break;
                }
                case 4: {
                    for(Object object1: ((Iterable)f.access$getState(f1).getTransitionsInProgress().getValue())) {
                        if(A.areEqual(((s)object1).getId(), ((v)f0).getTag())) {
                            object0 = object1;
                        }
                    }
                    if(((s)object0) != null) {
                        f.access$getState(f1).markTransitionComplete(((s)object0));
                    }
                    ((v)f0).getLifecycle().removeObserver(this);
                }
            }
        }
    }
}

