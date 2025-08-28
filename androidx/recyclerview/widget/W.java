package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

public final class w implements Runnable {
    public final ArrayList b;
    public final F c;

    public w(F f0, ArrayList arrayList0) {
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
            D d0 = (D)object0;
            f0.getClass();
            View view0 = null;
            View view1 = d0.oldHolder == null ? null : d0.oldHolder.itemView;
            z1 z10 = d0.newHolder;
            if(z10 != null) {
                view0 = z10.itemView;
            }
            ArrayList arrayList1 = f0.r;
            if(view1 != null) {
                ViewPropertyAnimator viewPropertyAnimator0 = view1.animate().setDuration(f0.getChangeDuration());
                arrayList1.add(d0.oldHolder);
                viewPropertyAnimator0.translationX(((float)(d0.toX - d0.fromX)));
                viewPropertyAnimator0.translationY(((float)(d0.toY - d0.fromY)));
                viewPropertyAnimator0.alpha(0.0f).setListener(new B(f0, d0, viewPropertyAnimator0, view1)).start();
            }
            if(view0 != null) {
                ViewPropertyAnimator viewPropertyAnimator1 = view0.animate();
                arrayList1.add(d0.newHolder);
                viewPropertyAnimator1.translationX(0.0f).translationY(0.0f).setDuration(f0.getChangeDuration()).alpha(1.0f).setListener(new C(f0, d0, viewPropertyAnimator1, view0)).start();
            }
        }
        arrayList0.clear();
        f0.n.remove(arrayList0);
    }
}

