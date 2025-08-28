package p;

import android.view.animation.Interpolator;
import androidx.core.view.a1;
import androidx.core.view.b1;
import java.util.ArrayList;

public final class m {
    public final ArrayList a;
    public long b;
    public Interpolator c;
    public b1 d;
    public boolean e;
    public final l f;

    public m() {
        super();
        this.b = -1L;
        this.f = new l(this);
        this.a = new ArrayList();
    }

    public void cancel() {
        if(!this.e) {
            return;
        }
        for(Object object0: this.a) {
            ((a1)object0).cancel();
        }
        this.e = false;
    }

    public m play(a1 a10) {
        if(!this.e) {
            this.a.add(a10);
        }
        return this;
    }

    public m playSequentially(a1 a10, a1 a11) {
        this.a.add(a10);
        a11.setStartDelay(a10.getDuration());
        this.a.add(a11);
        return this;
    }

    public m setDuration(long v) {
        if(!this.e) {
            this.b = v;
        }
        return this;
    }

    public m setInterpolator(Interpolator interpolator0) {
        if(!this.e) {
            this.c = interpolator0;
        }
        return this;
    }

    public m setListener(b1 b10) {
        if(!this.e) {
            this.d = b10;
        }
        return this;
    }

    public void start() {
        if(this.e) {
            return;
        }
        for(Object object0: this.a) {
            a1 a10 = (a1)object0;
            long v = this.b;
            if(v >= 0L) {
                a10.setDuration(v);
            }
            Interpolator interpolator0 = this.c;
            if(interpolator0 != null) {
                a10.setInterpolator(interpolator0);
            }
            if(this.d != null) {
                a10.setListener(this.f);
            }
            a10.start();
        }
        this.e = true;
    }
}

