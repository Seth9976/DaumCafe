package net.daum.android.cafe.v5.presentation.screen.drawer;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import l7.b;
import net.daum.android.cafe.s;
import net.daum.android.cafe.v5.presentation.screen.otable.y;
import p7.m;
import r7.d;

public abstract class c extends y {
    public ContextWrapper s;
    public boolean t;
    public boolean u;

    public c() {
        super();
        this.u = false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.c
    public Context getContext() {
        if(super.getContext() == null && !this.t) {
            return null;
        }
        this.n();
        return this.s;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.c
    public final void m() {
        if(!this.u) {
            this.u = true;
            ((s)(((net.daum.android.cafe.v5.presentation.screen.drawer.s)this.generatedComponent()))).injectOcafeDrawerFragment(((OcafeDrawerFragment)this));
        }
    }

    public final void n() {
        if(this.s == null) {
            this.s = m.createContextWrapper(super.getContext(), this);
            this.t = b.isFragmentGetContextFixDisabled(super.getContext());
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.c
    public void onAttach(Activity activity0) {
        super.onAttach(activity0);
        d.checkState(this.s == null || m.findActivity(this.s) == activity0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        this.n();
        this.m();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.c
    public void onAttach(Context context0) {
        super.onAttach(context0);
        this.n();
        this.m();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.c
    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
        LayoutInflater layoutInflater0 = super.onGetLayoutInflater(bundle0);
        return layoutInflater0.cloneInContext(m.createContextWrapper(layoutInflater0, this));
    }
}

