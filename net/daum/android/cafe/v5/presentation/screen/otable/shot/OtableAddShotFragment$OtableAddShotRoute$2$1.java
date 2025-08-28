package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import O7.d;
import U7.p;
import androidx.compose.runtime.a2;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import sd.a;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotFragment$OtableAddShotRoute$2$1", f = "OtableAddShotFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableAddShotFragment.OtableAddShotRoute.2.1 extends SuspendLambda implements p {
    final a2 $isErrorTypeNone$delegate;
    final a $searchState;
    int label;

    public OtableAddShotFragment.OtableAddShotRoute.2.1(a a0, a2 a20, kotlin.coroutines.d d0) {
        this.$searchState = a0;
        this.$isErrorTypeNone$delegate = a20;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableAddShotFragment.OtableAddShotRoute.2.1(this.$searchState, this.$isErrorTypeNone$delegate, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((OtableAddShotFragment.OtableAddShotRoute.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(OtableAddShotFragment.access$OtableAddShotRoute$lambda$9(this.$isErrorTypeNone$delegate)) {
            this.$searchState.clearFocus("");
        }
        return L.INSTANCE;
    }
}

