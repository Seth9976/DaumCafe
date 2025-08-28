package androidx.navigation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.F;
import androidx.lifecycle.G0;
import androidx.lifecycle.J0;
import androidx.lifecycle.J;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r;
import androidx.lifecycle.v0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y;
import androidx.savedstate.h;
import androidx.savedstate.j;
import androidx.savedstate.k;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import n1.c;
import n1.f;

public final class s implements F, P0, r, k {
    public static final p Companion;
    public final Context b;
    public NavDestination c;
    public final Bundle d;
    public Lifecycle.State e;
    public final u0 f;
    public final String g;
    public final Bundle h;
    public final J i;
    public final j j;
    public boolean k;
    public final l l;
    public Lifecycle.State m;
    public final x0 n;

    static {
        s.Companion = new p(null);
    }

    public s(Context context0, NavDestination navDestination0, Bundle bundle0, Lifecycle.State lifecycle$State0, u0 u00, String s, Bundle bundle1) {
        super();
        this.b = context0;
        this.c = navDestination0;
        this.d = bundle0;
        this.e = lifecycle$State0;
        this.f = u00;
        this.g = s;
        this.h = bundle1;
        this.i = new J(this);
        this.j = j.Companion.create(this);
        l l0 = n.lazy(new NavBackStackEntry.defaultFactory.2(this));
        this.l = n.lazy(new NavBackStackEntry.savedStateHandle.2(this));
        this.m = Lifecycle.State.INITIALIZED;
        this.n = (x0)l0.getValue();
    }

    public s(Context context0, NavDestination navDestination0, Bundle bundle0, Lifecycle.State lifecycle$State0, u0 u00, String s, Bundle bundle1, kotlin.jvm.internal.s s1) {
        this(context0, navDestination0, bundle0, lifecycle$State0, u00, s, bundle1);
    }

    public s(s s0, Bundle bundle0) {
        A.checkNotNullParameter(s0, "entry");
        this(s0.b, s0.c, bundle0, s0.e, s0.f, s0.g, s0.h);
        this.e = s0.e;
        this.setMaxLifecycle(s0.m);
    }

    public s(s s0, Bundle bundle0, int v, kotlin.jvm.internal.s s1) {
        if((v & 2) != 0) {
            bundle0 = s0.getArguments();
        }
        this(s0, bundle0);
    }

    public static final Context access$getContext$p(s s0) {
        return s0.b;
    }

    public static final boolean access$getSavedStateRegistryAttached$p(s s0) {
        return s0.k;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 != null && object0 instanceof s && A.areEqual(this.g, ((s)object0).g) && A.areEqual(this.c, ((s)object0).c) && A.areEqual(this.getLifecycle(), ((s)object0).getLifecycle()) && A.areEqual(this.getSavedStateRegistry(), ((s)object0).getSavedStateRegistry())) {
            Bundle bundle0 = this.d;
            Bundle bundle1 = ((s)object0).d;
            if(A.areEqual(bundle0, bundle1)) {
                return true;
            }
            if(bundle0 != null) {
                Set set0 = bundle0.keySet();
                if(set0 != null) {
                    if(!(set0 instanceof Collection) || !set0.isEmpty()) {
                        for(Object object1: set0) {
                            if(!A.areEqual(bundle0.get(((String)object1)), (bundle1 == null ? null : bundle1.get(((String)object1))))) {
                                return false;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final Bundle getArguments() {
        return this.d == null ? null : new Bundle(this.d);
    }

    @Override  // androidx.lifecycle.r
    public c getDefaultViewModelCreationExtras() {
        Application application0 = null;
        c c0 = new f(null, 1, null);
        Context context0 = this.b == null ? null : this.b.getApplicationContext();
        if(context0 instanceof Application) {
            application0 = (Application)context0;
        }
        if(application0 != null) {
            ((f)c0).set(G0.APPLICATION_KEY, application0);
        }
        ((f)c0).set(v0.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        ((f)c0).set(v0.VIEW_MODEL_STORE_OWNER_KEY, this);
        Bundle bundle0 = this.getArguments();
        if(bundle0 != null) {
            ((f)c0).set(v0.DEFAULT_ARGS_KEY, bundle0);
        }
        return c0;
    }

    @Override  // androidx.lifecycle.r
    public J0 getDefaultViewModelProviderFactory() {
        return this.n;
    }

    public final NavDestination getDestination() {
        return this.c;
    }

    public final String getId() {
        return this.g;
    }

    @Override  // androidx.lifecycle.F, androidx.savedstate.k
    public y getLifecycle() {
        return this.i;
    }

    public final Lifecycle.State getMaxLifecycle() {
        return this.m;
    }

    public final r0 getSavedStateHandle() {
        return (r0)this.l.getValue();
    }

    @Override  // androidx.savedstate.k
    public h getSavedStateRegistry() {
        return this.j.getSavedStateRegistry();
    }

    @Override  // androidx.lifecycle.P0
    public O0 getViewModelStore() {
        if(!this.k) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry\'s ViewModels until it is added to the NavController\'s back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if(this.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry\'s ViewModels after the NavBackStackEntry is destroyed.");
        }
        u0 u00 = this.f;
        if(u00 == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        return ((B)u00).getViewModelStore(this.g);
    }

    public final void handleLifecycleEvent(Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(lifecycle$Event0, "event");
        this.e = lifecycle$Event0.getTargetState();
        this.updateState();
    }

    @Override
    public int hashCode() {
        int v = this.c.hashCode() + this.g.hashCode() * 0x1F;
        Bundle bundle0 = this.d;
        if(bundle0 != null) {
            Set set0 = bundle0.keySet();
            if(set0 != null) {
                for(Object object0: set0) {
                    Object object1 = bundle0.get(((String)object0));
                    v = v * 0x1F + (object1 == null ? 0 : object1.hashCode());
                }
            }
        }
        return this.getSavedStateRegistry().hashCode() + (this.getLifecycle().hashCode() + v * 0x1F) * 0x1F;
    }

    public final void saveState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outBundle");
        this.j.performSave(bundle0);
    }

    public final void setDestination(NavDestination navDestination0) {
        A.checkNotNullParameter(navDestination0, "<set-?>");
        this.c = navDestination0;
    }

    public final void setMaxLifecycle(Lifecycle.State lifecycle$State0) {
        A.checkNotNullParameter(lifecycle$State0, "maxState");
        this.m = lifecycle$State0;
        this.updateState();
    }

    @Override
    public String toString() {
        String s = s.class.getSimpleName() + ("(" + this.g + ')') + " destination=" + this.c;
        A.checkNotNullExpressionValue(s, "sb.toString()");
        return s;
    }

    public final void updateState() {
        if(!this.k) {
            j j0 = this.j;
            j0.performAttach();
            this.k = true;
            if(this.f != null) {
                v0.enableSavedStateHandles(this);
            }
            j0.performRestore(this.h);
        }
        J j1 = this.i;
        if(this.e.ordinal() < this.m.ordinal()) {
            j1.setCurrentState(this.e);
            return;
        }
        j1.setCurrentState(this.m);
    }
}

