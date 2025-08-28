package ac;

import androidx.lifecycle.Y;

public final class c implements Y {
    public final Y b;
    public final d c;

    public c(d d0, Y y0) {
        super();
        this.c = d0;
        this.b = y0;
    }

    @Override  // androidx.lifecycle.Y
    public void onChanged(Object object0) {
        if(this.c.a.compareAndSet(true, false)) {
            this.b.onChanged(object0);
        }
    }
}

