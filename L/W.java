package l;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.appcompat.widget.Toolbar;
import androidx.core.os.p;
import androidx.fragment.app.O;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import p.b;
import p.c;
import s0.A1;
import s0.B1;
import s0.D;
import s0.l;

public class w extends O implements h, x, A1 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private C mDelegate;
    private Resources mResources;

    public w() {
        super();
        this.getSavedStateRegistry().registerSavedStateProvider("androidx:appcompat", new u(this));
        this.addOnContextAvailableListener(new v(this));
    }

    public w(int v) {
        super(v);
        this.getSavedStateRegistry().registerSavedStateProvider("androidx:appcompat", new u(this));
        this.addOnContextAvailableListener(new v(this));
    }

    @Override  // androidx.activity.ComponentActivity
    public void addContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.f();
        this.getDelegate().addContentView(view0, viewGroup$LayoutParams0);
    }

    @Override  // android.app.Activity
    public void attachBaseContext(Context context0) {
        super.attachBaseContext(this.getDelegate().attachBaseContext2(context0));
    }

    @Override  // android.app.Activity
    public void closeOptionsMenu() {
        f f0 = this.getSupportActionBar();
        if(this.getWindow().hasFeature(0) && (f0 == null || !f0.closeOptionsMenu())) {
            super.closeOptionsMenu();
        }
    }

    @Override  // s0.y
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        int v = keyEvent0.getKeyCode();
        f f0 = this.getSupportActionBar();
        return v != 82 || f0 == null || !f0.onMenuKeyEvent(keyEvent0) ? super.dispatchKeyEvent(keyEvent0) : true;
    }

    public final void f() {
        ViewTreeLifecycleOwner.set(this.getWindow().getDecorView(), this);
        ViewTreeViewModelStoreOwner.set(this.getWindow().getDecorView(), this);
        ViewTreeSavedStateRegistryOwner.set(this.getWindow().getDecorView(), this);
        ViewTreeOnBackPressedDispatcherOwner.set(this.getWindow().getDecorView(), this);
    }

    @Override  // android.app.Activity
    public View findViewById(int v) {
        return this.getDelegate().findViewById(v);
    }

    public C getDelegate() {
        if(this.mDelegate == null) {
            this.mDelegate = C.create(this, this);
        }
        return this.mDelegate;
    }

    @Override  // l.h
    public g getDrawerToggleDelegate() {
        return this.getDelegate().getDrawerToggleDelegate();
    }

    @Override  // android.app.Activity
    public MenuInflater getMenuInflater() {
        return this.getDelegate().getMenuInflater();
    }

    @Override  // android.view.ContextThemeWrapper
    public Resources getResources() {
        return this.mResources == null ? super.getResources() : this.mResources;
    }

    public f getSupportActionBar() {
        return this.getDelegate().getSupportActionBar();
    }

    @Override  // s0.A1
    public Intent getSupportParentActivityIntent() {
        return D.getParentActivityIntent(this);
    }

    @Override  // android.app.Activity
    public void invalidateOptionsMenu() {
        this.getDelegate().invalidateOptionsMenu();
    }

    @Override  // androidx.activity.ComponentActivity
    public void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.getDelegate().onConfigurationChanged(configuration0);
        if(this.mResources != null) {
            Configuration configuration1 = super.getResources().getConfiguration();
            DisplayMetrics displayMetrics0 = super.getResources().getDisplayMetrics();
            this.mResources.updateConfiguration(configuration1, displayMetrics0);
        }
    }

    @Override  // android.app.Activity
    public void onContentChanged() {
    }

    public void onCreateSupportNavigateUpTaskStack(B1 b10) {
        b10.addParentStack(this);
    }

    @Override  // androidx.fragment.app.O
    public void onDestroy() {
        super.onDestroy();
        this.getDelegate().onDestroy();
    }

    @Override  // android.app.Activity
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        return super.onKeyDown(v, keyEvent0);
    }

    public void onLocalesChanged(p p0) {
    }

    @Override  // androidx.fragment.app.O
    public final boolean onMenuItemSelected(int v, MenuItem menuItem0) {
        if(super.onMenuItemSelected(v, menuItem0)) {
            return true;
        }
        f f0 = this.getSupportActionBar();
        return menuItem0.getItemId() != 0x102002C || f0 == null || (f0.getDisplayOptions() & 4) == 0 ? false : this.onSupportNavigateUp();
    }

    @Override  // android.app.Activity
    public boolean onMenuOpened(int v, Menu menu0) {
        return super.onMenuOpened(v, menu0);
    }

    public void onNightModeChanged(int v) {
    }

    @Override  // androidx.activity.ComponentActivity
    public void onPanelClosed(int v, Menu menu0) {
        super.onPanelClosed(v, menu0);
    }

    @Override  // android.app.Activity
    public void onPostCreate(Bundle bundle0) {
        super.onPostCreate(bundle0);
        this.getDelegate().onPostCreate(bundle0);
    }

    @Override  // androidx.fragment.app.O
    public void onPostResume() {
        super.onPostResume();
        this.getDelegate().onPostResume();
    }

    public void onPrepareSupportNavigateUpTaskStack(B1 b10) {
    }

    @Override  // androidx.fragment.app.O
    public void onStart() {
        super.onStart();
        this.getDelegate().onStart();
    }

    @Override  // androidx.fragment.app.O
    public void onStop() {
        super.onStop();
        this.getDelegate().onStop();
    }

    @Override  // l.x
    public void onSupportActionModeFinished(c c0) {
    }

    @Override  // l.x
    public void onSupportActionModeStarted(c c0) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent intent0 = this.getSupportParentActivityIntent();
        if(intent0 != null) {
            if(this.supportShouldUpRecreateTask(intent0)) {
                B1 b10 = B1.create(this);
                this.onCreateSupportNavigateUpTaskStack(b10);
                b10.startActivities();
                try {
                    l.finishAffinity(this);
                }
                catch(IllegalStateException unused_ex) {
                    this.finish();
                }
                return true;
            }
            this.supportNavigateUpTo(intent0);
            return true;
        }
        return false;
    }

    @Override  // android.app.Activity
    public void onTitleChanged(CharSequence charSequence0, int v) {
        super.onTitleChanged(charSequence0, v);
        this.getDelegate().setTitle(charSequence0);
    }

    @Override  // l.x
    public c onWindowStartingSupportActionMode(b b0) {
        return null;
    }

    @Override  // android.app.Activity
    public void openOptionsMenu() {
        f f0 = this.getSupportActionBar();
        if(this.getWindow().hasFeature(0) && (f0 == null || !f0.openOptionsMenu())) {
            super.openOptionsMenu();
        }
    }

    @Override  // androidx.activity.ComponentActivity
    public void setContentView(int v) {
        this.f();
        this.getDelegate().setContentView(v);
    }

    @Override  // androidx.activity.ComponentActivity
    public void setContentView(View view0) {
        this.f();
        this.getDelegate().setContentView(view0);
    }

    @Override  // androidx.activity.ComponentActivity
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.f();
        this.getDelegate().setContentView(view0, viewGroup$LayoutParams0);
    }

    public void setSupportActionBar(Toolbar toolbar0) {
        this.getDelegate().setSupportActionBar(toolbar0);
    }

    @Deprecated
    public void setSupportProgress(int v) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z) {
    }

    @Override  // android.app.Activity
    public void setTheme(int v) {
        super.setTheme(v);
        this.getDelegate().setTheme(v);
    }

    public c startSupportActionMode(b b0) {
        return this.getDelegate().startSupportActionMode(b0);
    }

    @Override  // androidx.fragment.app.O
    public void supportInvalidateOptionsMenu() {
        this.getDelegate().invalidateOptionsMenu();
    }

    public void supportNavigateUpTo(Intent intent0) {
        D.navigateUpTo(this, intent0);
    }

    public boolean supportRequestWindowFeature(int v) {
        return this.getDelegate().requestWindowFeature(v);
    }

    public boolean supportShouldUpRecreateTask(Intent intent0) {
        return D.shouldUpRecreateTask(this, intent0);
    }
}

