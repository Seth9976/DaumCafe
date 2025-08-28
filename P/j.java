package p;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.P;
import androidx.core.view.e;
import java.lang.reflect.Constructor;
import q.t;
import q.y;
import r.A0;
import r.T1;

public final class j {
    public CharSequence A;
    public CharSequence B;
    public ColorStateList C;
    public PorterDuff.Mode D;
    public final k E;
    public final Menu a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public e z;

    public j(k k0, Menu menu0) {
        this.E = k0;
        super();
        this.C = null;
        this.D = null;
        this.a = menu0;
        this.resetGroup();
    }

    public final Object a(String s, Class[] arr_class, Object[] arr_object) {
        try {
            Constructor constructor0 = Class.forName(s, false, this.E.c.getClassLoader()).getConstructor(arr_class);
            constructor0.setAccessible(true);
            return constructor0.newInstance(arr_object);
        }
        catch(Exception exception0) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + s, exception0);
            return null;
        }
    }

    public void addItem() {
        this.h = true;
        this.b(this.a.add(this.b, this.i, this.j, this.k));
    }

    public SubMenu addSubMenuItem() {
        this.h = true;
        SubMenu subMenu0 = this.a.addSubMenu(this.b, this.i, this.j, this.k);
        this.b(subMenu0.getItem());
        return subMenu0;
    }

    public final void b(MenuItem menuItem0) {
        boolean z = false;
        menuItem0.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int v = this.v;
        if(v >= 0) {
            menuItem0.setShowAsAction(v);
        }
        k k0 = this.E;
        if(this.y != null) {
            if(k0.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if(k0.d == null) {
                k0.d = k.a(k0.c);
            }
            menuItem0.setOnMenuItemClickListener(new i(k0.d, this.y));
        }
        if(this.r >= 2) {
            if(menuItem0 instanceof t) {
                ((t)menuItem0).setExclusiveCheckable(true);
            }
            else if(menuItem0 instanceof y) {
                ((y)menuItem0).setExclusiveCheckable(true);
            }
        }
        String s = this.x;
        if(s != null) {
            menuItem0.setActionView(((View)this.a(s, k.e, k0.a)));
            z = true;
        }
        int v1 = this.w;
        if(v1 > 0) {
            if(z) {
                Log.w("SupportMenuInflater", "Ignoring attribute \'itemActionViewLayout\'. Action view already specified.");
            }
            else {
                menuItem0.setActionView(v1);
            }
        }
        e e0 = this.z;
        if(e0 != null) {
            P.setActionProvider(menuItem0, e0);
        }
        P.setContentDescription(menuItem0, this.A);
        P.setTooltipText(menuItem0, this.B);
        P.setAlphabeticShortcut(menuItem0, this.n, this.o);
        P.setNumericShortcut(menuItem0, this.p, this.q);
        PorterDuff.Mode porterDuff$Mode0 = this.D;
        if(porterDuff$Mode0 != null) {
            P.setIconTintMode(menuItem0, porterDuff$Mode0);
        }
        ColorStateList colorStateList0 = this.C;
        if(colorStateList0 != null) {
            P.setIconTintList(menuItem0, colorStateList0);
        }
    }

    public boolean hasAddedItem() {
        return this.h;
    }

    public void readGroup(AttributeSet attributeSet0) {
        TypedArray typedArray0 = this.E.c.obtainStyledAttributes(attributeSet0, k.j.MenuGroup);
        this.b = typedArray0.getResourceId(k.j.MenuGroup_android_id, 0);
        this.c = typedArray0.getInt(k.j.MenuGroup_android_menuCategory, 0);
        this.d = typedArray0.getInt(k.j.MenuGroup_android_orderInCategory, 0);
        this.e = typedArray0.getInt(k.j.MenuGroup_android_checkableBehavior, 0);
        this.f = typedArray0.getBoolean(k.j.MenuGroup_android_visible, true);
        this.g = typedArray0.getBoolean(k.j.MenuGroup_android_enabled, true);
        typedArray0.recycle();
    }

    public void readItem(AttributeSet attributeSet0) {
        k k0 = this.E;
        T1 t10 = T1.obtainStyledAttributes(k0.c, attributeSet0, k.j.MenuItem);
        this.i = t10.getResourceId(k.j.MenuItem_android_id, 0);
        this.j = t10.getInt(k.j.MenuItem_android_menuCategory, this.c) & 0xFFFF0000 | t10.getInt(k.j.MenuItem_android_orderInCategory, this.d) & 0xFFFF;
        this.k = t10.getText(k.j.MenuItem_android_title);
        this.l = t10.getText(k.j.MenuItem_android_titleCondensed);
        this.m = t10.getResourceId(k.j.MenuItem_android_icon, 0);
        String s = t10.getString(k.j.MenuItem_android_alphabeticShortcut);
        this.n = s == null ? '\u0000' : s.charAt(0);
        this.o = t10.getInt(k.j.MenuItem_alphabeticModifiers, 0x1000);
        String s1 = t10.getString(k.j.MenuItem_android_numericShortcut);
        this.p = s1 == null ? '\u0000' : s1.charAt(0);
        this.q = t10.getInt(k.j.MenuItem_numericModifiers, 0x1000);
        this.r = t10.hasValue(k.j.MenuItem_android_checkable) ? t10.getBoolean(k.j.MenuItem_android_checkable, false) : this.e;
        this.s = t10.getBoolean(k.j.MenuItem_android_checked, false);
        this.t = t10.getBoolean(k.j.MenuItem_android_visible, this.f);
        this.u = t10.getBoolean(k.j.MenuItem_android_enabled, this.g);
        this.v = t10.getInt(k.j.MenuItem_showAsAction, -1);
        this.y = t10.getString(k.j.MenuItem_android_onClick);
        this.w = t10.getResourceId(k.j.MenuItem_actionLayout, 0);
        this.x = t10.getString(k.j.MenuItem_actionViewClass);
        String s2 = t10.getString(k.j.MenuItem_actionProviderClass);
        if(s2 == null || this.w != 0 || this.x != null) {
            if(s2 != null) {
                Log.w("SupportMenuInflater", "Ignoring attribute \'actionProviderClass\'. Action view already specified.");
            }
            this.z = null;
        }
        else {
            this.z = (e)this.a(s2, k.f, k0.b);
        }
        this.A = t10.getText(k.j.MenuItem_contentDescription);
        this.B = t10.getText(k.j.MenuItem_tooltipText);
        this.D = t10.hasValue(k.j.MenuItem_iconTintMode) ? A0.parseTintMode(t10.getInt(k.j.MenuItem_iconTintMode, -1), this.D) : null;
        this.C = t10.hasValue(k.j.MenuItem_iconTint) ? t10.getColorStateList(k.j.MenuItem_iconTint) : null;
        t10.recycle();
        this.h = false;
    }

    public void resetGroup() {
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = true;
        this.g = true;
    }
}

