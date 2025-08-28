package net.daum.android.cafe.v5.presentation.screen.otable.home;

import O7.d;
import U7.p;
import androidx.fragment.app.O;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.share.ShareType;
import net.daum.android.cafe.v5.presentation.model.OtableSimplified;
import td.j;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeFragment$observeViewModel$7", f = "OtableHomeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/OtableSimplified;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableHomeFragment.observeViewModel.7 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableHomeFragment.observeViewModel.7(OtableHomeFragment otableHomeFragment0, kotlin.coroutines.d d0) {
        OtableHomeFragment.this = otableHomeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableHomeFragment.observeViewModel.7(OtableHomeFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((OtableSimplified)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(OtableSimplified otableSimplified0, kotlin.coroutines.d d0) {
        return ((OtableHomeFragment.observeViewModel.7)this.create(otableSimplified0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        OtableSimplified otableSimplified0 = (OtableSimplified)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        O o0 = OtableHomeFragment.this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        new j(o0, otableSimplified0).selectPlatform(ShareType.KAKAO_LINK);
        return L.INSTANCE;
    }
}

