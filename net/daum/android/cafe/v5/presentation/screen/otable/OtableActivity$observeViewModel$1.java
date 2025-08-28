package net.daum.android.cafe.v5.presentation.screen.otable;

import O7.d;
import U7.p;
import androidx.navigation.NavController;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.extension.K;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity$observeViewModel$1", f = "OtableActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableActivity.observeViewModel.1 extends SuspendLambda implements p {
    int label;

    public OtableActivity.observeViewModel.1(OtableActivity otableActivity0, kotlin.coroutines.d d0) {
        OtableActivity.this = otableActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OtableActivity.observeViewModel.1(OtableActivity.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(L l0, kotlin.coroutines.d d0) {
        return ((OtableActivity.observeViewModel.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        NavController navController0 = OtableActivity.access$getNavController(OtableActivity.this);
        if(navController0 != null) {
            K.navigateSafely$default(navController0, T0.ocafeProfileSelectFragment, null, null, 6, null);
        }
        return L.INSTANCE;
    }
}

