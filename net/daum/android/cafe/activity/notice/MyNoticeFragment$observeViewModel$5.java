package net.daum.android.cafe.activity.notice;

import Ib.k0;
import O7.d;
import U7.p;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.extension.d0;

@d(c = "net.daum.android.cafe.activity.notice.MyNoticeFragment$observeViewModel$5", f = "MyNoticeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/notice/ObtainMotionEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class MyNoticeFragment.observeViewModel.5 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public MyNoticeFragment.observeViewModel.5(MyNoticeFragment myNoticeFragment0, kotlin.coroutines.d d0) {
        MyNoticeFragment.this = myNoticeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new MyNoticeFragment.observeViewModel.5(MyNoticeFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((g0)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(g0 g00, kotlin.coroutines.d d0) {
        return ((MyNoticeFragment.observeViewModel.5)this.create(g00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        g0 g00 = (g0)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        k0 k00 = MyNoticeFragment.access$getBinding(MyNoticeFragment.this);
        A.checkNotNullExpressionValue(k00.vpMyNotice, "vpMyNotice");
        RecyclerView recyclerView0 = d0.getRecyclerView(k00.vpMyNotice);
        MyNoticeFragment.access$obtainTouchEvent(MyNoticeFragment.this, g00, recyclerView0);
        return L.INSTANCE;
    }
}

