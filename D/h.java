package d;

import a.g;
import a2.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class h implements i {
    public final i a;

    public h(i i0) {
        this.a = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        g g0;
        if(d0 instanceof g) {
            g0 = (g)d0;
            int v = g0.b;
            if((v & 0x80000000) == 0) {
                g0 = new g(this, d0);
            }
            else {
                g0.b = v ^ 0x80000000;
            }
        }
        else {
            g0 = new g(this, d0);
        }
        Object object1 = g0.a;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(g0.b) {
            case 0: {
                r.throwOnFailure(object1);
                g0.b = 1;
                return this.a.emit(((c)object0).a, g0) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

