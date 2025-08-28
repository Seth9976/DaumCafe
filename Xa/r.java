package Xa;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.J0;
import net.daum.android.cafe.s;
import o7.d;
import p7.m;
import r7.b;
import r7.c;

public abstract class r extends B implements c {
    public ContextWrapper t;
    public boolean u;
    public volatile m v;
    public final Object w;
    public boolean x;

    public r() {
        super();
        this.w = new Object();
        this.x = false;
    }

    public final m componentManager() {
        if(this.v == null) {
            Object object0 = this.w;
            __monitor_enter(object0);
            try {
                if(this.v == null) {
                    this.v = new m(this);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.v;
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
        if(super.getContext() == null && !this.u) {
            return null;
        }
        this.l();
        return this.t;
    }

    @Override  // androidx.fragment.app.J
    public J0 getDefaultViewModelProviderFactory() {
        return d.getFragmentFactory(this, super.getDefaultViewModelProviderFactory());
    }

    public final void l() {
        if(this.t == null) {
            this.t = m.createContextWrapper(super.getContext(), this);
            this.u = l7.b.isFragmentGetContextFixDisabled(super.getContext());
        }
    }

    @Override  // androidx.fragment.app.J
    public void onAttach(Activity activity0) {
        super.onAttach(activity0);
        r7.d.checkState(this.t == null || m.findActivity(this.t) == activity0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        this.l();
        if(!this.x) {
            this.x = true;
            ((s)(((Xa.d)this.generatedComponent()))).injectCafesAndTableSearchableSelectFragment(((Xa.c)this));
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onAttach(Context context0) {
        super.onAttach(context0);
        this.l();
        if(!this.x) {
            this.x = true;
            ((s)(((Xa.d)this.generatedComponent()))).injectCafesAndTableSearchableSelectFragment(((Xa.c)this));
        }
    }

    @Override  // androidx.fragment.app.J
    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
        LayoutInflater layoutInflater0 = super.onGetLayoutInflater(bundle0);
        return layoutInflater0.cloneInContext(m.createContextWrapper(layoutInflater0, this));
    }
}

