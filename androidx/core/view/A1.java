package androidx.core.view;

import Q4.b;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

public final class a1 {
    public final WeakReference a;

    public a1(View view0) {
        super();
        this.a = new WeakReference(view0);
    }

    public a1 alpha(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().alpha(f);
        }
        return this;
    }

    public a1 alphaBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().alphaBy(f);
        }
        return this;
    }

    public void cancel() {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().cancel();
        }
    }

    public long getDuration() {
        View view0 = (View)this.a.get();
        return view0 == null ? 0L : view0.animate().getDuration();
    }

    public Interpolator getInterpolator() {
        View view0 = (View)this.a.get();
        return view0 == null ? null : ((Interpolator)view0.animate().getInterpolator());
    }

    public long getStartDelay() {
        View view0 = (View)this.a.get();
        return view0 == null ? 0L : view0.animate().getStartDelay();
    }

    public a1 rotation(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().rotation(f);
        }
        return this;
    }

    public a1 rotationBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().rotationBy(f);
        }
        return this;
    }

    public a1 rotationX(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().rotationX(f);
        }
        return this;
    }

    public a1 rotationXBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().rotationXBy(f);
        }
        return this;
    }

    public a1 rotationY(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().rotationY(f);
        }
        return this;
    }

    public a1 rotationYBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().rotationYBy(f);
        }
        return this;
    }

    public a1 scaleX(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().scaleX(f);
        }
        return this;
    }

    public a1 scaleXBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().scaleXBy(f);
        }
        return this;
    }

    public a1 scaleY(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().scaleY(f);
        }
        return this;
    }

    public a1 scaleYBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().scaleYBy(f);
        }
        return this;
    }

    public a1 setDuration(long v) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().setDuration(v);
        }
        return this;
    }

    public a1 setInterpolator(Interpolator interpolator0) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().setInterpolator(interpolator0);
        }
        return this;
    }

    public a1 setListener(b1 b10) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            if(b10 != null) {
                view0.animate().setListener(new Y0(b10, view0));
                return this;
            }
            view0.animate().setListener(null);
        }
        return this;
    }

    public a1 setStartDelay(long v) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().setStartDelay(v);
        }
        return this;
    }

    public a1 setUpdateListener(d1 d10) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            b b0 = d10 == null ? null : new b(1, d10, view0);
            view0.animate().setUpdateListener(b0);
        }
        return this;
    }

    public void start() {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().start();
        }
    }

    public a1 translationX(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().translationX(f);
        }
        return this;
    }

    public a1 translationXBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().translationXBy(f);
        }
        return this;
    }

    public a1 translationY(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().translationY(f);
        }
        return this;
    }

    public a1 translationYBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().translationYBy(f);
        }
        return this;
    }

    public a1 translationZ(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            Z0.a(view0.animate(), f);
        }
        return this;
    }

    public a1 translationZBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            Z0.b(view0.animate(), f);
        }
        return this;
    }

    public a1 withEndAction(Runnable runnable0) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().withEndAction(runnable0);
        }
        return this;
    }

    @SuppressLint({"WrongConstant"})
    public a1 withLayer() {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().withLayer();
        }
        return this;
    }

    public a1 withStartAction(Runnable runnable0) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().withStartAction(runnable0);
        }
        return this;
    }

    public a1 x(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().x(f);
        }
        return this;
    }

    public a1 xBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().xBy(f);
        }
        return this;
    }

    public a1 y(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().y(f);
        }
        return this;
    }

    public a1 yBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            view0.animate().yBy(f);
        }
        return this;
    }

    public a1 z(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            Z0.c(view0.animate(), f);
        }
        return this;
    }

    public a1 zBy(float f) {
        View view0 = (View)this.a.get();
        if(view0 != null) {
            Z0.d(view0.animate(), f);
        }
        return this;
    }
}

