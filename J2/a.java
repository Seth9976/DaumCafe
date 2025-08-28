package j2;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.F;
import androidx.lifecycle.i;
import l2.h;

public abstract class a implements i, d, h {
    public boolean b;

    public a() {
        super();
    }

    public final void a() {
        Drawable drawable0 = this.getDrawable();
        Animatable animatable0 = drawable0 instanceof Animatable ? ((Animatable)drawable0) : null;
        if(animatable0 == null) {
            return;
        }
        if(this.b) {
            animatable0.start();
            return;
        }
        animatable0.stop();
    }

    public final void b(Drawable drawable0) {
        Drawable drawable1 = this.getDrawable();
        Animatable animatable0 = drawable1 instanceof Animatable ? ((Animatable)drawable1) : null;
        if(animatable0 != null) {
            animatable0.stop();
        }
        this.setDrawable(drawable0);
        this.a();
    }

    @Override  // l2.h
    public abstract Drawable getDrawable();

    @Override  // j2.d, l2.h
    public abstract View getView();

    @Override  // androidx.lifecycle.i
    public void onCreate(F f0) {
        i.super.onCreate(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onDestroy(F f0) {
        i.super.onDestroy(f0);
    }

    @Override  // j2.d, l2.h
    public void onError(Drawable drawable0) {
        this.b(drawable0);
    }

    @Override  // androidx.lifecycle.i
    public void onPause(F f0) {
        i.super.onPause(f0);
    }

    @Override  // androidx.lifecycle.i
    public void onResume(F f0) {
        i.super.onResume(f0);
    }

    @Override  // j2.d, l2.h
    public void onStart(Drawable drawable0) {
        this.b(drawable0);
    }

    @Override  // androidx.lifecycle.i
    public void onStart(F f0) {
        this.b = true;
        this.a();
    }

    @Override  // androidx.lifecycle.i
    public void onStop(F f0) {
        this.b = false;
        this.a();
    }

    @Override  // j2.d, l2.h
    public void onSuccess(Drawable drawable0) {
        this.b(drawable0);
    }

    public abstract void setDrawable(Drawable arg1);
}

