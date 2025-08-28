package net.daum.android.cafe.v5.presentation.screen.ocafe.certified;

import Id.h;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.J0;
import net.daum.android.cafe.s;
import o7.d;
import r7.b;
import r7.c;

public abstract class m extends h implements c {
    public ContextWrapper c;
    public boolean d;
    public volatile p7.m e;
    public final Object f;
    public boolean g;

    public m() {
        super();
        this.f = new Object();
        this.g = false;
    }

    public final p7.m componentManager() {
        if(this.e == null) {
            Object object0 = this.f;
            __monitor_enter(object0);
            try {
                if(this.e == null) {
                    this.e = new p7.m(this);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.e;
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
        if(super.getContext() == null && !this.d) {
            return null;
        }
        this.i();
        return this.c;
    }

    @Override  // androidx.fragment.app.J
    public J0 getDefaultViewModelProviderFactory() {
        return d.getFragmentFactory(this, super.getDefaultViewModelProviderFactory());
    }

    public final void i() {
        if(this.c == null) {
            this.c = p7.m.createContextWrapper(super.getContext(), this);
            this.d = l7.b.isFragmentGetContextFixDisabled(super.getContext());
        }
    }

    @Override  // androidx.fragment.app.J
    public void onAttach(Activity activity0) {
        super.onAttach(activity0);
        r7.d.checkState(this.c == null || p7.m.findActivity(this.c) == activity0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        this.i();
        if(!this.g) {
            this.g = true;
            ((s)(((net.daum.android.cafe.v5.presentation.screen.ocafe.certified.b)this.generatedComponent()))).injectCertifiedTableCertifyFragment(((CertifiedTableCertifyFragment)this));
        }
    }

    @Override  // androidx.fragment.app.v
    public void onAttach(Context context0) {
        super.onAttach(context0);
        this.i();
        if(!this.g) {
            this.g = true;
            ((s)(((net.daum.android.cafe.v5.presentation.screen.ocafe.certified.b)this.generatedComponent()))).injectCertifiedTableCertifyFragment(((CertifiedTableCertifyFragment)this));
        }
    }

    @Override  // androidx.fragment.app.v
    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
        LayoutInflater layoutInflater0 = super.onGetLayoutInflater(bundle0);
        return layoutInflater0.cloneInContext(p7.m.createContextWrapper(layoutInflater0, this));
    }
}

