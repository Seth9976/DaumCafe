package net.daum.android.cafe.activity.notice;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.notice.MyNoticeFragment$observeViewModel$3", f = "MyNoticeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/activity/notice/MyNoticeState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class MyNoticeFragment.observeViewModel.3 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public MyNoticeFragment.observeViewModel.3(MyNoticeFragment myNoticeFragment0, kotlin.coroutines.d d0) {
        MyNoticeFragment.this = myNoticeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new MyNoticeFragment.observeViewModel.3(MyNoticeFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((B)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(B b0, kotlin.coroutines.d d0) {
        return ((MyNoticeFragment.observeViewModel.3)this.create(b0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        B b0 = (B)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        MyNoticeFragment.this.getMainTabBarController().setTabBarVisible(!b0.isEditMode());
        return L.INSTANCE;
    }
}

