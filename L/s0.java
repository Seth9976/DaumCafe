package l;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;
import p.b;
import p.c;
import p.k;
import q.B;
import q.L;
import q.n;
import q.p;

public final class s0 extends c implements n {
    public final Context d;
    public final p e;
    public b f;
    public WeakReference g;
    public final u0 h;

    public s0(u0 u00, Context context0, b b0) {
        this.h = u00;
        super();
        this.d = context0;
        this.f = b0;
        p p0 = new p(context0).setDefaultShowAsAction(1);
        this.e = p0;
        p0.setCallback(this);
    }

    public boolean dispatchOnCreate() {
        boolean z;
        p p0 = this.e;
        p0.stopDispatchingItemsChanged();
        try {
            z = this.f.onCreateActionMode(this, p0);
        }
        catch(Throwable throwable0) {
            p0.startDispatchingItemsChanged();
            throw throwable0;
        }
        p0.startDispatchingItemsChanged();
        return z;
    }

    @Override  // p.c
    public void finish() {
        u0 u00 = this.h;
        if(u00.n != this) {
            return;
        }
        if(u00.v || u00.w) {
            u00.o = this;
            u00.p = this.f;
        }
        else {
            this.f.onDestroyActionMode(this);
        }
        this.f = null;
        u00.animateToMode(false);
        u00.g.closeMode();
        u00.d.setHideOnContentScrollEnabled(u00.B);
        u00.n = null;
    }

    @Override  // p.c
    public View getCustomView() {
        return this.g == null ? null : ((View)this.g.get());
    }

    @Override  // p.c
    public Menu getMenu() {
        return this.e;
    }

    @Override  // p.c
    public MenuInflater getMenuInflater() {
        return new k(this.d);
    }

    @Override  // p.c
    public CharSequence getSubtitle() {
        return this.h.g.getSubtitle();
    }

    @Override  // p.c
    public CharSequence getTitle() {
        return this.h.g.getTitle();
    }

    @Override  // p.c
    public void invalidate() {
        if(this.h.n != this) {
            return;
        }
        p p0 = this.e;
        p0.stopDispatchingItemsChanged();
        try {
            this.f.onPrepareActionMode(this, p0);
        }
        catch(Throwable throwable0) {
            p0.startDispatchingItemsChanged();
            throw throwable0;
        }
        p0.startDispatchingItemsChanged();
    }

    @Override  // p.c
    public boolean isTitleOptional() {
        return this.h.g.isTitleOptional();
    }

    public void onCloseMenu(p p0, boolean z) {
    }

    public void onCloseSubMenu(L l0) {
    }

    @Override  // q.n
    public boolean onMenuItemSelected(p p0, MenuItem menuItem0) {
        return this.f == null ? false : this.f.onActionItemClicked(this, menuItem0);
    }

    @Override  // q.n
    public void onMenuModeChange(p p0) {
        if(this.f == null) {
            return;
        }
        this.invalidate();
        this.h.g.showOverflowMenu();
    }

    public boolean onSubMenuSelected(L l0) {
        if(this.f == null) {
            return false;
        }
        if(!l0.hasVisibleItems()) {
            return true;
        }
        new B(this.h.getThemedContext(), l0).show();
        return true;
    }

    @Override  // p.c
    public void setCustomView(View view0) {
        this.h.g.setCustomView(view0);
        this.g = new WeakReference(view0);
    }

    @Override  // p.c
    public void setSubtitle(int v) {
        this.setSubtitle(this.h.a.getResources().getString(v));
    }

    @Override  // p.c
    public void setSubtitle(CharSequence charSequence0) {
        this.h.g.setSubtitle(charSequence0);
    }

    @Override  // p.c
    public void setTitle(int v) {
        this.setTitle(this.h.a.getResources().getString(v));
    }

    @Override  // p.c
    public void setTitle(CharSequence charSequence0) {
        this.h.g.setTitle(charSequence0);
    }

    @Override  // p.c
    public void setTitleOptionalHint(boolean z) {
        super.setTitleOptionalHint(z);
        this.h.g.setTitleOptional(z);
    }
}

