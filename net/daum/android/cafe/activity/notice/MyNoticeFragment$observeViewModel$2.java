package net.daum.android.cafe.activity.notice;

import O7.d;
import U7.p;
import androidx.fragment.app.J;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import yd.e;

@d(c = "net.daum.android.cafe.activity.notice.MyNoticeFragment$observeViewModel$2", f = "MyNoticeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class MyNoticeFragment.observeViewModel.2 extends SuspendLambda implements p {
    int label;

    public MyNoticeFragment.observeViewModel.2(MyNoticeFragment myNoticeFragment0, kotlin.coroutines.d d0) {
        MyNoticeFragment.this = myNoticeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new MyNoticeFragment.observeViewModel.2(MyNoticeFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(L l0, kotlin.coroutines.d d0) {
        return ((MyNoticeFragment.observeViewModel.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        int v = MyNoticeFragment.access$getBinding(MyNoticeFragment.this).vpMyNotice.getCurrentItem();
        J j0 = MyNoticeFragment.access$getFragmentByTagInPagerAdapter(MyNoticeFragment.this, v);
        if(j0 instanceof e) {
            ((e)j0).scrollTop();
        }
        return L.INSTANCE;
    }
}

