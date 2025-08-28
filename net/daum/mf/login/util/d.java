package net.daum.mf.login.util;

import U7.a;
import android.view.View;
import androidx.lifecycle.F;
import androidx.lifecycle.i;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.view.w;

public final class d implements i {
    public final View b;
    public final a c;

    public d(View view0, a a0) {
        super();
        this.b = view0;
        this.c = a0;
    }

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        A.checkNotNullParameter(f0, "owner");
        w w0 = new w(this.c, 1);
        this.b.setOnClickListener(w0);
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        A.checkNotNullParameter(f0, "owner");
        this.b.setOnClickListener(null);
    }

    @Override  // androidx.lifecycle.i
    public void onPause(F f0) {
        i.super.onPause(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onResume(F f0) {
        i.super.onResume(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStart(F f0) {
        i.super.onStart(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        i.super.onStop(f0);
    }
}

