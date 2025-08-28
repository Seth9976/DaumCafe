package net.daum.android.cafe.v5.presentation.screen.ocafe.create;

import U7.p;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.f;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.webbrowser.a;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.B;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.E;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.F;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import xd.m;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000E\u001A\u00020\u000F2\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011H\u0014J\u0006\u0010\u0012\u001A\u00020\u000FJ\b\u0010\u0013\u001A\u00020\u000FH\u0002J\u0006\u0010\u0014\u001A\u00020\u000FR\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0014\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/OcafeCreateOtableActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "observeViewModel", "goToRealNameCheckPage", "showAlertToExitCreatingTable", "realNameCheckResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeCreateOtableActivity extends b {
    public static final int $stable;
    public static final z[] A;
    public static final h Companion;
    public final OcafeCreateOtableActivity.special..inlined.cafeViewModels.default.1 x;
    public final n y;
    public final f z;

    static {
        OcafeCreateOtableActivity.A = new z[]{com.google.common.base.z.t(OcafeCreateOtableActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/create/viewmodel/OcafeCreateOtableViewModel;", 0)};
        OcafeCreateOtableActivity.Companion = new h(null);
        OcafeCreateOtableActivity.$stable = 8;
    }

    public OcafeCreateOtableActivity() {
        super();
        this.x = new OcafeCreateOtableActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, this, null);
        this.y = new n(Section.table, Page.table_create, null, true, false, 20, null);
        g g0 = new g(this, 0);
        this.z = a.createResultLauncher$default(a.INSTANCE, this, g0, null, 4, null);
    }

    public static final void access$goToRealNameCheckPage(OcafeCreateOtableActivity ocafeCreateOtableActivity0) {
        ocafeCreateOtableActivity0.getClass();
        Intent intent0 = a.newIntent(ocafeCreateOtableActivity0);
        ocafeCreateOtableActivity0.z.launch(intent0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final n g() {
        return this.y;
    }

    public final void observeViewModel() {
        L.launchWithLifecycle$default(((OcafeCreateOtableViewModel)this.x.getValue(this, OcafeCreateOtableActivity.A[0])), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OcafeCreateOtableActivity.this = ocafeCreateOtableActivity0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableActivity.observeViewModel.1(OcafeCreateOtableActivity.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((F)object0), ((d)object1));
            }

            public final Object invoke(F f0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableActivity.observeViewModel.1)this.create(f0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                F f0 = (F)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(f0 instanceof B) {
                    long v = ((B)f0).getModel().getTableId();
                    Intent intent0 = OtableActivity.Companion.newIntentForHome(OcafeCreateOtableActivity.this, v);
                    OcafeCreateOtableActivity.this.startActivity(intent0);
                    OcafeCreateOtableActivity.this.setResult(-1);
                    OcafeCreateOtableActivity.this.finish();
                    return kotlin.L.INSTANCE;
                }
                if(A.areEqual(f0, E.INSTANCE)) {
                    new m(OcafeCreateOtableActivity.this, 0, 2, null).setMessage(Z0.OcafeCreateOtableActivity_guide_for_setting_certified_option).setPositiveButton(Z0.OcafeCreateOtableActivity_guide_for_setting_certified_option_positive, new i(OcafeCreateOtableActivity.this, 0)).setNegativeButton(Z0.cancel, new j(0)).show();
                }
                return kotlin.L.INSTANCE;
            }

            private static final void invokeSuspend$lambda$0(OcafeCreateOtableActivity ocafeCreateOtableActivity0, DialogInterface dialogInterface0, int v) {
                OcafeCreateOtableActivity.access$goToRealNameCheckPage(ocafeCreateOtableActivity0);
                dialogInterface0.dismiss();
            }

            private static final void invokeSuspend$lambda$1(DialogInterface dialogInterface0, int v) {
                dialogInterface0.dismiss();
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.create.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(Ib.j.inflate(this.getLayoutInflater()).getRoot());
        this.observeViewModel();
        ((OcafeCreateOtableViewModel)this.x.getValue(this, OcafeCreateOtableActivity.A[0])).requestUserCertifiedInfo();
    }

    public final void showAlertToExitCreatingTable() {
        new m(this, 0, 2, null).setMessage(Z0.OcafeCreateProfileActivity_confirm_to_create_table).setPositiveButton(Z0.ok, new i(this, 1)).setNegativeButton(Z0.cancel, new j(1)).create().show();
    }
}

