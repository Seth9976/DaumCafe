package l;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.G0;
import androidx.core.view.a1;
import androidx.fragment.app.O;
import androidx.fragment.app.Q0;
import com.google.common.base.z;
import java.util.ArrayList;
import k.j;
import p.a;
import p.b;
import p.m;
import r.f2;
import r.k;
import r.v1;
import r.w0;

public final class u0 extends f implements k {
    public boolean A;
    public boolean B;
    public final p0 C;
    public final q0 D;
    public final r0 E;
    public static final AccelerateInterpolator F;
    public static final DecelerateInterpolator G;
    public Context a;
    public Context b;
    public final Activity c;
    public ActionBarOverlayLayout d;
    public ActionBarContainer e;
    public w0 f;
    public ActionBarContextView g;
    public final View h;
    public v1 i;
    public final ArrayList j;
    public t0 k;
    public int l;
    public boolean m;
    public s0 n;
    public s0 o;
    public b p;
    public boolean q;
    public final ArrayList r;
    public boolean s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public m z;

    static {
        u0.F = new AccelerateInterpolator();
        u0.G = new DecelerateInterpolator();
    }

    public u0(Activity activity0, boolean z) {
        super();
        this.j = new ArrayList();
        this.l = -1;
        this.r = new ArrayList();
        this.t = 0;
        this.u = true;
        this.y = true;
        this.C = new p0(this);
        this.D = new q0(this);
        this.E = new r0(this);
        this.c = activity0;
        View view0 = activity0.getWindow().getDecorView();
        this.c(view0);
        if(!z) {
            this.h = view0.findViewById(0x1020002);
        }
    }

    public u0(Dialog dialog0) {
        super();
        this.j = new ArrayList();
        this.l = -1;
        this.r = new ArrayList();
        this.t = 0;
        this.u = true;
        this.y = true;
        this.C = new p0(this);
        this.D = new q0(this);
        this.E = new r0(this);
        this.c(dialog0.getWindow().getDecorView());
    }

    public u0(View view0) {
        super();
        this.j = new ArrayList();
        this.l = -1;
        this.r = new ArrayList();
        this.t = 0;
        this.u = true;
        this.y = true;
        this.C = new p0(this);
        this.D = new q0(this);
        this.E = new r0(this);
        this.c(view0);
    }

    @Override  // l.f
    public void addOnMenuVisibilityListener(l.b b0) {
        this.r.add(b0);
    }

    @Override  // l.f
    public void addTab(d d0) {
        this.addTab(d0, this.j.isEmpty());
    }

    @Override  // l.f
    public void addTab(d d0, int v) {
        this.addTab(d0, v, this.j.isEmpty());
    }

    @Override  // l.f
    public void addTab(d d0, int v, boolean z) {
        this.b();
        this.i.addTab(d0, v, z);
        ((t0)d0).getCallback();
        throw new IllegalStateException("Action Bar Tab must have a Callback");
    }

    @Override  // l.f
    public void addTab(d d0, boolean z) {
        this.b();
        this.i.addTab(d0, z);
        this.j.size();
        ((t0)d0).getCallback();
        throw new IllegalStateException("Action Bar Tab must have a Callback");
    }

    public void animateToMode(boolean z) {
        a1 a11;
        a1 a10;
        if(!z) {
            if(this.x) {
                this.x = false;
                ActionBarOverlayLayout actionBarOverlayLayout1 = this.d;
                if(actionBarOverlayLayout1 != null) {
                    actionBarOverlayLayout1.setShowingForActionMode(false);
                }
                this.e(false);
            }
        }
        else if(!this.x) {
            this.x = true;
            ActionBarOverlayLayout actionBarOverlayLayout0 = this.d;
            if(actionBarOverlayLayout0 != null) {
                actionBarOverlayLayout0.setShowingForActionMode(true);
            }
            this.e(false);
        }
        if(this.e.isLaidOut()) {
            if(z) {
                a10 = ((f2)this.f).setupAnimatorToVisibility(4, 100L);
                a11 = this.g.setupAnimatorToVisibility(0, 200L);
            }
            else {
                a11 = ((f2)this.f).setupAnimatorToVisibility(0, 200L);
                a10 = this.g.setupAnimatorToVisibility(8, 100L);
            }
            m m0 = new m();
            m0.playSequentially(a10, a11);
            m0.start();
            return;
        }
        if(z) {
            ((f2)this.f).setVisibility(4);
            this.g.setVisibility(0);
            return;
        }
        ((f2)this.f).setVisibility(0);
        this.g.setVisibility(8);
    }

    public final void b() {
        if(this.i != null) {
            return;
        }
        v1 v10 = new v1(this.a);
        if(this.s) {
            v10.setVisibility(0);
            ((f2)this.f).setEmbeddedTabView(v10);
        }
        else {
            if(this.getNavigationMode() == 2) {
                v10.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout0 = this.d;
                if(actionBarOverlayLayout0 != null) {
                    G0.requestApplyInsets(actionBarOverlayLayout0);
                }
            }
            else {
                v10.setVisibility(8);
            }
            this.e.setTabContainer(v10);
        }
        this.i = v10;
    }

    public final void c(View view0) {
        w0 w00;
        ActionBarOverlayLayout actionBarOverlayLayout0 = (ActionBarOverlayLayout)view0.findViewById(k.f.decor_content_parent);
        this.d = actionBarOverlayLayout0;
        if(actionBarOverlayLayout0 != null) {
            actionBarOverlayLayout0.setActionBarVisibilityCallback(this);
        }
        View view1 = view0.findViewById(k.f.action_bar);
        if(view1 instanceof w0) {
            w00 = (w0)view1;
        }
        else if(view1 instanceof Toolbar) {
            w00 = ((Toolbar)view1).getWrapper();
        }
        else {
            throw new IllegalStateException("Can\'t make a decor toolbar out of " + (view1 == null ? "null" : view1.getClass().getSimpleName()));
        }
        this.f = w00;
        this.g = (ActionBarContextView)view0.findViewById(k.f.action_context_bar);
        ActionBarContainer actionBarContainer0 = (ActionBarContainer)view0.findViewById(k.f.action_bar_container);
        this.e = actionBarContainer0;
        w0 w01 = this.f;
        if(w01 == null || this.g == null || actionBarContainer0 == null) {
            throw new IllegalStateException(u0.class.getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.a = ((f2)w01).getContext();
        boolean z = (((f2)this.f).getDisplayOptions() & 4) != 0;
        if(z) {
            this.m = true;
        }
        a a0 = a.get(this.a);
        this.setHomeButtonEnabled(a0.enableHomeButtonByDefault() || z);
        this.d(a0.hasEmbeddedTabs());
        TypedArray typedArray0 = this.a.obtainStyledAttributes(null, j.ActionBar, k.a.actionBarStyle, 0);
        if(typedArray0.getBoolean(j.ActionBar_hideOnContentScroll, false)) {
            this.setHideOnContentScrollEnabled(true);
        }
        int v = typedArray0.getDimensionPixelSize(j.ActionBar_elevation, 0);
        if(v != 0) {
            this.setElevation(((float)v));
        }
        typedArray0.recycle();
    }

    @Override  // l.f
    public boolean collapseActionView() {
        if(this.f != null && ((f2)this.f).hasExpandedActionView()) {
            ((f2)this.f).collapseActionView();
            return true;
        }
        return false;
    }

    public final void d(boolean z) {
        this.s = z;
        if(z) {
            this.e.setTabContainer(null);
            ((f2)this.f).setEmbeddedTabView(this.i);
        }
        else {
            ((f2)this.f).setEmbeddedTabView(null);
            this.e.setTabContainer(this.i);
        }
        boolean z1 = true;
        boolean z2 = this.getNavigationMode() == 2;
        v1 v10 = this.i;
        if(v10 != null) {
            if(z2) {
                v10.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout0 = this.d;
                if(actionBarOverlayLayout0 != null) {
                    G0.requestApplyInsets(actionBarOverlayLayout0);
                }
            }
            else {
                v10.setVisibility(8);
            }
        }
        ((f2)this.f).setCollapsible(!this.s && z2);
        ActionBarOverlayLayout actionBarOverlayLayout1 = this.d;
        if(this.s || !z2) {
            z1 = false;
        }
        actionBarOverlayLayout1.setHasNonEmbeddedTabs(z1);
    }

    @Override  // l.f
    public void dispatchMenuVisibilityChanged(boolean z) {
        if(z == this.q) {
            return;
        }
        this.q = z;
        ArrayList arrayList0 = this.r;
        if(arrayList0.size() <= 0) {
            return;
        }
        z.y(arrayList0.get(0));
        throw null;
    }

    public void doHide(boolean z) {
        m m0 = this.z;
        if(m0 != null) {
            m0.cancel();
        }
        p0 p00 = this.C;
        if(this.t == 0 && (this.A || z)) {
            this.e.setAlpha(1.0f);
            this.e.setTransitioning(true);
            m m1 = new m();
            float f = (float)(-this.e.getHeight());
            if(z) {
                int[] arr_v = {0, 0};
                this.e.getLocationInWindow(arr_v);
                f -= (float)arr_v[1];
            }
            a1 a10 = G0.animate(this.e).translationY(f);
            a10.setUpdateListener(this.E);
            m1.play(a10);
            if(this.u) {
                View view0 = this.h;
                if(view0 != null) {
                    m1.play(G0.animate(view0).translationY(f));
                }
            }
            m1.setInterpolator(u0.F);
            m1.setDuration(0xFAL);
            m1.setListener(p00);
            this.z = m1;
            m1.start();
            return;
        }
        p00.onAnimationEnd(null);
    }

    public void doShow(boolean z) {
        m m0 = this.z;
        if(m0 != null) {
            m0.cancel();
        }
        this.e.setVisibility(0);
        View view0 = this.h;
        q0 q00 = this.D;
        if(this.t != 0 || !this.A && !z) {
            this.e.setAlpha(1.0f);
            this.e.setTranslationY(0.0f);
            if(this.u && view0 != null) {
                view0.setTranslationY(0.0f);
            }
            q00.onAnimationEnd(null);
        }
        else {
            this.e.setTranslationY(0.0f);
            float f = (float)(-this.e.getHeight());
            if(z) {
                int[] arr_v = {0, 0};
                this.e.getLocationInWindow(arr_v);
                f -= (float)arr_v[1];
            }
            this.e.setTranslationY(f);
            m m1 = new m();
            a1 a10 = G0.animate(this.e).translationY(0.0f);
            a10.setUpdateListener(this.E);
            m1.play(a10);
            if(this.u && view0 != null) {
                view0.setTranslationY(f);
                m1.play(G0.animate(view0).translationY(0.0f));
            }
            m1.setInterpolator(u0.G);
            m1.setDuration(0xFAL);
            m1.setListener(q00);
            this.z = m1;
            m1.start();
        }
        ActionBarOverlayLayout actionBarOverlayLayout0 = this.d;
        if(actionBarOverlayLayout0 != null) {
            G0.requestApplyInsets(actionBarOverlayLayout0);
        }
    }

    public final void e(boolean z) {
        if(this.x || !this.v && !this.w) {
            if(!this.y) {
                this.y = true;
                this.doShow(z);
            }
        }
        else if(this.y) {
            this.y = false;
            this.doHide(z);
        }
    }

    @Override  // r.k
    public void enableContentAnimations(boolean z) {
        this.u = z;
    }

    @Override  // l.f
    public View getCustomView() {
        return ((f2)this.f).getCustomView();
    }

    @Override  // l.f
    public int getDisplayOptions() {
        return ((f2)this.f).getDisplayOptions();
    }

    @Override  // l.f
    public float getElevation() {
        return G0.getElevation(this.e);
    }

    @Override  // l.f
    public int getHeight() {
        return this.e.getHeight();
    }

    @Override  // l.f
    public int getHideOffset() {
        return this.d.getActionBarHideOffset();
    }

    @Override  // l.f
    public int getNavigationItemCount() {
        switch(((f2)this.f).getNavigationMode()) {
            case 1: {
                return ((f2)this.f).getDropdownItemCount();
            }
            case 2: {
                return this.j.size();
            }
            default: {
                return 0;
            }
        }
    }

    @Override  // l.f
    public int getNavigationMode() {
        return ((f2)this.f).getNavigationMode();
    }

    @Override  // l.f
    public int getSelectedNavigationIndex() {
        switch(((f2)this.f).getNavigationMode()) {
            case 1: {
                return ((f2)this.f).getDropdownSelectedPosition();
            }
            case 2: {
                return this.k == null ? -1 : this.k.getPosition();
            }
            default: {
                return -1;
            }
        }
    }

    @Override  // l.f
    public d getSelectedTab() {
        return this.k;
    }

    @Override  // l.f
    public CharSequence getSubtitle() {
        return ((f2)this.f).getSubtitle();
    }

    @Override  // l.f
    public d getTabAt(int v) {
        return (d)this.j.get(v);
    }

    @Override  // l.f
    public int getTabCount() {
        return this.j.size();
    }

    @Override  // l.f
    public Context getThemedContext() {
        if(this.b == null) {
            TypedValue typedValue0 = new TypedValue();
            this.a.getTheme().resolveAttribute(k.a.actionBarWidgetTheme, typedValue0, true);
            int v = typedValue0.resourceId;
            if(v != 0) {
                this.b = new ContextThemeWrapper(this.a, v);
                return this.b;
            }
            this.b = this.a;
        }
        return this.b;
    }

    @Override  // l.f
    public CharSequence getTitle() {
        return ((f2)this.f).getTitle();
    }

    public boolean hasIcon() {
        return ((f2)this.f).hasIcon();
    }

    public boolean hasLogo() {
        return ((f2)this.f).hasLogo();
    }

    @Override  // l.f
    public void hide() {
        if(!this.v) {
            this.v = true;
            this.e(false);
        }
    }

    @Override  // r.k
    public void hideForSystem() {
        if(!this.w) {
            this.w = true;
            this.e(true);
        }
    }

    @Override  // l.f
    public boolean isHideOnContentScrollEnabled() {
        return this.d.isHideOnContentScrollEnabled();
    }

    @Override  // l.f
    public boolean isShowing() {
        int v = this.getHeight();
        return this.y && (v == 0 || this.getHideOffset() < v);
    }

    @Override  // l.f
    public boolean isTitleTruncated() {
        return this.f != null && ((f2)this.f).isTitleTruncated();
    }

    @Override  // l.f
    public d newTab() {
        return new t0(this);
    }

    @Override  // l.f
    public void onConfigurationChanged(Configuration configuration0) {
        this.d(a.get(this.a).hasEmbeddedTabs());
    }

    @Override  // r.k
    public void onContentScrollStarted() {
        m m0 = this.z;
        if(m0 != null) {
            m0.cancel();
            this.z = null;
        }
    }

    @Override  // r.k
    public void onContentScrollStopped() {
    }

    @Override  // l.f
    public boolean onKeyShortcut(int v, KeyEvent keyEvent0) {
        s0 s00 = this.n;
        if(s00 == null) {
            return false;
        }
        Menu menu0 = s00.getMenu();
        if(menu0 != null) {
            menu0.setQwertyMode(KeyCharacterMap.load((keyEvent0 == null ? -1 : keyEvent0.getDeviceId())).getKeyboardType() != 1);
            return menu0.performShortcut(v, keyEvent0, 0);
        }
        return false;
    }

    @Override  // r.k
    public void onWindowVisibilityChanged(int v) {
        this.t = v;
    }

    @Override  // l.f
    public void removeAllTabs() {
        if(this.k != null) {
            this.selectTab(null);
        }
        this.j.clear();
        v1 v10 = this.i;
        if(v10 != null) {
            v10.removeAllTabs();
        }
        this.l = -1;
    }

    @Override  // l.f
    public void removeOnMenuVisibilityListener(l.b b0) {
        this.r.remove(b0);
    }

    @Override  // l.f
    public void removeTab(d d0) {
        this.removeTabAt(d0.getPosition());
    }

    @Override  // l.f
    public void removeTabAt(int v) {
        if(this.i == null) {
            return;
        }
        int v1 = this.k == null ? this.l : this.k.getPosition();
        this.i.removeTabAt(v);
        ArrayList arrayList0 = this.j;
        t0 t00 = (t0)arrayList0.remove(v);
        if(t00 != null) {
            t00.setPosition(-1);
        }
        int v2 = arrayList0.size();
        for(int v3 = v; v3 < v2; ++v3) {
            ((t0)arrayList0.get(v3)).setPosition(v3);
        }
        if(v1 == v) {
            this.selectTab((arrayList0.isEmpty() ? null : ((d)arrayList0.get(Math.max(0, v - 1)))));
        }
    }

    public boolean requestFocus() {
        ViewGroup viewGroup0 = ((f2)this.f).getViewGroup();
        if(viewGroup0 != null && !viewGroup0.hasFocus()) {
            viewGroup0.requestFocus();
            return true;
        }
        return false;
    }

    @Override  // l.f
    public void selectTab(d d0) {
        int v = -1;
        if(this.getNavigationMode() != 2) {
            if(d0 != null) {
                v = d0.getPosition();
            }
            this.l = v;
            return;
        }
        Q0 q00 = !(this.c instanceof O) || ((f2)this.f).getViewGroup().isInEditMode() ? null : ((O)this.c).getSupportFragmentManager().beginTransaction().disallowAddToBackStack();
        t0 t00 = this.k;
        if(t00 == d0) {
            if(t00 != null) {
                throw null;
            }
            goto label_18;
        }
        v1 v10 = this.i;
        if(d0 != null) {
            v = d0.getPosition();
        }
        v10.setTabSelected(v);
        if(this.k != null) {
            throw null;
        }
        this.k = (t0)d0;
        if(((t0)d0) == null) {
        label_18:
            if(q00 != null && !q00.isEmpty()) {
                q00.commit();
            }
            return;
        }
        ((t0)d0).getCallback();
        throw null;
    }

    @Override  // l.f
    public void setBackgroundDrawable(Drawable drawable0) {
        this.e.setPrimaryBackground(drawable0);
    }

    @Override  // l.f
    public void setCustomView(int v) {
        this.setCustomView(LayoutInflater.from(this.getThemedContext()).inflate(v, ((f2)this.f).getViewGroup(), false));
    }

    @Override  // l.f
    public void setCustomView(View view0) {
        ((f2)this.f).setCustomView(view0);
    }

    @Override  // l.f
    public void setCustomView(View view0, l.a a0) {
        view0.setLayoutParams(a0);
        ((f2)this.f).setCustomView(view0);
    }

    @Override  // l.f
    public void setDefaultDisplayHomeAsUpEnabled(boolean z) {
        if(!this.m) {
            this.setDisplayHomeAsUpEnabled(z);
        }
    }

    @Override  // l.f
    public void setDisplayHomeAsUpEnabled(boolean z) {
        this.setDisplayOptions((z ? 4 : 0), 4);
    }

    @Override  // l.f
    public void setDisplayOptions(int v) {
        if((v & 4) != 0) {
            this.m = true;
        }
        ((f2)this.f).setDisplayOptions(v);
    }

    @Override  // l.f
    public void setDisplayOptions(int v, int v1) {
        int v2 = ((f2)this.f).getDisplayOptions();
        if((v1 & 4) != 0) {
            this.m = true;
        }
        ((f2)this.f).setDisplayOptions(v & v1 | ~v1 & v2);
    }

    @Override  // l.f
    public void setDisplayShowCustomEnabled(boolean z) {
        this.setDisplayOptions((z ? 16 : 0), 16);
    }

    @Override  // l.f
    public void setDisplayShowHomeEnabled(boolean z) {
        this.setDisplayOptions((z ? 2 : 0), 2);
    }

    @Override  // l.f
    public void setDisplayShowTitleEnabled(boolean z) {
        this.setDisplayOptions((z ? 8 : 0), 8);
    }

    @Override  // l.f
    public void setDisplayUseLogoEnabled(boolean z) {
        this.setDisplayOptions(((int)z), 1);
    }

    @Override  // l.f
    public void setElevation(float f) {
        G0.setElevation(this.e, f);
    }

    @Override  // l.f
    public void setHideOffset(int v) {
        if(v != 0 && !this.d.isInOverlayMode()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
        }
        this.d.setActionBarHideOffset(v);
    }

    @Override  // l.f
    public void setHideOnContentScrollEnabled(boolean z) {
        if(z && !this.d.isInOverlayMode()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.B = z;
        this.d.setHideOnContentScrollEnabled(z);
    }

    @Override  // l.f
    public void setHomeActionContentDescription(int v) {
        ((f2)this.f).setNavigationContentDescription(v);
    }

    @Override  // l.f
    public void setHomeActionContentDescription(CharSequence charSequence0) {
        ((f2)this.f).setNavigationContentDescription(charSequence0);
    }

    @Override  // l.f
    public void setHomeAsUpIndicator(int v) {
        ((f2)this.f).setNavigationIcon(v);
    }

    @Override  // l.f
    public void setHomeAsUpIndicator(Drawable drawable0) {
        ((f2)this.f).setNavigationIcon(drawable0);
    }

    @Override  // l.f
    public void setHomeButtonEnabled(boolean z) {
        ((f2)this.f).setHomeButtonEnabled(z);
    }

    @Override  // l.f
    public void setIcon(int v) {
        ((f2)this.f).setIcon(v);
    }

    @Override  // l.f
    public void setIcon(Drawable drawable0) {
        ((f2)this.f).setIcon(drawable0);
    }

    @Override  // l.f
    public void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter0, c c0) {
        ((f2)this.f).setDropdownParams(spinnerAdapter0, new g0(c0));
    }

    @Override  // l.f
    public void setLogo(int v) {
        ((f2)this.f).setLogo(v);
    }

    @Override  // l.f
    public void setLogo(Drawable drawable0) {
        ((f2)this.f).setLogo(drawable0);
    }

    @Override  // l.f
    public void setNavigationMode(int v) {
        int v1 = ((f2)this.f).getNavigationMode();
        if(v1 == 2) {
            this.l = this.getSelectedNavigationIndex();
            this.selectTab(null);
            this.i.setVisibility(8);
        }
        if(v1 != v && !this.s) {
            ActionBarOverlayLayout actionBarOverlayLayout0 = this.d;
            if(actionBarOverlayLayout0 != null) {
                G0.requestApplyInsets(actionBarOverlayLayout0);
            }
        }
        ((f2)this.f).setNavigationMode(v);
        boolean z = false;
        if(v == 2) {
            this.b();
            this.i.setVisibility(0);
            int v2 = this.l;
            if(v2 != -1) {
                this.setSelectedNavigationItem(v2);
                this.l = -1;
            }
        }
        ((f2)this.f).setCollapsible(v == 2 && !this.s);
        ActionBarOverlayLayout actionBarOverlayLayout1 = this.d;
        if(v == 2 && !this.s) {
            z = true;
        }
        actionBarOverlayLayout1.setHasNonEmbeddedTabs(z);
    }

    @Override  // l.f
    public void setSelectedNavigationItem(int v) {
        switch(((f2)this.f).getNavigationMode()) {
            case 1: {
                ((f2)this.f).setDropdownSelectedPosition(v);
                return;
            }
            case 2: {
                this.selectTab(((d)this.j.get(v)));
                return;
            }
            default: {
                throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
            }
        }
    }

    @Override  // l.f
    public void setShowHideAnimationEnabled(boolean z) {
        this.A = z;
        if(!z) {
            m m0 = this.z;
            if(m0 != null) {
                m0.cancel();
            }
        }
    }

    @Override  // l.f
    public void setSplitBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // l.f
    public void setStackedBackgroundDrawable(Drawable drawable0) {
        this.e.setStackedBackground(drawable0);
    }

    @Override  // l.f
    public void setSubtitle(int v) {
        this.setSubtitle(this.a.getString(v));
    }

    @Override  // l.f
    public void setSubtitle(CharSequence charSequence0) {
        ((f2)this.f).setSubtitle(charSequence0);
    }

    @Override  // l.f
    public void setTitle(int v) {
        this.setTitle(this.a.getString(v));
    }

    @Override  // l.f
    public void setTitle(CharSequence charSequence0) {
        ((f2)this.f).setTitle(charSequence0);
    }

    @Override  // l.f
    public void setWindowTitle(CharSequence charSequence0) {
        ((f2)this.f).setWindowTitle(charSequence0);
    }

    @Override  // l.f
    public void show() {
        if(this.v) {
            this.v = false;
            this.e(false);
        }
    }

    @Override  // r.k
    public void showForSystem() {
        if(this.w) {
            this.w = false;
            this.e(true);
        }
    }

    @Override  // l.f
    public p.c startActionMode(b b0) {
        s0 s00 = this.n;
        if(s00 != null) {
            s00.finish();
        }
        this.d.setHideOnContentScrollEnabled(false);
        this.g.killMode();
        s0 s01 = new s0(this, this.g.getContext(), b0);
        if(s01.dispatchOnCreate()) {
            this.n = s01;
            s01.invalidate();
            this.g.initForMode(s01);
            this.animateToMode(true);
            return s01;
        }
        return null;
    }
}

