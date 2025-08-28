package net.daum.mf.login.util;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.mf.login.data.login.DaumLoginRepository;
import net.daum.mf.login.model.DaumLoginWebCallback.GlueType;
import net.daum.mf.login.model.DaumLoginWebCallback;

@d(c = "net.daum.mf.login.util.DaumLoginInternalWebViewUtils$overrideGlue$1$1", f = "DaumLoginInternalWebViewUtils.kt", i = {}, l = {0xAB}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
final class DaumLoginInternalWebViewUtils.overrideGlue.1.1 extends SuspendLambda implements p {
    final DaumLoginWebCallback $callback;
    final l $result;
    Object L$0;
    Object L$1;
    int label;

    public DaumLoginInternalWebViewUtils.overrideGlue.1.1(DaumLoginWebCallback daumLoginWebCallback0, l l0, kotlin.coroutines.d d0) {
        this.$callback = daumLoginWebCallback0;
        this.$result = l0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new DaumLoginInternalWebViewUtils.overrideGlue.1.1(this.$callback, this.$result, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((DaumLoginInternalWebViewUtils.overrideGlue.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object3;
        GlueType daumLoginWebCallback$GlueType1;
        DaumLoginWebCallback daumLoginWebCallback0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                daumLoginWebCallback0 = this.$callback;
                GlueType daumLoginWebCallback$GlueType0 = GlueType.MAIL_CREATION;
                this.L$0 = daumLoginWebCallback0;
                this.L$1 = daumLoginWebCallback$GlueType0;
                this.label = 1;
                Object object2 = DaumLoginRepository.INSTANCE.updateDaumId-gIAlu-s(this.$result.getDaumId(), this);
                if(object2 == object1) {
                    return object1;
                }
                daumLoginWebCallback$GlueType1 = daumLoginWebCallback$GlueType0;
                object3 = object2;
                break;
            }
            case 1: {
                daumLoginWebCallback$GlueType1 = (GlueType)this.L$1;
                daumLoginWebCallback0 = (DaumLoginWebCallback)this.L$0;
                r.throwOnFailure(object0);
                object3 = ((Result)object0).unbox-impl();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        daumLoginWebCallback0.onGlueResult(daumLoginWebCallback$GlueType1, Result.isSuccess-impl(object3));
        return L.INSTANCE;
    }
}

