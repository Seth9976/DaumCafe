package net.daum.android.cafe.activity.notice;

import Ib.k0;
import O7.d;
import U7.p;
import androidx.fragment.app.J;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.model.push.PushType;

@d(c = "net.daum.android.cafe.activity.notice.MyNoticeFragment$observeViewModel$1", f = "MyNoticeFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "notiData", "Lnet/daum/android/cafe/model/push/NotiData;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class MyNoticeFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public MyNoticeFragment.observeViewModel.1(MyNoticeFragment myNoticeFragment0, kotlin.coroutines.d d0) {
        MyNoticeFragment.this = myNoticeFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new MyNoticeFragment.observeViewModel.1(MyNoticeFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((NotiData)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(NotiData notiData0, kotlin.coroutines.d d0) {
        return ((MyNoticeFragment.observeViewModel.1)this.create(notiData0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        NotiData notiData0 = (NotiData)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        PushType pushType0 = notiData0.type();
        if(!pushType0.isMyNoticeGroup()) {
            return L.INSTANCE;
        }
        MyNoticeTab myNoticeTab0 = MyNoticeFragment.Companion.getSelectedTab(pushType0);
        if(MyNoticeFragment.access$isEditMode(MyNoticeFragment.this)) {
            return L.INSTANCE;
        }
        if(MyNoticeFragment.access$getBinding(MyNoticeFragment.this).vpMyNotice.getCurrentItem() == myNoticeTab0.getTabIndex()) {
            k0 k00 = MyNoticeFragment.access$getBinding(MyNoticeFragment.this);
            w w0 = new w(MyNoticeFragment.this, myNoticeTab0, 0);
            k00.vpMyNotice.post(w0);
            return L.INSTANCE;
        }
        k0 k01 = MyNoticeFragment.access$getBinding(MyNoticeFragment.this);
        w w1 = new w(MyNoticeFragment.this, myNoticeTab0, 1);
        k01.vpMyNotice.post(w1);
        return L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$0(MyNoticeFragment myNoticeFragment0, MyNoticeTab myNoticeTab0) {
        h0 h00 = MyNoticeFragment.access$getCurrentMyNotiFragmentListener(myNoticeFragment0);
        if(h00 != null) {
            h00.forceLoading(true, myNoticeTab0);
        }
    }

    private static final void invokeSuspend$lambda$1(MyNoticeFragment myNoticeFragment0, MyNoticeTab myNoticeTab0) {
        J j0 = MyNoticeFragment.access$getFragmentByTagInPagerAdapter(myNoticeFragment0, myNoticeTab0.getTabIndex());
        h0 h00 = j0 instanceof h0 ? ((h0)j0) : null;
        if(h00 != null) {
            h00.forceLoading(true, myNoticeTab0);
        }
    }
}

