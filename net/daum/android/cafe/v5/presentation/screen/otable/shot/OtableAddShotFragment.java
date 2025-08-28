package net.daum.android.cafe.v5.presentation.screen.otable.shot;

import Ib.B0;
import Nb.f;
import U7.l;
import U7.p;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.text.input.Y;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.domain.feature.r;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.model.Shots;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableBaseFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.Q;
import net.daum.android.cafe.v5.presentation.screen.otable.restricted.e;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import sd.a;
import sd.b;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\b\u0007\u0018\u0000 \u001D2\u00020\u00012\u00020\u0002:\u0001\u001DB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u000F\u001A\u00020\u0010H\u0017¢\u0006\u0002\u0010\u0011J\u001A\u0010\u0012\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u00142\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016H\u0016J\r\u0010\u0017\u001A\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001A\u00020\u00102\u0006\u0010\u0019\u001A\u00020\u001AH\u0002J\b\u0010\u001B\u001A\u00020\u0010H\u0014J\b\u0010\u001C\u001A\u00020\u0010H\u0002R\u001B\u0010\u0005\u001A\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\bR\u0014\u0010\u000B\u001A\u00020\fX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000E¨\u0006\u001E²\u0006\n\u0010\u001F\u001A\u00020 X\u008A\u0084\u0002²\u0006\n\u0010!\u001A\u00020\"X\u008A\u0084\u0002²\u0006\n\u0010#\u001A\u00020$X\u008A\u0084\u0002²\u0006\n\u0010%\u001A\u00020&X\u008A\u0084\u0002²\u0006\n\u0010\'\u001A\u00020(X\u008A\u0084\u0002²\u0006\n\u0010)\u001A\u00020(X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/shot/OtableAddShotFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseComposeFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/RequirePostId;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/shot/OtableAddShotViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/shot/OtableAddShotViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "OtableAddShotRoute", "initView", "binding", "Lnet/daum/android/cafe/databinding/FragmentOtableComposeBinding;", "onActivityBackPressed", "observeViewModel", "Companion", "app_prodRelease", "shotList", "Lnet/daum/android/cafe/v5/presentation/model/Shots;", "shotMaxCount", "", "errorType", "Lnet/daum/android/cafe/v5/presentation/screen/otable/shot/OtableAddShotErrorType;", "suggestShotQueriesState", "Lnet/daum/android/cafe/v5/domain/feature/SuggestShotQueriesState;", "hasFocus", "", "isErrorTypeNone"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableAddShotFragment extends c implements Q {
    public static final int $stable = 0;
    public static final k Companion = null;
    public static final String REQUEST_KEY = "ADD_SHOT_COMPLETED";
    public final OtableAddShotFragment.special..inlined.cafeViewModels.default.1 v;
    public final n w;
    public static final z[] x;

    static {
        OtableAddShotFragment.x = new z[]{com.google.common.base.z.t(OtableAddShotFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/shot/OtableAddShotViewModel;", 0)};
        OtableAddShotFragment.Companion = new k(null);
        OtableAddShotFragment.$stable = 8;
    }

    public OtableAddShotFragment() {
        super();
        j j0 = new j(this, 0);
        P p0 = new P(this);
        this.v = new OtableAddShotFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, j0, null);
        this.w = new n(Section.table, Page.shot_edit, null, true, false, 20, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.y
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x3744B3BD);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            this.o(o1, v1 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new i(this, v, 0));
        }
    }

    public static final boolean access$OtableAddShotRoute$lambda$9(a2 a20) {
        return ((Boolean)a20.getValue()).booleanValue();
    }

    public static final B0 access$getBinding(OtableAddShotFragment otableAddShotFragment0) {
        B0 b00 = otableAddShotFragment0.r;
        if(b00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            return null;
        }
        return b00;
    }

    public static final OtableAddShotViewModel access$getViewModel(OtableAddShotFragment otableAddShotFragment0) {
        return otableAddShotFragment0.p();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.w;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final void j() {
        this.p().showAlertIfConfirmEnabled(new d(this, 3));
    }

    public final void o(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x838FB38B);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = FlowKt.collectAsStateWithLifecycle(this.p().getShotList(), null, null, o1, 0, 3);
            a2 a21 = FlowKt.collectAsStateWithLifecycle(this.p().getShotMaxCountFlow(), null, null, o1, 0, 3);
            a2 a22 = FlowKt.collectAsStateWithLifecycle(this.p().getErrorTypeFlow(), null, null, o1, 0, 3);
            a2 a23 = FlowKt.collectAsStateWithLifecycle(this.p().getSuggestShotQueriesState(), null, null, o1, 0, 3);
            a2 a24 = FlowKt.collectAsStateWithLifecycle(this.p().getHasFocusFlow(), null, null, o1, 0, 3);
            s s0 = (s)o1;
            Object object0 = s0.rememberedValue();
            androidx.compose.runtime.n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = N1.derivedStateOf(new d(a22, 4));
                s0.updateRememberedValue(object0);
            }
            a a0 = b.rememberAddShotQueryState("", s0, 6);
            L l0 = L.INSTANCE;
            boolean z = s0.changedInstance(this);
            Object object1 = s0.rememberedValue();
            if(z || object1 == n0.getEmpty()) {
                object1 = new OtableAddShotFragment.OtableAddShotRoute.1.1(this, null);
                s0.updateRememberedValue(object1);
            }
            EffectsKt.LaunchedEffect(l0, ((p)object1), s0, 6);
            Shots shots0 = (Shots)a20.getValue();
            boolean z1 = s0.changed(a0);
            Object object2 = s0.rememberedValue();
            if(z1 || object2 == n0.getEmpty()) {
                object2 = new OtableAddShotFragment.OtableAddShotRoute.2.1(a0, ((a2)object0), null);
                s0.updateRememberedValue(object2);
            }
            EffectsKt.LaunchedEffect(shots0, ((p)object2), s0, 0);
            boolean z2 = ((Boolean)a24.getValue()).booleanValue() || this.p().isConfirmEnabled();
            boolean z3 = s0.changed(a24);
            boolean z4 = s0.changed(a0);
            boolean z5 = s0.changedInstance(this);
            Object object3 = s0.rememberedValue();
            if((z3 | z4 | z5) != 0 || object3 == n0.getEmpty()) {
                object3 = new Tc.d(a0, 7, this, a24);
                s0.updateRememberedValue(object3);
            }
            BackHandlerKt.BackHandler(z2, ((U7.a)object3), s0, 0, 0);
            Y y0 = a0.getQuery();
            Object object4 = a20.getValue();
            int v1 = ((Number)a21.getValue()).intValue();
            Object object5 = a22.getValue();
            boolean z6 = ((Boolean)a24.getValue()).booleanValue();
            Object object6 = a23.getValue();
            boolean z7 = s0.changed(a0);
            boolean z8 = s0.changedInstance(this);
            Object object7 = s0.rememberedValue();
            if((z7 | z8) != 0 || object7 == n0.getEmpty()) {
                object7 = new f(a0, 24, this, ((a2)object0));
                s0.updateRememberedValue(object7);
            }
            boolean z9 = s0.changedInstance(this);
            Object object8 = s0.rememberedValue();
            if(z9 || object8 == n0.getEmpty()) {
                object8 = new j(this, 1);
                s0.updateRememberedValue(object8);
            }
            boolean z10 = s0.changedInstance(this);
            Object object9 = s0.rememberedValue();
            if(z10 || object9 == n0.getEmpty()) {
                object9 = new j(this, 2);
                s0.updateRememberedValue(object9);
            }
            boolean z11 = s0.changedInstance(this);
            Object object10 = s0.rememberedValue();
            if(z11 || object10 == n0.getEmpty()) {
                object10 = new j(this, 3);
                s0.updateRememberedValue(object10);
            }
            boolean z12 = s0.changed(a0);
            Object object11 = s0.rememberedValue();
            if(z12 || object11 == n0.getEmpty()) {
                object11 = new net.daum.android.cafe.v5.presentation.screen.composable.common.b(a0, 5);
                s0.updateRememberedValue(object11);
            }
            q.OtableAddShotScreen(y0, ((l)object7), a0, ((Shots)object4), v1, ((h)object5), z6, ((l)object8), ((l)object9), ((l)object10), ((r)object6), ((l)object11), s0, 0, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new i(this, v, 1));
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        B0 b00 = this.r;
        if(b00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b00 = null;
        }
        b00.navigationBar.setTemplate(NavigationBarTemplate.OTABLE_SHOT_ADD);
        b00.navigationBar.setTemplate(NavigationBarTemplate.OTABLE_SHOT_ADD);
        e e0 = new e(this, 1);
        b00.navigationBar.setMenuClickListener(e0);
        FlowKt.launchWithLifecycle$default(this.p().isConfirmEnabled(), this, null, new OtableAddShotFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getOnCompletedShots(), this, null, new OtableAddShotFragment.observeViewModel.2(this, null), 2, null);
    }

    public final OtableAddShotViewModel p() {
        return (OtableAddShotViewModel)this.v.getValue(this, OtableAddShotFragment.x[0]);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.Q
    public String requirePostId(OtableBaseFragment otableBaseFragment0) {
        return Q.super.requirePostId(otableBaseFragment0);
    }
}

