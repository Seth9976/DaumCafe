package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Qc.e;
import U7.a;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.lifecycle.y;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import net.daum.android.cafe.activity.cafe.home.L;
import net.daum.android.cafe.activity.myhome.K;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.composable.util.q;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\r\u0010#\u001A\u00020$H\u0017\u00A2\u0006\u0002\u0010%J\u001A\u0010&\u001A\u00020$2\u0006\u0010\'\u001A\u00020(2\b\u0010)\u001A\u0004\u0018\u00010*H\u0016J\u0010\u0010+\u001A\u00020$2\u0006\u0010,\u001A\u00020-H\u0016J\b\u0010.\u001A\u00020$H\u0002J\b\u0010/\u001A\u00020$H\u0002J\b\u00100\u001A\u00020$H\u0016J\u0010\u00101\u001A\u00020$2\u0006\u00102\u001A\u000203H\u0002J\u0010\u00104\u001A\u00020$2\u0006\u00105\u001A\u000203H\u0002J\u0010\u00106\u001A\u00020$2\u0006\u00107\u001A\u000208H\u0002J\u0010\u00109\u001A\u00020$2\u0006\u00107\u001A\u000208H\u0002J\u0010\u0010:\u001A\u00020$2\u0006\u00107\u001A\u000208H\u0002J\b\u0010;\u001A\u00020<H\u0016J\b\u0010=\u001A\u00020$H\u0016J\b\u0010>\u001A\u00020$H\u0016J\u0010\u0010?\u001A\u00020$2\u0006\u00102\u001A\u000203H\u0002R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0010\u0010\u000B\u001A\u0004\b\u000E\u0010\u000FR\u001B\u0010\u0011\u001A\u00020\u00128BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001A\u00020\u0018X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u001D\u001A\u00020\u001E8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"\u00A8\u0006@\u00B2\u0006\n\u0010A\u001A\u00020BX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/home/popular/OtablePopularPostFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseComposeFragment;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "Lnet/daum/android/cafe/activity/myhome/Refreshable;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "parentFragmentViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeViewModel;", "getParentFragmentViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeViewModel;", "parentFragmentViewModel$delegate", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/popular/OtablePopularPostViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/home/popular/OtablePopularPostViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "scrollState", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeScrollableState;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "getPostUpdateEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "setPostUpdateEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;)V", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", "context", "Landroid/content/Context;", "observeViewModel", "observeEventBus", "onResume", "onClickPost", "postId", "", "onClickUnBlock", "profileId", "onClickCommentList", "post", "Lnet/daum/android/cafe/v5/presentation/model/OtablePopularPost;", "onClickRecommend", "onClickPeekBlind", "scrollTop", "", "stopScroll", "refresh", "moveToPost", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/popular/OtablePopularPostUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtablePopularPostFragment extends c implements L, K {
    public static final int $stable;
    public static final z[] A;
    public e postUpdateEventBus;
    public final l v;
    public final l w;
    public final OtablePopularPostFragment.special..inlined.cafeViewModels.default.1 x;
    public final n y;
    public CafeScrollableState z;

    static {
        OtablePopularPostFragment.A = new z[]{com.google.common.base.z.t(OtablePopularPostFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/home/popular/OtablePopularPostViewModel;", 0)};
        OtablePopularPostFragment.$stable = 8;
    }

    public OtablePopularPostFragment() {
        super();
        this.v = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableViewModel.class), new a() {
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
        net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostFragment.special..inlined.viewModels.default.1 otablePopularPostFragment$special$$inlined$viewModels$default$10 = new a() {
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
        l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, otablePopularPostFragment$special$$inlined$viewModels$default$10);
        this.w = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableHomeViewModel.class), new a() {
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
        net.daum.android.cafe.v5.presentation.screen.otable.home.popular.e e0 = new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.e(this, 1);
        P p0 = new P(this);
        this.x = new OtablePopularPostFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, e0, null);
        this.y = new n(Section.table, Page.hot_post, Page.table_popular_post, false, false, 24, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.y
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x9E7AA651);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = net.daum.android.cafe.v5.presentation.base.L.collectAsStateWithLifecycle(this.o(), null, null, o1, 0, 3);
            CafeScrollableState cafeScrollableState0 = q.rememberCafeScrollableState(null, null, null, o1, 0, 7);
            this.z = cafeScrollableState0;
            Object object0 = a20.getValue();
            boolean z = ((s)o1).changedInstance(this);
            Object object1 = ((s)o1).rememberedValue();
            if(z || object1 == o.Companion.getEmpty()) {
                object1 = new a() {
                    {
                        super(0, object0, OtablePopularPostFragment.class, "refresh", "refresh()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        ((OtablePopularPostFragment)this.receiver).refresh();
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            boolean z1 = ((s)o1).changedInstance(this);
            Object object2 = ((s)o1).rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new d(this, 1);
                ((s)o1).updateRememberedValue(object2);
            }
            boolean z2 = ((s)o1).changedInstance(this);
            Object object3 = ((s)o1).rememberedValue();
            if(z2 || object3 == o.Companion.getEmpty()) {
                object3 = new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.e(this, 2);
                ((s)o1).updateRememberedValue(object3);
            }
            net.daum.android.cafe.v5.presentation.screen.otable.home.popular.o.OtablePopularPostScreen(null, ((p)object0), cafeScrollableState0, ((a)object1), ((a)object2), ((U7.l)object3), ((s)o1), 0, 1);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 1));
        }
    }

    public static final OtablePopularPostViewModel access$getViewModel(OtablePopularPostFragment otablePopularPostFragment0) {
        return otablePopularPostFragment0.o();
    }

    public final e getPostUpdateEventBus() {
        e e0 = this.postUpdateEventBus;
        if(e0 != null) {
            return e0;
        }
        A.throwUninitializedPropertyAccessException("postUpdateEventBus");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.y;
    }

    public final OtablePopularPostViewModel o() {
        return (OtablePopularPostViewModel)this.x.getValue(this, OtablePopularPostFragment.A[0]);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.home.popular.c
    public void onAttach(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super.onAttach(context0);
        net.daum.android.cafe.v5.presentation.base.r r0 = this.getPostUpdateEventBus().getEvents();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OtablePopularPostFragment.observeEventBus.1(this, null), 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.o().updateProfileBlockedIds();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        net.daum.android.cafe.v5.presentation.base.r r0 = ((OtableHomeViewModel)this.w.getValue()).getViewPagerEvent();
        OtablePopularPostFragment.observeViewModel.1 otablePopularPostFragment$observeViewModel$10 = new OtablePopularPostFragment.observeViewModel.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, otablePopularPostFragment$observeViewModel$10);
        this.o().withState(new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.e(this, 3));
    }

    @Override  // net.daum.android.cafe.activity.myhome.K
    public void refresh() {
        this.o().fetchPopularPosts(true);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        if(this.z != null && this.z.isScrollToTop()) {
            return false;
        }
        CafeScrollableState cafeScrollableState0 = this.z;
        if(cafeScrollableState0 != null) {
            cafeScrollableState0.scrollTop();
        }
        return true;
    }

    public final void setPostUpdateEventBus(e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.postUpdateEventBus = e0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        CafeScrollableState cafeScrollableState0 = this.z;
        if(cafeScrollableState0 != null) {
            cafeScrollableState0.stopScroll();
        }
    }
}

