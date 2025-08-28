package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostFragment$observeViewModel$1", f = "OtablePopularPostFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtablePopularPostFragment.observeViewModel.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public OtablePopularPostFragment.observeViewModel.1(OtablePopularPostFragment otablePopularPostFragment0, kotlin.coroutines.d d0) {
        OtablePopularPostFragment.this = otablePopularPostFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new OtablePopularPostFragment.observeViewModel.1(OtablePopularPostFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((ViewPagerEvent)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(ViewPagerEvent viewPagerEvent0, kotlin.coroutines.d d0) {
        return ((OtablePopularPostFragment.observeViewModel.1)this.create(viewPagerEvent0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        ViewPagerEvent viewPagerEvent0 = (ViewPagerEvent)this.L$0;
        if(this.label == 0) {
            r.throwOnFailure(object0);
            switch(f.$EnumSwitchMapping$0[viewPagerEvent0.ordinal()]) {
                case 1: {
                    OtablePopularPostFragment.this.refresh();
                    return L.INSTANCE;
                }
                case 2: {
                    OtablePopularPostFragment.access$getViewModel(OtablePopularPostFragment.this).withState(new e(OtablePopularPostFragment.this, 0));
                    return L.INSTANCE;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
    }

    private static final L invokeSuspend$lambda$0(OtablePopularPostFragment otablePopularPostFragment0, net.daum.android.cafe.v5.presentation.screen.otable.home.popular.p p0) {
        if(!otablePopularPostFragment0.scrollTop() || p0.isShowingErrorLayout()) {
            otablePopularPostFragment0.refresh();
        }
        return L.INSTANCE;
    }
}

