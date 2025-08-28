package net.daum.android.cafe.v5.presentation.screen.drawer;

import U7.l;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.f;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.fragment.app.O;
import j.p;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;
import net.daum.android.cafe.v5.presentation.screen.view.t;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u001A\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\r\u0010\u001F\u001A\u00020\u001AH\u0017\u00A2\u0006\u0002\u0010 J\r\u0010!\u001A\u00020\u001AH\u0003\u00A2\u0006\u0002\u0010 J\u0010\u0010\"\u001A\u00020\u001A2\u0006\u0010#\u001A\u00020$H\u0002J\u0018\u0010%\u001A\u00020\u001A2\u0006\u0010#\u001A\u00020$2\u0006\u0010&\u001A\u00020\'H\u0002J\u0018\u0010(\u001A\u00020\u001A2\u0006\u0010#\u001A\u00020$2\u0006\u0010&\u001A\u00020\'H\u0002J\b\u0010)\u001A\u00020\u001AH\u0002J\b\u0010*\u001A\u00020\u001AH\u0002J\u0010\u0010+\u001A\u00020\u001A2\u0006\u0010,\u001A\u00020-H\u0002J\u0010\u0010.\u001A\u00020\u001A2\u0006\u0010,\u001A\u00020-H\u0002J\u0006\u0010/\u001A\u00020\u001AJ\u001C\u00100\u001A\u00020\u001A2\n\b\u0002\u00101\u001A\u0004\u0018\u0001022\b\b\u0002\u00103\u001A\u000204R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\t\u001A\u0004\b\f\u0010\rR\u0014\u0010\u000F\u001A\u00020\u0010X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u001E\u0010\u0013\u001A\u00020\u00148\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001C\u00105\u001A\u0010\u0012\f\u0012\n 8*\u0004\u0018\u0001070706X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001C\u00109\u001A\u0010\u0012\f\u0012\n 8*\u0004\u0018\u0001070706X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006:\u00B2\u0006\n\u0010;\u001A\u00020<X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseComposeFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", "activityViewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "favoriteViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "getFavoriteViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", "favoriteViewModel$delegate", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "ocafeUserStatusController", "Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "getOcafeUserStatusController", "()Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;", "setOcafeUserStatusController", "(Lnet/daum/android/cafe/v5/data/repository/OcafeUserStatusController;)V", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "ComposeView", "(Landroidx/compose/runtime/Composer;I)V", "OcafeDrawerRoute", "onClickTable", "tableId", "", "onClickFavorite", "favoriteState", "Lnet/daum/android/cafe/favorite/FavoriteState;", "onClickSubscribe", "closeDrawer", "openAllProfiles", "openCurrentProfile", "profile", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "editProfile", "observeViewModel", "fetchProfileData", "profileId", "", "isDrawerOpen", "", "profileUpdateLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "profileSelectedLauncher", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeDrawerFragment extends c {
    public static final int $stable;
    public static final z[] A;
    public OcafeUserStatusController ocafeUserStatusController;
    public final OcafeDrawerFragment.special..inlined.cafeActivityViewModels.default.1 v;
    public final OcafeDrawerFragment.special..inlined.cafeActivityViewModels.default.2 w;
    public final n x;
    public final f y;
    public final f z;

    static {
        OcafeDrawerFragment.A = new z[]{com.google.common.base.z.t(OcafeDrawerFragment.class, "activityViewModel", "getActivityViewModel()Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", 0), com.google.common.base.z.t(OcafeDrawerFragment.class, "favoriteViewModel", "getFavoriteViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteViewModel;", 0)};
        OcafeDrawerFragment.$stable = 8;
    }

    public OcafeDrawerFragment() {
        super();
        this.v = new OcafeDrawerFragment.special..inlined.cafeActivityViewModels.default.1(new Ref.ObjectRef(), this, null, null);
        this.w = new OcafeDrawerFragment.special..inlined.cafeActivityViewModels.default.2(new Ref.ObjectRef(), this, null, null);
        this.x = new n(Section.table, Page.slide_menu, null, false, false, 28, null);
        f f0 = this.registerForActivityResult(new p(), new o(this, 0));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.y = f0;
        f f1 = this.registerForActivityResult(new p(), new o(this, 1));
        A.checkNotNullExpressionValue(f1, "registerForActivityResult(...)");
        this.z = f1;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.y
    public void ComposeView(androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(1977199063);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v;
        if((v1 & 3) != 2 || !((s)o1).getSkipping()) {
            this.o(o1, v1 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.drawer.p(this, v, 0));
        }
    }

    public final void fetchProfileData(String s, boolean z) {
        this.q().fetchSideMenu(s, z);
    }

    public static void fetchProfileData$default(OcafeDrawerFragment ocafeDrawerFragment0, String s, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 2) != 0) {
            z = false;
        }
        ocafeDrawerFragment0.fetchProfileData(s, z);
    }

    public final OcafeUserStatusController getOcafeUserStatusController() {
        OcafeUserStatusController ocafeUserStatusController0 = this.ocafeUserStatusController;
        if(ocafeUserStatusController0 != null) {
            return ocafeUserStatusController0;
        }
        A.throwUninitializedPropertyAccessException("ocafeUserStatusController");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.x;
    }

    public final void o(androidx.compose.runtime.o o0, int v) {
        androidx.compose.runtime.o o1 = ((s)o0).startRestartGroup(0x25DD63C8);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            E e0 = (E)L.collectAsStateWithLifecycle(this.q(), null, null, o1, 0, 3).getValue();
            boolean z = ((s)o1).changedInstance(this);
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == androidx.compose.runtime.o.Companion.getEmpty()) {
                object0 = new r(this, 1);
                ((s)o1).updateRememberedValue(object0);
            }
            net.daum.android.cafe.v5.presentation.screen.drawer.A.OcafeDrawerScreen(e0, ((l)object0), ((s)o1), 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.drawer.p(this, v, 1));
        }
    }

    public final void observeViewModel() {
        L.launchWithLifecycle$default(this.q(), this, null, new U7.p(null) {
            Object L$0;
            int label;

            {
                OcafeDrawerFragment.this = ocafeDrawerFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment.observeViewModel.1(OcafeDrawerFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((D)object0), ((d)object1));
            }

            public final Object invoke(D d0, d d1) {
                return ((net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment.observeViewModel.1)this.create(d0, d1)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                D d0 = (D)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(d0 instanceof B && ((B)d0).isDrawerOpen()) {
                    CafeBaseFragment.pageView$default(OcafeDrawerFragment.this, null, null, 3, null);
                }
                return kotlin.L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(((OcafeFavoriteViewModel)this.w.getValue(this, OcafeDrawerFragment.A[1])).getFavoriteStateChangedEvent(), this, null, new U7.p(null) {
            int label;

            {
                OcafeDrawerFragment.this = ocafeDrawerFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment.observeViewModel.2(OcafeDrawerFragment.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((TableFavoriteStateInfo)object0), ((d)object1));
            }

            public final Object invoke(TableFavoriteStateInfo tableFavoriteStateInfo0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment.observeViewModel.2)this.create(tableFavoriteStateInfo0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                T.checkPublicProfile$default(OcafeDrawerFragment.this.getOcafeUserStatusController(), null, new r(OcafeDrawerFragment.this, 0), 1, null);
                return kotlin.L.INSTANCE;
            }

            private static final kotlin.L invokeSuspend$lambda$0(OcafeDrawerFragment ocafeDrawerFragment0, OcafeProfile ocafeProfile0) {
                OcafeDrawerViewModel.fetchSideMenu$default(ocafeDrawerFragment0.q(), ocafeProfile0.getProfileId(), false, 2, null);
                return kotlin.L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.getOcafeUserStatusController().getRepresentProfileFlow(), this, null, new U7.p(null) {
            Object L$0;
            int label;

            {
                OcafeDrawerFragment.this = ocafeDrawerFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment.observeViewModel.3(OcafeDrawerFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((t)object0), ((d)object1));
            }

            public final Object invoke(t t0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment.observeViewModel.3)this.create(t0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                t t0 = (t)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(!t0.hasProfile()) {
                    OcafeDrawerFragment.this.q().clearData();
                }
                return kotlin.L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.observeViewModel();
    }

    public final void p() {
        O o0 = this.getActivity();
        b b0 = o0 instanceof b ? ((b)o0) : null;
        if(b0 != null) {
            b0.closeDrawer(0x800005);
        }
    }

    public final OcafeDrawerViewModel q() {
        return (OcafeDrawerViewModel)this.v.getValue(this, OcafeDrawerFragment.A[0]);
    }

    public final void setOcafeUserStatusController(OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(ocafeUserStatusController0, "<set-?>");
        this.ocafeUserStatusController = ocafeUserStatusController0;
    }
}

