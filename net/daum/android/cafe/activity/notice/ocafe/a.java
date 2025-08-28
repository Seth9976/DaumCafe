package net.daum.android.cafe.activity.notice.ocafe;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.lifecycle.J0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.s;
import o7.d;
import p7.m;
import r7.b;
import r7.c;

public abstract class a extends CafeBaseFragment implements c {
    public ContextWrapper h;
    public boolean i;
    public volatile m j;
    public final Object k;
    public boolean l;

    public a() {
        super();
        this.k = new Object();
        this.l = false;
    }

    public final m componentManager() {
        if(this.j == null) {
            Object object0 = this.k;
            __monitor_enter(object0);
            try {
                if(this.j == null) {
                    this.j = new m(this);
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.j;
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
        if(super.getContext() == null && !this.i) {
            return null;
        }
        this.l();
        return this.h;
    }

    @Override  // androidx.fragment.app.J
    public J0 getDefaultViewModelProviderFactory() {
        return d.getFragmentFactory(this, super.getDefaultViewModelProviderFactory());
    }

    public final void l() {
        if(this.h == null) {
            this.h = m.createContextWrapper(super.getContext(), this);
            this.i = l7.b.isFragmentGetContextFixDisabled(super.getContext());
        }
    }

    @Override  // androidx.fragment.app.J
    public void onAttach(Activity activity0) {
        super.onAttach(activity0);
        r7.d.checkState(this.h == null || m.findActivity(this.h) == activity0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        this.l();
        if(!this.l) {
            this.l = true;
            ((s)(((net.daum.android.cafe.activity.notice.ocafe.d)this.generatedComponent()))).injectNoticeOcafeActionFragment(((NoticeOcafeActionFragment)this));
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onAttach(Context context0) {
        super.onAttach(context0);
        this.l();
        if(!this.l) {
            this.l = true;
            ((s)(((net.daum.android.cafe.activity.notice.ocafe.d)this.generatedComponent()))).injectNoticeOcafeActionFragment(((NoticeOcafeActionFragment)this));
        }
    }

    @Override  // androidx.fragment.app.J
    public LayoutInflater onGetLayoutInflater(Bundle bundle0) {
        LayoutInflater layoutInflater0 = super.onGetLayoutInflater(bundle0);
        return layoutInflater0.cloneInContext(m.createContextWrapper(layoutInflater0, this));
    }
}

