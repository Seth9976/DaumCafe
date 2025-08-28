package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import O7.d;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;

@d(c = "net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.ImageGridArticleFragment$initObserve$1", f = "ImageGridArticleFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class ImageGridArticleFragment.initObserve.1 extends SuspendLambda implements p {
    int label;

    public ImageGridArticleFragment.initObserve.1(ImageGridArticleFragment imageGridArticleFragment0, kotlin.coroutines.d d0) {
        ImageGridArticleFragment.this = imageGridArticleFragment0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new ImageGridArticleFragment.initObserve.1(ImageGridArticleFragment.this, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((ViewPagerEvent)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(ViewPagerEvent viewPagerEvent0, kotlin.coroutines.d d0) {
        return ((ImageGridArticleFragment.initObserve.1)this.create(viewPagerEvent0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(!ImageGridArticleFragment.this.scrollTop()) {
            ImageGridArticleFragment.this.refresh();
        }
        return L.INSTANCE;
    }
}

