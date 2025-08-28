package d;

import a.h0;
import a2.b;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public final class i implements kotlinx.coroutines.flow.i {
    public final kotlinx.coroutines.flow.i a;

    public i(kotlinx.coroutines.flow.i i0) {
        this.a = i0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        h0 h00;
        if(d0 instanceof h0) {
            h00 = (h0)d0;
            int v = h00.b;
            if((v & 0x80000000) == 0) {
                h00 = new h0(this, d0);
            }
            else {
                h00.b = v ^ 0x80000000;
            }
        }
        else {
            h00 = new h0(this, d0);
        }
        Object object1 = h00.a;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(h00.b) {
            case 0: {
                r.throwOnFailure(object1);
                h00.b = 1;
                return this.a.emit(((b)object0).o, h00) == object2 ? object2 : L.INSTANCE;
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

