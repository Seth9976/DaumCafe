package net.daum.android.cafe.activity.popular.view;

import Ib.L0;
import Q4.i;
import U7.l;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.activity.CafeBaseFragment;
import q0.f;

public final class PopularListFragment.setHeaderOffsetEvent.1 implements i {
    public final PopularListFragment a;

    public PopularListFragment.setHeaderOffsetEvent.1(PopularListFragment popularListFragment0) {
        super();
        this.a = popularListFragment0;
    }

    public static void a(View view0, float f) {
        if(f <= 0.0f) {
            view0.setVisibility(8);
            return;
        }
        view0.setVisibility(0);
    }

    public static final void access$optionalAnimation(PopularListFragment.setHeaderOffsetEvent.1 popularListFragment$setHeaderOffsetEvent$10, AppBarLayout appBarLayout0, int v, float f) {
        PopularListFragment popularListFragment0 = popularListFragment$setHeaderOffsetEvent$10.a;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = PopularListFragment.access$getBinding(popularListFragment0).fragmentPopularListBackground.getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        int v1 = ((f)viewGroup$LayoutParams0).topMargin;
        int v2 = appBarLayout0.getHeight();
        FrameLayout frameLayout0 = PopularListFragment.access$getBinding(popularListFragment0).fragmentPopularHiddenbar;
        A.checkNotNullExpressionValue(frameLayout0, "fragmentPopularHiddenbar");
        if(Double.compare(f, 0.8) > 0) {
            frameLayout0.setVisibility(0);
            float f1 = (f - 0.8f) * 5.0f;
            PopularListFragment.setHeaderOffsetEvent.1.a(frameLayout0, f1);
            frameLayout0.setAlpha(f1);
            float f2 = 0.2f * f + 0.8f;
            PopularListFragment.setHeaderOffsetEvent.1.a(frameLayout0, f2);
            frameLayout0.setScaleY(f2);
            frameLayout0.setScaleX(f2);
        }
        else {
            frameLayout0.setVisibility(8);
        }
        L0 l00 = PopularListFragment.access$getBinding(popularListFragment0);
        A.checkNotNullExpressionValue(l00.fragmentPopularToolbarTitle, "fragmentPopularToolbarTitle");
        float f3 = 5.0f * f - 4.0f;
        PopularListFragment.setHeaderOffsetEvent.1.a(l00.fragmentPopularToolbarTitle, f3);
        l00.fragmentPopularToolbarTitle.setAlpha(f3);
        L0 l01 = PopularListFragment.access$getBinding(popularListFragment0);
        A.checkNotNullExpressionValue(l01.fragmentPopularAppbarTitleImage, "fragmentPopularAppbarTitleImage");
        float f4 = 1.0f - 2.0f * f;
        PopularListFragment.setHeaderOffsetEvent.1.a(l01.fragmentPopularAppbarTitleImage, f4);
        l01.fragmentPopularAppbarTitleImage.setAlpha(f4);
        PopularListFragment.access$getBinding(popularListFragment0).fragmentPopularAppbarTitleImage.setTranslationY(((float)v) / 3.0f);
        float f5 = ((float)v) - ((float)(v1 - v2)) * f;
        PopularListFragment.access$getBinding(popularListFragment0).fragmentPopularAppbarBgAfter.setTranslationY(0.5f * f5);
        L0 l02 = PopularListFragment.access$getBinding(popularListFragment0);
        int v3 = Color.argb(((int)(Math.abs(f) * 80.0f)), 10, 10, 10);
        l02.fragmentPopularAppbarBgDim.setBackgroundColor(v3);
        PopularListFragment.access$getBinding(popularListFragment0).fragmentPopularListBackground.setTranslationY(f5);
        PopularListFragment.access$getBinding(popularListFragment0).fragmentPopularAppbarDateTitle.setTranslationY(((float)v) * 0.25f);
        PopularListFragment.access$getBinding(popularListFragment0).fragmentPopularAppbarDateTitle.setAlpha(1.0f - f);
    }

    @Override  // Q4.i
    public void onOffsetChanged(AppBarLayout appBarLayout0, int v) {
        A.checkNotNullParameter(appBarLayout0, "appBarLayout");
        net.daum.android.cafe.activity.popular.view.PopularListFragment.setHeaderOffsetEvent.1.onOffsetChanged.1 popularListFragment$setHeaderOffsetEvent$1$onOffsetChanged$10 = new l(v, this, null) {
            final AppBarLayout $appBarLayout;
            final int $verticalOffset;
            int label;

            {
                this.$appBarLayout = appBarLayout0;
                this.$verticalOffset = v;
                PopularListFragment.setHeaderOffsetEvent.1.this = popularListFragment$setHeaderOffsetEvent$10;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.activity.popular.view.PopularListFragment.setHeaderOffsetEvent.1.onOffsetChanged.1(this.$appBarLayout, this.$verticalOffset, PopularListFragment.setHeaderOffsetEvent.1.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularListFragment.setHeaderOffsetEvent.1.onOffsetChanged.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                int v = this.$appBarLayout.getTotalScrollRange();
                PopularListFragment.setHeaderOffsetEvent.1.access$optionalAnimation(PopularListFragment.setHeaderOffsetEvent.1.this, this.$appBarLayout, this.$verticalOffset, Math.abs(((float)this.$verticalOffset) / ((float)v)));
                return L.INSTANCE;
            }
        };
        CafeBaseFragment.runSafely$default(this.a, 0L, popularListFragment$setHeaderOffsetEvent$1$onOffsetChanged$10, 1, null);
    }
}

