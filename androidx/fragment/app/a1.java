package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.G0;
import androidx.lifecycle.J0;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.lifecycle.v0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y;
import androidx.savedstate.h;
import androidx.savedstate.j;
import androidx.savedstate.k;
import n1.c;
import n1.f;

public final class a1 implements P0, r, k {
    public final J b;
    public final O0 c;
    public final n d;
    public J0 e;
    public androidx.lifecycle.J f;
    public j g;

    public a1(J j0, O0 o00, n n0) {
        super();
        this.f = null;
        this.g = null;
        this.b = j0;
        this.c = o00;
        this.d = n0;
    }

    public final void a(Lifecycle.Event lifecycle$Event0) {
        this.f.handleLifecycleEvent(lifecycle$Event0);
    }

    public final void b() {
        if(this.f == null) {
            this.f = new androidx.lifecycle.J(this);
            j j0 = j.create(this);
            this.g = j0;
            j0.performAttach();
            this.d.run();
        }
    }

    @Override  // androidx.lifecycle.r
    public c getDefaultViewModelCreationExtras() {
        Application application0;
        J j0 = this.b;
        for(Context context0 = j0.requireContext().getApplicationContext(); true; context0 = ((ContextWrapper)context0).getBaseContext()) {
            application0 = null;
            if(!(context0 instanceof ContextWrapper)) {
                break;
            }
            if(context0 instanceof Application) {
                application0 = (Application)context0;
                break;
            }
        }
        c c0 = new f();
        if(application0 != null) {
            ((f)c0).set(G0.APPLICATION_KEY, application0);
        }
        ((f)c0).set(v0.SAVED_STATE_REGISTRY_OWNER_KEY, j0);
        ((f)c0).set(v0.VIEW_MODEL_STORE_OWNER_KEY, this);
        if(j0.getArguments() != null) {
            ((f)c0).set(v0.DEFAULT_ARGS_KEY, j0.getArguments());
        }
        return c0;
    }

    @Override  // androidx.lifecycle.r
    public J0 getDefaultViewModelProviderFactory() {
        Application application0;
        J j0 = this.b;
        J0 j00 = j0.getDefaultViewModelProviderFactory();
        if(!j00.equals(j0.mDefaultFactory)) {
            this.e = j00;
            return j00;
        }
        if(this.e == null) {
            for(Context context0 = j0.requireContext().getApplicationContext(); true; context0 = ((ContextWrapper)context0).getBaseContext()) {
                application0 = null;
                if(!(context0 instanceof ContextWrapper)) {
                    break;
                }
                if(context0 instanceof Application) {
                    application0 = (Application)context0;
                    break;
                }
            }
            this.e = new x0(application0, j0, j0.getArguments());
        }
        return this.e;
    }

    @Override  // androidx.savedstate.k
    public y getLifecycle() {
        this.b();
        return this.f;
    }

    @Override  // androidx.savedstate.k
    public h getSavedStateRegistry() {
        this.b();
        return this.g.getSavedStateRegistry();
    }

    @Override  // androidx.lifecycle.P0
    public O0 getViewModelStore() {
        this.b();
        return this.c;
    }
}

