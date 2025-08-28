package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import Fa.W;
import Ib.E0;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.G;
import androidx.fragment.app.Y;
import androidx.navigation.NavController;
import androidx.navigation.fragment.g;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.photo.t;
import net.daum.android.cafe.activity.photo.w;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0005\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&2\b\u0010\'\u001A\u0004\u0018\u00010(2\b\u0010)\u001A\u0004\u0018\u00010*H\u0016J\u001A\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020$2\b\u0010)\u001A\u0004\u0018\u00010*H\u0016J\b\u0010.\u001A\u00020,H\u0002J\u0010\u0010/\u001A\u00020,2\u0006\u00100\u001A\u000201H\u0002J\b\u00102\u001A\u00020,H\u0002J\b\u00103\u001A\u00020,H\u0002J\u0012\u00104\u001A\u00020,2\b\u00100\u001A\u0004\u0018\u000101H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R+\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u000B8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001E\u0010\u0013\u001A\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001B\u0010\u0019\u001A\u00020\u001A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001D\u0010\u001E\u001A\u0004\b\u001B\u0010\u001CR\u0014\u0010\u001F\u001A\u00020 X\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b!\u0010\"¨\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/details/modify/OtableModifyFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/details/modify/OtableModifyViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/details/modify/OtableModifyViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOtableModifyBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOtableModifyBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOtableModifyBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "pickPhotoProcessorFactory", "Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;", "getPickPhotoProcessorFactory", "()Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;", "setPickPhotoProcessorFactory", "(Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;)V", "pickPhotoProcessor", "Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor;", "getPickPhotoProcessor", "()Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor;", "pickPhotoProcessor$delegate", "Lkotlin/Lazy;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "goToOtableEditName", "name", "", "observeViewModel", "initFragmentResultListener", "renderTableName", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableModifyFragment extends a {
    public static final int $stable = 0;
    public static final e Companion = null;
    public static final int MAX_COUNT_TABLE_DESCRIPTION = 80;
    public static final int MAX_LINES_TABLE_DESCRIPTION = 4;
    public static final String REQUEST_KEY = "OTABLE_MODIFY_REQUEST_KEY";
    public t pickPhotoProcessorFactory;
    public final OtableModifyFragment.special..inlined.cafeViewModels.default.1 r;
    public final i s;
    public final l t;
    public final h u;
    public static final z[] v;

    static {
        OtableModifyFragment.v = new z[]{com.google.common.base.z.t(OtableModifyFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/details/modify/OtableModifyViewModel;", 0), androidx.compose.ui.contentcapture.a.z(OtableModifyFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOtableModifyBinding;", 0)};
        OtableModifyFragment.Companion = new e(null);
        OtableModifyFragment.$stable = 8;
    }

    public OtableModifyFragment() {
        super();
        b b0 = new b(this, 0);
        P p0 = new P(this);
        this.r = new OtableModifyFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, b0, null);
        this.s = k.autoCleared(this);
        this.t = n.lazy(new c(this, 0));
        this.u = new h(this);
    }

    public static final E0 access$getBinding(OtableModifyFragment otableModifyFragment0) {
        return otableModifyFragment0.m();
    }

    public static final void access$goToOtableEditName(OtableModifyFragment otableModifyFragment0, String s) {
        otableModifyFragment0.getClass();
        NavController navController0 = g.findNavController(otableModifyFragment0);
        int v = T0.action_otableModifyFragment_to_ocafeCreateOtableEditNameFragment;
        Bundle bundle0 = new Bundle();
        bundle0.putString("NAME", s);
        bundle0.putBoolean("IS_EDIT", true);
        K.navigateSafely$default(navController0, v, bundle0, null, 4, null);
    }

    public static final void access$renderTableName(OtableModifyFragment otableModifyFragment0, String s) {
        otableModifyFragment0.m().tvOtableName.setText(s);
        if(s != null && s.length() != 0) {
            otableModifyFragment0.m().tvOtableName.setText(s);
            otableModifyFragment0.m().tvOtableName.setTypeface(Typeface.DEFAULT_BOLD);
            E0 e00 = otableModifyFragment0.m();
            int v = u0.h.getColor(otableModifyFragment0.requireContext(), Q0.type_1);
            e00.tvOtableName.setTextColor(v);
            return;
        }
        otableModifyFragment0.m().tvOtableName.setText(Z0.OcafeCreateOtableActivity_table_name);
        otableModifyFragment0.m().tvOtableName.setTypeface(Typeface.DEFAULT);
        E0 e01 = otableModifyFragment0.m();
        int v1 = u0.h.getColor(otableModifyFragment0.requireContext(), Q0.type_3);
        e01.tvOtableName.setTextColor(v1);
    }

    public final t getPickPhotoProcessorFactory() {
        t t0 = this.pickPhotoProcessorFactory;
        if(t0 != null) {
            return t0;
        }
        A.throwUninitializedPropertyAccessException("pickPhotoProcessorFactory");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final G h() {
        return this.u;
    }

    public final E0 m() {
        return (E0)this.s.getValue(this, OtableModifyFragment.v[1]);
    }

    public final OtableModifyViewModel n() {
        return (OtableModifyViewModel)this.r.getValue(this, OtableModifyFragment.v[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        View view0 = E0.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        E0 e00 = E0.bind(view0);
        A.checkNotNullExpressionValue(e00, "bind(...)");
        this.s.setValue(this, OtableModifyFragment.v[1], e00);
        this.m().navigationBar.setTemplate(NavigationBarTemplate.OTABLE_MODIFY);
        E0 e01 = this.m();
        Bb.c c0 = new Bb.c(this, 29);
        e01.navigationBar.setMenuClickListener(c0);
        E0 e02 = this.m();
        A.checkNotNullExpressionValue(e02.flModifyTableName, "flModifyTableName");
        c c1 = new c(this, 1);
        ViewKt.onClick$default(e02.flModifyTableName, 0L, 0, false, false, false, c1, 0x1F, null);
        E0 e03 = this.m();
        A.checkNotNullExpressionValue(e03.btnOtableIconModify, "btnOtableIconModify");
        c c2 = new c(this, 2);
        ViewKt.onClick$default(e03.btnOtableIconModify, 0L, 0, false, false, false, c2, 0x1F, null);
        this.m().edOtableDecription.setHint(Z0.OcafeCreateOtableActivity_please_introduce_table);
        this.m().edOtableDecription.setHintTextColor(Q0.type_4);
        this.m().edOtableDecription.setEditTextConfig(13.0f, Q0.type_3);
        this.m().edOtableDecription.setMaxInputCount(80);
        this.m().edOtableDecription.setMaxInputHeightWithLines(4);
        E0 e04 = this.m();
        b b0 = new b(this, 1);
        e04.edOtableDecription.doAfterTextChanged(b0);
        ((w)this.t.getValue()).setPickPhotoResultListener(new net.daum.android.cafe.v5.presentation.screen.otable.details.modify.g(this));
        FlowKt.launchWithLifecycle$default(this.n().getOtableModifyLiveData(), this, null, new OtableModifyFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getOtableModifyDescriptionFlow(), this, null, new OtableModifyFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getGoToOtableEditNameEvent(), this, null, new OtableModifyFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().isReadyToSaveLiveData(), this, null, new OtableModifyFragment.observeViewModel.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getSetOtableModifyEvent(), this, null, new OtableModifyFragment.observeViewModel.5(this, null), 2, null);
        Y.setFragmentResultListener(this, "OCAFE_CREATE_OTABLE_EDIT_NAME_REQUEST_KEY", new W(this, 16));
    }

    public final void setPickPhotoProcessorFactory(t t0) {
        A.checkNotNullParameter(t0, "<set-?>");
        this.pickPhotoProcessorFactory = t0;
    }
}

