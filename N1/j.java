package n1;

import T7.a;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public abstract class j {
    public static final D0 createViewModel(J0 j00, d d0, c c0) {
        A.checkNotNullParameter(j00, "factory");
        A.checkNotNullParameter(d0, "modelClass");
        A.checkNotNullParameter(c0, "extras");
        try {
            return j00.create(d0, c0);
        }
        catch(AbstractMethodError unused_ex) {
            try {
                return j00.create(a.getJavaClass(d0), c0);
            }
            catch(AbstractMethodError unused_ex) {
                return j00.create(a.getJavaClass(d0));
            }
        }
    }
}

