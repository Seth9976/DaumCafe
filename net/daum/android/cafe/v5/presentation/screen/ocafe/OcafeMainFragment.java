package net.daum.android.cafe.v5.presentation.screen.ocafe;

import Qc.d;
import Qc.e;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.activity.result.f;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.W2;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.A0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.fragment.app.Q0;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.y;
import cd.u;
import j.p;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import kotlinx.coroutines.flow.U;
import kotlinx.coroutines.flow.h;
import n1.c;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel;
import net.daum.android.cafe.activity.homemain.HomeMainTooltip;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.activity.search.SearchTarget;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam.Post;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.util.ad.CafeAdManager.Type;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.domain.model.LimitTypeOfUserModel;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.base.StatusBarType;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafeLabel.ActionType;
import net.daum.android.cafe.v5.presentation.model.OtableCreationLimitPolicy;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.composable.util.q;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.OcafeMainNavigationAction;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.v;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.w;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.x;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000\u00B0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001cB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010@\u001A\u00020A2\b\u0010B\u001A\u0004\u0018\u00010CH\u0016J\r\u0010D\u001A\u00020AH\u0017\u00A2\u0006\u0002\u0010EJ\u0010\u0010F\u001A\u00020A2\u0006\u0010G\u001A\u00020HH\u0002J\u0010\u0010I\u001A\u00020A2\u0006\u0010J\u001A\u00020KH\u0002J\u0010\u0010L\u001A\u00020A2\u0006\u0010J\u001A\u00020MH\u0002J\u001A\u0010N\u001A\u00020A2\u0006\u0010O\u001A\u00020P2\b\u0010B\u001A\u0004\u0018\u00010CH\u0016J\u0010\u0010Q\u001A\u00020A2\u0006\u0010R\u001A\u00020SH\u0016J\b\u0010T\u001A\u00020AH\u0002J\b\u0010U\u001A\u00020AH\u0002J\b\u0010Z\u001A\u00020AH\u0002J\b\u0010[\u001A\u00020AH\u0002J\n\u0010\\\u001A\u0004\u0018\u00010]H\u0002J\b\u0010^\u001A\u00020AH\u0002J\b\u0010_\u001A\u00020AH\u0002J\b\u0010`\u001A\u00020AH\u0002J\b\u0010a\u001A\u00020AH\u0016J\b\u0010b\u001A\u00020AH\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u001B\u0010\u0010\u001A\u00020\u00118BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0014\u0010\u000F\u001A\u0004\b\u0012\u0010\u0013R\u001A\u0010\u0015\u001A\u00020\u0016X\u0096\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u001B\u0010\u001B\u001A\u00020\u001C8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001F\u0010\u000F\u001A\u0004\b\u001D\u0010\u001ER\u0014\u0010 \u001A\u00020!X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u001E\u0010$\u001A\u00020%8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R\u001E\u0010*\u001A\u00020+8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001E\u00100\u001A\u0002018\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b2\u00103\"\u0004\b4\u00105R\u001E\u00106\u001A\u0002078\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010<\u001A\u00020=X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u0010?R\u001C\u0010V\u001A\u0010\u0012\f\u0012\n Y*\u0004\u0018\u00010X0X0WX\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006d\u00B2\u0006\n\u0010e\u001A\u00020fX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeMainFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "homeMainActivityViewModel", "Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "getHomeMainActivityViewModel", "()Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "homeMainActivityViewModel$delegate", "Lkotlin/Lazy;", "drawerActivityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", "getDrawerActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", "drawerActivityViewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "ocafeFavoriteActivityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "getOcafeFavoriteActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "ocafeFavoriteActivityViewModel$delegate", "statusBarType", "Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "getStatusBarType", "()Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "setStatusBarType", "(Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;)V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeViewModel;", "viewModel$delegate", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "postUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "getPostUpdateEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;", "setPostUpdateEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtablePostUpdateEventBus;)V", "favoriteStateEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtableFavoriteStateEventBus;", "getFavoriteStateEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtableFavoriteStateEventBus;", "setFavoriteStateEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtableFavoriteStateEventBus;)V", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "getOcafeUserStatusController", "()Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "setOcafeUserStatusController", "(Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "tooltip", "Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;", "getTooltip", "()Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;", "setTooltip", "(Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;)V", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "ComposeView", "(Landroidx/compose/runtime/Composer;I)V", "onMainUiEvent", "event", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeMainUiEvent;", "onMainListAction", "action", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/composable/OcafeMainListAction;", "onMainNavigationAction", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/composable/OcafeMainNavigationAction;", "onViewCreated", "view", "Landroid/view/View;", "onAttach", "context", "Landroid/content/Context;", "initView", "startOtableWriteActivity", "onResultForWrite", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "startSearchActivity", "initProfileDrawer", "getDrawerFragment", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerFragment;", "observeViewModel", "observeEventBus", "observeFlow", "onResume", "onPause", "Companion", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeMainUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeMainFragment extends a {
    public static final int $stable;
    public final j A;
    public final f B;
    public static final z[] C;
    public static final net.daum.android.cafe.v5.presentation.screen.ocafe.f Companion;
    public static final String D;
    public d favoriteStateEventBus;
    public OcafeUserStatusController ocafeUserStatusController;
    public e postUpdateEventBus;
    public HomeMainTooltip tooltip;
    public final l u;
    public final OcafeMainFragment.special..inlined.cafeActivityViewModels.default.1 v;
    public final OcafeMainFragment.special..inlined.cafeActivityViewModels.default.2 w;
    public StatusBarType x;
    public final OcafeMainFragment.special..inlined.cafeActivityViewModels.default.3 y;
    public final n z;

    static {
        OcafeMainFragment.C = new z[]{com.google.common.base.z.t(OcafeMainFragment.class, "drawerActivityViewModel", "getDrawerActivityViewModel()Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", 0), com.google.common.base.z.t(OcafeMainFragment.class, "ocafeFavoriteActivityViewModel", "getOcafeFavoriteActivityViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", 0), com.google.common.base.z.t(OcafeMainFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeViewModel;", 0)};
        OcafeMainFragment.Companion = new net.daum.android.cafe.v5.presentation.screen.ocafe.f(null);
        OcafeMainFragment.$stable = 8;
        A.checkNotNullExpressionValue("OcafeMainFragment", "getSimpleName(...)");
        OcafeMainFragment.D = "OcafeMainFragment";
    }

    public OcafeMainFragment() {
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
        this.v = new OcafeMainFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        this.w = new OcafeMainFragment.special..inlined.cafeActivityViewModels.default.2(new Ref.ObjectRef(), this, null, null);
        this.x = StatusBarType.DARK_THEME_LIGHT_ICONS;
        this.y = new OcafeMainFragment.special..inlined.cafeActivityViewModels.default.3(new Ref.ObjectRef(), this, null, null);
        this.z = new n(Section.top, Page.table, Page.favorite_table_feed, true, false, 16, null);
        this.A = new j(this);
        f f0 = this.registerForActivityResult(new p(), new b(this, 0));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.B = f0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xE053F5AE);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            W2 w20 = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, o1, 0, 7);
            CafeScrollableState cafeScrollableState0 = q.rememberCafeScrollableState(null, null, w20, o1, 0, 3);
            a2 a20 = L.collectAsStateWithLifecycle(this.q(), null, null, o1, 0, 3);
            OcafeViewModel ocafeViewModel0 = this.q();
            s s0 = (s)o1;
            boolean z = s0.changedInstance(this);
            Object object0 = s0.rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new U7.p() {
                    {
                        super(2, object0, OcafeMainFragment.class, "onMainUiEvent", "onMainUiEvent(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeMainUiEvent;)V", 4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((net.daum.android.cafe.v5.presentation.screen.ocafe.s)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(net.daum.android.cafe.v5.presentation.screen.ocafe.s s0, kotlin.coroutines.d d0) {
                        return OcafeMainFragment.access$ComposeView$lambda$2$onMainUiEvent(((OcafeMainFragment)this.receiver), s0, d0);
                    }
                };
                s0.updateRememberedValue(object0);
            }
            L.collectAsEventWithLifecycle(ocafeViewModel0, null, null, ((U7.p)object0), s0, 0, 3);
            r r0 = this.p().getReselectMainTabEvent();
            boolean z1 = s0.changedInstance(cafeScrollableState0);
            boolean z2 = s0.changedInstance(this);
            Object object1 = s0.rememberedValue();
            if((z1 | z2) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new U7.p(this, null) {
                    final CafeScrollableState $state;
                    Object L$0;
                    int label;

                    {
                        this.$state = cafeScrollableState0;
                        OcafeMainFragment.this = ocafeMainFragment0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeMainFragment.ComposeView.2.1(this.$state, OcafeMainFragment.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((MainTab)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(MainTab mainTab0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeMainFragment.ComposeView.2.1)this.create(mainTab0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        MainTab mainTab0 = (MainTab)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        kotlin.r.throwOnFailure(object0);
                        if(mainTab0 == MainTab.OCAFE) {
                            if(this.$state.isScrollToTop()) {
                                OcafeViewModel.fetchHomeItemList$default(OcafeMainFragment.this.q(), false, 1, null);
                                return kotlin.L.INSTANCE;
                            }
                            this.$state.scrollTop();
                        }
                        return kotlin.L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object1);
            }
            FlowKt.collectAsEventWithLifecycle(r0, null, null, ((U7.p)object1), s0, 0, 3);
            Object object2 = a20.getValue();
            LazyListState lazyListState0 = cafeScrollableState0.getLazyListState();
            OcafeViewModel ocafeViewModel1 = this.q();
            boolean z3 = s0.changedInstance(ocafeViewModel1);
            Object object3 = s0.rememberedValue();
            if(z3 || object3 == o.Companion.getEmpty()) {
                object3 = new U7.l() {
                    {
                        super(1, object0, OcafeViewModel.class, "contains", "contains(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((ReadUnreadCheckable)object0));
                    }

                    public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                        A.checkNotNullParameter(readUnreadCheckable0, "p0");
                        return ((OcafeViewModel)this.receiver).contains(readUnreadCheckable0);
                    }
                };
                s0.updateRememberedValue(object3);
            }
            OcafeViewModel ocafeViewModel2 = this.q();
            boolean z4 = s0.changedInstance(ocafeViewModel2);
            Object object4 = s0.rememberedValue();
            if(z4 || object4 == o.Companion.getEmpty()) {
                object4 = new U7.l() {
                    {
                        super(1, object0, OcafeViewModel.class, "getPostLastCommentIdAsFlow", "getPostLastCommentIdAsFlow(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;)Lkotlinx/coroutines/flow/Flow;", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((ReadUnreadCheckable)object0));
                    }

                    public final h invoke(ReadUnreadCheckable readUnreadCheckable0) {
                        A.checkNotNullParameter(readUnreadCheckable0, "p0");
                        return ((OcafeViewModel)this.receiver).getPostLastCommentIdAsFlow(readUnreadCheckable0);
                    }
                };
                s0.updateRememberedValue(object4);
            }
            net.daum.android.cafe.activity.popular.read.b b0 = new net.daum.android.cafe.activity.popular.read.b(((U7.l)object3), ((U7.l)object4));
            OcafeViewModel ocafeViewModel3 = this.q();
            boolean z5 = s0.changedInstance(ocafeViewModel3);
            Object object5 = s0.rememberedValue();
            if(z5 || object5 == o.Companion.getEmpty()) {
                object5 = new U7.a() {
                    {
                        super(0, object0, OcafeViewModel.class, "fetchTopImageAndHomeItemList", "fetchTopImageAndHomeItemList()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        ((OcafeViewModel)this.receiver).fetchTopImageAndHomeItemList();
                    }
                };
                s0.updateRememberedValue(object5);
            }
            OcafeViewModel ocafeViewModel4 = this.q();
            boolean z6 = s0.changedInstance(ocafeViewModel4);
            Object object6 = s0.rememberedValue();
            if(z6 || object6 == o.Companion.getEmpty()) {
                object6 = new U7.a() {
                    {
                        super(0, object0, OcafeViewModel.class, "moreHomeItemList", "moreHomeItemList()V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        ((OcafeViewModel)this.receiver).moreHomeItemList();
                    }
                };
                s0.updateRememberedValue(object6);
            }
            OcafeViewModel ocafeViewModel5 = this.q();
            boolean z7 = s0.changedInstance(ocafeViewModel5);
            Object object7 = s0.rememberedValue();
            if(z7 || object7 == o.Companion.getEmpty()) {
                object7 = new U7.a() {
                    {
                        super(0, object0, OcafeViewModel.class, "setup", "setup(Z)V", 0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke() {
                        OcafeViewModel.setup$default(((OcafeViewModel)this.receiver), false, 1, null);
                    }
                };
                s0.updateRememberedValue(object7);
            }
            boolean z8 = s0.changedInstance(this);
            Object object8 = s0.rememberedValue();
            if(z8 || object8 == o.Companion.getEmpty()) {
                object8 = new U7.l() {
                    {
                        super(1, object0, OcafeMainFragment.class, "onMainListAction", "onMainListAction(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/composable/OcafeMainListAction;)V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((x)object0));
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(x x0) {
                        A.checkNotNullParameter(x0, "p0");
                        OcafeMainFragment.access$onMainListAction(((OcafeMainFragment)this.receiver), x0);
                    }
                };
                s0.updateRememberedValue(object8);
            }
            boolean z9 = s0.changedInstance(this);
            Object object9 = s0.rememberedValue();
            if(z9 || object9 == o.Companion.getEmpty()) {
                object9 = new U7.l() {
                    {
                        super(1, object0, OcafeMainFragment.class, "onMainNavigationAction", "onMainNavigationAction(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/main/composable/OcafeMainNavigationAction;)V", 0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((OcafeMainNavigationAction)object0));
                        return kotlin.L.INSTANCE;
                    }

                    public final void invoke(OcafeMainNavigationAction ocafeMainNavigationAction0) {
                        A.checkNotNullParameter(ocafeMainNavigationAction0, "p0");
                        OcafeMainFragment.access$onMainNavigationAction(((OcafeMainFragment)this.receiver), ocafeMainNavigationAction0);
                    }
                };
                s0.updateRememberedValue(object9);
            }
            u.OcafeMainScreen(((t)object2), w20, lazyListState0, b0, ((U7.a)object5), ((U7.a)object6), ((U7.a)object7), ((U7.l)object8), ((U7.l)object9), s0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 14));
        }
    }

    public static final Object access$ComposeView$lambda$2$onMainUiEvent(OcafeMainFragment ocafeMainFragment0, net.daum.android.cafe.v5.presentation.screen.ocafe.s s0, kotlin.coroutines.d d0) {
        J j0;
        ocafeMainFragment0.getClass();
        if(s0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.o) {
            O o0 = ocafeMainFragment0.getActivity();
            if(o0 == null) {
                j0 = null;
            }
            else {
                A0 a00 = o0.getSupportFragmentManager();
                j0 = a00 == null ? null : a00.findFragmentByTag(OcafeMainFragment.D);
            }
            OcafeDrawerFragment ocafeDrawerFragment0 = j0 instanceof OcafeDrawerFragment ? ((OcafeDrawerFragment)j0) : null;
            if(ocafeDrawerFragment0 == null) {
                return kotlin.L.INSTANCE;
            }
            OcafeDrawerFragment.fetchProfileData$default(ocafeDrawerFragment0, ((net.daum.android.cafe.v5.presentation.screen.ocafe.o)s0).getProfileId(), false, 2, null);
            return kotlin.L.INSTANCE;
        }
        if(A.areEqual(s0, net.daum.android.cafe.v5.presentation.screen.ocafe.r.INSTANCE)) {
            ocafeMainFragment0.p().event(net.daum.android.cafe.activity.homemain.c.INSTANCE);
            return kotlin.L.INSTANCE;
        }
        if(s0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.q) {
            Context context0 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            OtableCreationLimitPolicy otableCreationLimitPolicy0 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.q)s0).getPolicy();
            ocafeMainFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.ocafe.create.h.newIntent$default(OcafeCreateOtableActivity.Companion, context0, otableCreationLimitPolicy0, false, 4, null));
            return kotlin.L.INSTANCE;
        }
        if(A.areEqual(s0, m.INSTANCE)) {
            x0.showToast(ocafeMainFragment0.requireContext(), Z0.OcafeMainFragment_clear_ocafe_data_store_toast);
            return kotlin.L.INSTANCE;
        }
        if(A.areEqual(s0, net.daum.android.cafe.v5.presentation.screen.ocafe.n.INSTANCE)) {
            x0.showToast(ocafeMainFragment0.requireContext(), Z0.OcafeMainFragment_limit_type_changed_toast);
            return kotlin.L.INSTANCE;
        }
        if(!(s0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.p)) {
            throw new NoWhenBranchMatchedException();
        }
        ocafeMainFragment0.q().loadAd(qc.a.INSTANCE.get(ocafeMainFragment0, CafeAdManager.Type.OCAFE_MAIN_LATEST), ((net.daum.android.cafe.v5.presentation.screen.ocafe.p)s0).getItems());
        return kotlin.L.INSTANCE;
    }

    public static final OcafeDrawerFragment access$getDrawerFragment(OcafeMainFragment ocafeMainFragment0) {
        O o0 = ocafeMainFragment0.getActivity();
        if(o0 != null) {
            A0 a00 = o0.getSupportFragmentManager();
            if(a00 != null) {
                J j0 = a00.findFragmentByTag(OcafeMainFragment.D);
                return j0 instanceof OcafeDrawerFragment ? ((OcafeDrawerFragment)j0) : null;
            }
        }
        return null;
    }

    public static final void access$onMainListAction(OcafeMainFragment ocafeMainFragment0, x x0) {
        ocafeMainFragment0.getClass();
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.l) {
            Context context0 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            String s = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.l)x0).getUrl();
            Bc.d.INSTANCE.openCafeSchemeOrWebBrowserActivity(context0, s);
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.banner, null, null, null, 14, null);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.m) {
            Context context1 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            LatestPost latestPost0 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.m)x0).getLatestPost();
            if(!OtableActivity.Companion.startActivityByLatestPost(context1, latestPost0)) {
                return;
            }
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.comment_view_btn, null, null, null, 14, null);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.n) {
            T.checkPublicProfile$default(ocafeMainFragment0.getOcafeUserStatusController(), null, new net.daum.android.cafe.v5.presentation.screen.ocafe.d(0, x0, ocafeMainFragment0), 1, null);
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.category_table_favorite_btn, null, null, null, 14, null);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.o) {
            ActionType ocafeLabel$ActionType0 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.o)x0).getAction();
            Context context2 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context2, "requireContext(...)");
            ocafeLabel$ActionType0.click(context2);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.p) {
            Context context3 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context3, "requireContext(...)");
            long v = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.p)x0).getTableId();
            ocafeMainFragment0.startActivity(OtableActivity.Companion.newIntentForHome(context3, v));
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.category_table_title, null, null, null, 14, null);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.q) {
            Context context4 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context4, "requireContext(...)");
            long v1 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.q)x0).getPost().getTableId();
            String s1 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.q)x0).getPost().getPostId();
            ocafeMainFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context4, v1, s1, null, null, 24, null));
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.category_table_post, null, null, null, 14, null);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.r) {
            Context context5 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context5, "requireContext(...)");
            long v2 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.r)x0).getLatestPost().getTableId();
            String s2 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.r)x0).getLatestPost().getPostId();
            ocafeMainFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context5, v2, s2, null, null, 24, null));
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.favorite_feed, null, null, null, 14, null);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.s) {
            Context context6 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context6, "requireContext(...)");
            long v3 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.s)x0).getPost().getTableId();
            String s3 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.s)x0).getPost().getPostId();
            ocafeMainFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context6, v3, s3, null, null, 24, null));
            Map map0 = new net.daum.android.cafe.external.tiara.a().tableId(String.valueOf(((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.s)x0).getPost().getTableId())).postId(((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.s)x0).getPost().getPostId()).build();
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.recommend_table_post, null, null, map0, 6, null);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.t) {
            Context context7 = ocafeMainFragment0.requireContext();
            A.checkNotNullExpressionValue(context7, "requireContext(...)");
            long v4 = ((net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.t)x0).getLatestPost().getTableId();
            ocafeMainFragment0.startActivity(OtableActivity.Companion.newIntentForHome(context7, v4));
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.favorite_table_profile, null, null, null, 14, null);
            return;
        }
        if(x0 instanceof net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.u) {
            T.checkPublicProfile$default(ocafeMainFragment0.getOcafeUserStatusController(), null, new net.daum.android.cafe.v5.presentation.screen.ocafe.d(ocafeMainFragment0, x0, 1), 1, null);
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.recommend_btn, null, null, null, 14, null);
            return;
        }
        if(x0 instanceof v) {
            T.checkPublicProfile$default(ocafeMainFragment0.getOcafeUserStatusController(), null, new net.daum.android.cafe.v5.presentation.screen.ocafe.d(ocafeMainFragment0, x0, 2), 1, null);
            CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.category_table_noti_btn, null, null, null, 14, null);
            return;
        }
        if(!(x0 instanceof w)) {
            throw new NoWhenBranchMatchedException();
        }
        Context context8 = ocafeMainFragment0.requireContext();
        A.checkNotNullExpressionValue(context8, "requireContext(...)");
        long v5 = ((w)x0).getTable().getTableId();
        ocafeMainFragment0.startActivity(OtableActivity.Companion.newIntentForHome(context8, v5));
        Map map1 = new net.daum.android.cafe.external.tiara.a().tableId(String.valueOf(((w)x0).getTable().getTableId())).build();
        CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.recommend_table_title, null, null, map1, 6, null);
    }

    public static final void access$onMainNavigationAction(OcafeMainFragment ocafeMainFragment0, OcafeMainNavigationAction ocafeMainNavigationAction0) {
        ocafeMainFragment0.getClass();
        switch(g.$EnumSwitchMapping$0[ocafeMainNavigationAction0.ordinal()]) {
            case 1: {
                ocafeMainFragment0.q().requestCreateTable();
                CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.create_btn_2, null, null, null, 14, null);
                return;
            }
            case 2: {
                ocafeMainFragment0.q().requestOpenOcafeDrawer();
                CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.profile_slide_menu, null, null, null, 14, null);
                return;
            }
            case 3: {
                Context context0 = ocafeMainFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                Post searchTargetInitParam$Post0 = new Post(SearchTarget.Table, null, 2, null);
                ocafeMainFragment0.startActivity(SearchActivity.Companion.newIntentForOcafe(context0, searchTargetInitParam$Post0));
                CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.search_btn_2, null, null, null, 14, null);
                return;
            }
            case 4: {
                ocafeMainFragment0.q().clearOcafeDataStore();
                return;
            }
            case 5: {
                EditText editText0 = new EditText(ocafeMainFragment0.requireContext());
                Context context1 = ocafeMainFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                new xd.m(context1, 0, 2, null).setTitle("테이블 ID").setView(editText0).setPositiveButton(Z0.ok, new net.daum.android.cafe.v5.presentation.screen.ocafe.c(editText0, ocafeMainFragment0)).show();
                return;
            }
            case 6: {
                Context context2 = ocafeMainFragment0.requireContext();
                A.checkNotNullExpressionValue(context2, "requireContext(...)");
                ocafeMainFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.d.newIntent$default(OcafeSearchShotActivity.Companion, context2, "", null, 4, null));
                return;
            }
            case 7: {
                ocafeMainFragment0.q().setCreateTableLimitForThisUser(LimitTypeOfUserModel.TOTAL);
                return;
            }
            case 8: {
                ocafeMainFragment0.q().setCreateTableLimitForThisUser(LimitTypeOfUserModel.DAILY);
                return;
            }
            case 9: {
                ocafeMainFragment0.q().setCreateTableLimitForThisUser(LimitTypeOfUserModel.UNLIMITED);
                return;
            }
            case 10: {
                CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.table_explore_top_btn, null, null, null, 14, null);
                Context context3 = ocafeMainFragment0.requireContext();
                A.checkNotNullExpressionValue(context3, "requireContext(...)");
                ocafeMainFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.e.newIntent$default(OcafeTableExploreActivity.Companion, context3, null, 2, null));
                return;
            }
            case 11: {
                CafeBaseFragment.clickCode$default(ocafeMainFragment0, Layer.write_btn, null, null, null, 14, null);
                T.checkPublicProfile$default(ocafeMainFragment0.getOcafeUserStatusController(), null, new net.daum.android.cafe.v5.presentation.screen.ocafe.h(ocafeMainFragment0, 1), 1, null);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final d getFavoriteStateEventBus() {
        d d0 = this.favoriteStateEventBus;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("favoriteStateEventBus");
        return null;
    }

    public final OcafeUserStatusController getOcafeUserStatusController() {
        OcafeUserStatusController ocafeUserStatusController0 = this.ocafeUserStatusController;
        if(ocafeUserStatusController0 != null) {
            return ocafeUserStatusController0;
        }
        A.throwUninitializedPropertyAccessException("ocafeUserStatusController");
        return null;
    }

    public final e getPostUpdateEventBus() {
        e e0 = this.postUpdateEventBus;
        if(e0 != null) {
            return e0;
        }
        A.throwUninitializedPropertyAccessException("postUpdateEventBus");
        return null;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public StatusBarType getStatusBarType() {
        return this.x;
    }

    public final HomeMainTooltip getTooltip() {
        HomeMainTooltip homeMainTooltip0 = this.tooltip;
        if(homeMainTooltip0 != null) {
            return homeMainTooltip0;
        }
        A.throwUninitializedPropertyAccessException("tooltip");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.A;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.z;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.a
    public void onAttach(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super.onAttach(context0);
        r r0 = this.getPostUpdateEventBus().getEvents();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OcafeMainFragment.observeEventBus.1(this, null), 2, null);
        U u0 = this.getFavoriteStateEventBus().getEvents();
        y y1 = this.getLifecycle();
        A.checkNotNullExpressionValue(y1, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(u0, y1, null, new OcafeMainFragment.observeEventBus.2(this, null), 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.q().init(new net.daum.android.cafe.v5.presentation.screen.ocafe.v(this, 2));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.p().event(new net.daum.android.cafe.activity.homemain.d(1));
        this.q().setBadgeVisible(false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.p().event(new net.daum.android.cafe.activity.homemain.d(0));
        this.getTooltip().showEmphasizedSearchIconIfNeeded(new net.daum.android.cafe.v5.presentation.screen.ocafe.w(this, 1));
        this.q().showWriteFirstTooltip();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        Q0 q00;
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        O o0 = this.requireActivity();
        A.checkNotNull(o0, "null cannot be cast to non-null type net.daum.android.cafe.activity.homemain.HomeMainActivity");
        net.daum.android.cafe.extension.r.doOnDrawerStateChanged$default(((HomeMainActivity)o0).getDrawerLayout(), false, new net.daum.android.cafe.v5.presentation.screen.ocafe.e(this), 1, null);
        O o1 = this.getActivity();
        if(o1 == null) {
            q00 = null;
        }
        else {
            A0 a00 = o1.getSupportFragmentManager();
            q00 = a00 == null ? null : a00.beginTransaction();
        }
        if(q00 != null) {
            Q0 q01 = q00.replace(T0.drawer_right_ocafe, new OcafeDrawerFragment(), OcafeMainFragment.D);
            if(q01 != null) {
                q01.commitAllowingStateLoss();
            }
        }
        L.launchWithLifecycle$default(((OcafeDrawerViewModel)this.v.getValue(this, OcafeMainFragment.C[0])), this, null, new OcafeMainFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.q().getShowProfileGuideEvent(), this, null, new OcafeMainFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(((OcafeFavoriteViewModel)this.w.getValue(this, OcafeMainFragment.C[1])).getFavoriteStateChangedEvent(), this, null, new OcafeMainFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getEventFlow(), this, null, new OcafeMainFragment.observeFlow.1(this, null), 2, null);
    }

    public final HomeMainActivityViewModel p() {
        return (HomeMainActivityViewModel)this.u.getValue();
    }

    public final OcafeViewModel q() {
        return (OcafeViewModel)this.y.getValue(this, OcafeMainFragment.C[2]);
    }

    public final void setFavoriteStateEventBus(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.favoriteStateEventBus = d0;
    }

    public final void setOcafeUserStatusController(OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(ocafeUserStatusController0, "<set-?>");
        this.ocafeUserStatusController = ocafeUserStatusController0;
    }

    public final void setPostUpdateEventBus(e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.postUpdateEventBus = e0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public void setStatusBarType(StatusBarType statusBarType0) {
        A.checkNotNullParameter(statusBarType0, "<set-?>");
        this.x = statusBarType0;
    }

    public final void setTooltip(HomeMainTooltip homeMainTooltip0) {
        A.checkNotNullParameter(homeMainTooltip0, "<set-?>");
        this.tooltip = homeMainTooltip0;
    }
}

