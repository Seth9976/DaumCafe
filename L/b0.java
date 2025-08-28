package l;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.activity.ViewTreeOnBackPressedDispatcherOwner;
import androidx.activity.t;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import k.a;
import p.b;
import p.c;

public class b0 extends t implements x {
    public C e;
    public final a0 f;

    public b0(Context context0) {
        this(context0, 0);
    }

    public b0(Context context0, int v) {
        int v1;
        if(v == 0) {
            TypedValue typedValue0 = new TypedValue();
            context0.getTheme().resolveAttribute(a.dialogTheme, typedValue0, true);
            v1 = typedValue0.resourceId;
        }
        else {
            v1 = v;
        }
        super(context0, v1);
        this.f = new a0(this);
        C c0 = this.getDelegate();
        if(v == 0) {
            TypedValue typedValue1 = new TypedValue();
            context0.getTheme().resolveAttribute(a.dialogTheme, typedValue1, true);
            v = typedValue1.resourceId;
        }
        c0.setTheme(v);
        c0.onCreate(null);
    }

    @Override  // androidx.activity.t
    public void addContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.getDelegate().addContentView(view0, viewGroup$LayoutParams0);
    }

    public final void c() {
        ViewTreeLifecycleOwner.set(this.getWindow().getDecorView(), this);
        ViewTreeSavedStateRegistryOwner.set(this.getWindow().getDecorView(), this);
        ViewTreeOnBackPressedDispatcherOwner.set(this.getWindow().getDecorView(), this);
    }

    public final boolean d(KeyEvent keyEvent0) {
        return super.dispatchKeyEvent(keyEvent0);
    }

    @Override  // android.app.Dialog
    public void dismiss() {
        super.dismiss();
        this.getDelegate().onDestroy();
    }

    @Override  // android.app.Dialog
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        View view0 = this.getWindow().getDecorView();
        return androidx.core.view.C.dispatchKeyEvent(this.f, view0, this, keyEvent0);
    }

    @Override  // android.app.Dialog
    public View findViewById(int v) {
        return this.getDelegate().findViewById(v);
    }

    public C getDelegate() {
        if(this.e == null) {
            this.e = C.create(this, this);
        }
        return this.e;
    }

    public f getSupportActionBar() {
        return this.getDelegate().getSupportActionBar();
    }

    @Override  // android.app.Dialog
    public void invalidateOptionsMenu() {
        this.getDelegate().invalidateOptionsMenu();
    }

    @Override  // androidx.activity.t
    public void onCreate(Bundle bundle0) {
        this.getDelegate().installViewFactory();
        super.onCreate(bundle0);
        this.getDelegate().onCreate(bundle0);
    }

    @Override  // androidx.activity.t
    public final void onStop() {
        super.onStop();
        this.getDelegate().onStop();
    }

    @Override  // l.x
    public void onSupportActionModeFinished(c c0) {
    }

    @Override  // l.x
    public void onSupportActionModeStarted(c c0) {
    }

    @Override  // l.x
    public c onWindowStartingSupportActionMode(b b0) {
        return null;
    }

    @Override  // androidx.activity.t
    public void setContentView(int v) {
        this.c();
        this.getDelegate().setContentView(v);
    }

    @Override  // androidx.activity.t
    public void setContentView(View view0) {
        this.c();
        this.getDelegate().setContentView(view0);
    }

    @Override  // androidx.activity.t
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.c();
        this.getDelegate().setContentView(view0, viewGroup$LayoutParams0);
    }

    @Override  // android.app.Dialog
    public void setTitle(int v) {
        super.setTitle(v);
        this.getDelegate().setTitle(this.getContext().getString(v));
    }

    @Override  // android.app.Dialog
    public void setTitle(CharSequence charSequence0) {
        super.setTitle(charSequence0);
        this.getDelegate().setTitle(charSequence0);
    }

    public boolean supportRequestWindowFeature(int v) {
        return this.getDelegate().requestWindowFeature(v);
    }
}

