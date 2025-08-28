package q;

import A0.b;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem.OnActionExpandListener;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug.CapturedViewProperty;
import android.widget.LinearLayout;
import androidx.core.view.e;
import java.util.ArrayList;
import m.a;
import y0.c;

public final class t implements b {
    public View A;
    public e B;
    public MenuItem.OnActionExpandListener C;
    public boolean D;
    public ContextMenu.ContextMenuInfo E;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public CharSequence e;
    public CharSequence f;
    public Intent g;
    public char h;
    public int i;
    public char j;
    public int k;
    public Drawable l;
    public int m;
    public final p n;
    public L o;
    public Runnable p;
    public MenuItem.OnMenuItemClickListener q;
    public CharSequence r;
    public CharSequence s;
    public ColorStateList t;
    public PorterDuff.Mode u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public t(p p0, int v, int v1, int v2, int v3, CharSequence charSequence0, int v4) {
        super();
        this.i = 0x1000;
        this.k = 0x1000;
        this.m = 0;
        this.t = null;
        this.u = null;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = 16;
        this.D = false;
        this.n = p0;
        this.a = v1;
        this.b = v;
        this.c = v2;
        this.d = v3;
        this.e = charSequence0;
        this.z = v4;
    }

    public static void a(int v, int v1, String s, StringBuilder stringBuilder0) {
        if((v & v1) == v1) {
            stringBuilder0.append(s);
        }
    }

    public void actionFormatChanged() {
        this.n.k = true;
        this.n.onItemsChanged(true);
    }

    public final Drawable b(Drawable drawable0) {
        if(drawable0 != null && this.x && (this.v || this.w)) {
            drawable0 = drawable0.mutate();
            if(this.v) {
                c.setTintList(drawable0, this.t);
            }
            if(this.w) {
                c.setTintMode(drawable0, this.u);
            }
            this.x = false;
        }
        return drawable0;
    }

    @Override  // A0.b
    public boolean collapseActionView() {
        if((this.z & 8) == 0) {
            return false;
        }
        if(this.A == null) {
            return true;
        }
        return this.C == null || this.C.onMenuItemActionCollapse(this) ? this.n.collapseItemActionView(this) : false;
    }

    @Override  // A0.b
    public boolean expandActionView() {
        if(!this.hasCollapsibleActionView()) {
            return false;
        }
        return this.C == null || this.C.onMenuItemActionExpand(this) ? this.n.expandItemActionView(this) : false;
    }

    @Override  // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override  // A0.b
    public View getActionView() {
        View view0 = this.A;
        if(view0 != null) {
            return view0;
        }
        e e0 = this.B;
        if(e0 != null) {
            View view1 = e0.onCreateActionView(this);
            this.A = view1;
            return view1;
        }
        return null;
    }

    @Override  // A0.b
    public int getAlphabeticModifiers() {
        return this.k;
    }

    @Override  // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.j;
    }

    @Override  // A0.b
    public CharSequence getContentDescription() {
        return this.r;
    }

    @Override  // android.view.MenuItem
    public int getGroupId() {
        return this.b;
    }

    @Override  // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable0 = this.l;
        if(drawable0 != null) {
            return this.b(drawable0);
        }
        if(this.m != 0) {
            Drawable drawable1 = a.getDrawable(this.n.getContext(), this.m);
            this.m = 0;
            this.l = drawable1;
            return this.b(drawable1);
        }
        return null;
    }

    @Override  // A0.b
    public ColorStateList getIconTintList() {
        return this.t;
    }

    @Override  // A0.b
    public PorterDuff.Mode getIconTintMode() {
        return this.u;
    }

    @Override  // android.view.MenuItem
    public Intent getIntent() {
        return this.g;
    }

    @Override  // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public int getItemId() {
        return this.a;
    }

    @Override  // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override  // A0.b
    public int getNumericModifiers() {
        return this.i;
    }

    @Override  // android.view.MenuItem
    public char getNumericShortcut() {
        return this.h;
    }

    @Override  // android.view.MenuItem
    public int getOrder() {
        return this.c;
    }

    public int getOrdering() {
        return this.d;
    }

    @Override  // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.o;
    }

    @Override  // A0.b
    public e getSupportActionProvider() {
        return this.B;
    }

    @Override  // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public CharSequence getTitle() {
        return this.e;
    }

    @Override  // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.f == null ? this.e : this.f;
    }

    @Override  // A0.b
    public CharSequence getTooltipText() {
        return this.s;
    }

    public boolean hasCollapsibleActionView() {
        if((this.z & 8) != 0) {
            if(this.A == null) {
                e e0 = this.B;
                if(e0 != null) {
                    this.A = e0.onCreateActionView(this);
                }
            }
            return this.A != null;
        }
        return false;
    }

    @Override  // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.o != null;
    }

    public boolean invoke() {
        if(this.q != null && this.q.onMenuItemClick(this)) {
            return true;
        }
        p p0 = this.n;
        if(p0.b(p0, this)) {
            return true;
        }
        Runnable runnable0 = this.p;
        if(runnable0 != null) {
            runnable0.run();
            return true;
        }
        if(this.g != null) {
            try {
                p0.getContext().startActivity(this.g);
                return true;
            }
            catch(ActivityNotFoundException activityNotFoundException0) {
                Log.e("MenuItemImpl", "Can\'t find activity to handle intent; ignoring", activityNotFoundException0);
            }
        }
        return this.B != null && this.B.onPerformDefaultAction();
    }

    public boolean isActionButton() {
        return (this.y & 0x20) == 0x20;
    }

    @Override  // A0.b
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override  // android.view.MenuItem
    public boolean isCheckable() {
        return (this.y & 1) == 1;
    }

    @Override  // android.view.MenuItem
    public boolean isChecked() {
        return (this.y & 2) == 2;
    }

    @Override  // android.view.MenuItem
    public boolean isEnabled() {
        return (this.y & 16) != 0;
    }

    public boolean isExclusiveCheckable() {
        return (this.y & 4) != 0;
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.MenuItem
    public boolean isVisible() {
        return this.B == null || !this.B.overridesItemVisibility() ? (this.y & 8) == 0 : (this.y & 8) == 0 && this.B.isVisible();
    }

    public boolean requestsActionButton() {
        return (this.z & 1) == 1;
    }

    @Override  // A0.b
    public boolean requiresActionButton() {
        return (this.z & 2) == 2;
    }

    // 去混淆评级： 低(20)
    @Override  // A0.b
    public boolean requiresOverflow() {
        return !this.requiresActionButton() && !this.requestsActionButton();
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider0) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    public b setActionView(int v) {
        Context context0 = this.n.getContext();
        this.setActionView(LayoutInflater.from(context0).inflate(v, new LinearLayout(context0), false));
        return this;
    }

    public b setActionView(View view0) {
        this.A = view0;
        this.B = null;
        if(view0 != null && view0.getId() == -1) {
            int v = this.a;
            if(v > 0) {
                view0.setId(v);
            }
        }
        this.n.k = true;
        this.n.onItemsChanged(true);
        return this;
    }

    @Override  // A0.b
    public MenuItem setActionView(int v) {
        return this.setActionView(v);
    }

    @Override  // A0.b
    public MenuItem setActionView(View view0) {
        return this.setActionView(view0);
    }

    public void setActionViewExpanded(boolean z) {
        this.D = z;
        this.n.onItemsChanged(false);
    }

    @Override  // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        if(this.j == c) {
            return this;
        }
        this.j = Character.toLowerCase(c);
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public MenuItem setAlphabeticShortcut(char c, int v) {
        if(this.j == c && this.k == v) {
            return this;
        }
        this.j = Character.toLowerCase(c);
        this.k = KeyEvent.normalizeMetaState(v);
        this.n.onItemsChanged(false);
        return this;
    }

    public MenuItem setCallback(Runnable runnable0) {
        this.p = runnable0;
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        int v = this.y;
        int v1 = z | v & -2;
        this.y = v1;
        if(v != v1) {
            this.n.onItemsChanged(false);
        }
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        int v = this.y;
        int v1 = 2;
        if((v & 4) != 0) {
            p p0 = this.n;
            p0.getClass();
            int v2 = this.getGroupId();
            ArrayList arrayList0 = p0.f;
            int v3 = arrayList0.size();
            p0.stopDispatchingItemsChanged();
            for(int v4 = 0; v4 < v3; ++v4) {
                t t0 = (t)arrayList0.get(v4);
                if(t0.getGroupId() == v2 && t0.isExclusiveCheckable() && t0.isCheckable()) {
                    int v5 = t0.y;
                    int v6 = (t0 == this ? 0 : 2) | v5 & -3;
                    t0.y = v6;
                    if(v5 != v6) {
                        t0.n.onItemsChanged(false);
                    }
                }
            }
            p0.startDispatchingItemsChanged();
            return this;
        }
        if(!z) {
            v1 = 0;
        }
        int v7 = v & -3 | v1;
        this.y = v7;
        if(v != v7) {
            this.n.onItemsChanged(false);
        }
        return this;
    }

    @Override  // A0.b
    public b setContentDescription(CharSequence charSequence0) {
        this.r = charSequence0;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public MenuItem setContentDescription(CharSequence charSequence0) {
        return this.setContentDescription(charSequence0);
    }

    @Override  // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        if(z) {
            this.y |= 16;
        }
        else {
            this.y &= -17;
        }
        this.n.onItemsChanged(false);
        return this;
    }

    public void setExclusiveCheckable(boolean z) {
        this.y = (z ? 4 : 0) | this.y & -5;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIcon(int v) {
        this.l = null;
        this.m = v;
        this.x = true;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable0) {
        this.m = 0;
        this.l = drawable0;
        this.x = true;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public MenuItem setIconTintList(ColorStateList colorStateList0) {
        this.t = colorStateList0;
        this.v = true;
        this.x = true;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public MenuItem setIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.u = porterDuff$Mode0;
        this.w = true;
        this.x = true;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIntent(Intent intent0) {
        this.g = intent0;
        return this;
    }

    public void setIsActionButton(boolean z) {
        if(z) {
            this.y |= 0x20;
            return;
        }
        this.y &= -33;
    }

    @Override  // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        if(this.h == c) {
            return this;
        }
        this.h = c;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public MenuItem setNumericShortcut(char c, int v) {
        if(this.h == c && this.i == v) {
            return this;
        }
        this.h = c;
        this.i = KeyEvent.normalizeMetaState(v);
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener menuItem$OnActionExpandListener0) {
        this.C = menuItem$OnActionExpandListener0;
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0) {
        this.q = menuItem$OnMenuItemClickListener0;
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setShortcut(char c, char c1) {
        this.h = c;
        this.j = Character.toLowerCase(c1);
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public MenuItem setShortcut(char c, char c1, int v, int v1) {
        this.h = c;
        this.i = KeyEvent.normalizeMetaState(v);
        this.j = Character.toLowerCase(c1);
        this.k = KeyEvent.normalizeMetaState(v1);
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public void setShowAsAction(int v) {
        if((v & 3) != 0 && (v & 3) != 1 && (v & 3) != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.z = v;
        this.n.k = true;
        this.n.onItemsChanged(true);
    }

    public b setShowAsActionFlags(int v) {
        this.setShowAsAction(v);
        return this;
    }

    @Override  // A0.b
    public MenuItem setShowAsActionFlags(int v) {
        return this.setShowAsActionFlags(v);
    }

    public void setSubMenu(L l0) {
        this.o = l0;
        l0.setHeaderTitle(this.getTitle());
    }

    @Override  // A0.b
    public b setSupportActionProvider(e e0) {
        e e1 = this.B;
        if(e1 != null) {
            e1.reset();
        }
        this.A = null;
        this.B = e0;
        this.n.onItemsChanged(true);
        e e2 = this.B;
        if(e2 != null) {
            e2.setVisibilityListener(new s(this));
        }
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(int v) {
        return this.setTitle(this.n.getContext().getString(v));
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence0) {
        this.e = charSequence0;
        this.n.onItemsChanged(false);
        L l0 = this.o;
        if(l0 != null) {
            l0.setHeaderTitle(charSequence0);
        }
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence0) {
        this.f = charSequence0;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public b setTooltipText(CharSequence charSequence0) {
        this.s = charSequence0;
        this.n.onItemsChanged(false);
        return this;
    }

    @Override  // A0.b
    public MenuItem setTooltipText(CharSequence charSequence0) {
        return this.setTooltipText(charSequence0);
    }

    @Override  // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        int v = this.y;
        int v1 = (z ? 0 : 8) | v & -9;
        this.y = v1;
        if(v != v1) {
            this.n.h = true;
            this.n.onItemsChanged(true);
        }
        return this;
    }

    public boolean shouldShowIcon() {
        return this.n.t;
    }

    public boolean showsTextAsAction() {
        return (this.z & 4) == 4;
    }

    @Override
    public String toString() {
        return this.e == null ? null : this.e.toString();
    }
}

