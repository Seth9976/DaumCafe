package coil.intercept;

import O7.d;
import U7.p;
import coil.c;
import coil.fetch.v;
import coil.h;
import coil.request.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "coil.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", i = {}, l = {0x7F}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lcoil/intercept/b;", "<anonymous>", "(Lkotlinx/coroutines/V;)Lcoil/intercept/b;"}, k = 3, mv = {1, 9, 0})
final class EngineInterceptor.execute.executeResult.1 extends SuspendLambda implements p {
    final Ref.ObjectRef $components;
    final h $eventListener;
    final Ref.ObjectRef $fetchResult;
    final Object $mappedData;
    final Ref.ObjectRef $options;
    final l $request;
    int label;

    public EngineInterceptor.execute.executeResult.1(EngineInterceptor engineInterceptor0, Ref.ObjectRef ref$ObjectRef0, Ref.ObjectRef ref$ObjectRef1, l l0, Object object0, Ref.ObjectRef ref$ObjectRef2, h h0, kotlin.coroutines.d d0) {
        EngineInterceptor.this = engineInterceptor0;
        this.$fetchResult = ref$ObjectRef0;
        this.$components = ref$ObjectRef1;
        this.$request = l0;
        this.$mappedData = object0;
        this.$options = ref$ObjectRef2;
        this.$eventListener = h0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new EngineInterceptor.execute.executeResult.1(EngineInterceptor.this, this.$fetchResult, this.$components, this.$request, this.$mappedData, this.$options, this.$eventListener, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((EngineInterceptor.execute.executeResult.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                this.label = 1;
                object0 = EngineInterceptor.access$decode(EngineInterceptor.this, ((v)this.$fetchResult.element), ((c)this.$components.element), this.$request, this.$mappedData, ((coil.request.p)this.$options.element), this.$eventListener, this);
                return object0 == object1 ? object1 : object0;
            }
            case 1: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

