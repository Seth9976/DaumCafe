package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import Ib.w0;
import U7.p;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.contentcapture.a;
import androidx.navigation.fragment.g;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.D;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.F;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\u0006\u0010\u001F\u001A\u00020 J\b\u0010!\u001A\u00020 H\u0002J\u0006\u0010\"\u001A\u00020 J\b\u0010#\u001A\u00020 H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR+\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/OcafeCreateOtableStep1SelectTypeFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", "activityViewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableStep1SelectTypeBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableStep1SelectTypeBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableStep1SelectTypeBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "initNavigationView", "observeViewModel", "checkNavigateToPublic", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCreateOtableStep1SelectTypeFragment extends e {
    public static final int $stable;
    public final OcafeCreateOtableStep1SelectTypeFragment.special..inlined.cafeActivityViewModels.default.1 q;
    public final n r;
    public final i s;
    public static final z[] t;

    static {
        OcafeCreateOtableStep1SelectTypeFragment.t = new z[]{com.google.common.base.z.t(OcafeCreateOtableStep1SelectTypeFragment.class, "activityViewModel", "getActivityViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", 0), a.z(OcafeCreateOtableStep1SelectTypeFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOcafeCreateOtableStep1SelectTypeBinding;", 0)};
        OcafeCreateOtableStep1SelectTypeFragment.$stable = 8;
    }

    public OcafeCreateOtableStep1SelectTypeFragment() {
        super();
        this.q = new OcafeCreateOtableStep1SelectTypeFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        this.r = new n(Section.table, Page.table_create, null, false, false, 28, null);
        this.s = k.autoCleared(this);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.r;
    }

    public final void initView() {
        this.n().navigationBar.setTemplate(NavigationBarTemplate.OCAFE_CREATE_OTABLE_STEP_1);
        w0 w00 = this.n();
        String s = this.getString(Z0.OcafeCreateOtableActivity_guide_public_table_desc_1);
        String s1 = this.getString(Z0.OcafeCreateOtableActivity_guide_public_table);
        w00.llPublicTable.setContentDescription(s + ", " + s1);
        A.checkNotNull(w00.llPublicTable);
        net.daum.android.cafe.v5.presentation.screen.ocafe.create.z z0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.z(this, 0);
        ViewKt.onClick$default(w00.llPublicTable, 0L, 0, false, false, false, z0, 0x1F, null);
        w0 w01 = this.n();
        String s2 = this.getString(Z0.OcafeCreateOtableActivity_guide_certified_table_desc_1);
        String s3 = this.getString(Z0.OcafeCreateOtableActivity_guide_certified_table);
        w01.llCertifiedTable.setContentDescription(s2 + ", " + s3);
        A.checkNotNull(w01.llCertifiedTable);
        net.daum.android.cafe.v5.presentation.screen.ocafe.create.z z1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.z(this, 1);
        ViewKt.onClick$default(w01.llCertifiedTable, 0L, 0, false, false, false, z1, 0x1F, null);
        w0 w02 = this.n();
        A.checkNotNullExpressionValue(w02.tvQuestionForTable, "tvQuestionForTable");
        net.daum.android.cafe.v5.presentation.screen.ocafe.create.z z2 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.z(this, 2);
        ViewKt.onClick$default(w02.tvQuestionForTable, 0L, 0, false, false, false, z2, 0x1F, null);
        this.m().withState(new net.daum.android.cafe.v5.presentation.screen.ocafe.create.n(this, 1));
    }

    public final OcafeCreateOtableViewModel m() {
        return (OcafeCreateOtableViewModel)this.q.getValue(this, OcafeCreateOtableStep1SelectTypeFragment.t[0]);
    }

    public final w0 n() {
        return (w0)this.s.getValue(this, OcafeCreateOtableStep1SelectTypeFragment.t[1]);
    }

    public final void observeViewModel() {
        L.launchWithLifecycle$default(this.m(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeCreateOtableStep1SelectTypeFragment.this = ocafeCreateOtableStep1SelectTypeFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep1SelectTypeFragment.observeViewModel.1(OcafeCreateOtableStep1SelectTypeFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((F)object0), ((d)object1));
            }

            public final Object invoke(F f0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep1SelectTypeFragment.observeViewModel.1)this.create(f0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                F f0 = (F)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(f0 instanceof D) {
                    K.navigateSafely$default(g.findNavController(OcafeCreateOtableStep1SelectTypeFragment.this), T0.action_ocafeCreateOtableStep1SelectType_to_ocafeCreateOtableFragment, null, null, 6, null);
                }
                return kotlin.L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        w0 w00 = w0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(w00, "inflate(...)");
        this.s.setValue(this, OcafeCreateOtableStep1SelectTypeFragment.t[1], w00);
        this.initView();
        w0 w01 = this.n();
        m m0 = new m(this, 2);
        w01.navigationBar.setMenuClickListener(m0);
        this.observeViewModel();
        if(this.m().isPublicFixed()) {
            this.m().requestToCreateTableWithTableType(TableType.Public);
        }
        View view0 = this.n().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }
}

