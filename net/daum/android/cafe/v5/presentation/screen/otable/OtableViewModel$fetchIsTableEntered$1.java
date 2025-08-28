package net.daum.android.cafe.v5.presentation.screen.otable;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.v5.presentation.screen.otable.enter.g;
import net.daum.android.cafe.v5.presentation.screen.otable.enter.h;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel$fetchIsTableEntered$1", f = "OtableViewModel.kt", i = {}, l = {0x85}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableViewModel.fetchIsTableEntered.1 extends SuspendLambda implements p {
    final h $this_fetchIsTableEntered;
    int label;

    public OtableViewModel.fetchIsTableEntered.1(OtableViewModel otableViewModel0, h h0, kotlin.coroutines.d d0) {
        OtableViewModel.this = otableViewModel0;
        this.$this_fetchIsTableEntered = h0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableViewModel.fetchIsTableEntered.1(OtableViewModel.this, this.$this_fetchIsTableEntered, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableViewModel.fetchIsTableEntered.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                kotlinx.coroutines.flow.h h0 = OtableViewModel.access$getGetIsTableEnteredUseCase$p(OtableViewModel.this).invoke(LoginFacade.INSTANCE.getUserId(), this.$this_fetchIsTableEntered.getTableId());
                this.label = 1;
                object0 = j.first(h0, this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        h h1 = this.$this_fetchIsTableEntered;
        OtableViewModel otableViewModel0 = OtableViewModel.this;
        g g0 = ((Boolean)object0).booleanValue() ? new net.daum.android.cafe.v5.presentation.screen.otable.enter.a(h1.getOtableHome()) : h1.toAction();
        otableViewModel0.tryEmit(otableViewModel0.getOtableEnterEvent(), g0);
        return L.INSTANCE;
    }
}

