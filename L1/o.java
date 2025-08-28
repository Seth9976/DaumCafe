package L1;

import android.view.View;
import java.util.Comparator;

public final class o implements Comparator {
    public int compare(View view0, View view1) {
        h h0 = (h)view0.getLayoutParams();
        h h1 = (h)view1.getLayoutParams();
        boolean z = h0.isDecor;
        if(z != h1.isDecor) {
            return z ? 1 : -1;
        }
        return h0.c - h1.c;
    }

    @Override
    public int compare(Object object0, Object object1) {
        return this.compare(((View)object0), ((View)object1));
    }
}

