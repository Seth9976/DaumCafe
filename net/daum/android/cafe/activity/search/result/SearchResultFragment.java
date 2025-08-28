package net.daum.android.cafe.activity.search.result;

import Ib.b1;
import U7.a;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.glance.session.m;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.t;
import net.daum.android.cafe.activity.search.SearchActivityViewModel;
import net.daum.android.cafe.activity.search.result.comment.SearchCommentResultFragment;
import net.daum.android.cafe.activity.search.result.name.SearchNameResultFragment;
import net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.s;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\u001A\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u001A2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\u0018\u0010$\u001A\u00020\"2\u0006\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020(H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u001E\u0010\u000E\u001A\u00020\u000F8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001B\u0010\u0014\u001A\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001A\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/SearchResultFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "searchTargetInitParam", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "getSearchTargetInitParam", "()Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "searchTargetInitParam$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initViewPager", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchResultFragment extends b {
    public static final int $stable;
    public static final c Companion;
    public Handler handler;
    public final l m;
    public final n n;
    public final l o;
    public static String p;

    static {
        SearchResultFragment.Companion = new c(null);
        SearchResultFragment.$stable = 8;
        String s = SearchResultFragment.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        SearchResultFragment.p = s;
    }

    public SearchResultFragment() {
        super();
        this.m = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(SearchActivityViewModel.class), new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_activityViewModels.requireActivity().getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new a(this) {
            final a $extrasProducer;
            final J $this_activityViewModels;

            {
                this.$extrasProducer = a0;
                this.$this_activityViewModels = j0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.n = new n(Section.top, Page.all_search_result, null, true, false, 20, null);
        this.o = kotlin.n.lazy(new net.daum.android.cafe.activity.cafe.menu.view.a(this, 15));
    }

    public static final SearchActivityViewModel access$getActivityViewModel(SearchResultFragment searchResultFragment0) {
        return (SearchActivityViewModel)searchResultFragment0.m.getValue();
    }

    public final Handler getHandler() {
        Handler handler0 = this.handler;
        if(handler0 != null) {
            return handler0;
        }
        A.throwUninitializedPropertyAccessException("handler");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.n;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        View view0 = b1.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        b1 b10 = b1.bind(view0);
        A.checkNotNullExpressionValue(b10, "bind(...)");
        A.checkNotNullExpressionValue(b10.tabLayout, "tabLayout");
        A.checkNotNullExpressionValue(b10.viewPager, "viewPager");
        s s0 = new s(this, h0.listOf(new Class[]{SearchNameResultFragment.class, SearchPostResultFragment.class, SearchCommentResultFragment.class}), new Pair[]{t.to("SEARCH_TARGET", ((SearchTargetInitParam)this.o.getValue()))});
        b10.viewPager.setAdapter(s0);
        b10.viewPager.setOffscreenPageLimit(1);
        int v = ((SearchTargetInitParam)this.o.getValue()).getSearchTab().getIndex();
        b10.viewPager.setCurrentItem(v, false);
        m m0 = new m(20);
        new u5.s(b10.tabLayout, b10.viewPager, m0).attach();
        d d0 = new d(this);
        b10.tabLayout.addOnTabSelectedListener(d0);
    }

    public final void setHandler(Handler handler0) {
        A.checkNotNullParameter(handler0, "<set-?>");
        this.handler = handler0;
    }
}

