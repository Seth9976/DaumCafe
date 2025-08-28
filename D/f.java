package d;

import a2.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class f implements i {
    public final i a;

    public f(i i0) {
        this.a = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        a.d d1;
        if(d0 instanceof a.d) {
            d1 = (a.d)d0;
            int v = d1.b;
            if((v & 0x80000000) == 0) {
                d1 = new a.d(this, d0);
            }
            else {
                d1.b = v ^ 0x80000000;
            }
        }
        else {
            d1 = new a.d(this, d0);
        }
        Object object1 = d1.a;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(d1.b) {
            case 0: {
                r.throwOnFailure(object1);
                i i0 = this.a;
                if(object0 instanceof c) {
                    d1.b = 1;
                    if(i0.emit(object0, d1) == object2) {
                        return object2;
                    }
                }
                return L.INSTANCE;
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

