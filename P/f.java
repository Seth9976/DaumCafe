package p;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import q.B;
import q.L;
import q.n;
import q.p;

public final class f extends c implements n {
    public final Context d;
    public final ActionBarContextView e;
    public final b f;
    public WeakReference g;
    public boolean h;
    public final boolean i;
    public final p j;

    public f(Context context0, ActionBarContextView actionBarContextView0, b b0, boolean z) {
        super();
        this.d = context0;
        this.e = actionBarContextView0;
        this.f = b0;
        p p0 = new p(actionBarContextView0.getContext()).setDefaultShowAsAction(1);
        this.j = p0;
        p0.setCallback(this);
        this.i = z;
    }

    @Override  // p.c
    public void finish() {
        if(this.h) {
            return;
        }
        this.h = true;
        this.f.onDestroyActionMode(this);
    }

    @Override  // p.c
    public View getCustomView() {
        return this.g == null ? null : ((View)this.g.get());
    }

    @Override  // p.c
    public Menu getMenu() {
        return this.j;
    }

    @Override  // p.c
    public MenuInflater getMenuInflater() {
        return new k(this.e.getContext());
    }

    @Override  // p.c
    public CharSequence getSubtitle() {
        return this.e.getSubtitle();
    }

    @Override  // p.c
    public CharSequence getTitle() {
        return this.e.getTitle();
    }

    @Override  // p.c
    public void invalidate() {
        this.f.onPrepareActionMode(this, this.j);
    }

    @Override  // p.c
    public boolean isTitleOptional() {
        return this.e.isTitleOptional();
    }

    @Override  // p.c
    public boolean isUiFocusable() {
        return this.i;
    }

    public void onCloseMenu(p p0, boolean z) {
    }

    public void onCloseSubMenu(L l0) {
    }

    @Override  // q.n
    public boolean onMenuItemSelected(p p0, MenuItem menuItem0) {
        return this.f.onActionItemClicked(this, menuItem0);
    }

    @Override  // q.n
    public void onMenuModeChange(p p0) {
        this.invalidate();
        this.e.showOverflowMenu();
    }

    public boolean onSubMenuSelected(L l0) {
        if(!l0.hasVisibleItems()) {
            return true;
        }
        new B(this.e.getContext(), l0).show();
        return true;
    }

    @Override  // p.c
    public void setCustomView(View view0) {
        this.e.setCustomView(view0);
        this.g = view0 == null ? null : new WeakReference(view0);
    }

    @Override  // p.c
    public void setSubtitle(int v) {
        this.setSubtitle(this.d.getString(v));
    }

    @Override  // p.c
    public void setSubtitle(CharSequence charSequence0) {
        this.e.setSubtitle(charSequence0);
    }

    @Override  // p.c
    public void setTitle(int v) {
        this.setTitle(this.d.getString(v));
    }

    @Override  // p.c
    public void setTitle(CharSequence charSequence0) {
        this.e.setTitle(charSequence0);
    }

    @Override  // p.c
    public void setTitleOptionalHint(boolean z) {
        super.setTitleOptionalHint(z);
        this.e.setTitleOptional(z);
    }
}

