package net.daum.android.cafe.activity.popular.view;

import O7.d;
import U7.a;
import U7.p;
import android.view.View;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.activity.popular.view.PopularMainFragment$observeViewModel$2", f = "PopularMainFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lnet/daum/android/cafe/activity/popular/view/PopularUiState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class PopularMainFragment.observeViewModel.2 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public PopularMainFragment.observeViewModel.2(PopularMainFragment popularMainFragment0, kotlin.coroutines.d d0) {
        PopularMainFragment.this = popularMainFragment0;
        super(2, d0);
    }

    public static void a(L l0, PopularMainFragment popularMainFragment0, View view0) {
        PopularMainFragment.observeViewModel.2.invokeSuspend$lambda$0(l0, popularMainFragment0, view0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new PopularMainFragment.observeViewModel.2(PopularMainFragment.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(L l0, kotlin.coroutines.d d0) {
        return ((PopularMainFragment.observeViewModel.2)this.create(l0, d0)).invokeSuspend(kotlin.L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        L l0 = (L)this.L$0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(l0 instanceof K) {
            PopularMainFragment.access$checkIntent(PopularMainFragment.this);
            PopularMainFragment.this.hideErrorLayout();
            PopularMainFragment.access$showGuideLayout(PopularMainFragment.this);
            PopularMainFragment.access$getViewModel(PopularMainFragment.this).initUiState();
            return kotlin.L.INSTANCE;
        }
        if(l0 instanceof H) {
            ErrorLayoutType errorLayoutType0 = ExceptionCode.getExceptionCode(((H)l0).getException()).getErrorLayoutType();
            A.checkNotNullExpressionValue(errorLayoutType0, "getErrorLayoutType(...)");
            net.daum.android.cafe.activity.popular.view.A a0 = new net.daum.android.cafe.activity.popular.view.A(l0, PopularMainFragment.this);
            PopularMainFragment.this.showErrorLayout(errorLayoutType0, a0);
            if(ExceptionCode.getExceptionCode(((H)l0).getException()) == ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR) {
                Throwable throwable0 = ((H)l0).getException();
                PopularMainFragment.access$sendNetworkDebugInfo(PopularMainFragment.this, throwable0);
            }
        }
        return kotlin.L.INSTANCE;
    }

    private static final void invokeSuspend$lambda$0(L l0, PopularMainFragment popularMainFragment0, View view0) {
        a a0 = ((H)l0).getRetry();
        PopularMainFragment.access$getViewModel(popularMainFragment0).initUiState();
        a0.invoke();
    }
}

