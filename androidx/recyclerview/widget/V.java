package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

public final class v implements Runnable {
    public final ArrayList b;
    public final F c;

    public v(F f0, ArrayList arrayList0) {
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
            z1 z10 = ((E)object0).holder;
            int v = ((E)object0).fromX;
            int v1 = ((E)object0).fromY;
            int v2 = ((E)object0).toX;
            int v3 = ((E)object0).toY;
            f0.getClass();
            View view0 = z10.itemView;
            int v4 = v2 - v;
            int v5 = v3 - v1;
            if(v4 != 0) {
                view0.animate().translationX(0.0f);
            }
            if(v5 != 0) {
                view0.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimator0 = view0.animate();
            f0.p.add(z10);
            viewPropertyAnimator0.setDuration(f0.getMoveDuration()).setListener(new A(f0, z10, v4, view0, v5, viewPropertyAnimator0)).start();
        }
        arrayList0.clear();
        f0.m.remove(arrayList0);
    }
}

