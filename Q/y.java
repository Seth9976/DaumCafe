package q;

import A0.b;
import P9.a;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.CollapsibleActionView;
import android.view.ContextMenu.ContextMenuInfo;
import android.view.MenuItem.OnActionExpandListener;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.e;
import java.lang.reflect.Method;

public final class y extends a implements MenuItem {
    public final b c;
    public Method d;

    public y(Context context0, b b0) {
        super(context0);
        if(b0 == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.c = b0;
    }

    @Override  // android.view.MenuItem
    public boolean collapseActionView() {
        return this.c.collapseActionView();
    }

    @Override  // android.view.MenuItem
    public boolean expandActionView() {
        return this.c.expandActionView();
    }

    @Override  // android.view.MenuItem
    public ActionProvider getActionProvider() {
        e e0 = this.c.getSupportActionProvider();
        return e0 instanceof u ? ((u)e0).e : null;
    }

    @Override  // android.view.MenuItem
    public View getActionView() {
        View view0 = this.c.getActionView();
        return view0 instanceof v ? ((View)((v)view0).b) : view0;
    }

    @Override  // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.c.getAlphabeticModifiers();
    }

    @Override  // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.c.getAlphabeticShortcut();
    }

    @Override  // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.c.getContentDescription();
    }

    @Override  // android.view.MenuItem
    public int getGroupId() {
        return this.c.getGroupId();
    }

    @Override  // android.view.MenuItem
    public Drawable getIcon() {
        return this.c.getIcon();
    }

    @Override  // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.c.getIconTintList();
    }

    @Override  // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.c.getIconTintMode();
    }

    @Override  // android.view.MenuItem
    public Intent getIntent() {
        return this.c.getIntent();
    }

    @Override  // android.view.MenuItem
    public int getItemId() {
        return this.c.getItemId();
    }

    @Override  // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.c.getMenuInfo();
    }

    @Override  // android.view.MenuItem
    public int getNumericModifiers() {
        return this.c.getNumericModifiers();
    }

    @Override  // android.view.MenuItem
    public char getNumericShortcut() {
        return this.c.getNumericShortcut();
    }

    @Override  // android.view.MenuItem
    public int getOrder() {
        return this.c.getOrder();
    }

    @Override  // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.c.getSubMenu();
    }

    @Override  // android.view.MenuItem
    public CharSequence getTitle() {
        return this.c.getTitle();
    }

    @Override  // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.c.getTitleCondensed();
    }

    @Override  // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.c.getTooltipText();
    }

    @Override  // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.c.hasSubMenu();
    }

    @Override  // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.c.isActionViewExpanded();
    }

    @Override  // android.view.MenuItem
    public boolean isCheckable() {
        return this.c.isCheckable();
    }

    @Override  // android.view.MenuItem
    public boolean isChecked() {
        return this.c.isChecked();
    }

    @Override  // android.view.MenuItem
    public boolean isEnabled() {
        return this.c.isEnabled();
    }

    @Override  // android.view.MenuItem
    public boolean isVisible() {
        return this.c.isVisible();
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider0) {
        u u0 = new u(this, ((Context)this.a), actionProvider0);
        if(actionProvider0 == null) {
            u0 = null;
        }
        this.c.setSupportActionProvider(u0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionView(int v) {
        b b0 = this.c;
        b0.setActionView(v);
        View view0 = b0.getActionView();
        if(view0 instanceof CollapsibleActionView) {
            b0.setActionView(new v(view0));
        }
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setActionView(View view0) {
        if(view0 instanceof CollapsibleActionView) {
            view0 = new v(view0);
        }
        this.c.setActionView(view0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c) {
        this.c.setAlphabeticShortcut(c);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c, int v) {
        this.c.setAlphabeticShortcut(c, v);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setCheckable(boolean z) {
        this.c.setCheckable(z);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setChecked(boolean z) {
        this.c.setChecked(z);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setContentDescription(CharSequence charSequence0) {
        this.c.setContentDescription(charSequence0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setEnabled(boolean z) {
        this.c.setEnabled(z);
        return this;
    }

    public void setExclusiveCheckable(boolean z) {
        try {
            b b0 = this.c;
            if(this.d == null) {
                this.d = b0.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
            }
            this.d.invoke(b0, Boolean.valueOf(z));
            return;
        }
        catch(Exception exception0) {
        }
        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", exception0);
    }

    @Override  // android.view.MenuItem
    public MenuItem setIcon(int v) {
        this.c.setIcon(v);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable0) {
        this.c.setIcon(drawable0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList0) {
        this.c.setIconTintList(colorStateList0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.c.setIconTintMode(porterDuff$Mode0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setIntent(Intent intent0) {
        this.c.setIntent(intent0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setNumericShortcut(char c) {
        this.c.setNumericShortcut(c);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setNumericShortcut(char c, int v) {
        this.c.setNumericShortcut(c, v);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener menuItem$OnActionExpandListener0) {
        w w0 = menuItem$OnActionExpandListener0 == null ? null : new w(this, menuItem$OnActionExpandListener0);
        this.c.setOnActionExpandListener(w0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0) {
        x x0 = menuItem$OnMenuItemClickListener0 == null ? null : new x(this, menuItem$OnMenuItemClickListener0);
        this.c.setOnMenuItemClickListener(x0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setShortcut(char c, char c1) {
        this.c.setShortcut(c, c1);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setShortcut(char c, char c1, int v, int v1) {
        this.c.setShortcut(c, c1, v, v1);
        return this;
    }

    @Override  // android.view.MenuItem
    public void setShowAsAction(int v) {
        this.c.setShowAsAction(v);
    }

    @Override  // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int v) {
        this.c.setShowAsActionFlags(v);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(int v) {
        this.c.setTitle(v);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence0) {
        this.c.setTitle(charSequence0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence0) {
        this.c.setTitleCondensed(charSequence0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setTooltipText(CharSequence charSequence0) {
        this.c.setTooltipText(charSequence0);
        return this;
    }

    @Override  // android.view.MenuItem
    public MenuItem setVisible(boolean z) {
        return this.c.setVisible(z);
    }
}

