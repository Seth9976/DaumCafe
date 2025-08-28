package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select;

import Bb.c;
import Fa.W;
import Ib.t0;
import U7.l;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Y;
import androidx.navigation.NavController;
import androidx.navigation.fragment.g;
import gd.j;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import u0.h;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\u001A\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u00182\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\u0010\u0010\"\u001A\u00020 2\u0006\u0010#\u001A\u00020$H\u0002J\b\u0010%\u001A\u00020 H\u0002J\u0010\u0010&\u001A\u00020 2\u0006\u0010\'\u001A\u00020(H\u0002J\u0018\u0010)\u001A\u00020 2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\'\u001A\u00020(H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR+\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/select/OcafeCertifiedProfileSelectFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/select/OcafeCertifiedProfileSelectViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/select/OcafeCertifiedProfileSelectViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOcafeCertifiedProfileSelectBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOcafeCertifiedProfileSelectBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOcafeCertifiedProfileSelectBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onItemClick", "item", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$Item;", "onNewClick", "initView", "adapter", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/select/adapter/OcafeProfileSelectAdapter;", "observeViewModel", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCertifiedProfileSelectFragment extends a {
    public static final int $stable = 0;
    public static final b Companion = null;
    public static final String REQUEST_KEY = "OCAFE_PROFILE_SELECT_REQUEST_KEY";
    public final OcafeCertifiedProfileSelectFragment.special..inlined.cafeViewModels.default.1 q;
    public final n r;
    public final i s;
    public static final z[] t;

    static {
        OcafeCertifiedProfileSelectFragment.t = new z[]{com.google.common.base.z.t(OcafeCertifiedProfileSelectFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/select/OcafeCertifiedProfileSelectViewModel;", 0), androidx.compose.ui.contentcapture.a.z(OcafeCertifiedProfileSelectFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOcafeCertifiedProfileSelectBinding;", 0)};
        OcafeCertifiedProfileSelectFragment.Companion = new b(null);
        OcafeCertifiedProfileSelectFragment.$stable = 8;
    }

    public OcafeCertifiedProfileSelectFragment() {
        super();
        O o0 = new O(this);
        this.q = new OcafeCertifiedProfileSelectFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.r = new n(Section.table, Page.member_profile_select, null, true, false, 20, null);
        this.s = k.autoCleared(this);
    }

    public static final void access$onItemClick(OcafeCertifiedProfileSelectFragment ocafeCertifiedProfileSelectFragment0, Item ocafeProfileSelect$Item0) {
        ocafeCertifiedProfileSelectFragment0.n().selectProfile(ocafeProfileSelect$Item0);
        CafeBaseFragment.clickCode$default(ocafeCertifiedProfileSelectFragment0, Layer.verify_profile_list, null, null, null, 14, null);
    }

    public static final void access$onNewClick(OcafeCertifiedProfileSelectFragment ocafeCertifiedProfileSelectFragment0) {
        ocafeCertifiedProfileSelectFragment0.getClass();
        NavController navController0 = g.findNavController(ocafeCertifiedProfileSelectFragment0);
        OcafeProfileCreateOrEditFragment.Companion.navigateToProfileCreate(navController0);
        CafeBaseFragment.clickCode$default(ocafeCertifiedProfileSelectFragment0, Layer.create_btn_2, null, null, null, 14, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.r;
    }

    public final t0 m() {
        return (t0)this.s.getValue(this, OcafeCertifiedProfileSelectFragment.t[1]);
    }

    public final OcafeCertifiedProfileSelectViewModel n() {
        return (OcafeCertifiedProfileSelectViewModel)this.q.getValue(this, OcafeCertifiedProfileSelectFragment.t[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        View view0 = t0.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        t0 t00 = t0.bind(view0);
        A.checkNotNullExpressionValue(t00, "bind(...)");
        this.s.setValue(this, OcafeCertifiedProfileSelectFragment.t[1], t00);
        j j0 = new j(new l() {
            {
                super(1, object0, OcafeCertifiedProfileSelectFragment.class, "onItemClick", "onItemClick(Lnet/daum/android/cafe/v5/presentation/model/OcafeProfileSelect$Item;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Item)object0));
                return L.INSTANCE;
            }

            public final void invoke(Item ocafeProfileSelect$Item0) {
                A.checkNotNullParameter(ocafeProfileSelect$Item0, "p0");
                OcafeCertifiedProfileSelectFragment.access$onItemClick(((OcafeCertifiedProfileSelectFragment)this.receiver), ocafeProfileSelect$Item0);
            }
        }, new U7.a() {
            {
                super(0, object0, OcafeCertifiedProfileSelectFragment.class, "onNewClick", "onNewClick()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                OcafeCertifiedProfileSelectFragment.access$onNewClick(((OcafeCertifiedProfileSelectFragment)this.receiver));
            }
        });
        this.m().navigationBar.setTemplate(NavigationBarTemplate.OCAFE_PROFILE_SELECT);
        t0 t01 = this.m();
        c c0 = new c(this, 28);
        t01.navigationBar.setMenuClickListener(c0);
        this.m().rvCertifiedProfile.setAdapter(j0);
        t0 t02 = this.m();
        Md.c c1 = new Md.c(this.getContext(), S0.divider_ocafe_profile_select);
        t02.rvCertifiedProfile.addItemDecoration(c1);
        this.m().rvCertifiedProfile.setItemAnimator(null);
        t0 t03 = this.m();
        Spanned spanned0 = net.daum.android.cafe.util.z.getTemplateMessage(this.getContext(), Z0.OcafeProfileSelectFragment_description, new String[]{x.toHexColor(h.getColor(this.requireContext(), Q0.type_red))});
        t03.tvDescription.setText(spanned0);
        Y.setFragmentResultListener(this, "RESULT_FOR_OCAFE_PROFILE", new W(this, 15));
        t0 t04 = this.m();
        FlowKt.launchWithLifecycle$default(this.n().getPublicProfileFlow(), this, null, new OcafeCertifiedProfileSelectFragment.observeViewModel.1(t04, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getCertifiedProfileListFlow(), this, null, new OcafeCertifiedProfileSelectFragment.observeViewModel.2(t04, j0, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getSelectedProfileFlow(), this, null, new OcafeCertifiedProfileSelectFragment.observeViewModel.3(t04, null), 2, null);
        this.n().fetchOcafeProfileList();
    }
}

