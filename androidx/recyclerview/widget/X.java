package androidx.recyclerview.widget;

import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

public final class x implements Runnable {
    public final ArrayList b;
    public final F c;

    public x(F f0, ArrayList arrayList0) {
        super();
        this.c = f0;
        this.b = arrayList0;
    }

    @Override
    public void run() {
        F f0;
        ArrayList arrayList0 = this.b;
        Iterator iterator0 = arrayList0.iterator();
        while(true) {
            boolean z = iterator0.hasNext();
            f0 = this.c;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            f0.getClass();
            ViewPropertyAnimator viewPropertyAnimator0 = ((z1)object0).itemView.animate();
            f0.o.add(((z1)object0));
            viewPropertyAnimator0.alpha(1.0f).setDuration(f0.getAddDuration()).setListener(new z(((z1)object0).itemView, viewPropertyAnimator0, f0, ((z1)object0))).start();
        }
        arrayList0.clear();
        f0.l.remove(arrayList0);
    }
}

