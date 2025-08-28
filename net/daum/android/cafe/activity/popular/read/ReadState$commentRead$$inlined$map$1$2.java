package net.daum.android.cafe.activity.popular.read;

import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlin.text.M;
import kotlinx.coroutines.flow.i;

public final class ReadState.commentRead..inlined.map.1.2 implements i {
    public final i b;
    public final String c;

    public ReadState.commentRead..inlined.map.1.2(i i0, String s) {
        this.b = i0;
        this.c = s;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        boolean z;
        net.daum.android.cafe.activity.popular.read.ReadState.commentRead..inlined.map.1.2.1 readState$commentRead$$inlined$map$1$2$10;
        if(d0 instanceof net.daum.android.cafe.activity.popular.read.ReadState.commentRead..inlined.map.1.2.1) {
            readState$commentRead$$inlined$map$1$2$10 = (net.daum.android.cafe.activity.popular.read.ReadState.commentRead..inlined.map.1.2.1)d0;
            int v = readState$commentRead$$inlined$map$1$2$10.label;
            if((v & 0x80000000) == 0) {
                readState$commentRead$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        ReadState.commentRead..inlined.map.1.2.this = readState$commentRead$$inlined$map$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ReadState.commentRead..inlined.map.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                readState$commentRead$$inlined$map$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            readState$commentRead$$inlined$map$1$2$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    ReadState.commentRead..inlined.map.1.2.this = readState$commentRead$$inlined$map$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ReadState.commentRead..inlined.map.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = readState$commentRead$$inlined$map$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(readState$commentRead$$inlined$map$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                if(((String)object0) == null) {
                    z = true;
                }
                else {
                    Long long0 = M.toLongOrNull(this.c);
                    Long long1 = M.toLongOrNull(((String)object0));
                    z = (long0 == null ? 0L : ((long)long0)) > (long1 == null ? -1L : ((long)long1)) ? false : true;
                }
                readState$commentRead$$inlined$map$1$2$10.L$0 = null;
                readState$commentRead$$inlined$map$1$2$10.L$1 = null;
                readState$commentRead$$inlined$map$1$2$10.L$2 = null;
                readState$commentRead$$inlined$map$1$2$10.L$3 = null;
                readState$commentRead$$inlined$map$1$2$10.I$0 = 0;
                readState$commentRead$$inlined$map$1$2$10.label = 1;
                return this.b.emit(O7.a.boxBoolean(z), readState$commentRead$$inlined$map$1$2$10) == object2 ? object2 : L.INSTANCE;
            }
            case 1: {
                i i0 = (i)readState$commentRead$$inlined$map$1$2$10.L$3;
                net.daum.android.cafe.activity.popular.read.ReadState.commentRead..inlined.map.1.2.1 readState$commentRead$$inlined$map$1$2$11 = (net.daum.android.cafe.activity.popular.read.ReadState.commentRead..inlined.map.1.2.1)readState$commentRead$$inlined$map$1$2$10.L$1;
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

