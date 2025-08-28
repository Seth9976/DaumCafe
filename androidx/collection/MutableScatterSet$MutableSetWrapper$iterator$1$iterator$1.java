package androidx.collection;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.r;
import kotlin.sequences.v;

@d(c = "androidx.collection.MutableScatterSet$MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1057}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlin/sequences/v;", "Lkotlin/L;", "<anonymous>", "(Lkotlin/sequences/v;)V"}, k = 3, mv = {1, 8, 0})
final class MutableScatterSet.MutableSetWrapper.iterator.1.iterator.1 extends RestrictedSuspendLambda implements p {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    long J$0;
    private Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public MutableScatterSet.MutableSetWrapper.iterator.1.iterator.1(o0 o00, m0 m00, kotlin.coroutines.d d0) {
        o0.this = o00;
        m0.this = m00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new MutableScatterSet.MutableSetWrapper.iterator.1.iterator.1(o0.this, m0.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((v)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(v v0, kotlin.coroutines.d d0) {
        return ((MutableScatterSet.MutableSetWrapper.iterator.1.iterator.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        int v2;
        int v1;
        long[] arr_v;
        m0 m00;
        o0 o00;
        v v0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                v0 = (v)this.L$0;
                o00 = o0.this;
                m00 = m0.this;
                arr_v = o00.metadata;
                v1 = arr_v.length - 2;
                if(v1 >= 0) {
                    v2 = 0;
                    goto label_49;
                }
                break;
            }
            case 1: {
                int v3 = this.I$3;
                int v4 = this.I$2;
                long v5 = this.J$0;
                int v6 = this.I$1;
                int v7 = this.I$0;
                long[] arr_v1 = (long[])this.L$3;
                o0 o01 = (o0)this.L$2;
                m0 m01 = (m0)this.L$1;
                v v8 = (v)this.L$0;
                r.throwOnFailure(object0);
            alab1:
                while(true) {
                    while(true) {
                        v5 >>= 8;
                        ++v3;
                    label_24:
                        if(v3 >= v4) {
                            break alab1;
                        }
                        if((0xFFL & v5) >= 0x80L) {
                            break;
                        }
                        int v9 = (v6 << 3) + v3;
                        m01.setCurrent(v9);
                        this.L$0 = v8;
                        this.L$1 = m01;
                        this.L$2 = o01;
                        this.L$3 = arr_v1;
                        this.I$0 = v7;
                        this.I$1 = v6;
                        this.J$0 = v5;
                        this.I$2 = v4;
                        this.I$3 = v3;
                        this.label = 1;
                        if(v8.yield(o01.elements[v9], this) != object1) {
                            break;
                        }
                        return object1;
                    }
                }
                if(v4 == 8) {
                    arr_v = arr_v1;
                    o00 = o01;
                    m00 = m01;
                    v0 = v8;
                    v2 = v6;
                    v1 = v7;
                    while(true) {
                        if(v2 == v1) {
                            break;
                        }
                        ++v2;
                    label_49:
                        long v10 = arr_v[v2];
                        if((~v10 << 7 & v10 & 0x8080808080808080L) == 0x8080808080808080L) {
                            continue;
                        }
                        v8 = v0;
                        v3 = 0;
                        o01 = o00;
                        arr_v1 = arr_v;
                        v4 = 8 - (~(v2 - v1) >>> 0x1F);
                        m01 = m00;
                        v5 = v10;
                        v7 = v1;
                        v6 = v2;
                        goto label_24;
                    }
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

