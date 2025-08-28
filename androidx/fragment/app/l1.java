package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.n0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class l1 {
    public static final d1 Companion;
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;
    public boolean f;

    static {
        l1.Companion = new d1(null);
    }

    public l1(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "container");
        super();
        this.a = viewGroup0;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public final void a(SpecialEffectsController.Operation.State specialEffectsController$Operation$State0, SpecialEffectsController.Operation.LifecycleImpact specialEffectsController$Operation$LifecycleImpact0, N0 n00) {
        ArrayList arrayList0 = this.b;
        __monitor_enter(arrayList0);
        try {
            A.checkNotNullExpressionValue(n00.c, "fragmentStateManager.fragment");
            j1 j10 = this.b(n00.c);
            if(j10 == null) {
                J j0 = n00.c;
                if(j0.mTransitioning) {
                    A.checkNotNullExpressionValue(j0, "fragmentStateManager.fragment");
                    j10 = this.c(j0);
                }
                else {
                    j10 = null;
                }
            }
            if(j10 != null) {
                j10.mergeWith(specialEffectsController$Operation$State0, specialEffectsController$Operation$LifecycleImpact0);
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
    label_13:
        __monitor_exit(arrayList0);
        return;
        try {
        label_15:
            f1 f10 = new f1(specialEffectsController$Operation$State0, specialEffectsController$Operation$LifecycleImpact0, n00);
            this.b.add(f10);
            f10.addCompletionListener(new c1(this, f10, 0));
            f10.addCompletionListener(new c1(this, f10, 1));
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
        __monitor_exit(arrayList0);
    }

    public final void applyContainerChangesToOperation$fragment_release(j1 j10) {
        A.checkNotNullParameter(j10, "operation");
        if(j10.isAwaitingContainerChanges()) {
            View view0 = j10.getFragment().requireView();
            A.checkNotNullExpressionValue(view0, "operation.fragment.requireView()");
            j10.getFinalState().applyState(view0, this.a);
            j10.setAwaitingContainerChanges(false);
        }
    }

    public final j1 b(J j0) {
        for(Object object0: this.b) {
            if(A.areEqual(((j1)object0).getFragment(), j0) && !((j1)object0).isCanceled()) {
                return (j1)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public final j1 c(J j0) {
        for(Object object0: this.c) {
            if(A.areEqual(((j1)object0).getFragment(), j0) && !((j1)object0).isCanceled()) {
                return (j1)object0;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public abstract void collectEffects(List arg1, boolean arg2);

    public void commitEffects$fragment_release(List list0) {
        A.checkNotNullParameter(list0, "operations");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            n0.addAll(arrayList0, ((j1)object0).getEffects$fragment_release());
        }
        List list1 = s0.toList(s0.toSet(arrayList0));
        int v = list1.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((e1)list1.get(v2)).onCommit(this.a);
        }
        int v3 = list0.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            this.applyContainerChangesToOperation$fragment_release(((j1)list0.get(v4)));
        }
        List list2 = s0.toList(list0);
        int v5 = list2.size();
        for(int v1 = 0; v1 < v5; ++v1) {
            j1 j10 = (j1)list2.get(v1);
            if(j10.getEffects$fragment_release().isEmpty()) {
                j10.complete$fragment_release();
            }
        }
    }

    public final void completeBack() {
        if(A0.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
        }
        this.e(this.c);
        this.commitEffects$fragment_release(this.c);
    }

    public static boolean d(List list0) {
        Iterator iterator1;
        Iterable iterable0;
        boolean z;
        Iterator iterator0 = list0.iterator();
        do {
            do {
                z = true;
            label_2:
                if(!iterator0.hasNext()) {
                    goto label_14;
                }
                Object object0 = iterator0.next();
                j1 j10 = (j1)object0;
                if(j10.getEffects$fragment_release().isEmpty()) {
                    z = false;
                    goto label_2;
                }
                iterable0 = j10.getEffects$fragment_release();
            }
            while(iterable0 instanceof Collection && ((Collection)iterable0).isEmpty());
            iterator1 = iterable0.iterator();
        label_9:
        }
        while(!iterator1.hasNext());
        Object object1 = iterator1.next();
        if(((e1)object1).isSeekingSupported()) {
            goto label_9;
        }
        z = false;
        goto label_2;
    label_14:
        if(z) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object2: list0) {
                n0.addAll(arrayList0, ((j1)object2).getEffects$fragment_release());
            }
            return !arrayList0.isEmpty();
        }
        return false;
    }

    public final void e(List list0) {
        int v = list0.size();
        for(int v2 = 0; v2 < v; ++v2) {
            ((j1)list0.get(v2)).onStart();
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            n0.addAll(arrayList0, ((j1)object0).getEffects$fragment_release());
        }
        List list1 = s0.toList(s0.toSet(arrayList0));
        int v3 = list1.size();
        for(int v1 = 0; v1 < v3; ++v1) {
            ((e1)list1.get(v1)).performStart(this.a);
        }
    }

    public final void enqueueAdd(SpecialEffectsController.Operation.State specialEffectsController$Operation$State0, N0 n00) {
        A.checkNotNullParameter(specialEffectsController$Operation$State0, "finalState");
        A.checkNotNullParameter(n00, "fragmentStateManager");
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + n00.c);
        }
        this.a(specialEffectsController$Operation$State0, SpecialEffectsController.Operation.LifecycleImpact.ADDING, n00);
    }

    public final void enqueueHide(N0 n00) {
        A.checkNotNullParameter(n00, "fragmentStateManager");
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + n00.c);
        }
        this.a(SpecialEffectsController.Operation.State.GONE, SpecialEffectsController.Operation.LifecycleImpact.NONE, n00);
    }

    public final void enqueueRemove(N0 n00) {
        A.checkNotNullParameter(n00, "fragmentStateManager");
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + n00.c);
        }
        this.a(SpecialEffectsController.Operation.State.REMOVED, SpecialEffectsController.Operation.LifecycleImpact.REMOVING, n00);
    }

    public final void enqueueShow(N0 n00) {
        A.checkNotNullParameter(n00, "fragmentStateManager");
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + n00.c);
        }
        this.a(SpecialEffectsController.Operation.State.VISIBLE, SpecialEffectsController.Operation.LifecycleImpact.NONE, n00);
    }

    public final void executePendingOperations() {
        boolean z;
        if(this.f) {
            return;
        }
        if(!this.a.isAttachedToWindow()) {
            this.forceCompleteAllOperations();
            this.e = false;
            return;
        }
        ArrayList arrayList0 = this.b;
        __monitor_enter(arrayList0);
        try {
            List list0 = s0.toMutableList(this.c);
            this.c.clear();
            Iterator iterator0 = list0.iterator();
            while(true) {
                z = true;
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object0 = iterator0.next();
                if(this.b.isEmpty() || !((j1)object0).getFragment().mTransitioning) {
                    z = false;
                }
                ((j1)object0).setSeeking$fragment_release(z);
            }
            for(Object object1: list0) {
                j1 j10 = (j1)object1;
                if(this.d) {
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + j10);
                    }
                    j10.complete$fragment_release();
                }
                else {
                    if(A0.isLoggingEnabled(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + j10);
                    }
                    j10.cancel(this.a);
                }
                this.d = false;
                if(!j10.isComplete()) {
                    this.c.add(j10);
                }
            }
            if(!this.b.isEmpty()) {
                this.f();
                List list1 = s0.toMutableList(this.b);
                if(list1.isEmpty()) {
                    goto label_75;
                }
                this.b.clear();
                this.c.addAll(list1);
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                this.collectEffects(list1, this.e);
                boolean z1 = l1.d(list1);
                boolean z2 = true;
                for(Object object2: list1) {
                    if(!((j1)object2).getFragment().mTransitioning) {
                        z2 = false;
                    }
                }
                if(!z2 || z1) {
                    z = false;
                }
                this.d = z;
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Operation seekable = " + z1 + " \ntransition = " + z2);
                }
                if(!z2) {
                    this.e(list1);
                    this.commitEffects$fragment_release(list1);
                }
                else if(z1) {
                    this.e(list1);
                    int v = list1.size();
                    for(int v1 = 0; v1 < v; ++v1) {
                        this.applyContainerChangesToOperation$fragment_release(((j1)list1.get(v1)));
                    }
                }
                this.e = false;
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                }
            }
            goto label_77;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(arrayList0);
        throw throwable0;
    label_75:
        __monitor_exit(arrayList0);
        return;
    label_77:
        __monitor_exit(arrayList0);
    }

    public final void f() {
        for(Object object0: this.b) {
            j1 j10 = (j1)object0;
            if(j10.getLifecycleImpact() == SpecialEffectsController.Operation.LifecycleImpact.ADDING) {
                View view0 = j10.getFragment().requireView();
                A.checkNotNullExpressionValue(view0, "fragment.requireView()");
                int v = view0.getVisibility();
                j10.mergeWith(SpecialEffectsController.Operation.State.Companion.from(v), SpecialEffectsController.Operation.LifecycleImpact.NONE);
            }
        }
    }

    public final void forceCompleteAllOperations() {
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean z = this.a.isAttachedToWindow();
        ArrayList arrayList0 = this.b;
        __monitor_enter(arrayList0);
        try {
            this.f();
            this.e(this.b);
            List list0 = s0.toMutableList(this.c);
            for(Object object0: list0) {
                ((j1)object0).setSeeking$fragment_release(false);
            }
            for(Object object1: list0) {
                j1 j10 = (j1)object1;
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: " + (z ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling running operation " + j10);
                }
                j10.cancel(this.a);
            }
            List list1 = s0.toMutableList(this.b);
            for(Object object2: list1) {
                ((j1)object2).setSeeking$fragment_release(false);
            }
            Iterator iterator3 = list1.iterator();
            while(true) {
                if(!iterator3.hasNext()) {
                    goto label_38;
                }
                Object object3 = iterator3.next();
                j1 j11 = (j1)object3;
                if(A0.isLoggingEnabled(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: " + (z ? "" : "Container " + this.a + " is not attached to window. ") + "Cancelling pending operation " + j11);
                }
                j11.cancel(this.a);
            }
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(arrayList0);
        throw throwable0;
    label_38:
        __monitor_exit(arrayList0);
    }

    public final void forcePostponedExecutePendingOperations() {
        if(this.f) {
            if(A0.isLoggingEnabled(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f = false;
            this.executePendingOperations();
        }
    }

    public final SpecialEffectsController.Operation.LifecycleImpact getAwaitingCompletionLifecycleImpact(N0 n00) {
        A.checkNotNullParameter(n00, "fragmentStateManager");
        A.checkNotNullExpressionValue(n00.c, "fragmentStateManager.fragment");
        j1 j10 = this.b(n00.c);
        SpecialEffectsController.Operation.LifecycleImpact specialEffectsController$Operation$LifecycleImpact0 = null;
        SpecialEffectsController.Operation.LifecycleImpact specialEffectsController$Operation$LifecycleImpact1 = j10 == null ? null : j10.getLifecycleImpact();
        j1 j11 = this.c(n00.c);
        if(j11 != null) {
            specialEffectsController$Operation$LifecycleImpact0 = j11.getLifecycleImpact();
        }
        int v = specialEffectsController$Operation$LifecycleImpact1 == null ? -1 : k1.$EnumSwitchMapping$0[specialEffectsController$Operation$LifecycleImpact1.ordinal()];
        return v != -1 && v != 1 ? specialEffectsController$Operation$LifecycleImpact1 : specialEffectsController$Operation$LifecycleImpact0;
    }

    public final ViewGroup getContainer() {
        return this.a;
    }

    public static final l1 getOrCreateController(ViewGroup viewGroup0, A0 a00) {
        return l1.Companion.getOrCreateController(viewGroup0, a00);
    }

    public static final l1 getOrCreateController(ViewGroup viewGroup0, m1 m10) {
        return l1.Companion.getOrCreateController(viewGroup0, m10);
    }

    public final boolean isPendingExecute() {
        return !this.b.isEmpty();
    }

    public final void markPostponedState() {
        Object object0;
        J j0;
        ArrayList arrayList0 = this.b;
        __monitor_enter(arrayList0);
        try {
            this.f();
            ListIterator listIterator0 = this.b.listIterator(this.b.size());
            do {
                j0 = null;
                if(!listIterator0.hasPrevious()) {
                    goto label_12;
                }
                object0 = listIterator0.previous();
                View view0 = ((j1)object0).getFragment().mView;
                A.checkNotNullExpressionValue(view0, "operation.fragment.mView");
                SpecialEffectsController.Operation.State specialEffectsController$Operation$State0 = SpecialEffectsController.Operation.State.Companion.asOperationState(view0);
            }
            while(((j1)object0).getFinalState() != SpecialEffectsController.Operation.State.VISIBLE || specialEffectsController$Operation$State0 == SpecialEffectsController.Operation.State.VISIBLE);
            goto label_13;
        label_12:
            object0 = null;
        label_13:
            if(((j1)object0) != null) {
                j0 = ((j1)object0).getFragment();
            }
            this.f = j0 == null ? false : j0.isPostponed();
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
        __monitor_exit(arrayList0);
    }

    public final void processProgress(d d0) {
        A.checkNotNullParameter(d0, "backEvent");
        if(A0.isLoggingEnabled(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + d0.getProgress());
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.c) {
            n0.addAll(arrayList0, ((j1)object0).getEffects$fragment_release());
        }
        List list0 = s0.toList(s0.toSet(arrayList0));
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((e1)list0.get(v1)).onProgress(d0, this.a);
        }
    }

    public final void updateOperationDirection(boolean z) {
        this.e = z;
    }
}

