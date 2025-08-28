package net.daum.android.cafe.v5.presentation.screen.ocafe;

import O7.d;
import U7.p;
import androidx.fragment.app.A0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.profileguide.OcafeProfileGuideDialog;

@d(c = "net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeMainFragment$observeViewModel$2", f = "OcafeMainFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OcafeMainFragment.observeViewModel.2 extends SuspendLambda implements p {
    int label;

    public OcafeMainFragment.observeViewModel.2(OcafeMainFragment ocafeMainFragment0, kotlin.coroutines.d d0) {
        OcafeMainFragment.this = ocafeMainFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new OcafeMainFragment.observeViewModel.2(OcafeMainFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(L l0, kotlin.coroutines.d d0) {
        return ((OcafeMainFragment.observeViewModel.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        i i0 = new i(OcafeMainFragment.this);
        OcafeProfileGuideDialog ocafeProfileGuideDialog0 = OcafeProfileGuideDialog.Companion.create(i0);
        A0 a00 = OcafeMainFragment.this.getParentFragmentManager();
        A.checkNotNullExpressionValue(a00, "getParentFragmentManager(...)");
        ocafeProfileGuideDialog0.show(a00, OcafeProfileGuideDialog.Companion.getTAG());
        return L.INSTANCE;
    }
}

