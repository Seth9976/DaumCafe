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
import kotlinx.coroutines.flow.internal.CombineKt;

@d(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransformUnsafe$1", f = "Zip.kt", i = {}, l = {0x10D}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lkotlinx/coroutines/flow/i;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {1, 9, 0})
public final class FlowKt__ZipKt.combineTransformUnsafe.1 extends SuspendLambda implements p {
    final h[] $flows;
    final q $transform;
    private Object L$0;
    int label;

    public FlowKt__ZipKt.combineTransformUnsafe.1(h[] arr_h, q q0, kotlin.coroutines.d d0) {
        this.$flows = arr_h;
        this.$transform = q0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new FlowKt__ZipKt.combineTransformUnsafe.1(this.$flows, this.$transform, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((i)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(i i0, kotlin.coroutines.d d0) {
        return ((FlowKt__ZipKt.combineTransformUnsafe.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = (i)this.L$0;
                A.needClassReification();
                kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransformUnsafe.1.1 flowKt__ZipKt$combineTransformUnsafe$1$10 = new q(null) {
                    final q $transform;
                    private Object L$0;
                    Object L$1;
                    int label;

                    {
                        this.$transform = q0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((i)object0), ((Object[])object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(i i0, Object[] arr_object, kotlin.coroutines.d d0) {
                        A.needClassReification();
                        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransformUnsafe.1.1 flowKt__ZipKt$combineTransformUnsafe$1$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransformUnsafe.1.1(this.$transform, d0);
                        flowKt__ZipKt$combineTransformUnsafe$1$10.L$0 = i0;
                        flowKt__ZipKt$combineTransformUnsafe$1$10.L$1 = arr_object;
                        return flowKt__ZipKt$combineTransformUnsafe$1$10.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                i i0 = (i)this.L$0;
                                this.L$0 = null;
                                this.label = 1;
                                return this.$transform.invoke(i0, ((Object[])this.L$1), this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }

                    public final Object invokeSuspend$$forInline(Object object0) {
                        this.$transform.invoke(((i)this.L$0), ((Object[])this.L$1), this);
                        return L.INSTANCE;
                    }
                };
                this.label = 1;
                return CombineKt.combineInternal(i0, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineTransformUnsafe$1$10, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public final Object invokeSuspend$$forInline(Object object0) {
        i i0 = (i)this.L$0;
        A.needClassReification();
        kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransformUnsafe.1.1 flowKt__ZipKt$combineTransformUnsafe$1$10 = new kotlinx.coroutines.flow.FlowKt__ZipKt.combineTransformUnsafe.1.1(this.$transform, null);
        CombineKt.combineInternal(i0, this.$flows, FlowKt__ZipKt.access$nullArrayFactory(), flowKt__ZipKt$combineTransformUnsafe$1$10, this);
        return L.INSTANCE;
    }
}

