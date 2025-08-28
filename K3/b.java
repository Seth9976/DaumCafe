package k3;

import Bd.g;
import androidx.glance.session.m;

public abstract class b {
    public static Object retry(int v, Object object0, a a0, c c0) {
        Object object1;
        if(v < 1) {
            return ((g)a0).apply(object0);
        }
        do {
            object1 = ((g)a0).apply(object0);
            object0 = ((m)c0).shouldRetry(object0, object1);
            if(object0 == null) {
                break;
            }
            --v;
        }
        while(v >= 1);
        return object1;
    }
}

