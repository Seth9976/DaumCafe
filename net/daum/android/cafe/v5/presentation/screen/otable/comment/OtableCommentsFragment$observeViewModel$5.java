package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment$observeViewModel$5", f = "OtableCommentsFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "delayMillis", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableCommentsFragment.observeViewModel.5 extends SuspendLambda implements p {
    long J$0;
    int label;

    public OtableCommentsFragment.observeViewModel.5(OtableCommentsFragment otableCommentsFragment0, kotlin.coroutines.d d0) {
        OtableCommentsFragment.this = otableCommentsFragment0;
        super(2, d0);
    }

    public static void a(OtableCommentsFragment otableCommentsFragment0) {
        OtableCommentsFragment.observeViewModel.5.invokeSuspend$lambda$0(otableCommentsFragment0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtableCommentsFragment.observeViewModel.5(OtableCommentsFragment.this, d0);
        d1.J$0 = ((Number)object0).longValue();
        return d1;
    }

    public final Object invoke(long v, kotlin.coroutines.d d0) {
        return ((OtableCommentsFragment.observeViewModel.5)this.create(v, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).longValue(), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        long v = this.J$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        OtableCommentsFragment.this.getHandler().postDelayed(new net.daum.android.cafe.v5.presentation.screen.otable.comment.L(OtableCommentsFragment.this, 1), v);
        return L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$0(OtableCommentsFragment otableCommentsFragment0) {
        otableCommentsFragment0.p(0L, 0, true);
    }
}

