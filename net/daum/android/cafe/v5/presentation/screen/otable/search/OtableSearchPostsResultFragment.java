package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.a;
import U7.p;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.composable.util.q;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.A;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0014\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u0017H\u0002J\u0010\u0010\u0018\u001A\u00020\u00152\u0006\u0010\u0016\u001A\u00020\u0017H\u0002J\r\u0010\u0019\u001A\u00020\u0015H\u0017¢\u0006\u0002\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u00152\u0006\u0010\u001C\u001A\u00020\u001DH\u0002J\u0010\u0010\u001E\u001A\u00020\u00152\u0006\u0010\u001F\u001A\u00020 H\u0002J\u001A\u0010!\u001A\u00020\u00152\u0006\u0010\"\u001A\u00020#2\b\u0010$\u001A\u0004\u0018\u00010%H\u0016J\b\u0010&\u001A\u00020\u0015H\u0002J\u0010\u0010\'\u001A\u00020\u00152\u0006\u0010(\u001A\u00020 H\u0002J\u0010\u0010)\u001A\u00020\u00152\u0006\u0010*\u001A\u00020\u001DH\u0002J\u0006\u0010+\u001A\u00020\u0015R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001A\u00020\u0011X\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013¨\u0006,²\u0006\n\u0010-\u001A\u00020.X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchPostsResultFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseComposeFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchPostsResultViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchPostsResultViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "parentViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchResultViewModel;", "getParentViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchResultViewModel;", "parentViewModel$delegate", "Lkotlin/Lazy;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "onClickPost", "", "tablePost", "Lnet/daum/android/cafe/activity/search/result/post/SearchedPost$TablePost;", "onClickComment", "ComposeView", "(Landroidx/compose/runtime/Composer;I)V", "onClickSortOrder", "sortOrder", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OcafePostSearchFilter$SortOrder;", "onClickSearchRange", "searchRange", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OcafePostSearchFilter$SearchRange;", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "observeViewModel", "onSelectSearchRange", "range", "onSelectSearchSortOrder", "order", "refresh", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchPostUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSearchPostsResultFragment extends c {
    public static final int $stable;
    public final OtableSearchPostsResultFragment.special..inlined.cafeViewModels.default.1 v;
    public final l w;
    public final n x;
    public static final z[] y;

    static {
        OtableSearchPostsResultFragment.y = new z[]{com.google.common.base.z.t(OtableSearchPostsResultFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchPostsResultViewModel;", 0)};
        OtableSearchPostsResultFragment.$stable = 8;
    }

    public OtableSearchPostsResultFragment() {
        super();
        H h0 = new H(this, 1);
        P p0 = new P(this);
        this.v = new OtableSearchPostsResultFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, h0, null);
        net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultFragment.special..inlined.viewModels.default.1 otableSearchPostsResultFragment$special$$inlined$viewModels$default$10 = new a() {
            final a $ownerProducer;

            {
                this.$ownerProducer = a0;
                super(0);
            }

            public final P0 invoke() {
                return (P0)this.$ownerProducer.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, otableSearchPostsResultFragment$special$$inlined$viewModels$default$10);
        this.w = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableSearchResultViewModel.class), new a() {
            final l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new a(l0) {
            final a $extrasProducer;
            final l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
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
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new a(l0) {
            final l $owner$delegate;
            final J $this_viewModels;

            {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    J0 j00 = r0.getDefaultViewModelProviderFactory();
                    return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
                }
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.x = new n(Section.table, Page.table_search, Page.table_search_2, false, false, 24, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.y
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(2053452305);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            CafeScrollableState cafeScrollableState0 = q.rememberCafeScrollableState(null, null, null, o1, 0, 7);
            net.daum.android.cafe.v5.presentation.base.r r0 = ((OtableSearchResultViewModel)this.w.getValue()).getViewPagerEvent();
            boolean z = ((s)o1).changedInstance(cafeScrollableState0);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new p(null) {
                    final CafeScrollableState $scrollState;
                    int label;

                    {
                        this.$scrollState = cafeScrollableState0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultFragment.ComposeView.1.1(this.$scrollState, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((ViewPagerEvent)object0), ((d)object1));
                    }

                    public final Object invoke(ViewPagerEvent viewPagerEvent0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultFragment.ComposeView.1.1)this.create(viewPagerEvent0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        this.$scrollState.scrollTop();
                        return L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            FlowKt.collectAsEventWithLifecycle(r0, null, null, ((p)object0), ((s)o1), 0, 3);
            Object object1 = net.daum.android.cafe.v5.presentation.base.L.collectAsStateWithLifecycle(this.o(), null, null, ((s)o1), 0, 3).getValue();
            O o2 = this.o();
            boolean z1 = ((s)o1).changedInstance(o2);
            Object object2 = ((s)o1).rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new a() {
                    {
                        super(0, object0, O.class, "morePosts", "morePosts()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        ((O)this.receiver).morePosts();
                    }
                };
                ((s)o1).updateRememberedValue(object2);
            }
            boolean z2 = ((s)o1).changedInstance(this);
            Object object3 = ((s)o1).rememberedValue();
            if(z2 || object3 == o.Companion.getEmpty()) {
                object3 = new H(this, 2);
                ((s)o1).updateRememberedValue(object3);
            }
            A.OtableSearchPostResultScreen(null, ((net.daum.android.cafe.v5.presentation.screen.otable.search.G)object1), cafeScrollableState0, ((a)object2), ((U7.l)object3), ((s)o1), 0, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 4));
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.x;
    }

    public final O o() {
        return (O)this.v.getValue(this, OtableSearchPostsResultFragment.y[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        kotlin.jvm.internal.A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        FlowKt.launchWithLifecycle$default(((OtableSearchResultViewModel)this.w.getValue()).getRequestPostSearchEvent(), this, null, new OtableSearchPostsResultFragment.observeViewModel.1(this, null), 2, null);
        this.o().withState(new H(this, 0));
    }

    public final void refresh() {
        this.o().searchPosts();
    }
}

