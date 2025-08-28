package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import Ib.B0;
import U7.a;
import U7.p;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.A0;
import androidx.fragment.app.Y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import net.daum.android.cafe.P0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.photo.t;
import net.daum.android.cafe.activity.photo.w;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth;
import net.daum.android.cafe.v5.presentation.screen.composable.util.e;
import net.daum.android.cafe.v5.presentation.screen.composable.util.k;
import net.daum.android.cafe.v5.presentation.screen.composable.util.l;
import net.daum.android.cafe.v5.presentation.screen.composable.util.m;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.C;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.G;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010$\u001A\u00020%H\u0017¢\u0006\u0002\u0010&J\u001A\u0010\'\u001A\u00020%2\u0006\u0010(\u001A\u00020)2\b\u0010*\u001A\u0004\u0018\u00010+H\u0016J\u0006\u0010,\u001A\u00020%J\b\u0010-\u001A\u00020%H\u0002J\b\u0010.\u001A\u00020%H\u0002J\b\u0010/\u001A\u00020%H\u0002J\b\u00100\u001A\u00020%H\u0002J\u0010\u00101\u001A\u00020%2\u0006\u00102\u001A\u000203H\u0002J\b\u00104\u001A\u00020%H\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0014\u0010\u000E\u001A\u00020\u000FX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u001E\u0010\u0012\u001A\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001E\u0010\u0018\u001A\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\u001B\u0010\u001E\u001A\u00020\u001F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001A\u0004\b \u0010!¨\u00065²\u0006\n\u00106\u001A\u000207X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/OcafeCreateOtableStep2InputInfoFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", "activityViewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "navigator", "Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;", "getNavigator", "()Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;", "setNavigator", "(Lnet/daum/android/cafe/v5/presentation/screen/composable/util/CafeNavigator;)V", "pickPhotoProcessorFactory", "Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;", "getPickPhotoProcessorFactory", "()Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;", "setPickPhotoProcessorFactory", "(Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;)V", "pickPhotoProcessor", "Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor;", "getPickPhotoProcessor", "()Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor;", "pickPhotoProcessor$delegate", "Lkotlin/Lazy;", "ComposeView", "", "(Landroidx/compose/runtime/Composer;I)V", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "observeViewModel", "initNavigationView", "onTableProfileClick", "initFragmentResultListener", "initPhotoProcessorListener", "showEnterConditionYearOfBirthDialog", "yearOfBirth", "Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;", "onDestroyView", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OtableCreateUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCreateOtableStep2InputInfoFragment extends f {
    public static final int $stable;
    public l navigator;
    public t pickPhotoProcessorFactory;
    public final OcafeCreateOtableStep2InputInfoFragment.special..inlined.cafeActivityViewModels.default.1 u;
    public final n v;
    public final F w;
    public final kotlin.l x;
    public static final z[] y;

    static {
        OcafeCreateOtableStep2InputInfoFragment.y = new z[]{com.google.common.base.z.t(OcafeCreateOtableStep2InputInfoFragment.class, "activityViewModel", "getActivityViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", 0)};
        OcafeCreateOtableStep2InputInfoFragment.$stable = 8;
    }

    public OcafeCreateOtableStep2InputInfoFragment() {
        super();
        this.u = new OcafeCreateOtableStep2InputInfoFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        this.v = new n(Section.table, Page.table_create, null, false, false, 28, null);
        this.w = new F(this);
        this.x = kotlin.n.lazy(new g(this, 2));
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xD3230E04);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = L.collectAsStateWithLifecycle(this.p(), null, null, o1, 0, 3);
            OcafeCreateOtableViewModel ocafeCreateOtableViewModel0 = this.p();
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new p(null) {
                    Object L$0;
                    int label;

                    {
                        OcafeCreateOtableStep2InputInfoFragment.this = ocafeCreateOtableStep2InputInfoFragment0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.1.1(OcafeCreateOtableStep2InputInfoFragment.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.F)object0), ((d)object1));
                    }

                    public final Object invoke(net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.F f0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.1.1)this.create(f0, d0)).invokeSuspend(kotlin.L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.F f0 = (net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.F)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        if(f0 instanceof C) {
                            K.navigateSafely$default(androidx.navigation.fragment.g.findNavController(OcafeCreateOtableStep2InputInfoFragment.this), T0.action_ocafeCreateOtableStep2InputInfoFragment_to_ocafeProfileSelectFragment, null, null, 6, null);
                        }
                        return kotlin.L.INSTANCE;
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            L.collectAsEventWithLifecycle(ocafeCreateOtableViewModel0, null, null, ((p)object0), ((s)o1), 0, 3);
            View view0 = this.n().navigationBar.findButtonByType(NavigationButtonType.OK);
            if(view0 != null) {
                view0.setEnabled(((G)a20.getValue()).getDraftErrorType().isNone());
            }
            CompositionLocalKt.CompositionLocalProvider(m.getLocalNavigator().provides(this.getNavigator()), b.rememberComposableLambda(-403782972, true, new B(this, a20), ((s)o1), 54), ((s)o1), a1.$stable | 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 17));
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.1.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.1.1(Object object0) {
                super(0, object0, OcafeCreateOtableStep2InputInfoFragment.class, "onTableProfileClick", "onTableProfileClick()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                OcafeCreateOtableStep2InputInfoFragment.access$onTableProfileClick(((OcafeCreateOtableStep2InputInfoFragment)this.receiver));
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.2.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.2.1(Object object0) {
                super(0, object0, OcafeCreateOtableViewModel.class, "toggleGender", "toggleGender()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeCreateOtableViewModel)this.receiver).toggleGender();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.4.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.4.1(Object object0) {
                super(1, object0, OcafeCreateOtableStep2InputInfoFragment.class, "showEnterConditionYearOfBirthDialog", "showEnterConditionYearOfBirthDialog(Lnet/daum/android/cafe/v5/presentation/model/CertifiedTableYearOfBirth;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((CertifiedTableYearOfBirth)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(CertifiedTableYearOfBirth certifiedTableYearOfBirth0) {
                A.checkNotNullParameter(certifiedTableYearOfBirth0, "p0");
                ((OcafeCreateOtableStep2InputInfoFragment)this.receiver).q(certifiedTableYearOfBirth0);
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.5.1 extends FunctionReferenceImpl implements a {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.5.1(Object object0) {
                super(0, object0, OcafeCreateOtableViewModel.class, "toggleTableType", "toggleTableType()V", 0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return kotlin.L.INSTANCE;
            }

            public final void invoke() {
                ((OcafeCreateOtableViewModel)this.receiver).toggleTableType();
            }
        }


        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.6.1 extends FunctionReferenceImpl implements U7.l {
            public net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.ComposeView.2.6.1(Object object0) {
                super(1, object0, OcafeCreateOtableViewModel.class, "setPersonalType", "setPersonalType(Z)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(boolean z) {
                ((OcafeCreateOtableViewModel)this.receiver).setPersonalType(z);
            }
        }

    }

    public static final OcafeCreateOtableViewModel access$getActivityViewModel(OcafeCreateOtableStep2InputInfoFragment ocafeCreateOtableStep2InputInfoFragment0) {
        return ocafeCreateOtableStep2InputInfoFragment0.p();
    }

    public static final void access$onTableProfileClick(OcafeCreateOtableStep2InputInfoFragment ocafeCreateOtableStep2InputInfoFragment0) {
        String[] arr_s = ocafeCreateOtableStep2InputInfoFragment0.getResources().getStringArray(P0.ocafe_select_profile_image);
        A.checkNotNullExpressionValue(arr_s, "getStringArray(...)");
        Context context0 = ocafeCreateOtableStep2InputInfoFragment0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new xd.m(context0, 0, 2, null).setTitle(Z0.OcafeCreateOtableActivity_guide_for_changing_profile_alert_title).setCustomTitleSize(13).setItems(arr_s, new i(ocafeCreateOtableStep2InputInfoFragment0, 2)).show();
        CafeBaseFragment.clickCode$default(ocafeCreateOtableStep2InputInfoFragment0, Layer.camera_btn, null, null, null, 14, null);
    }

    public final l getNavigator() {
        l l0 = this.navigator;
        if(l0 != null) {
            return l0;
        }
        A.throwUninitializedPropertyAccessException("navigator");
        return null;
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
    public final androidx.activity.G h() {
        return this.w;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.v;
    }

    public final void observeViewModel() {
        l l0 = this.getNavigator();
        androidx.lifecycle.F f0 = this.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f0, "getViewLifecycleOwner(...)");
        l.launchWithLifecycle$default(l0, f0, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeCreateOtableStep2InputInfoFragment.this = ocafeCreateOtableStep2InputInfoFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.observeViewModel.1(OcafeCreateOtableStep2InputInfoFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((k)object0), ((d)object1));
            }

            public final Object invoke(k k0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment.observeViewModel.1)this.create(k0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                k k0 = (k)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(k0 instanceof e) {
                    androidx.navigation.fragment.g.findNavController(OcafeCreateOtableStep2InputInfoFragment.this).navigate(((e)k0).getDirection());
                }
                return kotlin.L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.n().navigationBar.setTemplate(NavigationBarTemplate.OCAFE_CREATE_OTABLE_STEP_2);
        B0 b00 = this.n();
        net.daum.android.cafe.v5.presentation.screen.ocafe.create.m m0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.m(this, 3);
        b00.navigationBar.setMenuClickListener(m0);
        this.observeViewModel();
        Y.setFragmentResultListener(this, "OCAFE_CREATE_OTABLE_EDIT_DESCRIPTION_REQUEST_KEY", new net.daum.android.cafe.v5.presentation.screen.ocafe.create.C(this, 0));
        Y.setFragmentResultListener(this, "OCAFE_CREATE_OTABLE_EDIT_NAME_REQUEST_KEY", new net.daum.android.cafe.v5.presentation.screen.ocafe.create.C(this, 1));
        Y.setFragmentResultListener(this, "OCAFE_PROFILE_SELECT_REQUEST_KEY", new net.daum.android.cafe.v5.presentation.screen.ocafe.create.C(this, 2));
        Y.setFragmentResultListener(this, "ENTER_CONDITION_YEAR_OF_BIRTH_REQUEST_KEY", new net.daum.android.cafe.v5.presentation.screen.ocafe.create.C(this, 3));
        ((w)this.x.getValue()).setPickPhotoResultListener(new E(this));
    }

    public final OcafeCreateOtableViewModel p() {
        return (OcafeCreateOtableViewModel)this.u.getValue(this, OcafeCreateOtableStep2InputInfoFragment.y[0]);
    }

    public final void q(CertifiedTableYearOfBirth certifiedTableYearOfBirth0) {
        Zc.b b0 = new Zc.b();
        b0.setArguments(androidx.core.os.f.bundleOf(new Pair[]{kotlin.t.to("CERTIFIED_TABLE_YEAR_OF_BIRTH", certifiedTableYearOfBirth0)}));
        A0 a00 = this.getParentFragmentManager();
        A.checkNotNullExpressionValue(a00, "getParentFragmentManager(...)");
        b0.show(a00, Zc.b.Companion.getTAG());
    }

    public final void setNavigator(l l0) {
        A.checkNotNullParameter(l0, "<set-?>");
        this.navigator = l0;
    }

    public final void setPickPhotoProcessorFactory(t t0) {
        A.checkNotNullParameter(t0, "<set-?>");
        this.pickPhotoProcessorFactory = t0;
    }
}

