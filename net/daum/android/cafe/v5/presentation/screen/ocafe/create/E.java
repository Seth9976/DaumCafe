package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.J0;
import net.daum.android.cafe.s;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import o7.d;
import p7.m;
import r7.b;
import r7.c;

public abstract class e extends CafeNewBaseFragment implements c {
    public ContextWrapper l;
    public boolean m;
    public volatile m n;
    public final Object o;
    public boolean p;

    public e() {
        super();
        this.o = new Object();
        this.p = false;
    }

    public final m componentManager() {
        if(this.n == null) {
            Object object0 = this.o;
            __monitor_enter(object0);
            try {
                if(this.n == null) {
                    this.n = new m(this);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.n;
    }

    @Override  // r7.c
    public b componentManager() {
        return this.componentManager();
    }

    @Override  // r7.c
    public final Object generatedComponent() {
        return this.componentManager().generatedComponent();
    }

    @Override  // androidx.fragment.app.J
    public Context getContext() {
        if(super.getContext() == null && !this.m) {
            return null;
        }
        this.l();
        return this.l;
    }

    @Override  // androidx.fragment.app.J
    public J0 getDefaultViewModelProviderFactory() {
        return d.getFragmentFactory(this, super.getDefaultViewModelProviderFactory());
    }

    public final void l() {
        if(this.l == null) {
            this.l = m.createContextWrapper(super.getContext(), this);
            this.m = l7.b.isFragmentGetContextFixDisabled(super.getContext());
        }
    }

    @Override  // androidx.fragment.app.J
    public void onAttach(Activity activity0) {
        super.onAttach(activity0);
        r7.d.checkState(this.l == null || m.findActivity(this.l) == activity0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        this.l();
        if(!this.p) {
            this.p = true;
            ((s)(((A)this.generatedComponent()))).injectOcafeCreateOtableStep1SelectTypeFragment(((OcafeCreateOtableStep1SelectTypeFragment)this));
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onAttach(Context context0) {
        super.onAttach(context0);
        this.l();
        if(!this.p) {
            this.p = true;
            ((s)(((A)this.generatedComponent()))).injectOcafeCreateOtableStep1SelectTypeFragment(((OcafeCreateOtableStep1SelectTypeFragment)this));
        }
    }

    @Override  // androidx.fragment.app.J
    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
        LayoutInflater layoutInflater0 = super.onGetLayoutInflater(bundle0);
        return layoutInflater0.cloneInContext(m.createContextWrapper(layoutInflater0, this));
    }
}

