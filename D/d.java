package d;

import a.c0;
import a2.b;
import kotlin.L;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlin.t;
import kotlinx.coroutines.flow.i;

public final class d implements i {
    public final i a;

    public d(i i0) {
        this.a = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, kotlin.coroutines.d d0) {
        c0 c00;
        if(d0 instanceof c0) {
            c00 = (c0)d0;
            int v = c00.b;
            if((v & 0x80000000) == 0) {
                c00 = new c0(this, d0);
            }
            else {
                c00.b = v ^ 0x80000000;
            }
        }
        else {
            c00 = new c0(this, d0);
        }
        Object object1 = c00.a;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(c00.b) {
            case 0: {
                r.throwOnFailure(object1);
                Pair pair0 = t.to(((b)object0).o, ((b)object0).a);
                c00.b = 1;
                return this.a.emit(pair0, c00) == object2 ? object2 : L.INSTANCE;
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

