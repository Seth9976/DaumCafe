package ac;

import android.util.Log;
import androidx.lifecycle.F;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import java.util.concurrent.atomic.AtomicBoolean;

public final class d extends X {
    public final AtomicBoolean a;

    public d() {
        super();
        this.a = new AtomicBoolean(false);
    }

    public void call() {
        this.setValue(null);
    }

    @Override  // androidx.lifecycle.S
    public void observe(F f0, Y y0) {
        if(this.hasActiveObservers()) {
            Log.w("SingleLiveEvent", "Multiple observers registered but only one will be notified of changes.");
        }
        super.observe(f0, new c(this, y0));
    }

    @Override  // androidx.lifecycle.X
    public void postValue(Object object0) {
        this.a.set(true);
        super.postValue(object0);
    }

    @Override  // androidx.lifecycle.X
    public void setValue(Object object0) {
        this.a.set(true);
        super.setValue(object0);
    }
}

