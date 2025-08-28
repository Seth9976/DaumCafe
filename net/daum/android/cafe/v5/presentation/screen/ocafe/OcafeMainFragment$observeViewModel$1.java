package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import U7.p;
import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.screen.drawer.C;
import net.daum.android.cafe.v5.presentation.screen.drawer.D;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeMainFragment$observeViewModel$1", f = "OcafeMainFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerUiEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeMainFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeMainFragment.observeViewModel.1(OcafeMainFragment ocafeMainFragment0, kotlin.coroutines.d d0) {
        OcafeMainFragment.this = ocafeMainFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeMainFragment.observeViewModel.1(OcafeMainFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((D)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(D d0, kotlin.coroutines.d d1) {
        return ((OcafeMainFragment.observeViewModel.1)this.create(d0, d1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        D d0 = (D)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(d0 instanceof C) {
            Context context0 = OcafeMainFragment.this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            long v = ((C)d0).getTableId();
            Intent intent0 = OtableActivity.Companion.newIntentForHome(context0, v);
            OcafeMainFragment.this.startActivity(intent0);
        }
        return L.INSTANCE;
    }
}

