package androidx.activity;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver.OnDrawListener;
import kotlin.jvm.internal.A;

public final class p implements ViewTreeObserver.OnDrawListener, n, Runnable {
    public final long b;
    public Runnable c;
    public boolean d;
    public final ComponentActivity e;

    public p(ComponentActivity componentActivity0) {
        this.e = componentActivity0;
        super();
        this.b = SystemClock.uptimeMillis() + 10000L;
    }

    @Override  // androidx.activity.n
    public void activityDestroyed() {
        this.e.getWindow().getDecorView().removeCallbacks(this);
        this.e.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }

    @Override
    public void execute(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "runnable");
        this.c = runnable0;
        View view0 = this.e.getWindow().getDecorView();
        A.checkNotNullExpressionValue(view0, "window.decorView");
        if(this.d) {
            if(A.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                view0.invalidate();
                return;
            }
            view0.postInvalidate();
            return;
        }
        view0.postOnAnimation(new o(this, 0));
    }

    public final Runnable getCurrentRunnable() {
        return this.c;
    }

    public final long getEndWatchTimeMillis() {
        return this.b;
    }

    public final boolean getOnDrawScheduled() {
        return this.d;
    }

    @Override  // android.view.ViewTreeObserver$OnDrawListener
    public void onDraw() {
        Runnable runnable0 = this.c;
        ComponentActivity componentActivity0 = this.e;
        if(runnable0 != null) {
            runnable0.run();
            this.c = null;
            if(componentActivity0.getFullyDrawnReporter().isFullyDrawnReported()) {
                this.d = false;
                componentActivity0.getWindow().getDecorView().post(this);
            }
        }
        else if(SystemClock.uptimeMillis() > this.b) {
            this.d = false;
            componentActivity0.getWindow().getDecorView().post(this);
        }
    }

    @Override
    public void run() {
        this.e.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }

    public final void setCurrentRunnable(Runnable runnable0) {
        this.c = runnable0;
    }

    public final void setOnDrawScheduled(boolean z) {
        this.d = z;
    }

    @Override  // androidx.activity.n
    public void viewCreated(View view0) {
        A.checkNotNullParameter(view0, "view");
        if(!this.d) {
            this.d = true;
            view0.getViewTreeObserver().addOnDrawListener(this);
        }
    }
}

