package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import Fa.W;
import Ib.y0;
import Qb.m;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.f;
import androidx.compose.ui.contentcapture.a;
import androidx.fragment.app.Y;
import j.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.X;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileInfo;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment;
import net.daum.android.cafe.widget.cafelayout.navigationbar.CafeSimpleTopNavigationBar;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import u5.s;

@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J$\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&2\b\u0010\'\u001A\u0004\u0018\u00010(2\b\u0010)\u001A\u0004\u0018\u00010*H\u0016J\u0010\u0010+\u001A\u00020,2\u0006\u0010\u0010\u001A\u00020\u000FH\u0002J\b\u0010-\u001A\u00020,H\u0002J\u0010\u0010.\u001A\u00020,2\u0006\u0010/\u001A\u00020$H\u0002J\u0010\u00100\u001A\u00020,2\u0006\u0010\u0010\u001A\u00020\u000FH\u0002J\b\u00101\u001A\u00020,H\u0002J\b\u00102\u001A\u00020,H\u0002J\u0010\u00103\u001A\u00020,2\u0006\u00104\u001A\u000205H\u0002J\f\u00106\u001A\u00020,*\u000207H\u0002J\u0016\u00108\u001A\u00020,2\f\u00109\u001A\b\u0012\u0004\u0012\u00020;0:H\u0002J$\u0010<\u001A\u0016\u0012\u0004\u0012\u00020>\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020@0?0=2\u0006\u0010A\u001A\u00020;H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR+\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0017\u001A\u0004\u0018\u00010\u0018X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001D\u0010\u0019\u001A\u0004\u0018\u00010\u001A8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001B\u0010\u001CR\u001C\u0010\u001F\u001A\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010!0!0 X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006B"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileInfoFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel;", "activityViewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOcafeProfileInfoBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOcafeProfileInfoBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOcafeProfileInfoBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "tabMediator", "Lcom/google/android/material/tabs/TabLayoutMediator;", "cafeLinkMovementOnTouchListener", "Lnet/daum/android/cafe/util/linkable/CafeLinkMovementTouchListener;", "getCafeLinkMovementOnTouchListener", "()Lnet/daum/android/cafe/util/linkable/CafeLinkMovementTouchListener;", "cafeLinkMovementOnTouchListener$delegate", "Lkotlin/Lazy;", "realNameCheckResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "initFragmentResultListener", "showMenu", "anchor", "initHeaderAnimation", "initOnClick", "observeViewModel", "onLoadProfileInfo", "profileInfo", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileInfo;", "addOnTabSelectedListener", "Lcom/google/android/material/tabs/TabLayout;", "updateTabList", "tabTypeList", "", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileTabType;", "getTabInfoByType", "Lkotlin/Pair;", "", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "tabType", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileInfoFragment extends c {
    public static final int $stable;
    public final OcafeProfileInfoFragment.special..inlined.cafeActivityViewModels.default.1 q;
    public final n r;
    public final i s;
    public s t;
    public final l u;
    public final f v;
    public static final z[] w;

    static {
        OcafeProfileInfoFragment.w = new z[]{com.google.common.base.z.t(OcafeProfileInfoFragment.class, "activityViewModel", "getActivityViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/info/OcafeProfileViewModel;", 0), a.z(OcafeProfileInfoFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOcafeProfileInfoBinding;", 0)};
        OcafeProfileInfoFragment.$stable = 8;
    }

    public OcafeProfileInfoFragment() {
        super();
        this.q = new OcafeProfileInfoFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        this.r = new n(Section.table, Page.member_profile_2, null, true, false, 20, null);
        this.s = k.autoCleared(this);
        this.u = kotlin.n.lazy(new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.f(this, 2));
        f f0 = this.registerForActivityResult(new p(), new g(this));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.v = f0;
    }

    public static final y0 access$getBinding(OcafeProfileInfoFragment ocafeProfileInfoFragment0) {
        return ocafeProfileInfoFragment0.n();
    }

    public static final void access$onLoadProfileInfo(OcafeProfileInfoFragment ocafeProfileInfoFragment0, OcafeProfileInfo ocafeProfileInfo0) {
        int v;
        y0 y00 = ocafeProfileInfoFragment0.n();
        A.checkNotNullExpressionValue(y00.sivProfileIcon, "sivProfileIcon");
        String s = ocafeProfileInfo0.getImage().getMedium();
        Qb.z z0 = Qb.z.Companion.getBorderCropKeepRatio().placeholder(S0.image_default);
        m.loadImage$default(y00.sivProfileIcon, s, z0, null, null, null, 28, null);
        ocafeProfileInfoFragment0.n().tvProfileName.setText(ocafeProfileInfo0.getNickname());
        y0 y01 = ocafeProfileInfoFragment0.n();
        A.checkNotNullExpressionValue(y01.tvProfileDescription, "tvProfileDescription");
        X.setTextWithCafeLinkify(y01.tvProfileDescription, ocafeProfileInfo0.getIntroduction());
        boolean z1 = ocafeProfileInfo0.isMine();
        boolean z2 = ocafeProfileInfo0.isCertified();
        if(z1) {
            ocafeProfileInfoFragment0.n().navigationBar.setTemplate(NavigationBarTemplate.OCAFE_PROFILE_INFO_MY);
            ViewKt.setVisible(ocafeProfileInfoFragment0.n().navigationBar.findButtonByType(NavigationButtonType.SHOW_ALL));
        }
        else {
            ocafeProfileInfoFragment0.n().navigationBar.setTemplate(NavigationBarTemplate.OCAFE_PROFILE_INFO_OTHERS);
            View view0 = ocafeProfileInfoFragment0.n().navigationBar.findButtonByType(NavigationButtonType.REPORT);
            if(view0 != null) {
                view0.setEnabled(!ocafeProfileInfo0.getStatus().isAdminDeleted());
            }
        }
        CafeSimpleTopNavigationBar cafeSimpleTopNavigationBar0 = ocafeProfileInfoFragment0.n().navigationBar;
        if(z1) {
            v = z2 ? Z0.NavigationBar_string_title_ocafe_profile_info_certified : Z0.NavigationBar_string_title_ocafe_profile_info_public;
        }
        else {
            v = Z0.NavigationBar_string_title_ocafe_profile_info;
        }
        cafeSimpleTopNavigationBar0.setTitleText(v);
        ViewKt.setVisibleOrGone(ocafeProfileInfoFragment0.n().ivBadgeCertified, z2);
    }

    public static final void access$updateTabList(OcafeProfileInfoFragment ocafeProfileInfoFragment0, List list0) {
        Pair pair0;
        ocafeProfileInfoFragment0.getClass();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            switch(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.i.$EnumSwitchMapping$1[((OcafeProfileTabType)object0).ordinal()]) {
                case 1: {
                    pair0 = new Pair(ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_articles), OcafeProfilePostsFragment.class);
                    break;
                }
                case 2: {
                    pair0 = new Pair(ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_comments), OcafeProfileCommentsFragment.class);
                    break;
                }
                case 3: {
                    pair0 = new Pair(ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_blocked), OcafeProfileBlockedFragment.class);
                    break;
                }
                case 4: {
                    pair0 = new Pair(ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_created_tables), OcafeProfileCreatedTablesFragment.class);
                    break;
                }
                case 5: {
                    pair0 = new Pair(ocafeProfileInfoFragment0.getString(Z0.OcafeProfileInfoFragment_tab_joined), OcafeProfileJoinedTablesFragment.class);
                    break;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
            arrayList0.add(pair0);
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
        for(Object object1: arrayList0) {
            arrayList1.add(((Class)((Pair)object1).getSecond()));
        }
        net.daum.android.cafe.util.s s0 = new net.daum.android.cafe.util.s(ocafeProfileInfoFragment0, arrayList1, new Pair[0]);
        ocafeProfileInfoFragment0.n().vpProfileContent.setAdapter(s0);
        ocafeProfileInfoFragment0.n().tabLayout.clearOnTabSelectedListeners();
        s s1 = ocafeProfileInfoFragment0.t;
        if(s1 != null) {
            s1.detach();
        }
        y0 y00 = ocafeProfileInfoFragment0.n();
        y0 y01 = ocafeProfileInfoFragment0.n();
        d d0 = new d(arrayList0, 1);
        s s2 = new s(y00.tabLayout, y01.vpProfileContent, d0);
        ocafeProfileInfoFragment0.t = s2;
        s2.attach();
        y0 y02 = ocafeProfileInfoFragment0.n();
        A.checkNotNullExpressionValue(y02.tabLayout, "tabLayout");
        j j0 = new j(ocafeProfileInfoFragment0);
        y02.tabLayout.addOnTabSelectedListener(j0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.r;
    }

    public final OcafeProfileViewModel m() {
        return (OcafeProfileViewModel)this.q.getValue(this, OcafeProfileInfoFragment.w[0]);
    }

    public final y0 n() {
        return (y0)this.s.getValue(this, OcafeProfileInfoFragment.w[1]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        y0 y00 = y0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(y00, "inflate(...)");
        this.s.setValue(this, OcafeProfileInfoFragment.w[1], y00);
        y0 y01 = this.n();
        y01.navigationBar.setTemplate(NavigationBarTemplate.OCAFE_PROFILE_INFO_MY);
        h h0 = new h(y01, this);
        y01.ctlHeaderView.addOnLayoutChangeListener(h0);
        this.n().flBtnEdit.setClipToOutline(true);
        this.n().flWrapperBtnCertification.setClipToOutline(true);
        y0 y02 = this.n();
        Bb.c c0 = new Bb.c(this, 25);
        y02.navigationBar.setMenuClickListener(c0);
        y0 y03 = this.n();
        A.checkNotNullExpressionValue(y03.flBtnRealNameCheck, "flBtnRealNameCheck");
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.f f0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.f(this, 0);
        ViewKt.onClick$default(y03.flBtnRealNameCheck, 0L, 0, false, false, false, f0, 0x1F, null);
        y0 y04 = this.n();
        A.checkNotNullExpressionValue(y04.flBtnMyCertifiedInfo, "flBtnMyCertifiedInfo");
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.f f1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.f(this, 1);
        ViewKt.onClick$default(y04.flBtnMyCertifiedInfo, 0L, 0, false, false, false, f1, 0x1F, null);
        Y.setFragmentResultListener(this, "OCAFE_PROFILE_SELECT_REQUEST_KEY", new W(this, 12));
        FlowKt.launchWithLifecycle$default(this.m().getVisibleTabListEvent(), this, null, new OcafeProfileInfoFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.m().getProfileLookup(), this, null, new OcafeProfileInfoFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.m().getProfileInfo(), this, null, new OcafeProfileInfoFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.m().getShowProfileEditIconEvent(), this, null, new OcafeProfileInfoFragment.observeViewModel.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.m().getCertifyIconTypeEvent(), this, null, new OcafeProfileInfoFragment.observeViewModel.5(this, null), 2, null);
        View view0 = this.n().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }
}

