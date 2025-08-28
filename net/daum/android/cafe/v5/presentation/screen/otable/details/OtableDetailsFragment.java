package net.daum.android.cafe.v5.presentation.screen.otable.details;

import Ib.C0;
import Qb.m;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.os.f;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.Y;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import kotlin.t;
import kotlin.text.T;
import n1.c;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.D;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.X;
import net.daum.android.cafe.extension.Z;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.model.JoinCondition;
import net.daum.android.cafe.v5.presentation.model.Otable;
import net.daum.android.cafe.v5.presentation.model.OtableDetails;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'2\b\u0010(\u001A\u0004\u0018\u00010)2\b\u0010*\u001A\u0004\u0018\u00010+H\u0016J\u001A\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020%2\b\u0010*\u001A\u0004\u0018\u00010+H\u0016J\u0010\u0010/\u001A\u00020-2\u0006\u0010\u001B\u001A\u00020\u001AH\u0002J\b\u00100\u001A\u00020-H\u0002J\u0010\u00101\u001A\u00020-2\u0006\u00102\u001A\u000203H\u0002J\u0010\u00104\u001A\u00020-2\u0006\u00105\u001A\u000206H\u0002J\u001A\u00107\u001A\u00020-2\b\u00108\u001A\u0004\u0018\u0001092\u0006\u0010:\u001A\u00020;H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u001B\u0010\u0010\u001A\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000F\u001A\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001A\u00020\u0016X\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R+\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u0019\u001A\u00020\u001A8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001A\u0004\b\u001C\u0010\u001D\"\u0004\b\u001E\u0010\u001FR\u000E\u0010\"\u001A\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableDetailsFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableDetailsViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableDetailsViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "ocafeFavoriteViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "getOcafeFavoriteViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "ocafeFavoriteViewModel$delegate", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOtableDetailsBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOtableDetailsBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOtableDetailsBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "format", "Ljava/text/DecimalFormat;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "observeViewModel", "bind", "otableDetails", "Lnet/daum/android/cafe/v5/presentation/model/OtableDetails;", "updateBottomInfo", "bottomInfoType", "Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableDetailsViewModel$BottomInfoType;", "setResult", "otableHome", "Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableDetailsFragment extends a {
    public static final int $stable = 0;
    public static final h Companion = null;
    public static final String REQUEST_KEY = "OTABLE_DETAILS_REQUEST_KEY";
    public final l r;
    public final OtableDetailsFragment.special..inlined.cafeViewModels.default.1 s;
    public final OtableDetailsFragment.special..inlined.cafeViewModels.default.2 t;
    public final n u;
    public final i v;
    public final DecimalFormat w;
    public static final z[] x;

    static {
        OtableDetailsFragment.x = new z[]{com.google.common.base.z.t(OtableDetailsFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableDetailsViewModel;", 0), com.google.common.base.z.t(OtableDetailsFragment.class, "ocafeFavoriteViewModel", "getOcafeFavoriteViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", 0), androidx.compose.ui.contentcapture.a.z(OtableDetailsFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOtableDetailsBinding;", 0)};
        OtableDetailsFragment.Companion = new h(null);
        OtableDetailsFragment.$stable = 8;
    }

    public OtableDetailsFragment() {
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
        e e0 = new e(this, 1);
        P p0 = new P(this);
        this.s = new OtableDetailsFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, e0, null);
        O o0 = new O(this);
        this.t = new OtableDetailsFragment.special..inlined.cafeViewModels.default.2(new Ref.ObjectRef(), this, o0, null, null, null);
        this.u = new n(Section.table, Page.table_profile, null, true, false, 20, null);
        this.v = k.autoCleared(this);
        this.w = new DecimalFormat("#,###");
    }

    public static final void access$bind(OtableDetailsFragment otableDetailsFragment0, OtableDetails otableDetails0) {
        String s3;
        otableDetailsFragment0.getClass();
        Otable otable0 = otableDetails0.getTable();
        C0 c00 = otableDetailsFragment0.m();
        A.checkNotNullExpressionValue(c00.ivOtableIcon, "ivOtableIcon");
        String s = otableDetails0.getTable().getImage().getMedium();
        Qb.z z0 = Qb.z.Companion.getBorderCircle().placeholder(S0.img_placeholder_table_oval_75_75);
        m.loadImage$default(c00.ivOtableIcon, s, z0, null, null, null, 28, null);
        Context context0 = otableDetailsFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        String s1 = otable0.tableName(context0);
        otableDetailsFragment0.m().navigationBar.setTitleText(s1);
        otableDetailsFragment0.m().tvOtableName.setText(s1);
        C0 c01 = otableDetailsFragment0.m();
        A.checkNotNullExpressionValue(c01.tvOtableDescription, "tvOtableDescription");
        X.setTextWithCafeLinkify(c01.tvOtableDescription, otable0.getDescription());
        ViewKt.setVisibleOrGone(otableDetailsFragment0.m().btnOtableModify, otableDetails0.getTable().getModifiable());
        JoinCondition joinCondition0 = otable0.getJoinCondition();
        String s2 = "";
        if(joinCondition0 == null) {
            s3 = "";
        }
        else {
            Context context1 = otableDetailsFragment0.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            s3 = joinCondition0.toGenderYearString(context1);
            if(s3 == null) {
                s3 = "";
            }
        }
        JoinCondition joinCondition1 = otable0.getJoinCondition();
        if(joinCondition1 != null) {
            Context context2 = otableDetailsFragment0.requireContext();
            A.checkNotNullExpressionValue(context2, "requireContext(...)");
            String s4 = joinCondition1.toUniversityString(context2);
            if(s4 != null) {
                s2 = s4;
            }
        }
        otableDetailsFragment0.m().tvEnterConditionDescription.setText(s3);
        otableDetailsFragment0.m().tvEnterConditionUniversityDescription.setText(s2);
        C0 c02 = otableDetailsFragment0.m();
        boolean z1 = T.isBlank(s3);
        boolean z2 = true;
        ViewKt.setVisibleOrGone(c02.tvEnterConditionDescription, !z1);
        C0 c03 = otableDetailsFragment0.m();
        boolean z3 = T.isBlank(s2);
        ViewKt.setVisibleOrGone(c03.tvEnterConditionUniversityDescription, !z3);
        C0 c04 = otableDetailsFragment0.m();
        String s5 = K.defaultMobileDate(Tb.l.toDate(otable0.getCreatedAt()));
        c04.tvCreatedAtDescription.setText(s5);
        otableDetailsFragment0.m().tvCreatorDescription.setText(otable0.getCreator().getNickname());
        C0 c05 = otableDetailsFragment0.m();
        String s6 = otableDetailsFragment0.w.format(otable0.getTotalPostCount());
        c05.tvPostCountDescription.setText(s6);
        C0 c06 = otableDetailsFragment0.m();
        String s7 = otableDetailsFragment0.w.format(otable0.getFavoriteCount());
        c06.tvFavoriteDescription.setText(s7);
        C0 c07 = otableDetailsFragment0.m();
        String s8 = x.getFormattedCountWithMaxAppendUnit(otable0.getGuestCount(), 0x98967F);
        c07.tvGuestDescription.setText(s8);
        TextView textView0 = otableDetailsFragment0.m().tvCreatedAt;
        A.checkNotNullExpressionValue(textView0, "tvCreatedAt");
        Z.updateMargins$default(textView0, 0, D.dp2px(((int)(otable0.getTableType().isCertified() ? 15 : 19))), 0, 0, 13, null);
        boolean z4 = otable0.getTableType().isCertified();
        ViewKt.setVisibleOrGone(otableDetailsFragment0.m().groupIsCertifiedToVisible, z4);
        ViewKt.setVisibleOrGone(otableDetailsFragment0.m().groupIsCertifiedToGone, !z4);
        TextView textView1 = otableDetailsFragment0.m().tvEditWriteCondition;
        if(!otableDetails0.getTable().getModifiable() || z4) {
            z2 = false;
        }
        ViewKt.setVisibleOrGone(textView1, z2);
        C0 c08 = otableDetailsFragment0.m();
        A.checkNotNullExpressionValue(c08.tvEditWriteCondition, "tvEditWriteCondition");
        net.daum.android.cafe.v5.presentation.screen.otable.details.c c0 = new net.daum.android.cafe.v5.presentation.screen.otable.details.c(otableDetailsFragment0, 0);
        ViewKt.onClick$default(c08.tvEditWriteCondition, 0L, 0, false, false, false, c0, 0x1F, null);
        ViewKt.setVisibleOrGone(otableDetailsFragment0.m().tvGoToSuspendProfileList, otableDetails0.getTable().getModifiable());
        ViewKt.setVisibleOrGone(otableDetailsFragment0.m().tvSuspendProfileList, otableDetails0.getTable().getModifiable());
        C0 c09 = otableDetailsFragment0.m();
        A.checkNotNullExpressionValue(c09.tvGoToSuspendProfileList, "tvGoToSuspendProfileList");
        net.daum.android.cafe.v5.presentation.screen.otable.details.c c1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.c(otableDetailsFragment0, 1);
        ViewKt.onClick$default(c09.tvGoToSuspendProfileList, 0L, 0, false, false, false, c1, 0x1F, null);
        otableDetailsFragment0.m().tvWriteConditionDescription.setText((otableDetails0.getTable().getTableType() == TableType.Personal ? otableDetailsFragment0.getString(Z0.OtableDetailsFragment_write_condition_personal) : otableDetailsFragment0.getString(Z0.OtableDetailsFragment_write_condition_none)));
        ViewKt.setVisibleOrGone(otableDetailsFragment0.m().btnOtableClose, otable0.getCloseable());
    }

    public static final C0 access$getBinding(OtableDetailsFragment otableDetailsFragment0) {
        return otableDetailsFragment0.m();
    }

    public static final OtableDetailsViewModel access$getViewModel(OtableDetailsFragment otableDetailsFragment0) {
        return otableDetailsFragment0.n();
    }

    public static final void access$setResult(OtableDetailsFragment otableDetailsFragment0, OtableHome otableHome0, FavoriteState favoriteState0) {
        otableDetailsFragment0.getClass();
        Y.setFragmentResult(otableDetailsFragment0, "OTABLE_DETAILS_REQUEST_KEY", f.bundleOf(new Pair[]{t.to("TABLE_HOME", otableHome0), t.to("IS_FAVORITE", favoriteState0)}));
    }

    public static final void access$updateBottomInfo(OtableDetailsFragment otableDetailsFragment0, BottomInfoType otableDetailsViewModel$BottomInfoType0) {
        otableDetailsFragment0.getClass();
        switch(net.daum.android.cafe.v5.presentation.screen.otable.details.i.$EnumSwitchMapping$1[otableDetailsViewModel$BottomInfoType0.ordinal()]) {
            case 1: {
                C0 c00 = otableDetailsFragment0.m();
                Context context0 = otableDetailsFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                int v = D.getDimenToPixel(context0, R0.otable_details_bottom_height_report_and_cs);
                c00.clBottomLabel.setMinHeight(v);
                ViewKt.setVisible(otableDetailsFragment0.m().grpReportAndCs);
                ViewKt.setGone(otableDetailsFragment0.m().tvGuideMessageForClose);
                C0 c01 = otableDetailsFragment0.m();
                A.checkNotNullExpressionValue(c01.btnReport, "btnReport");
                net.daum.android.cafe.v5.presentation.screen.otable.details.c c0 = new net.daum.android.cafe.v5.presentation.screen.otable.details.c(otableDetailsFragment0, 2);
                ViewKt.onClick$default(c01.btnReport, 0L, 0, false, false, false, c0, 0x1F, null);
                C0 c02 = otableDetailsFragment0.m();
                A.checkNotNullExpressionValue(c02.btnCustomerCenter, "btnCustomerCenter");
                net.daum.android.cafe.v5.presentation.screen.otable.details.c c1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.c(otableDetailsFragment0, 3);
                ViewKt.onClick$default(c02.btnCustomerCenter, 0L, 0, false, false, false, c1, 0x1F, null);
                return;
            }
            case 2: {
                C0 c03 = otableDetailsFragment0.m();
                Context context1 = otableDetailsFragment0.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                int v1 = D.getDimenToPixel(context1, R0.otable_details_bottom_height_for_close_guide);
                c03.clBottomLabel.setMinHeight(v1);
                ViewKt.setGone(otableDetailsFragment0.m().grpReportAndCs);
                ViewKt.setVisible(otableDetailsFragment0.m().tvGuideMessageForClose);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.u;
    }

    public final C0 m() {
        return (C0)this.v.getValue(this, OtableDetailsFragment.x[2]);
    }

    public final OtableDetailsViewModel n() {
        return (OtableDetailsViewModel)this.s.getValue(this, OtableDetailsFragment.x[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        C0 c00 = C0.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(c00, "inflate(...)");
        this.v.setValue(this, OtableDetailsFragment.x[2], c00);
        View view0 = this.m().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        C0 c00 = C0.bind(view0);
        A.checkNotNullExpressionValue(c00, "bind(...)");
        this.v.setValue(this, OtableDetailsFragment.x[2], c00);
        C0 c01 = this.m();
        c01.navigationBar.setTemplate(NavigationBarTemplate.OTABLE_DETAILS);
        c01.navigationBar.setTitleVisibility(false);
        net.daum.android.cafe.v5.presentation.screen.otable.details.f f0 = new net.daum.android.cafe.v5.presentation.screen.otable.details.f(this, 0);
        c01.navigationBar.setMenuClickListener(f0);
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        net.daum.android.cafe.util.linkable.a a0 = net.daum.android.cafe.util.linkable.a.Companion.getInstance(context0);
        c01.tvOtableDescription.setMovementMethod(a0);
        A.checkNotNullExpressionValue(c01.btnOtableModify, "btnOtableModify");
        net.daum.android.cafe.v5.presentation.screen.otable.details.c c0 = new net.daum.android.cafe.v5.presentation.screen.otable.details.c(this, 4);
        ViewKt.onClick$default(c01.btnOtableModify, 0L, 0, false, false, false, c0, 0x1F, null);
        A.checkNotNullExpressionValue(c01.btnOtableClose, "btnOtableClose");
        net.daum.android.cafe.v5.presentation.screen.otable.details.c c1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.c(this, 5);
        ViewKt.onClick$default(c01.btnOtableClose, 0L, 0, false, false, false, c1, 0x1F, null);
        g g0 = new g(c01);
        c01.svOtableDetails.setOnScrollChangeListener(g0);
        String s = this.getString(Z0.change);
        A.checkNotNullExpressionValue(s, "getString(...)");
        SpannableString spannableString0 = new SpannableString(s);
        spannableString0.setSpan(new UnderlineSpan(), 0, s.length(), 0);
        c01.tvEditWriteCondition.setText(spannableString0);
        String s1 = this.getString(Z0.ok_only_kor);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        SpannableString spannableString1 = new SpannableString(s1);
        spannableString1.setSpan(new UnderlineSpan(), 0, s1.length(), 0);
        c01.tvGoToSuspendProfileList.setText(spannableString1);
        FlowKt.launchWithLifecycle$default(this.n().getBottomInfoType(), this, null, new OtableDetailsFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(((OcafeFavoriteViewModel)this.t.getValue(this, OtableDetailsFragment.x[1])).getFavoriteStateChangedEvent(), this, null, new OtableDetailsFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getOtableDetailsFlow(), this, null, new OtableDetailsFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getFavoriteStateLiveData(), this, null, new OtableDetailsFragment.observeViewModel.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getReportEvent(), this, null, new OtableDetailsFragment.observeViewModel.5(this, null), 2, null);
        this.n().fetchOtableDetails();
    }
}

