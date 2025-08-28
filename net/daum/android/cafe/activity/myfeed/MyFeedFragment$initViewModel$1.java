package net.daum.android.cafe.activity.myfeed;

import Ib.h0;
import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "net.daum.android.cafe.activity.myfeed.MyFeedFragment$initViewModel$1", f = "MyFeedFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class MyFeedFragment.initViewModel.1 extends SuspendLambda implements p {
    final h0 $binding;
    int I$0;
    int label;

    public MyFeedFragment.initViewModel.1(h0 h00, kotlin.coroutines.d d0) {
        this.$binding = h00;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new MyFeedFragment.initViewModel.1(this.$binding, d0);
        d1.I$0 = ((Number)object0).intValue();
        return d1;
    }

    public final Object invoke(int v, kotlin.coroutines.d d0) {
        return ((MyFeedFragment.initViewModel.1)this.create(v, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Number)object0).intValue(), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        int v = this.I$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(v != this.$binding.viewPager.getCurrentItem()) {
            this.$binding.viewPager.setCurrentItem(v, false);
        }
        return L.INSTANCE;
    }
}

