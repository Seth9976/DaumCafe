package j4;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;

public final class n {
    public final CopyOnWriteArrayList a;

    public n() {
        super();
        this.a = new CopyOnWriteArrayList();
    }

    public void addListener(Handler handler0, Object object0) {
        a.checkArgument(handler0 != null && object0 != null);
        this.removeListener(object0);
        m m0 = new m(handler0, object0);
        this.a.add(m0);
    }

    public void dispatch(l l0) {
        for(Object object0: this.a) {
            ((m)object0).dispatch(l0);
        }
    }

    public void removeListener(Object object0) {
        CopyOnWriteArrayList copyOnWriteArrayList0 = this.a;
        for(Object object1: copyOnWriteArrayList0) {
            m m0 = (m)object1;
            if(m0.b == object0) {
                m0.release();
                copyOnWriteArrayList0.remove(m0);
            }
        }
    }
}

