package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import Oc.f;
import Oc.g;
import U7.p;
import androidx.fragment.app.O;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment$observeViewModel$7", f = "OtableCommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/report/OcafeReportData;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsFragment.observeViewModel.7 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtableCommentsFragment.observeViewModel.7(OtableCommentsFragment otableCommentsFragment0, kotlin.coroutines.d d0) {
        OtableCommentsFragment.this = otableCommentsFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableCommentsFragment.observeViewModel.7(OtableCommentsFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(f f0, kotlin.coroutines.d d0) {
        return ((OtableCommentsFragment.observeViewModel.7)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((f)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        f f0 = (f)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        O o0 = OtableCommentsFragment.this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        g.INSTANCE.openReportPage(o0, f0);
        return L.INSTANCE;
    }
}

