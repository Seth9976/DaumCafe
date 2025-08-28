package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import O7.d;
import U7.p;
import Yb.g;
import android.content.Context;
import androidx.fragment.app.O;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.webbrowser.a;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.s;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.t;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.u;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment$initView$3", f = "OcafeSearchShotFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/result/SearchShotResultUiEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeSearchShotFragment.initView.3 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OcafeSearchShotFragment.initView.3(OcafeSearchShotFragment ocafeSearchShotFragment0, kotlin.coroutines.d d0) {
        OcafeSearchShotFragment.this = ocafeSearchShotFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OcafeSearchShotFragment.initView.3(OcafeSearchShotFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((u)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(u u0, kotlin.coroutines.d d0) {
        return ((OcafeSearchShotFragment.initView.3)this.create(u0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        u u0 = (u)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(A.areEqual(u0, s.INSTANCE)) {
            O o0 = OcafeSearchShotFragment.this.getActivity();
            h h0 = new h(OcafeSearchShotFragment.this, 2);
            LoginFacade.startLogin$default(LoginFacade.INSTANCE, o0, h0, null, 4, null);
            return L.INSTANCE;
        }
        if(!A.areEqual(u0, t.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        Context context0 = OcafeSearchShotFragment.this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        OcafeSearchShotFragment.access$getRealNameCheckResultLauncher$p(OcafeSearchShotFragment.this).launch(a.newIntent(context0));
        return L.INSTANCE;
    }

    private static final L invokeSuspend$lambda$0(OcafeSearchShotFragment ocafeSearchShotFragment0, g g0) {
        OcafeSearchShotFragment.access$getViewModel(ocafeSearchShotFragment0).refresh();
        return L.INSTANCE;
    }
}

