package androidx.navigation;

import U7.a;
import U7.l;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.Lifecycle.State;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.StateFlowImpl;

public final class NavController.NavControllerNavigatorState extends B0 {
    public final Navigator g;
    public final NavController h;

    public NavController.NavControllerNavigatorState(NavController navController0, Navigator navigator0) {
        A.checkNotNullParameter(navigator0, "navigator");
        this.h = navController0;
        super();
        this.g = navigator0;
    }

    public final void addInternal(s s0) {
        A.checkNotNullParameter(s0, "backStackEntry");
        super.push(s0);
    }

    @Override  // androidx.navigation.B0
    public s createBackStackEntry(NavDestination navDestination0, Bundle bundle0) {
        A.checkNotNullParameter(navDestination0, "destination");
        Context context0 = this.h.getContext();
        Lifecycle.State lifecycle$State0 = this.h.getHostLifecycleState$navigation_runtime_release();
        B b0 = NavController.access$getViewModel$p(this.h);
        return p.create$default(s.Companion, context0, navDestination0, bundle0, lifecycle$State0, b0, null, null, 0x60, null);
    }

    public final Navigator getNavigator() {
        return this.g;
    }

    @Override  // androidx.navigation.B0
    public void markTransitionComplete(s s0) {
        A.checkNotNullParameter(s0, "entry");
        NavController navController0 = this.h;
        boolean z = A.areEqual(NavController.access$getEntrySavedState$p(navController0).get(s0), Boolean.TRUE);
        super.markTransitionComplete(s0);
        NavController.access$getEntrySavedState$p(navController0).remove(s0);
        if(!NavController.access$getBackQueue$p(navController0).contains(s0)) {
            navController0.unlinkChildFromParent$navigation_runtime_release(s0);
            if(s0.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                s0.setMaxLifecycle(Lifecycle.State.DESTROYED);
            }
            v v0 = NavController.access$getBackQueue$p(navController0);
            if(v0 == null || !v0.isEmpty()) {
                for(Object object0: v0) {
                    if(!A.areEqual(((s)object0).getId(), s0.getId())) {
                        continue;
                    }
                    navController0.updateBackStackLifecycle$navigation_runtime_release();
                    ((StateFlowImpl)NavController.access$get_visibleEntries$p(navController0)).tryEmit(navController0.populateVisibleEntries$navigation_runtime_release());
                    return;
                }
            }
            if(!z) {
                B b0 = NavController.access$getViewModel$p(navController0);
                if(b0 != null) {
                    b0.clear(s0.getId());
                }
            }
            navController0.updateBackStackLifecycle$navigation_runtime_release();
            ((StateFlowImpl)NavController.access$get_visibleEntries$p(navController0)).tryEmit(navController0.populateVisibleEntries$navigation_runtime_release());
            return;
        }
        if(!this.isNavigating()) {
            navController0.updateBackStackLifecycle$navigation_runtime_release();
            ((StateFlowImpl)NavController.access$get_currentBackStack$p(navController0)).tryEmit(s0.toMutableList(NavController.access$getBackQueue$p(navController0)));
            ((StateFlowImpl)NavController.access$get_visibleEntries$p(navController0)).tryEmit(navController0.populateVisibleEntries$navigation_runtime_release());
        }
    }

    @Override  // androidx.navigation.B0
    public void pop(s s0, boolean z) {
        A.checkNotNullParameter(s0, "popUpTo");
        NavController navController0 = this.h;
        Navigator navigator0 = NavController.access$get_navigatorProvider$p(navController0).getNavigator(s0.getDestination().getNavigatorName());
        NavController.access$getEntrySavedState$p(navController0).put(s0, Boolean.valueOf(z));
        if(A.areEqual(navigator0, this.g)) {
            l l0 = NavController.access$getPopFromBackStackHandler$p(navController0);
            if(l0 != null) {
                l0.invoke(s0);
                super.pop(s0, z);
                return;
            }
            navController0.popBackStackFromNavigator$navigation_runtime_release(s0, new a(s0, z) {
                final s $popUpTo;
                final boolean $saveState;

                {
                    NavController.NavControllerNavigatorState.this = navController$NavControllerNavigatorState0;
                    this.$popUpTo = s0;
                    this.$saveState = z;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    NavController.NavControllerNavigatorState.this.super.pop(this.$popUpTo, this.$saveState);
                }
            });
            return;
        }
        Object object0 = NavController.access$getNavigatorState$p(navController0).get(navigator0);
        A.checkNotNull(object0);
        ((NavController.NavControllerNavigatorState)object0).pop(s0, z);
    }

    @Override  // androidx.navigation.B0
    public void popWithTransition(s s0, boolean z) {
        A.checkNotNullParameter(s0, "popUpTo");
        super.popWithTransition(s0, z);
    }

    @Override  // androidx.navigation.B0
    public void prepareForTransition(s s0) {
        A.checkNotNullParameter(s0, "entry");
        super.prepareForTransition(s0);
        if(!NavController.access$getBackQueue$p(this.h).contains(s0)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        s0.setMaxLifecycle(Lifecycle.State.STARTED);
    }

    @Override  // androidx.navigation.B0
    public void push(s s0) {
        A.checkNotNullParameter(s0, "backStackEntry");
        NavController navController0 = this.h;
        Navigator navigator0 = NavController.access$get_navigatorProvider$p(navController0).getNavigator(s0.getDestination().getNavigatorName());
        if(A.areEqual(navigator0, this.g)) {
            l l0 = NavController.access$getAddToBackStackHandler$p(navController0);
            if(l0 != null) {
                l0.invoke(s0);
                this.addInternal(s0);
                return;
            }
            Log.i("NavController", "Ignoring add of destination " + s0.getDestination() + " outside of the call to navigate(). ");
            return;
        }
        Object object0 = NavController.access$getNavigatorState$p(navController0).get(navigator0);
        if(object0 == null) {
            throw new IllegalStateException(("NavigatorBackStack for " + s0.getDestination().getNavigatorName() + " should already be created").toString());
        }
        ((NavController.NavControllerNavigatorState)object0).push(s0);
    }
}

