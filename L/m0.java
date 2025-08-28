package l;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window.Callback;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.Toolbar;
import androidx.core.util.l;
import androidx.core.view.G0;
import com.google.common.base.z;
import java.util.ArrayList;
import r.f2;

public final class m0 extends f {
    public final f2 a;
    public final Window.Callback b;
    public final l0 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public final h0 h;

    public m0(Toolbar toolbar0, CharSequence charSequence0, Window.Callback window$Callback0) {
        super();
        this.g = new ArrayList();
        this.h = new h0(this);
        i0 i00 = new i0(this);
        l.checkNotNull(toolbar0);
        f2 f20 = new f2(toolbar0, false);
        this.a = f20;
        this.b = (Window.Callback)l.checkNotNull(window$Callback0);
        f20.setWindowCallback(window$Callback0);
        toolbar0.setOnMenuItemClickListener(i00);
        f20.setWindowTitle(charSequence0);
        this.c = new l0(this);
    }

    @Override  // l.f
    public final void a() {
        this.a.getViewGroup().removeCallbacks(this.h);
    }

    @Override  // l.f
    public void addOnMenuVisibilityListener(b b0) {
        this.g.add(b0);
    }

    @Override  // l.f
    public void addTab(d d0) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public void addTab(d d0, int v) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public void addTab(d d0, int v, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public void addTab(d d0, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public boolean closeOptionsMenu() {
        return this.a.hideOverflowMenu();
    }

    @Override  // l.f
    public boolean collapseActionView() {
        f2 f20 = this.a;
        if(f20.hasExpandedActionView()) {
            f20.collapseActionView();
            return true;
        }
        return false;
    }

    @Override  // l.f
    public void dispatchMenuVisibilityChanged(boolean z) {
        if(z == this.f) {
            return;
        }
        this.f = z;
        ArrayList arrayList0 = this.g;
        if(arrayList0.size() <= 0) {
            return;
        }
        z.y(arrayList0.get(0));
        throw null;
    }

    @Override  // l.f
    public View getCustomView() {
        return this.a.getCustomView();
    }

    @Override  // l.f
    public int getDisplayOptions() {
        return this.a.getDisplayOptions();
    }

    @Override  // l.f
    public float getElevation() {
        return G0.getElevation(this.a.getViewGroup());
    }

    @Override  // l.f
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override  // l.f
    public int getNavigationItemCount() {
        return 0;
    }

    @Override  // l.f
    public int getNavigationMode() {
        return 0;
    }

    @Override  // l.f
    public int getSelectedNavigationIndex() {
        return -1;
    }

    @Override  // l.f
    public d getSelectedTab() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public CharSequence getSubtitle() {
        return this.a.getSubtitle();
    }

    @Override  // l.f
    public d getTabAt(int v) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public int getTabCount() {
        return 0;
    }

    @Override  // l.f
    public Context getThemedContext() {
        return this.a.getContext();
    }

    @Override  // l.f
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override  // l.f
    public void hide() {
        this.a.setVisibility(8);
    }

    @Override  // l.f
    public boolean invalidateOptionsMenu() {
        this.a.getViewGroup().removeCallbacks(this.h);
        G0.postOnAnimation(this.a.getViewGroup(), this.h);
        return true;
    }

    @Override  // l.f
    public boolean isShowing() {
        return this.a.getVisibility() == 0;
    }

    @Override  // l.f
    public boolean isTitleTruncated() {
        return super.isTitleTruncated();
    }

    @Override  // l.f
    public d newTab() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
    }

    @Override  // l.f
    public boolean onKeyShortcut(int v, KeyEvent keyEvent0) {
        boolean z = true;
        f2 f20 = this.a;
        if(!this.e) {
            f20.setMenuCallbacks(new j0(this), new k0(this));
            this.e = true;
        }
        Menu menu0 = f20.getMenu();
        if(menu0 != null) {
            if(KeyCharacterMap.load((keyEvent0 == null ? -1 : keyEvent0.getDeviceId())).getKeyboardType() == 1) {
                z = false;
            }
            menu0.setQwertyMode(z);
            return menu0.performShortcut(v, keyEvent0, 0);
        }
        return false;
    }

    @Override  // l.f
    public boolean onMenuKeyEvent(KeyEvent keyEvent0) {
        if(keyEvent0.getAction() == 1) {
            this.openOptionsMenu();
        }
        return true;
    }

    @Override  // l.f
    public boolean openOptionsMenu() {
        return this.a.showOverflowMenu();
    }

    @Override  // l.f
    public void removeAllTabs() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public void removeOnMenuVisibilityListener(b b0) {
        this.g.remove(b0);
    }

    @Override  // l.f
    public void removeTab(d d0) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public void removeTabAt(int v) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    public boolean requestFocus() {
        ViewGroup viewGroup0 = this.a.getViewGroup();
        if(viewGroup0 != null && !viewGroup0.hasFocus()) {
            viewGroup0.requestFocus();
            return true;
        }
        return false;
    }

    @Override  // l.f
    public void selectTab(d d0) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override  // l.f
    public void setBackgroundDrawable(Drawable drawable0) {
        this.a.setBackgroundDrawable(drawable0);
    }

    @Override  // l.f
    public void setCustomView(int v) {
        this.setCustomView(LayoutInflater.from(this.a.getContext()).inflate(v, this.a.getViewGroup(), false));
    }

    @Override  // l.f
    public void setCustomView(View view0) {
        this.setCustomView(view0, new a(-2, -2));
    }

    @Override  // l.f
    public void setCustomView(View view0, a a0) {
        if(view0 != null) {
            view0.setLayoutParams(a0);
        }
        this.a.setCustomView(view0);
    }

    @Override  // l.f
    public void setDefaultDisplayHomeAsUpEnabled(boolean z) {
    }

    @Override  // l.f
    public void setDisplayHomeAsUpEnabled(boolean z) {
        this.setDisplayOptions((z ? 4 : 0), 4);
    }

    @Override  // l.f
    @SuppressLint({"WrongConstant"})
    public void setDisplayOptions(int v) {
        this.setDisplayOptions(v, -1);
    }

    @Override  // l.f
    public void setDisplayOptions(int v, int v1) {
        int v2 = this.a.getDisplayOptions();
        this.a.setDisplayOptions(v & v1 | ~v1 & v2);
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
        G0.setElevation(this.a.getViewGroup(), f);
    }

    @Override  // l.f
    public void setHomeActionContentDescription(int v) {
        this.a.setNavigationContentDescription(v);
    }

    @Override  // l.f
    public void setHomeActionContentDescription(CharSequence charSequence0) {
        this.a.setNavigationContentDescription(charSequence0);
    }

    @Override  // l.f
    public void setHomeAsUpIndicator(int v) {
        this.a.setNavigationIcon(v);
    }

    @Override  // l.f
    public void setHomeAsUpIndicator(Drawable drawable0) {
        this.a.setNavigationIcon(drawable0);
    }

    @Override  // l.f
    public void setHomeButtonEnabled(boolean z) {
    }

    @Override  // l.f
    public void setIcon(int v) {
        this.a.setIcon(v);
    }

    @Override  // l.f
    public void setIcon(Drawable drawable0) {
        this.a.setIcon(drawable0);
    }

    @Override  // l.f
    public void setListNavigationCallbacks(SpinnerAdapter spinnerAdapter0, c c0) {
        g0 g00 = new g0(c0);
        this.a.setDropdownParams(spinnerAdapter0, g00);
    }

    @Override  // l.f
    public void setLogo(int v) {
        this.a.setLogo(v);
    }

    @Override  // l.f
    public void setLogo(Drawable drawable0) {
        this.a.setLogo(drawable0);
    }

    @Override  // l.f
    public void setNavigationMode(int v) {
        if(v == 2) {
            throw new IllegalArgumentException("Tabs not supported in this configuration");
        }
        this.a.setNavigationMode(v);
    }

    @Override  // l.f
    public void setSelectedNavigationItem(int v) {
        f2 f20 = this.a;
        if(f20.getNavigationMode() != 1) {
            throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
        f20.setDropdownSelectedPosition(v);
    }

    @Override  // l.f
    public void setShowHideAnimationEnabled(boolean z) {
    }

    @Override  // l.f
    public void setSplitBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // l.f
    public void setStackedBackgroundDrawable(Drawable drawable0) {
    }

    @Override  // l.f
    public void setSubtitle(int v) {
        CharSequence charSequence0 = v == 0 ? null : this.a.getContext().getText(v);
        this.a.setSubtitle(charSequence0);
    }

    @Override  // l.f
    public void setSubtitle(CharSequence charSequence0) {
        this.a.setSubtitle(charSequence0);
    }

    @Override  // l.f
    public void setTitle(int v) {
        CharSequence charSequence0 = v == 0 ? null : this.a.getContext().getText(v);
        this.a.setTitle(charSequence0);
    }

    @Override  // l.f
    public void setTitle(CharSequence charSequence0) {
        this.a.setTitle(charSequence0);
    }

    @Override  // l.f
    public void setWindowTitle(CharSequence charSequence0) {
        this.a.setWindowTitle(charSequence0);
    }

    @Override  // l.f
    public void show() {
        this.a.setVisibility(0);
    }
}

