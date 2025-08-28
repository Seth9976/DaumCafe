package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import l7.b;
import net.daum.android.cafe.s;
import net.daum.android.cafe.v5.presentation.base.n;
import p7.m;
import r7.d;

public abstract class c extends n {
    public ContextWrapper r;
    public boolean s;
    public boolean t;

    public c() {
        super();
        this.t = false;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.U
    public Context getContext() {
        if(super.getContext() == null && !this.s) {
            return null;
        }
        this.o();
        return this.r;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.U
    public final void m() {
        if(!this.t) {
            this.t = true;
            ((s)(((net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.n)this.generatedComponent()))).injectOcafeProfileCommentsFragment(((OcafeProfileCommentsFragment)this));
        }
    }

    public final void o() {
        if(this.r == null) {
            this.r = m.createContextWrapper(super.getContext(), this);
            this.s = b.isFragmentGetContextFixDisabled(super.getContext());
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.U
    public void onAttach(Activity activity0) {
        super.onAttach(activity0);
        d.checkState(this.r == null || m.findActivity(this.r) == activity0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        this.o();
        this.m();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.U
    public void onAttach(Context context0) {
        super.onAttach(context0);
        this.o();
        this.m();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.U
    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
        LayoutInflater layoutInflater0 = super.onGetLayoutInflater(bundle0);
        return layoutInflater0.cloneInContext(m.createContextWrapper(layoutInflater0, this));
    }
}

