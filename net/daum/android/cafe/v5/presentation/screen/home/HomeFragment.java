package net.daum.android.cafe.v5.presentation.screen.home;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.f;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.W2;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import j.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import kotlinx.coroutines.V;
import n1.c;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.base.StatusBarType;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoader;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderKt;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.composable.util.q;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001<B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\u001A\u0010\u001F\u001A\u00020\u001C2\u0006\u0010 \u001A\u00020!2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\r\u0010\"\u001A\u00020\u001CH\u0017\u00A2\u0006\u0002\u0010#J\u0010\u0010$\u001A\u00020\u001C2\u0006\u0010%\u001A\u00020&H\u0002J\u0018\u0010\'\u001A\u00020\u001C2\u0006\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020+H\u0002J \u0010,\u001A\u00020\u001C2\u0006\u0010(\u001A\u00020)2\u0006\u0010-\u001A\u00020.2\u0006\u0010*\u001A\u00020/H\u0002J\u001A\u00101\u001A\u00020\u001C2\u0010\u0010*\u001A\f\u0012\u0004\u0012\u00020\u001C02j\u0002`3H\u0002J\u0018\u00104\u001A\u00020\u001C2\u0006\u00105\u001A\u0002062\u0006\u00107\u001A\u000206H\u0002J \u00108\u001A\u00020\u001C2\u0006\u00105\u001A\u0002062\u0006\u00109\u001A\u0002062\u0006\u0010:\u001A\u000206H\u0002J\b\u0010;\u001A\u00020\u001CH\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001A\u00020\u00118TX\u0094\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013R\u001C\u0010\u0014\u001A\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\u00190\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u001A\u001A\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00190\u00190\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001C\u00100\u001A\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00190\u00190\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006=\u00B2\u0006\n\u0010>\u001A\u00020?X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/home/HomeFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/home/HomeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/home/HomeViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "joinResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$StarArticle;", "kotlin.jvm.PlatformType", "cafeCommentsResultLauncher", "Landroid/content/Intent;", "editCafeOrBoardResultLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "ComposeView", "(Landroidx/compose/runtime/Composer;I)V", "updateStatusBarTheme", "isNight", "", "onHomeNavigationAction", "context", "Landroid/content/Context;", "action", "Lnet/daum/android/cafe/v5/presentation/screen/home/composable/HomeNavigationAction;", "onHomeListAction", "scrollableState", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeScrollableState;", "Lnet/daum/android/cafe/v5/presentation/screen/home/composable/HomeListAction;", "onResultForHomeCreate", "runOnLoginSuccess", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "goCafe", "grpCode", "", "grpName", "goCafeArticle", "fldId", "dataId", "onResume", "FanCafeActivityResultContract", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/home/HomeUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeFragment extends a {
    public static final int $stable;
    public static final z[] A;
    public final l u;
    public final HomeFragment.special..inlined.cafeViewModels.default.1 v;
    public final f w;
    public final f x;
    public final f y;
    public final f z;

    static {
        HomeFragment.A = new z[]{com.google.common.base.z.t(HomeFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/home/HomeViewModel;", 0)};
        HomeFragment.$stable = 8;
    }

    public HomeFragment() {
        super();
        this.u = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(HomeMainActivityViewModel.class), new U7.a() {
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
        }, new U7.a(this) {
            final U7.a $extrasProducer;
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

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new U7.a() {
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
        O o0 = new O(this);
        this.v = new HomeFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        f f0 = this.registerForActivityResult(new net.daum.android.cafe.v5.presentation.screen.home.f(), new b(this, 0));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.w = f0;
        v v0 = new v(this, 2);
        this.x = CommentsActivity.Companion.newResultLauncher(this, v0);
        f f1 = this.registerForActivityResult(new p(), new b(this, 1));
        A.checkNotNullExpressionValue(f1, "registerForActivityResult(...)");
        this.y = f1;
        f f2 = this.registerForActivityResult(new p(), new b(this, 2));
        A.checkNotNullExpressionValue(f2, "registerForActivityResult(...)");
        this.z = f2;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x35439C3F);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            Object object0 = ((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            W2 w20 = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, ((s)o1), 0, 7);
            CafeScrollableState cafeScrollableState0 = q.rememberCafeScrollableState(null, null, w20, ((s)o1), 0, 3);
            a2 a20 = L.collectAsStateWithLifecycle(this.p(), null, null, ((s)o1), 0, 3);
            List list0 = ((net.daum.android.cafe.v5.presentation.screen.home.s)a20.getValue()).getAdIds();
            CafeAdLoader cafeAdLoader0 = CafeAdLoaderKt.rememberCafeAdLoader(null, null, null, CafeAdManager.Type.HOME, list0, ((s)o1), 0xC00, 7);
            r r0 = ((HomeMainActivityViewModel)this.u.getValue()).getReselectMainTabEvent();
            boolean z = ((s)o1).changedInstance(cafeScrollableState0);
            boolean z1 = ((s)o1).changedInstance(this);
            Object object1 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new U7.p(this, null) {
                    final CafeScrollableState $scrollState;
                    Object L$0;
                    int label;

                    {
                        this.$scrollState = cafeScrollableState0;
                        HomeFragment.this = homeFragment0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.ComposeView.1.1(this.$scrollState, HomeFragment.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((MainTab)object0), ((d)object1));
                    }

                    public final Object invoke(MainTab mainTab0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.ComposeView.1.1)this.create(mainTab0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        MainTab mainTab0 = (MainTab)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        if(mainTab0 == MainTab.HOME) {
                            if(this.$scrollState.isScrollToTop()) {
                                HomeFragment.this.p().fetch();
                                return kotlin.L.INSTANCE;
                            }
                            this.$scrollState.scrollTop();
                        }
                        return kotlin.L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object1);
            }
            FlowKt.collectAsEventWithLifecycle(r0, null, null, ((U7.p)object1), ((s)o1), 0, 3);
            if(((net.daum.android.cafe.v5.presentation.screen.home.s)a20.getValue()).getHomeItems().getLoadStates().isLoading()) {
                ((s)o1).startReplaceGroup(0x66EF0CBF);
                kotlin.L l0 = kotlin.L.INSTANCE;
                boolean z2 = ((s)o1).changedInstance(cafeScrollableState0);
                Object object2 = ((s)o1).rememberedValue();
                if(z2 || object2 == o.Companion.getEmpty()) {
                    object2 = new U7.p(null) {
                        final CafeScrollableState $scrollState;
                        int label;

                        {
                            this.$scrollState = cafeScrollableState0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.ComposeView.2.1(this.$scrollState, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.ComposeView.2.1)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            kotlin.r.throwOnFailure(object0);
                            this.$scrollState.scrollTop();
                            return kotlin.L.INSTANCE;
                        }
                    };
                    ((s)o1).updateRememberedValue(object2);
                }
                EffectsKt.LaunchedEffect(l0, ((U7.p)object2), ((s)o1), 6);
            }
            else {
                ((s)o1).startReplaceGroup(1720874211);
            }
            ((s)o1).endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(CafeAdLoaderKt.getLocalAdLoader().provides(cafeAdLoader0), androidx.compose.runtime.internal.b.rememberComposableLambda(0x747B20FF, true, new net.daum.android.cafe.v5.presentation.screen.home.d(w20, cafeScrollableState0, this, ((Context)object0), a20), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 12));
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.ComposeView.3.1.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.ComposeView.3.1.1(Object object0) {
                super(1, object0, HomeFragment.class, "updateStatusBarTheme", "updateStatusBarTheme(Z)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(boolean z) {
                HomeFragment.access$updateStatusBarTheme(((HomeFragment)this.receiver), z);
            }
        }

    }

    public static final void access$updateStatusBarTheme(HomeFragment homeFragment0, boolean z) {
        if(z) {
            homeFragment0.setTranslucentStatusBar(false);
            homeFragment0.setStatusBarType(StatusBarType.DARK_THEME_LIGHT_ICONS);
            return;
        }
        homeFragment0.setTranslucentStatusBar(true);
        homeFragment0.setStatusBarType(StatusBarType.LIGHT_THEME_DARK_ICONS);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return new n(Section.top, Page.app_home, null, true, false, 20, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.p().setup();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.p().updateShowSearchTooltip();
        this.p().updateTrend();
        this.p().updateHotPlaces();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        L.launchWithLifecycle$default(this.p(), this, null, new U7.p(null) {
            Object L$0;
            int label;

            {
                HomeFragment.this = homeFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.onViewCreated.1(HomeFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((net.daum.android.cafe.v5.presentation.screen.home.r)object0), ((d)object1));
            }

            public final Object invoke(net.daum.android.cafe.v5.presentation.screen.home.r r0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.onViewCreated.1)this.create(r0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.v5.presentation.screen.home.r r0 = (net.daum.android.cafe.v5.presentation.screen.home.r)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(r0 instanceof net.daum.android.cafe.v5.presentation.screen.home.p) {
                    StarArticle homeRecommendFanCafeItem$StarArticle0 = ((net.daum.android.cafe.v5.presentation.screen.home.p)r0).getArticle();
                    HomeFragment.this.q(homeRecommendFanCafeItem$StarArticle0.getGrpCode(), homeRecommendFanCafeItem$StarArticle0.getFldId(), homeRecommendFanCafeItem$StarArticle0.getDataId());
                    return kotlin.L.INSTANCE;
                }
                if(!(r0 instanceof net.daum.android.cafe.v5.presentation.screen.home.q)) {
                    throw new NoWhenBranchMatchedException();
                }
                HomeFragment.this.w.launch(((net.daum.android.cafe.v5.presentation.screen.home.q)r0).getArticle());
                return kotlin.L.INSTANCE;
            }
        }, 2, null);
    }

    public final HomeViewModel p() {
        return (HomeViewModel)this.v.getValue(this, HomeFragment.A[0]);
    }

    public final void q(String s, String s1, String s2) {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.ARTICLE).grpCode(s).fldId(s1).dataId(s2).start();
    }
}

