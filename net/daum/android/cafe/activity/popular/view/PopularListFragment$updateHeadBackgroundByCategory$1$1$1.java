package net.daum.android.cafe.activity.popular.view;

import O7.d;
import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import net.daum.android.cafe.S0;

@d(c = "net.daum.android.cafe.activity.popular.view.PopularListFragment$updateHeadBackgroundByCategory$1$1$1", f = "PopularListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularListFragment.updateHeadBackgroundByCategory.1.1.1 extends SuspendLambda implements l {
    int label;

    public PopularListFragment.updateHeadBackgroundByCategory.1.1.1(PopularListFragment popularListFragment0, kotlin.coroutines.d d0) {
        PopularListFragment.this = popularListFragment0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        return new PopularListFragment.updateHeadBackgroundByCategory.1.1.1(PopularListFragment.this, d0);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((kotlin.coroutines.d)object0));
    }

    public final Object invoke(kotlin.coroutines.d d0) {
        return ((PopularListFragment.updateHeadBackgroundByCategory.1.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        PopularListFragment.access$getBinding(PopularListFragment.this).fragmentPopularAppbarBgAfter.setImageResource(S0.popular_top_loading);
        return L.INSTANCE;
    }
}

