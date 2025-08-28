package androidx.lifecycle;

import android.os.Bundle;
import androidx.savedstate.h;
import androidx.savedstate.k;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import n1.c;

public abstract class a extends M0 implements J0 {
    private Bundle defaultArgs;
    private y lifecycle;
    private h savedStateRegistry;

    public a() {
        super();
    }

    public a(k k0, Bundle bundle0) {
        A.checkNotNullParameter(k0, "owner");
        super();
        this.savedStateRegistry = k0.getSavedStateRegistry();
        this.lifecycle = k0.getLifecycle();
        this.defaultArgs = bundle0;
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0) {
        A.checkNotNullParameter(class0, "modelClass");
        String s = class0.getCanonicalName();
        if(s == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        if(this.lifecycle == null) {
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        h h0 = this.savedStateRegistry;
        A.checkNotNull(h0);
        y y0 = this.lifecycle;
        A.checkNotNull(y0);
        t0 t00 = u.create(h0, y0, s, this.defaultArgs);
        D0 d00 = this.create(s, class0, t00.getHandle());
        d00.addCloseable("androidx.lifecycle.savedstate.vm.tag", t00);
        return d00;
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0, c c0) {
        A.checkNotNullParameter(class0, "modelClass");
        A.checkNotNullParameter(c0, "extras");
        String s = (String)c0.get(L0.VIEW_MODEL_KEY);
        if(s == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        h h0 = this.savedStateRegistry;
        if(h0 != null) {
            A.checkNotNull(h0);
            y y0 = this.lifecycle;
            A.checkNotNull(y0);
            t0 t00 = u.create(h0, y0, s, this.defaultArgs);
            D0 d00 = this.create(s, class0, t00.getHandle());
            d00.addCloseable("androidx.lifecycle.savedstate.vm.tag", t00);
            return d00;
        }
        return this.create(s, class0, v0.createSavedStateHandle(c0));
    }

    public abstract D0 create(String arg1, Class arg2, r0 arg3);

    @Override  // androidx.lifecycle.J0
    public D0 create(d d0, c c0) {
        return J0.super.create(d0, c0);
    }

    @Override  // androidx.lifecycle.M0
    public void onRequery(D0 d00) {
        A.checkNotNullParameter(d00, "viewModel");
        h h0 = this.savedStateRegistry;
        if(h0 != null) {
            A.checkNotNull(h0);
            y y0 = this.lifecycle;
            A.checkNotNull(y0);
            u.attachHandleIfNeeded(d00, h0, y0);
        }
    }
}

