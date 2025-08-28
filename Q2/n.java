package Q2;

import W2.t;
import androidx.lifecycle.E;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.Z;
import androidx.lifecycle.y;
import java.util.HashSet;

public final class n implements m, E {
    public final HashSet b;
    public final y c;

    public n(y y0) {
        super();
        this.b = new HashSet();
        this.c = y0;
        y0.addObserver(this);
    }

    @Override  // Q2.m
    public void addListener(o o0) {
        this.b.add(o0);
        y y0 = this.c;
        if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
            o0.onDestroy();
            return;
        }
        if(y0.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            o0.onStart();
            return;
        }
        o0.onStop();
    }

    @Z(Lifecycle.Event.ON_DESTROY)
    public void onDestroy(F f0) {
        for(Object object0: t.getSnapshot(this.b)) {
            ((o)object0).onDestroy();
        }
        f0.getLifecycle().removeObserver(this);
    }

    @Z(Lifecycle.Event.ON_START)
    public void onStart(F f0) {
        for(Object object0: t.getSnapshot(this.b)) {
            ((o)object0).onStart();
        }
    }

    @Z(Lifecycle.Event.ON_STOP)
    public void onStop(F f0) {
        for(Object object0: t.getSnapshot(this.b)) {
            ((o)object0).onStop();
        }
    }

    @Override  // Q2.m
    public void removeListener(o o0) {
        this.b.remove(o0);
    }
}

