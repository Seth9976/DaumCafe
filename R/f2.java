package r;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.Window.Callback;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b;
import androidx.appcompat.widget.d;
import androidx.core.view.G0;
import androidx.core.view.a1;
import k.a;
import k.e;
import k.f;
import k.h;
import k.j;
import q.C;
import q.n;
import q.p;

public final class f2 implements w0 {
    public final Toolbar a;
    public int b;
    public v1 c;
    public d d;
    public View e;
    public Drawable f;
    public Drawable g;
    public Drawable h;
    public boolean i;
    public CharSequence j;
    public CharSequence k;
    public CharSequence l;
    public Window.Callback m;
    public boolean n;
    public b o;
    public int p;
    public int q;
    public Drawable r;

    public f2(Toolbar toolbar0, boolean z) {
        this(toolbar0, z, h.abc_action_bar_up_description, e.abc_ic_ab_back_material);
    }

    public f2(Toolbar toolbar0, boolean z, int v, int v1) {
        super();
        int v9;
        this.p = 0;
        this.q = 0;
        this.a = toolbar0;
        this.j = toolbar0.getTitle();
        this.k = toolbar0.getSubtitle();
        this.i = this.j != null;
        this.h = toolbar0.getNavigationIcon();
        T1 t10 = T1.obtainStyledAttributes(toolbar0.getContext(), null, j.ActionBar, a.actionBarStyle, 0);
        this.r = t10.getDrawable(j.ActionBar_homeAsUpIndicator);
        if(z) {
            CharSequence charSequence0 = t10.getText(j.ActionBar_title);
            if(!TextUtils.isEmpty(charSequence0)) {
                this.setTitle(charSequence0);
            }
            CharSequence charSequence1 = t10.getText(j.ActionBar_subtitle);
            if(!TextUtils.isEmpty(charSequence1)) {
                this.setSubtitle(charSequence1);
            }
            Drawable drawable0 = t10.getDrawable(j.ActionBar_logo);
            if(drawable0 != null) {
                this.setLogo(drawable0);
            }
            Drawable drawable1 = t10.getDrawable(j.ActionBar_icon);
            if(drawable1 != null) {
                this.setIcon(drawable1);
            }
            if(this.h == null) {
                Drawable drawable2 = this.r;
                if(drawable2 != null) {
                    this.setNavigationIcon(drawable2);
                }
            }
            this.setDisplayOptions(t10.getInt(j.ActionBar_displayOptions, 0));
            int v2 = t10.getResourceId(j.ActionBar_customNavigationLayout, 0);
            if(v2 != 0) {
                this.setCustomView(LayoutInflater.from(toolbar0.getContext()).inflate(v2, toolbar0, false));
                this.setDisplayOptions(this.b | 16);
            }
            int v3 = t10.getLayoutDimension(j.ActionBar_height, 0);
            if(v3 > 0) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = toolbar0.getLayoutParams();
                viewGroup$LayoutParams0.height = v3;
                toolbar0.setLayoutParams(viewGroup$LayoutParams0);
            }
            int v4 = t10.getDimensionPixelOffset(j.ActionBar_contentInsetStart, -1);
            int v5 = t10.getDimensionPixelOffset(j.ActionBar_contentInsetEnd, -1);
            if(v4 >= 0 || v5 >= 0) {
                toolbar0.setContentInsetsRelative(Math.max(v4, 0), Math.max(v5, 0));
            }
            int v6 = t10.getResourceId(j.ActionBar_titleTextStyle, 0);
            if(v6 != 0) {
                toolbar0.setTitleTextAppearance(toolbar0.getContext(), v6);
            }
            int v7 = t10.getResourceId(j.ActionBar_subtitleTextStyle, 0);
            if(v7 != 0) {
                toolbar0.setSubtitleTextAppearance(toolbar0.getContext(), v7);
            }
            int v8 = t10.getResourceId(j.ActionBar_popupTheme, 0);
            if(v8 != 0) {
                toolbar0.setPopupTheme(v8);
            }
        }
        else {
            if(toolbar0.getNavigationIcon() == null) {
                v9 = 11;
            }
            else {
                this.r = toolbar0.getNavigationIcon();
                v9 = 15;
            }
            this.b = v9;
        }
        t10.recycle();
        this.setDefaultNavigationContentDescription(v);
        this.l = toolbar0.getNavigationContentDescription();
        toolbar0.setNavigationOnClickListener(new d2(this));
    }

    public final void a() {
        if(this.d == null) {
            this.d = new d(this.getContext(), null, a.actionDropDownStyle);
            b2 b20 = new b2(-2, -2, 0x800013);
            this.d.setLayoutParams(b20);
        }
    }

    @Override  // r.w0
    public void animateToVisibility(int v) {
        a1 a10 = this.setupAnimatorToVisibility(v, 200L);
        if(a10 != null) {
            a10.start();
        }
    }

    public final void b() {
        if((this.b & 4) != 0) {
            boolean z = TextUtils.isEmpty(this.l);
            Toolbar toolbar0 = this.a;
            if(z) {
                toolbar0.setNavigationContentDescription(this.q);
                return;
            }
            toolbar0.setNavigationContentDescription(this.l);
        }
    }

    public final void c() {
        Toolbar toolbar0 = this.a;
        if((this.b & 4) != 0) {
            toolbar0.setNavigationIcon((this.h == null ? this.r : this.h));
            return;
        }
        toolbar0.setNavigationIcon(null);
    }

    @Override  // r.w0
    public boolean canShowOverflowMenu() {
        return this.a.canShowOverflowMenu();
    }

    @Override  // r.w0
    public void collapseActionView() {
        this.a.collapseActionView();
    }

    public final void d() {
        Drawable drawable0;
        int v = this.b;
        if((v & 2) == 0) {
            drawable0 = null;
        }
        else if((v & 1) != 0) {
            drawable0 = this.g;
            if(drawable0 == null) {
                drawable0 = this.f;
            }
        }
        else {
            drawable0 = this.f;
        }
        this.a.setLogo(drawable0);
    }

    @Override  // r.w0
    public void dismissPopupMenus() {
        this.a.dismissPopupMenus();
    }

    @Override  // r.w0
    public Context getContext() {
        return this.a.getContext();
    }

    @Override  // r.w0
    public View getCustomView() {
        return this.e;
    }

    @Override  // r.w0
    public int getDisplayOptions() {
        return this.b;
    }

    @Override  // r.w0
    public int getDropdownItemCount() {
        return this.d == null ? 0 : this.d.getCount();
    }

    @Override  // r.w0
    public int getDropdownSelectedPosition() {
        return this.d == null ? 0 : this.d.getSelectedItemPosition();
    }

    @Override  // r.w0
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override  // r.w0
    public Menu getMenu() {
        return this.a.getMenu();
    }

    @Override  // r.w0
    public int getNavigationMode() {
        return this.p;
    }

    @Override  // r.w0
    public CharSequence getSubtitle() {
        return this.a.getSubtitle();
    }

    @Override  // r.w0
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override  // r.w0
    public ViewGroup getViewGroup() {
        return this.a;
    }

    @Override  // r.w0
    public int getVisibility() {
        return this.a.getVisibility();
    }

    @Override  // r.w0
    public boolean hasEmbeddedTabs() {
        return this.c != null;
    }

    @Override  // r.w0
    public boolean hasExpandedActionView() {
        return this.a.hasExpandedActionView();
    }

    @Override  // r.w0
    public boolean hasIcon() {
        return this.f != null;
    }

    @Override  // r.w0
    public boolean hasLogo() {
        return this.g != null;
    }

    @Override  // r.w0
    public boolean hideOverflowMenu() {
        return this.a.hideOverflowMenu();
    }

    @Override  // r.w0
    public void initIndeterminateProgress() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override  // r.w0
    public void initProgress() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override  // r.w0
    public boolean isOverflowMenuShowPending() {
        return this.a.isOverflowMenuShowPending();
    }

    @Override  // r.w0
    public boolean isOverflowMenuShowing() {
        return this.a.isOverflowMenuShowing();
    }

    @Override  // r.w0
    public boolean isTitleTruncated() {
        return this.a.isTitleTruncated();
    }

    @Override  // r.w0
    public void restoreHierarchyState(SparseArray sparseArray0) {
        this.a.restoreHierarchyState(sparseArray0);
    }

    @Override  // r.w0
    public void saveHierarchyState(SparseArray sparseArray0) {
        this.a.saveHierarchyState(sparseArray0);
    }

    @Override  // r.w0
    public void setBackgroundDrawable(Drawable drawable0) {
        this.a.setBackground(drawable0);
    }

    @Override  // r.w0
    public void setCollapsible(boolean z) {
        this.a.setCollapsible(z);
    }

    @Override  // r.w0
    public void setCustomView(View view0) {
        View view1 = this.e;
        Toolbar toolbar0 = this.a;
        if(view1 != null && (this.b & 16) != 0) {
            toolbar0.removeView(view1);
        }
        this.e = view0;
        if(view0 != null && (this.b & 16) != 0) {
            toolbar0.addView(view0);
        }
    }

    @Override  // r.w0
    public void setDefaultNavigationContentDescription(int v) {
        if(v == this.q) {
            return;
        }
        this.q = v;
        if(TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            this.setNavigationContentDescription(this.q);
        }
    }

    @Override  // r.w0
    public void setDefaultNavigationIcon(Drawable drawable0) {
        if(this.r != drawable0) {
            this.r = drawable0;
            this.c();
        }
    }

    @Override  // r.w0
    public void setDisplayOptions(int v) {
        int v1 = this.b ^ v;
        this.b = v;
        if(v1 != 0) {
            if((v1 & 4) != 0) {
                if((v & 4) != 0) {
                    this.b();
                }
                this.c();
            }
            if((v1 & 3) != 0) {
                this.d();
            }
            Toolbar toolbar0 = this.a;
            if((v1 & 8) != 0) {
                if((v & 8) == 0) {
                    toolbar0.setTitle(null);
                    toolbar0.setSubtitle(null);
                }
                else {
                    toolbar0.setTitle(this.j);
                    toolbar0.setSubtitle(this.k);
                }
            }
            if((v1 & 16) != 0) {
                View view0 = this.e;
                if(view0 != null) {
                    if((v & 16) != 0) {
                        toolbar0.addView(view0);
                        return;
                    }
                    toolbar0.removeView(view0);
                }
            }
        }
    }

    @Override  // r.w0
    public void setDropdownParams(SpinnerAdapter spinnerAdapter0, AdapterView.OnItemSelectedListener adapterView$OnItemSelectedListener0) {
        this.a();
        this.d.setAdapter(spinnerAdapter0);
        this.d.setOnItemSelectedListener(adapterView$OnItemSelectedListener0);
    }

    @Override  // r.w0
    public void setDropdownSelectedPosition(int v) {
        d d0 = this.d;
        if(d0 == null) {
            throw new IllegalStateException("Can\'t set dropdown selected position without an adapter");
        }
        d0.setSelection(v);
    }

    @Override  // r.w0
    public void setEmbeddedTabView(v1 v10) {
        Toolbar toolbar0 = this.a;
        if(this.c != null && this.c.getParent() == toolbar0) {
            toolbar0.removeView(this.c);
        }
        this.c = v10;
        if(v10 != null && this.p == 2) {
            toolbar0.addView(v10, 0);
            b2 b20 = (b2)this.c.getLayoutParams();
            b20.width = -2;
            b20.height = -2;
            b20.gravity = 0x800053;
            v10.setAllowCollapse(true);
        }
    }

    @Override  // r.w0
    public void setHomeButtonEnabled(boolean z) {
    }

    @Override  // r.w0
    public void setIcon(int v) {
        this.setIcon((v == 0 ? null : m.a.getDrawable(this.getContext(), v)));
    }

    @Override  // r.w0
    public void setIcon(Drawable drawable0) {
        this.f = drawable0;
        this.d();
    }

    @Override  // r.w0
    public void setLogo(int v) {
        this.setLogo((v == 0 ? null : m.a.getDrawable(this.getContext(), v)));
    }

    @Override  // r.w0
    public void setLogo(Drawable drawable0) {
        this.g = drawable0;
        this.d();
    }

    @Override  // r.w0
    public void setMenu(Menu menu0, C c0) {
        Toolbar toolbar0 = this.a;
        if(this.o == null) {
            b b0 = new b(toolbar0.getContext());
            this.o = b0;
            b0.setId(f.action_menu_presenter);
        }
        this.o.setCallback(c0);
        toolbar0.setMenu(((p)menu0), this.o);
    }

    @Override  // r.w0
    public void setMenuCallbacks(C c0, n n0) {
        this.a.setMenuCallbacks(c0, n0);
    }

    @Override  // r.w0
    public void setMenuPrepared() {
        this.n = true;
    }

    @Override  // r.w0
    public void setNavigationContentDescription(int v) {
        this.setNavigationContentDescription((v == 0 ? null : this.getContext().getString(v)));
    }

    @Override  // r.w0
    public void setNavigationContentDescription(CharSequence charSequence0) {
        this.l = charSequence0;
        this.b();
    }

    @Override  // r.w0
    public void setNavigationIcon(int v) {
        this.setNavigationIcon((v == 0 ? null : m.a.getDrawable(this.getContext(), v)));
    }

    @Override  // r.w0
    public void setNavigationIcon(Drawable drawable0) {
        this.h = drawable0;
        this.c();
    }

    @Override  // r.w0
    public void setNavigationMode(int v) {
        int v1 = this.p;
        if(v != v1) {
            Toolbar toolbar0 = this.a;
            switch(v1) {
                case 1: {
                    if(this.d != null && this.d.getParent() == toolbar0) {
                        toolbar0.removeView(this.d);
                    }
                    break;
                }
                case 2: {
                    if(this.c != null && this.c.getParent() == toolbar0) {
                        toolbar0.removeView(this.c);
                    }
                }
            }
            this.p = v;
            if(v != 0) {
                switch(v) {
                    case 1: {
                        this.a();
                        toolbar0.addView(this.d, 0);
                        return;
                    }
                    case 2: {
                        v1 v10 = this.c;
                        if(v10 != null) {
                            toolbar0.addView(v10, 0);
                            b2 b20 = (b2)this.c.getLayoutParams();
                            b20.width = -2;
                            b20.height = -2;
                            b20.gravity = 0x800053;
                            return;
                        }
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("Invalid navigation mode " + v);
                    }
                }
            }
        }
    }

    @Override  // r.w0
    public void setSubtitle(CharSequence charSequence0) {
        this.k = charSequence0;
        if((this.b & 8) != 0) {
            this.a.setSubtitle(charSequence0);
        }
    }

    @Override  // r.w0
    public void setTitle(CharSequence charSequence0) {
        this.i = true;
        this.j = charSequence0;
        if((this.b & 8) != 0) {
            Toolbar toolbar0 = this.a;
            toolbar0.setTitle(charSequence0);
            if(this.i) {
                G0.setAccessibilityPaneTitle(toolbar0.getRootView(), charSequence0);
            }
        }
    }

    @Override  // r.w0
    public void setVisibility(int v) {
        this.a.setVisibility(v);
    }

    @Override  // r.w0
    public void setWindowCallback(Window.Callback window$Callback0) {
        this.m = window$Callback0;
    }

    @Override  // r.w0
    public void setWindowTitle(CharSequence charSequence0) {
        if(!this.i) {
            this.j = charSequence0;
            if((this.b & 8) != 0) {
                Toolbar toolbar0 = this.a;
                toolbar0.setTitle(charSequence0);
                if(this.i) {
                    G0.setAccessibilityPaneTitle(toolbar0.getRootView(), charSequence0);
                }
            }
        }
    }

    @Override  // r.w0
    public a1 setupAnimatorToVisibility(int v, long v1) {
        a1 a10 = G0.animate(this.a);
        return v == 0 ? a10.alpha(1.0f).setDuration(v1).setListener(new e2(this, 0)) : a10.alpha(0.0f).setDuration(v1).setListener(new e2(this, v));
    }

    @Override  // r.w0
    public boolean showOverflowMenu() {
        return this.a.showOverflowMenu();
    }
}

