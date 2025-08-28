package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.F;
import androidx.lifecycle.J;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.y;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import androidx.savedstate.h;
import androidx.savedstate.j;
import androidx.savedstate.k;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public class t extends Dialog implements P, F, k {
    public J b;
    public final j c;
    public final OnBackPressedDispatcher d;

    public t(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, 0, 2, null);
    }

    public t(Context context0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, v);
        this.c = j.Companion.create(this);
        this.d = new OnBackPressedDispatcher(new o(this, 1));
    }

    public t(Context context0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        this(context0, v);
    }

    public static void a(t t0) {
        A.checkNotNullParameter(t0, "this$0");
        t0.super.onBackPressed();
    }

    @Override  // android.app.Dialog
    public void addContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        A.checkNotNullParameter(view0, "view");
        this.initializeViewTreeOwners();
        super.addContentView(view0, viewGroup$LayoutParams0);
    }

    public final J b() {
        J j0 = this.b;
        if(j0 == null) {
            j0 = new J(this);
            this.b = j0;
        }
        return j0;
    }

    @Override  // androidx.lifecycle.F, androidx.activity.P, androidx.savedstate.k
    public y getLifecycle() {
        return this.b();
    }

    @Override  // androidx.activity.P
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.d;
    }

    public static void getOnBackPressedDispatcher$annotations() {
    }

    @Override  // androidx.savedstate.k
    public h getSavedStateRegistry() {
        return this.c.getSavedStateRegistry();
    }

    public void initializeViewTreeOwners() {
        Window window0 = this.getWindow();
        A.checkNotNull(window0);
        View view0 = window0.getDecorView();
        A.checkNotNullExpressionValue(view0, "window!!.decorView");
        ViewTreeLifecycleOwner.set(view0, this);
        Window window1 = this.getWindow();
        A.checkNotNull(window1);
        View view1 = window1.getDecorView();
        A.checkNotNullExpressionValue(view1, "window!!.decorView");
        ViewTreeOnBackPressedDispatcherOwner.set(view1, this);
        Window window2 = this.getWindow();
        A.checkNotNull(window2);
        View view2 = window2.getDecorView();
        A.checkNotNullExpressionValue(view2, "window!!.decorView");
        ViewTreeSavedStateRegistryOwner.set(view2, this);
    }

    @Override  // android.app.Dialog
    public void onBackPressed() {
        this.d.onBackPressed();
    }

    @Override  // android.app.Dialog
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher0 = this.getOnBackInvokedDispatcher();
            A.checkNotNullExpressionValue(onBackInvokedDispatcher0, "onBackInvokedDispatcher");
            this.d.setOnBackInvokedDispatcher(onBackInvokedDispatcher0);
        }
        this.c.performRestore(bundle0);
        this.b().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override  // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundle0 = super.onSaveInstanceState();
        A.checkNotNullExpressionValue(bundle0, "super.onSaveInstanceState()");
        this.c.performSave(bundle0);
        return bundle0;
    }

    @Override  // android.app.Dialog
    public void onStart() {
        super.onStart();
        this.b().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override  // android.app.Dialog
    public void onStop() {
        this.b().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.b = null;
        super.onStop();
    }

    @Override  // android.app.Dialog
    public void setContentView(int v) {
        this.initializeViewTreeOwners();
        super.setContentView(v);
    }

    @Override  // android.app.Dialog
    public void setContentView(View view0) {
        A.checkNotNullParameter(view0, "view");
        this.initializeViewTreeOwners();
        super.setContentView(view0);
    }

    @Override  // android.app.Dialog
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        A.checkNotNullParameter(view0, "view");
        this.initializeViewTreeOwners();
        super.setContentView(view0, viewGroup$LayoutParams0);
    }
}

