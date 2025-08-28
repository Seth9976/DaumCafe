package net.daum.android.cafe.activity.myfeed;

import Ib.h;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.myfeed.MyFeedActivity$initView$2", f = "MyFeedActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class MyFeedActivity.initView.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public MyFeedActivity.initView.2(MyFeedActivity myFeedActivity0, kotlin.coroutines.d d0) {
        MyFeedActivity.this = myFeedActivity0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new MyFeedActivity.initView.2(MyFeedActivity.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((net.daum.android.cafe.v5.domain.feature.d)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(net.daum.android.cafe.v5.domain.feature.d d0, kotlin.coroutines.d d1) {
        return ((MyFeedActivity.initView.2)this.create(d0, d1)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        net.daum.android.cafe.v5.domain.feature.d d0 = (net.daum.android.cafe.v5.domain.feature.d)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        h h0 = MyFeedActivity.access$getBinding$p(MyFeedActivity.this);
        if(h0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            h0 = null;
        }
        h0.mainTabBar.setState(d0);
        return L.INSTANCE;
    }
}

