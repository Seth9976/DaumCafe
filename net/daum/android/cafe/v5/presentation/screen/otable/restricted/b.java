package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.J0;
import net.daum.android.cafe.s;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableBaseFragment;
import o7.d;
import p7.m;
import r7.c;

public abstract class b extends OtableBaseFragment implements c {
    public ContextWrapper m;
    public boolean n;
    public volatile m o;
    public final Object p;
    public boolean q;

    public b() {
        super();
        this.p = new Object();
        this.q = false;
    }

    public final m componentManager() {
        if(this.o == null) {
            Object object0 = this.p;
            __monitor_enter(object0);
            try {
                if(this.o == null) {
                    this.o = new m(this);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.o;
    }

    @Override  // r7.c
    public r7.b componentManager() {
        return this.componentManager();
    }

    @Override  // r7.c
    public final Object generatedComponent() {
        return this.componentManager().generatedComponent();
    }

    @Override  // androidx.fragment.app.J
    public Context getContext() {
        if(super.getContext() == null && !this.n) {
            return null;
        }
        this.l();
        return this.m;
    }

    @Override  // androidx.fragment.app.J
    public J0 getDefaultViewModelProviderFactory() {
        return d.getFragmentFactory(this, super.getDefaultViewModelProviderFactory());
    }

    public final void l() {
        if(this.m == null) {
            this.m = m.createContextWrapper(super.getContext(), this);
            this.n = l7.b.isFragmentGetContextFixDisabled(super.getContext());
        }
    }

    @Override  // androidx.fragment.app.J
    public void onAttach(Activity activity0) {
        super.onAttach(activity0);
        r7.d.checkState(this.m == null || m.findActivity(this.m) == activity0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        this.l();
        if(!this.q) {
            this.q = true;
            ((s)(((i)this.generatedComponent()))).injectOtableRestrictedHomeFragment(((OtableRestrictedHomeFragment)this));
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onAttach(Context context0) {
        super.onAttach(context0);
        this.l();
        if(!this.q) {
            this.q = true;
            ((s)(((i)this.generatedComponent()))).injectOtableRestrictedHomeFragment(((OtableRestrictedHomeFragment)this));
        }
    }

    @Override  // androidx.fragment.app.J
    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
        LayoutInflater layoutInflater0 = super.onGetLayoutInflater(bundle0);
        return layoutInflater0.cloneInContext(m.createContextWrapper(layoutInflater0, this));
    }
}

