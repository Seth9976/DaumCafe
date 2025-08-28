package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.savedstate.h;
import androidx.savedstate.k;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import n1.c;

public final class x0 extends M0 implements J0 {
    public final Application a;
    public final G0 b;
    public final Bundle c;
    public final y d;
    public final h e;

    public x0() {
        super();
        this.b = new G0();
    }

    public x0(Application application0, k k0) {
        A.checkNotNullParameter(k0, "owner");
        this(application0, k0, null);
    }

    @SuppressLint({"LambdaLast"})
    public x0(Application application0, k k0, Bundle bundle0) {
        A.checkNotNullParameter(k0, "owner");
        super();
        this.e = k0.getSavedStateRegistry();
        this.d = k0.getLifecycle();
        this.c = bundle0;
        this.a = application0;
        this.b = application0 == null ? new G0() : G0.Companion.getInstance(application0);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0) {
        A.checkNotNullParameter(class0, "modelClass");
        String s = class0.getCanonicalName();
        if(s == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return this.create(s, class0);
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(Class class0, c c0) {
        A.checkNotNullParameter(class0, "modelClass");
        A.checkNotNullParameter(c0, "extras");
        String s = (String)c0.get(L0.VIEW_MODEL_KEY);
        if(s == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if(c0.get(v0.SAVED_STATE_REGISTRY_OWNER_KEY) != null && c0.get(v0.VIEW_MODEL_STORE_OWNER_KEY) != null) {
            Application application0 = (Application)c0.get(G0.APPLICATION_KEY);
            boolean z = b.class.isAssignableFrom(class0);
            Constructor constructor0 = !z || application0 == null ? y0.findMatchingConstructor(class0, y0.access$getVIEWMODEL_SIGNATURE$p()) : y0.findMatchingConstructor(class0, y0.access$getANDROID_VIEWMODEL_SIGNATURE$p());
            if(constructor0 == null) {
                return this.b.create(class0, c0);
            }
            return !z || application0 == null ? y0.newInstance(class0, constructor0, new Object[]{v0.createSavedStateHandle(c0)}) : y0.newInstance(class0, constructor0, new Object[]{application0, v0.createSavedStateHandle(c0)});
        }
        if(this.d == null) {
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        return this.create(s, class0);
    }

    public final D0 create(String s, Class class0) {
        D0 d00;
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(class0, "modelClass");
        y y0 = this.d;
        if(y0 == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean z = b.class.isAssignableFrom(class0);
        Application application0 = this.a;
        Constructor constructor0 = !z || application0 == null ? y0.findMatchingConstructor(class0, y0.access$getVIEWMODEL_SIGNATURE$p()) : y0.findMatchingConstructor(class0, y0.access$getANDROID_VIEWMODEL_SIGNATURE$p());
        if(constructor0 == null) {
            return application0 == null ? L0.Companion.getInstance().create(class0) : this.b.create(class0);
        }
        A.checkNotNull(this.e);
        t0 t00 = u.create(this.e, y0, s, this.c);
        if(!z || application0 == null) {
            d00 = y0.newInstance(class0, constructor0, new Object[]{t00.getHandle()});
        }
        else {
            A.checkNotNull(application0);
            d00 = y0.newInstance(class0, constructor0, new Object[]{application0, t00.getHandle()});
        }
        d00.addCloseable("androidx.lifecycle.savedstate.vm.tag", t00);
        return d00;
    }

    @Override  // androidx.lifecycle.J0
    public D0 create(d d0, c c0) {
        return J0.super.create(d0, c0);
    }

    @Override  // androidx.lifecycle.M0
    public void onRequery(D0 d00) {
        A.checkNotNullParameter(d00, "viewModel");
        y y0 = this.d;
        if(y0 != null) {
            A.checkNotNull(this.e);
            A.checkNotNull(y0);
            u.attachHandleIfNeeded(d00, this.e, y0);
        }
    }
}

