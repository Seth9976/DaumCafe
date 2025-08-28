package V0;

import androidx.core.util.l;
import java.util.ArrayList;
import java.util.List;

public final class q implements Runnable {
    public final ArrayList b;
    public final Throwable c;
    public final int d;

    public q(List list0, int v, Throwable throwable0) {
        super();
        l.checkNotNull(list0, "initCallbacks cannot be null");
        this.b = new ArrayList(list0);
        this.d = v;
        this.c = throwable0;
    }

    @Override
    public void run() {
        ArrayList arrayList0 = this.b;
        int v = arrayList0.size();
        int v1 = 0;
        if(this.d != 1) {
            while(v1 < v) {
                ((p)arrayList0.get(v1)).onFailed(this.c);
                ++v1;
            }
            return;
        }
        while(v1 < v) {
            ((p)arrayList0.get(v1)).onInitialized();
            ++v1;
        }
    }
}

