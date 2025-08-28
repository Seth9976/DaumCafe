package androidx.fragment.app;

import B.e;
import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public class j1 {
    public SpecialEffectsController.Operation.State a;
    public SpecialEffectsController.Operation.LifecycleImpact b;
    public final J c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final ArrayList j;
    public final ArrayList k;

    public j1(SpecialEffectsController.Operation.State specialEffectsController$Operation$State0, SpecialEffectsController.Operation.LifecycleImpact specialEffectsController$Operation$LifecycleImpact0, J j0) {
        A.checkNotNullParameter(specialEffectsController$Operation$State0, "finalState");
        A.checkNotNullParameter(specialEffectsController$Operation$LifecycleImpact0, "lifecycleImpact");
        A.checkNotNullParameter(j0, "fragment");
        super();
        this.a = specialEffectsController$Operation$State0;
        this.b = specialEffectsController$Operation$LifecycleImpact0;
        this.c = j0;
        this.d = new ArrayList();
        this.i = true;
        ArrayList arrayList0 = new ArrayList();
        this.j = arrayList0;
        this.k = arrayList0;
    }

    public final void addCompletionListener(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "listener");
        this.d.add(runnable0);
    }

    public final void addEffect(e1 e10) {
        A.checkNotNullParameter(e10, "effect");
        this.j.add(e10);
    }

    public final void cancel(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        this.h = false;
        if(this.e) {
            return;
        }
        this.e = true;
        if(this.j.isEmpty()) {
            this.complete$fragment_release();
            return;
        }
        for(Object object0: s0.toList(this.k)) {
            ((e1)object0).cancel(viewGroup0);
        }
    }

    public void complete$fragment_release() {
        this.h = false;
        if(this.f) {
            return;
        }
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
        }
        this.f = true;
        for(Object object0: this.d) {
            ((Runnable)object0).run();
        }
    }

    public final void completeEffect(e1 e10) {
        A.checkNotNullParameter(e10, "effect");
        if(this.j.remove(e10) && this.j.isEmpty()) {
            this.complete$fragment_release();
        }
    }

    public final List getEffects$fragment_release() {
        return this.k;
    }

    public final SpecialEffectsController.Operation.State getFinalState() {
        return this.a;
    }

    public final J getFragment() {
        return this.c;
    }

    public final SpecialEffectsController.Operation.LifecycleImpact getLifecycleImpact() {
        return this.b;
    }

    public final boolean isAwaitingContainerChanges() {
        return this.i;
    }

    public final boolean isCanceled() {
        return this.e;
    }

    public final boolean isComplete() {
        return this.f;
    }

    public final boolean isSeeking() {
        return this.g;
    }

    public final boolean isStarted() {
        return this.h;
    }

    public final void mergeWith(SpecialEffectsController.Operation.State specialEffectsController$Operation$State0, SpecialEffectsController.Operation.LifecycleImpact specialEffectsController$Operation$LifecycleImpact0) {
        A.checkNotNullParameter(specialEffectsController$Operation$State0, "finalState");
        A.checkNotNullParameter(specialEffectsController$Operation$LifecycleImpact0, "lifecycleImpact");
        J j0 = this.c;
        switch(i1.$EnumSwitchMapping$0[specialEffectsController$Operation$LifecycleImpact0.ordinal()]) {
            case 1: {
                if(this.a == SpecialEffectsController.Operation.State.REMOVED) {
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + j0 + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.b + " to ADDING.");
                    }
                    this.a = SpecialEffectsController.Operation.State.VISIBLE;
                    this.b = SpecialEffectsController.Operation.LifecycleImpact.ADDING;
                    this.i = true;
                    return;
                }
                break;
            }
            case 2: {
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + j0 + " mFinalState = " + this.a + " -> REMOVED. mLifecycleImpact  = " + this.b + " to REMOVING.");
                }
                this.a = SpecialEffectsController.Operation.State.REMOVED;
                this.b = SpecialEffectsController.Operation.LifecycleImpact.REMOVING;
                this.i = true;
                return;
            }
            case 3: {
                if(this.a != SpecialEffectsController.Operation.State.REMOVED) {
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + j0 + " mFinalState = " + this.a + " -> " + specialEffectsController$Operation$State0 + '.');
                    }
                    this.a = specialEffectsController$Operation$State0;
                    return;
                }
                break;
            }
        }
    }

    public void onStart() {
        this.h = true;
    }

    public final void setAwaitingContainerChanges(boolean z) {
        this.i = z;
    }

    public final void setFinalState(SpecialEffectsController.Operation.State specialEffectsController$Operation$State0) {
        A.checkNotNullParameter(specialEffectsController$Operation$State0, "<set-?>");
        this.a = specialEffectsController$Operation$State0;
    }

    public final void setLifecycleImpact(SpecialEffectsController.Operation.LifecycleImpact specialEffectsController$Operation$LifecycleImpact0) {
        A.checkNotNullParameter(specialEffectsController$Operation$LifecycleImpact0, "<set-?>");
        this.b = specialEffectsController$Operation$LifecycleImpact0;
    }

    public final void setSeeking$fragment_release(boolean z) {
        this.g = z;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.y("Operation {", Integer.toHexString(System.identityHashCode(this)), "} {finalState = ");
        stringBuilder0.append(this.a);
        stringBuilder0.append(" lifecycleImpact = ");
        stringBuilder0.append(this.b);
        stringBuilder0.append(" fragment = ");
        stringBuilder0.append(this.c);
        stringBuilder0.append('}');
        return stringBuilder0.toString();
    }
}

