package net.daum.android.cafe.activity.popular.view;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@d(c = "net.daum.android.cafe.activity.popular.view.PopularMainFragment$observeViewModel$1", f = "PopularMainFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "tab", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularMainFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public PopularMainFragment.observeViewModel.1(PopularMainFragment popularMainFragment0, kotlin.coroutines.d d0) {
        PopularMainFragment.this = popularMainFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PopularMainFragment.observeViewModel.1(PopularMainFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((MainTab)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(MainTab mainTab0, kotlin.coroutines.d d0) {
        return ((PopularMainFragment.observeViewModel.1)this.create(mainTab0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        MainTab mainTab0 = (MainTab)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(mainTab0 == MainTab.POPULAR) {
            PopularMainFragment.access$scrollToTop(PopularMainFragment.this);
        }
        return L.INSTANCE;
    }
}

