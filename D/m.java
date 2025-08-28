package d;

import a.k;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.flow.i;

public final class m implements i {
    public final i a;

    public m(i i0) {
        this.a = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        k k0;
        if(d0 instanceof k) {
            k0 = (k)d0;
            int v = k0.b;
            if((v & 0x80000000) == 0) {
                k0 = new k(this, d0);
            }
            else {
                k0.b = v ^ 0x80000000;
            }
        }
        else {
            k0 = new k(this, d0);
        }
        Object object1 = k0.a;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(k0.b) {
            case 0: {
                r.throwOnFailure(object1);
                i i0 = this.a;
                if(object0 instanceof a2.a) {
                    k0.b = 1;
                    if(i0.emit(object0, k0) == object2) {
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

