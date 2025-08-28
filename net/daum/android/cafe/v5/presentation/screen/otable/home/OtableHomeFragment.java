package net.daum.android.cafe.v5.presentation.screen.otable.home;

import Ib.D0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.activity.result.f;
import androidx.compose.runtime.internal.b;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.I0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.fragment.app.Y;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.y;
import androidx.navigation.fragment.g;
import j.p;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.s;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.model.OtableSimplified;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity;
import net.daum.android.cafe.v5.presentation.screen.view.o;
import net.daum.android.cafe.widget.FavoriteButton;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

@Metadata(d1 = {"\u0000\u00B8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0007\u0018\u0000 k2\u00020\u0001:\u0001kB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\n\u0010-\u001A\u0004\u0018\u00010.H\u0002J\u0012\u00103\u001A\u0002042\b\u00105\u001A\u0004\u0018\u000106H\u0016J$\u00107\u001A\u0002082\u0006\u00109\u001A\u00020:2\b\u0010;\u001A\u0004\u0018\u00010<2\b\u00105\u001A\u0004\u0018\u000106H\u0016J\u0010\u0010=\u001A\u0002042\u0006\u0010\u001B\u001A\u00020\u001AH\u0002J\u0010\u0010>\u001A\u0002042\u0006\u0010?\u001A\u00020@H\u0002J\b\u0010A\u001A\u000204H\u0002J\u0010\u0010B\u001A\u0002042\u0006\u0010C\u001A\u000208H\u0002J\u0010\u0010D\u001A\u0002042\u0006\u0010\u001B\u001A\u00020\u001AH\u0002J\u0010\u0010E\u001A\u0002042\u0006\u0010F\u001A\u00020GH\u0002J\u0010\u0010H\u001A\u0002042\u0006\u0010\u001B\u001A\u00020\u001AH\u0002J\b\u0010I\u001A\u000204H\u0002J\b\u0010J\u001A\u000204H\u0002J\b\u0010K\u001A\u000204H\u0002J\b\u0010L\u001A\u000204H\u0002J\u0010\u0010M\u001A\u0002042\u0006\u0010N\u001A\u00020OH\u0002J\u0010\u0010P\u001A\u0002042\u0006\u0010Q\u001A\u00020OH\u0002J\b\u0010R\u001A\u000204H\u0002J\b\u0010S\u001A\u000204H\u0002J\b\u0010T\u001A\u000204H\u0002J\b\u0010U\u001A\u000204H\u0002J\b\u0010V\u001A\u000204H\u0002J\u0010\u0010W\u001A\u0002042\u0006\u0010X\u001A\u00020YH\u0002J\u0010\u0010Z\u001A\u0002042\u0006\u0010[\u001A\u00020OH\u0002J\u0010\u0010\\\u001A\u0002042\u0006\u0010X\u001A\u00020YH\u0002J\u0018\u0010]\u001A\u0002042\u0006\u0010^\u001A\u00020_2\u0006\u0010`\u001A\u00020OH\u0002J\u0010\u0010a\u001A\u0002042\u0006\u0010b\u001A\u00020cH\u0002J\u0014\u0010d\u001A\u00020e*\u00020_2\u0006\u0010`\u001A\u00020OH\u0003J\u0010\u0010f\u001A\u0002042\u0006\u0010g\u001A\u00020hH\u0002J\b\u0010i\u001A\u000204H\u0016J\b\u0010j\u001A\u000204H\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u001B\u0010\u0010\u001A\u00020\u00118BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0014\u0010\u000F\u001A\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001A\u00020\u0016X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R+\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0019\u001A\u00020\u001A8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b \u0010!\u001A\u0004\b\u001C\u0010\u001D\"\u0004\b\u001E\u0010\u001FR\u001D\u0010\"\u001A\u0004\u0018\u00010#8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b&\u0010\t\u001A\u0004\b$\u0010%R\u001E\u0010\'\u001A\u00020(8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001C\u0010/\u001A\u0010\u0012\f\u0012\n 2*\u0004\u0018\u0001010100X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006l\u00B2\u0006\n\u0010m\u001A\u00020nX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "ocafeFavoriteActivityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "getOcafeFavoriteActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "ocafeFavoriteActivityViewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeViewModel;", "viewModel$delegate", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOtableHomeBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOtableHomeBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOtableHomeBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "onLinkTouchEventListener", "Lnet/daum/android/cafe/util/linkable/CafeLinkMovementTouchListener;", "getOnLinkTouchEventListener", "()Lnet/daum/android/cafe/util/linkable/CafeLinkMovementTouchListener;", "onLinkTouchEventListener$delegate", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "getProfileIconLayout", "Lnet/daum/android/cafe/v5/presentation/screen/view/OcafeProfileImageLayout;", "onResultForWrite", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initView", "onOtableHomeTabAction", "action", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/composable/OtableHomeTabAction;", "initFragmentResultListener", "showMenu", "anchor", "initHeaderAnimation", "updateNavigationBarLayout", "expandedPercent", "", "initViewPager", "initOnClick", "navigateToTableInfo", "observeViewModel", "onClickFavorite", "updateFavoriteIcon", "isFavorite", "", "updateNoticeIcon", "isNoticeNewPost", "startOtableWriteActivity", "inviteTableViaKakaoTalk", "shareTableUrl", "reportTable", "reportTestNotAllowedUser", "onUpdateTableInfo", "otableHome", "Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "renderVisibleOrGone", "isVisible", "renderTableInfo", "renderRestrictedTableInfo", "restrictedType", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "isCreator", "updateTableBadge", "tableType", "Lnet/daum/android/cafe/v5/presentation/model/TableType;", "restrictedTableDesc", "", "clickCodeForTab", "layer", "Lnet/daum/android/cafe/external/tiara/Layer;", "onResume", "onPause", "Companion", "app_prodRelease", "state", "Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeBottomTabBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableHomeFragment extends a {
    public static final int $stable;
    public static final i Companion;
    public MainTabBarController mainTabBarController;
    public final l r;
    public final OtableHomeFragment.special..inlined.cafeActivityViewModels.default.1 s;
    public final OtableHomeFragment.special..inlined.cafeViewModels.default.1 t;
    public final n u;
    public final net.daum.android.cafe.util.i v;
    public final l w;
    public final f x;
    public static final z[] y;

    static {
        OtableHomeFragment.y = new z[]{com.google.common.base.z.t(OtableHomeFragment.class, "ocafeFavoriteActivityViewModel", "getOcafeFavoriteActivityViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", 0), com.google.common.base.z.t(OtableHomeFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/home/OtableHomeViewModel;", 0), androidx.compose.ui.contentcapture.a.z(OtableHomeFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOtableHomeBinding;", 0)};
        OtableHomeFragment.Companion = new i(null);
        OtableHomeFragment.$stable = 8;
    }

    public OtableHomeFragment() {
        super();
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableViewModel.class), new U7.a() {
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
        this.s = new OtableHomeFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        h h0 = new h(this, 5);
        P p0 = new P(this);
        this.t = new OtableHomeFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, h0, null);
        this.u = new n(Section.table, Page.table_home, null, true, false, 20, null);
        this.v = k.autoCleared(this);
        this.w = kotlin.n.lazy(new net.daum.android.cafe.v5.presentation.screen.otable.home.l(this, 2));
        f f0 = this.registerForActivityResult(new p(), new net.daum.android.cafe.v5.presentation.screen.otable.home.f(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.x = f0;
    }

    public static final OtableViewModel access$getActivityViewModel(OtableHomeFragment otableHomeFragment0) {
        return otableHomeFragment0.n();
    }

    public static final o access$getProfileIconLayout(OtableHomeFragment otableHomeFragment0) {
        View view0 = otableHomeFragment0.o().navigationBar.findButtonByType(NavigationButtonType.PROFILE);
        return view0 == null ? null : new o(view0);
    }

    public static final void access$inviteTableViaKakaoTalk(OtableHomeFragment otableHomeFragment0) {
        otableHomeFragment0.p().inviteTableViaKakaoTalk();
    }

    public static final void access$navigateToTableInfo(OtableHomeFragment otableHomeFragment0) {
        otableHomeFragment0.getClass();
        K.navigateSafely$default(g.findNavController(otableHomeFragment0), T0.action_otableHomeFragment_to_otableDetailsFragment, null, null, 6, null);
        CafeBaseFragment.clickCode$default(otableHomeFragment0, Layer.table_profile, null, null, null, 14, null);
    }

    public static final void access$reportTestNotAllowedUser(OtableHomeFragment otableHomeFragment0) {
        otableHomeFragment0.p().reportTestNotAllowedUser();
    }

    public static final void access$shareTableUrl(OtableHomeFragment otableHomeFragment0) {
        otableHomeFragment0.p().shareTableUrl();
        OtableHomeFragment.m(Layer.share_btn);
    }

    public static final void access$startOtableWriteActivity(OtableHomeFragment otableHomeFragment0) {
        otableHomeFragment0.getClass();
        Context context0 = otableHomeFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        long v = otableHomeFragment0.n().getTableId();
        OtableSimplified otableSimplified0 = otableHomeFragment0.n().getTable();
        Context context1 = otableHomeFragment0.requireContext();
        A.checkNotNullExpressionValue(context1, "requireContext(...)");
        String s = otableSimplified0.tableName(context1);
        TableType tableType0 = otableHomeFragment0.p().getTableType();
        Intent intent0 = OtableWriteActivity.Companion.newIntentForWriteWithTable(context0, v, s, tableType0);
        otableHomeFragment0.x.launch(intent0);
    }

    public static final void access$updateFavoriteIcon(OtableHomeFragment otableHomeFragment0, boolean z) {
        View view0 = otableHomeFragment0.o().navigationBar.findButtonByType(NavigationButtonType.FAVORITE);
        FavoriteButton favoriteButton0 = view0 instanceof FavoriteButton ? ((FavoriteButton)view0) : null;
        if(favoriteButton0 != null) {
            UnSubscribed favoriteState$Favorite$UnSubscribed0 = z ? UnSubscribed.INSTANCE : None.INSTANCE;
            favoriteButton0.setState(favoriteState$Favorite$UnSubscribed0);
        }
    }

    public static final void access$updateNoticeIcon(OtableHomeFragment otableHomeFragment0, boolean z) {
        View view0 = otableHomeFragment0.o().navigationBar.findButtonByType(NavigationButtonType.NOTICE);
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.u;
    }

    public static void m(Layer layer0) {
        t.click$default(Section.table, Page.table_home_tab, layer0, null, null, null, 56, null);
    }

    public final OtableViewModel n() {
        return (OtableViewModel)this.r.getValue();
    }

    public final D0 o() {
        return (D0)this.v.getValue(this, OtableHomeFragment.y[2]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.p().visitOcafeHome();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        D0 d00 = D0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(d00, "inflate(...)");
        z[] arr_z = OtableHomeFragment.y;
        this.v.setValue(this, arr_z[2], d00);
        D0 d01 = this.o();
        d01.navigationBar.setTemplate(NavigationBarTemplate.OTABLE_HOME);
        MainTabBarController mainTabBarController0 = this.getMainTabBarController();
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(0x388FAB32, true, new net.daum.android.cafe.v5.presentation.screen.otable.home.c(this));
        d01.bottomTabBar.setContent(mainTabBarController0, a0);
        e e0 = new e(d01, this);
        d01.ctlHeaderView.addOnLayoutChangeListener(e0);
        s s0 = new s(this, h0.listOf(new Class[]{OtableLatestPostFragment.class, OtablePopularPostFragment.class}), new Pair[0]);
        d01.vpTableContent.setAdapter(s0);
        A.checkNotNullExpressionValue(d01.vpTableContent, "vpTableContent");
        net.daum.android.cafe.extension.P.enforceSingleScrollDirection(d0.getRecyclerView(d01.vpTableContent));
        net.daum.android.cafe.v5.presentation.screen.otable.home.f f0 = new net.daum.android.cafe.v5.presentation.screen.otable.home.f(this);
        new u5.s(d01.tabLayout, d01.vpTableContent, f0).attach();
        net.daum.android.cafe.v5.presentation.screen.otable.home.k k0 = new net.daum.android.cafe.v5.presentation.screen.otable.home.k(this);
        d01.tabLayout.addOnTabSelectedListener(k0);
        this.o().tvTableDescription.setLinksClickable(false);
        D0 d02 = this.o();
        d d0 = new d(this);
        d02.navigationBar.setMenuClickListener(d0);
        D0 d03 = this.o();
        A.checkNotNullExpressionValue(d03.ctlProfileInfo, "ctlProfileInfo");
        OtableHomeFragment.initOnClick.2 otableHomeFragment$initOnClick$20 = new OtableHomeFragment.initOnClick.2(this);
        ViewKt.onClick$default(d03.ctlProfileInfo, 0L, 0, false, false, false, otableHomeFragment$initOnClick$20, 23, null);
        D0 d04 = this.o();
        A.checkNotNullExpressionValue(d04.ctlProfileInfo, "ctlProfileInfo");
        kotlin.reflect.d d1 = G.getOrCreateKotlinClass(Button.class);
        String s1 = this.getString(Z0.acc_otable_move_to_table_info);
        j.applyAccessibilityInfo$default(d04.ctlProfileInfo, d1, null, s1, null, null, null, 58, null);
        D0 d05 = this.o();
        A.checkNotNullExpressionValue(d05.btnGoToModify, "btnGoToModify");
        net.daum.android.cafe.v5.presentation.screen.otable.home.l l0 = new net.daum.android.cafe.v5.presentation.screen.otable.home.l(this, 1);
        ViewKt.onClick$default(d05.btnGoToModify, 0L, 0, false, false, false, l0, 0x1F, null);
        Y.setFragmentResultListener(this, "OTABLE_DETAILS_REQUEST_KEY", new net.daum.android.cafe.v5.presentation.screen.otable.home.g(this, 0));
        Y.setFragmentResultListener(this, "OTABLE_MODIFY_REQUEST_KEY", new net.daum.android.cafe.v5.presentation.screen.otable.home.g(this, 1));
        Y.setFragmentResultListener(this, "OTABLE_POST_REQUEST_KEY", new net.daum.android.cafe.v5.presentation.screen.otable.home.g(this, 2));
        O o0 = this.getActivity();
        OtableActivity otableActivity0 = o0 instanceof OtableActivity ? ((OtableActivity)o0) : null;
        if(otableActivity0 != null) {
            I0 i00 = otableActivity0.getSelectProfileResultListener();
            if(i00 != null) {
                this.getParentFragmentManager().setFragmentResultListener("OCAFE_PROFILE_SELECT_REQUEST_KEY", this, i00);
            }
        }
        FlowKt.launchWithLifecycle$default(this.p().getTryWriteEvent(), this, null, new OtableHomeFragment.observeViewModel.1(this, null), 2, null);
        r r0 = ((OcafeFavoriteViewModel)this.s.getValue(this, arr_z[0])).getFavoriteStateChangedEvent();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OtableHomeFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getOtableEvent(), this, null, new OtableHomeFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getRepresentProfileFlow(), this, null, new OtableHomeFragment.observeViewModel.4(this, null), 2, null);
        this.p().getOtableHomeLiveData().observe(this.getViewLifecycleOwner(), new m(new h(this, 4)));
        FlowKt.launchWithLifecycle$default(this.p().getFavoriteStateFlow(), this, null, new OtableHomeFragment.observeViewModel.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getSendToKakaoLinkEvent(), this, null, new OtableHomeFragment.observeViewModel.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getShareTableUrlEvent(), this, null, new OtableHomeFragment.observeViewModel.8(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getReportEvent(), this, null, new OtableHomeFragment.observeViewModel.9(this, null), 2, null);
        View view0 = this.o().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.n().setDrawerLockMode(1);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.n().setDrawerLockMode(0);
    }

    public final OtableHomeViewModel p() {
        return (OtableHomeViewModel)this.t.getValue(this, OtableHomeFragment.y[1]);
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }
}

