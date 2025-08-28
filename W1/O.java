package W1;

import X1.b;
import android.annotation.SuppressLint;
import androidx.lifecycle.S;
import androidx.lifecycle.V;
import u.a;

public abstract class o {
    @SuppressLint({"LambdaLast"})
    public static S dedupedMappedLiveDataFor(S s0, a a0, b b0) {
        Object object0 = new Object();
        S s1 = new V();
        ((V)s1).addSource(s0, new n(b0, object0, a0, ((V)s1)));
        return s1;
    }
}

