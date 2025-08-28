package n1;

import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.M0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import o1.g;
import o1.h;

public final class i {
    public final O0 a;
    public final J0 b;
    public final c c;

    public i(O0 o00, J0 j00, c c0) {
        A.checkNotNullParameter(o00, "store");
        A.checkNotNullParameter(j00, "factory");
        A.checkNotNullParameter(c0, "extras");
        super();
        this.a = o00;
        this.b = j00;
        this.c = c0;
    }

    public i(P0 p00, J0 j00, c c0) {
        A.checkNotNullParameter(p00, "owner");
        A.checkNotNullParameter(j00, "factory");
        A.checkNotNullParameter(c0, "extras");
        this(p00.getViewModelStore(), j00, c0);
    }

    public final D0 getViewModel$lifecycle_viewmodel_release(d d0, String s) {
        A.checkNotNullParameter(d0, "modelClass");
        A.checkNotNullParameter(s, "key");
        O0 o00 = this.a;
        D0 d00 = o00.get(s);
        boolean z = d0.isInstance(d00);
        J0 j00 = this.b;
        if(z) {
            if(j00 instanceof M0) {
                A.checkNotNull(d00);
                ((M0)j00).onRequery(d00);
            }
            A.checkNotNull(d00, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return d00;
        }
        f f0 = new f(this.c);
        f0.set(g.INSTANCE, s);
        D0 d01 = j.createViewModel(j00, d0, f0);
        o00.put(s, d01);
        return d01;
    }

    public static D0 getViewModel$lifecycle_viewmodel_release$default(i i0, d d0, String s, int v, Object object0) {
        if((v & 2) != 0) {
            s = h.INSTANCE.getDefaultKey$lifecycle_viewmodel_release(d0);
        }
        return i0.getViewModel$lifecycle_viewmodel_release(d0, s);
    }
}

