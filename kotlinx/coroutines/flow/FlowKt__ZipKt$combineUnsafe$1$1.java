package kotlinx.coroutines.flow;

import O7.d;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineUnsafe$1$1", f = "Zip.kt", i = {}, l = {0x102, 0x102}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001A\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008A@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/i;", "", "it", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/flow/i;Lkotlin/Array;)V"}, k = 3, mv = {1, 9, 0})
public final class FlowKt__ZipKt.combineUnsafe.1.1 extends SuspendLambda implements q {
    final p $transform;
    private Object L$0;
    Object L$1;
    int label;

    public FlowKt__ZipKt.combineUnsafe.1.1(p p0, kotlin.coroutines.d d0) {
        this.$transform = p0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
        A.needClassReification();
        FlowKt__ZipKt.combineUnsafe.1.1 flowKt__ZipKt$combineUnsafe$1$10 = new FlowKt__ZipKt.combineUnsafe.1.1(this.$transform, d0);
        flowKt__ZipKt$combineUnsafe$1$10.L$0 = i0;
        flowKt__ZipKt$combineUnsafe$1$10.L$1 = arr_object;
        return flowKt__ZipKt$combineUnsafe$1$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        i i0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                i0 = (i)this.L$0;
                this.L$0 = i0;
                this.label = 1;
                object0 = this.$transform.invoke(((Object[])this.L$1), this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                i0 = (i)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        this.L$0 = null;
        this.label = 2;
        return i0.emit(object0, this) == object1 ? object1 : L.INSTANCE;
    }

    public final Object invokeSuspend$$forInline(Object object0) {
        ((i)this.L$0).emit(this.$transform.invoke(((Object[])this.L$1), this), this);
        return L.INSTANCE;
    }
}

