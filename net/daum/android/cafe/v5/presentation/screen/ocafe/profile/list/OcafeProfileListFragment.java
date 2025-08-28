package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list;

import Ib.z0;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.contentcapture.a;
import androidx.fragment.app.Y;
import ed.d;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\u001A\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u00182\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\u0010\u0010\"\u001A\u00020 2\u0006\u0010#\u001A\u00020$H\u0002J\u0018\u0010%\u001A\u00020 2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010&\u001A\u00020\'H\u0002J\u0018\u0010(\u001A\u00020 2\u0006\u0010\u0010\u001A\u00020\u000F2\u0006\u0010&\u001A\u00020\'H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR+\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/list/OcafeProfileListFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/list/OcafeProfileListViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/list/OcafeProfileListViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOcafeProfileListBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOcafeProfileListBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOcafeProfileListBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onProfileClick", "ocafeProfile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "initView", "adapter", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/list/adapter/OcafeProfileListAdapter;", "observeViewModel", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileListFragment extends c {
    public static final int $stable = 0;
    public static final g Companion = null;
    public static final String REQUEST_KEY = "OCAFE_PROFILE_SELECT_REQUEST_KEY";
    public final OcafeProfileListFragment.special..inlined.cafeViewModels.default.1 q;
    public final n r;
    public final i s;
    public static final z[] t;

    static {
        OcafeProfileListFragment.t = new z[]{com.google.common.base.z.t(OcafeProfileListFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/list/OcafeProfileListViewModel;", 0), a.z(OcafeProfileListFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOcafeProfileListBinding;", 0)};
        OcafeProfileListFragment.Companion = new g(null);
        OcafeProfileListFragment.$stable = 8;
    }

    public OcafeProfileListFragment() {
        super();
        O o0 = new O(this);
        this.q = new OcafeProfileListFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.r = new n(Section.table, Page.member_profile_all, null, true, false, 20, null);
        this.s = k.autoCleared(this);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.r;
    }

    public final OcafeProfileListViewModel m() {
        return (OcafeProfileListViewModel)this.q.getValue(this, OcafeProfileListFragment.t[0]);
    }

    public final void n(OcafeProfile ocafeProfile0) {
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("OCAFE_PROFILE", ocafeProfile0);
        if(this.getActivity() instanceof OcafeProfileListActivity) {
            androidx.fragment.app.O o0 = this.getActivity();
            if(o0 != null) {
                o0.setResult(-1, new Intent().putExtras(bundle0));
            }
            this.f();
            return;
        }
        Y.setFragmentResult(this, "OCAFE_PROFILE_SELECT_REQUEST_KEY", bundle0);
        androidx.navigation.fragment.g.findNavController(this).popBackStack();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        View view0 = z0.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        z0 z00 = z0.bind(view0);
        A.checkNotNullExpressionValue(z00, "bind(...)");
        this.s.setValue(this, OcafeProfileListFragment.t[1], z00);
        d d0 = new d(new f(this, 0));
        z0 z01 = (z0)this.s.getValue(this, OcafeProfileListFragment.t[1]);
        z01.navigationBar.setTemplate(NavigationBarTemplate.OCAFE_PROFILE_LIST);
        Bb.c c0 = new Bb.c(this, 27);
        z01.navigationBar.setMenuClickListener(c0);
        f f0 = new f(this, 1);
        z01.pllPublicProfile.setOnClick(f0);
        z01.rcvCertifiedProfile.setAdapter(d0);
        Md.c c1 = new Md.c(this.getContext(), S0.divider_ocafe_profile_select);
        z01.rcvCertifiedProfile.addItemDecoration(c1);
        z0 z02 = (z0)this.s.getValue(this, OcafeProfileListFragment.t[1]);
        FlowKt.launchWithLifecycle$default(this.m().getPublicProfileFlow(), this, null, new OcafeProfileListFragment.observeViewModel.1(z02, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.m().getShowCertifiedProfileListEvent(), this, null, new OcafeProfileListFragment.observeViewModel.2(z02, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.m().getCertifiedProfileListFlow(), this, null, new OcafeProfileListFragment.observeViewModel.3(z02, d0, null), 2, null);
        this.m().fetchOcafeProfileList();
    }
}

