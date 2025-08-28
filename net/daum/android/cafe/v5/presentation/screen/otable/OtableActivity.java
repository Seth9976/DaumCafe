package net.daum.android.cafe.v5.presentation.screen.otable;

import Ib.q;
import Qc.c;
import U7.l;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.result.f;
import androidx.fragment.app.A0;
import androidx.fragment.app.I0;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.fragment.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.a;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.data.repository.x;
import net.daum.android.cafe.v5.presentation.model.OtableHome;
import net.daum.android.cafe.v5.presentation.model.UserTableSettings;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.A;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;
import net.daum.android.cafe.v5.presentation.screen.otable.enter.r;

@Metadata(d1 = {"\u0000\u00B4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 f2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001fB\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010@\u001A\u00020A2\b\u0010B\u001A\u0004\u0018\u00010CH\u0014J\b\u0010D\u001A\u00020AH\u0014J\u0010\u0010E\u001A\u00020A2\u0006\u0010*\u001A\u00020+H\u0002J\b\u0010F\u001A\u00020AH\u0002J\b\u0010G\u001A\u00020AH\u0002J\b\u0010H\u001A\u00020AH\u0002J\u0014\u0010M\u001A\u00020A*\u0002092\u0006\u0010N\u001A\u00020OH\u0002J\u0014\u0010P\u001A\u00020A*\u0002092\u0006\u0010Q\u001A\u00020RH\u0002J\u0010\u0010S\u001A\u00020A2\u0006\u0010T\u001A\u00020UH\u0016J\u0010\u0010V\u001A\u00020A2\u0006\u0010T\u001A\u00020UH\u0016J\u0010\u0010W\u001A\u00020A2\u0006\u0010X\u001A\u00020UH\u0016J\b\u0010Y\u001A\u00020AH\u0002J\b\u0010Z\u001A\u00020AH\u0016J\b\u0010[\u001A\u00020AH\u0002J\b\u0010\\\u001A\u00020AH\u0016J$\u0010_\u001A\u00020A2\u001C\u0010`\u001A\u0018\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020A0aj\b\u0012\u0004\u0012\u00020^`bR\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001A\u0004\b\u000E\u0010\u000FR\u001E\u0010\u0012\u001A\u00020\u00138\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001E\u0010\u0018\u001A\u00020\u00198\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\u001E\u0010\u001E\u001A\u00020\u001F8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001E\u0010$\u001A\u00020%8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R\u001A\u0010*\u001A\u00020+X\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0014\u00100\u001A\u0002018BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b2\u00103R\u0016\u00104\u001A\u0004\u0018\u0001058BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b6\u00107R\u0016\u00108\u001A\u0004\u0018\u0001098BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b:\u0010;R\u0014\u0010<\u001A\u00020=X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u0010?R\u0011\u0010I\u001A\u00020J\u00A2\u0006\b\n\u0000\u001A\u0004\bK\u0010LR\u000E\u0010]\u001A\u00020^X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010c\u001A\b\u0012\u0004\u0012\u00020^0dX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010e\u001A\b\u0012\u0004\u0012\u00020^0dX\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006g"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/DrawerController;", "Lnet/daum/android/cafe/ApplicationStopCallback;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "drawerViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", "getDrawerViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerViewModel;", "drawerViewModel$delegate", "Lkotlin/Lazy;", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "otableEventBus", "Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;", "getOtableEventBus", "()Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;", "setOtableEventBus", "(Lnet/daum/android/cafe/v5/presentation/screen/OtableEventBus;)V", "ocafeFavoriteEventHandler", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;", "getOcafeFavoriteEventHandler", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;", "setOcafeFavoriteEventHandler", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;)V", "userStatusEventCollector", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "getUserStatusEventCollector", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "setUserStatusEventCollector", "(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;)V", "binding", "Lnet/daum/android/cafe/databinding/ActivityOtableBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/ActivityOtableBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/ActivityOtableBinding;)V", "drawerFragment", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerFragment;", "getDrawerFragment", "()Lnet/daum/android/cafe/v5/presentation/screen/drawer/OcafeDrawerFragment;", "navHostFragment", "Landroidx/fragment/app/Fragment;", "getNavHostFragment", "()Landroidx/fragment/app/Fragment;", "navController", "Landroidx/navigation/NavController;", "getNavController", "()Landroidx/navigation/NavController;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "initView", "observeViewModel", "initUserStatusEventCollector", "observeEventBus", "selectProfileResultListener", "Landroidx/fragment/app/FragmentResultListener;", "getSelectProfileResultListener", "()Landroidx/fragment/app/FragmentResultListener;", "setGraphForOtableEnter", "otableHome", "Lnet/daum/android/cafe/v5/presentation/model/OtableHome;", "setGraphForOtableRestricted", "restrictedType", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "closeDrawer", "drawerGravity", "", "openDrawer", "updateDrawer", "containerViewId", "checkPublicProfileAndReload", "onApplicationStop", "finishIfHomeNotFetched", "finish", "resultIntent", "Landroid/content/Intent;", "setResultWithIntent", "intentSupplier", "Lkotlin/Function1;", "Lnet/daum/android/cafe/extension/CafeConsumer;", "onResultForCreatePublicProfile", "Landroidx/activity/result/ActivityResultLauncher;", "realNameCheckResultLauncher", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableActivity extends b implements a, net.daum.android.cafe.v5.presentation.screen.drawer.b {
    public static final int $stable = 0;
    public final o A;
    public final Intent B;
    public final f C;
    public static final p Companion = null;
    public static final z[] D = null;
    public static final String FRAGMENT_TYPE = "fragment_type";
    public q binding;
    public Handler handler;
    public OcafeFavoriteEventHandler ocafeFavoriteEventHandler;
    public c otableEventBus;
    public y userStatusEventCollector;
    public final OtableActivity.special..inlined.cafeViewModels.default.1 x;
    public final ViewModelLazy y;
    public final t z;

    static {
        OtableActivity.D = new z[]{com.google.common.base.z.t(OtableActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", 0)};
        OtableActivity.Companion = new p(null);
        OtableActivity.$stable = 8;
    }

    public OtableActivity() {
        super();
        this.x = new OtableActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, null, this, null);
        net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity.special..inlined.viewModels.default.1 otableActivity$special$$inlined$viewModels$default$10 = new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.y = new ViewModelLazy(G.getOrCreateKotlinClass(OcafeDrawerViewModel.class), new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, otableActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
            final U7.a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.z = new t(this);
        this.A = new o(this);
        this.B = new Intent();
        this.registerForActivityResult(new j.p(), new o(this));
        m m0 = new m(this, 2);
        this.C = net.daum.android.cafe.activity.webbrowser.a.createResultLauncher$default(net.daum.android.cafe.activity.webbrowser.a.INSTANCE, this, m0, null, 4, null);
    }

    public static final void access$finishIfHomeNotFetched(OtableActivity otableActivity0) {
        if(!otableActivity0.i().isOtableHomeFetched()) {
            otableActivity0.finish();
        }
    }

    public static final OcafeDrawerFragment access$getDrawerFragment(OtableActivity otableActivity0) {
        return (OcafeDrawerFragment)otableActivity0.getBinding().drawerRightOcafe.getFragment();
    }

    public static final OcafeDrawerViewModel access$getDrawerViewModel(OtableActivity otableActivity0) {
        return (OcafeDrawerViewModel)otableActivity0.y.getValue();
    }

    public static final NavController access$getNavController(OtableActivity otableActivity0) {
        J j0 = otableActivity0.getSupportFragmentManager().findFragmentById(T0.content_view);
        return j0 == null ? null : g.findNavController(j0);
    }

    public static final f access$getRealNameCheckResultLauncher$p(OtableActivity otableActivity0) {
        return otableActivity0.C;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.drawer.b
    public void closeDrawer(int v) {
        this.getBinding().drawerLayout.closeDrawer(0x800005);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        FavoriteState favoriteState0;
        OtableHome otableHome0 = this.i().getOtableHome();
        if(otableHome0 != null) {
            long v = otableHome0.getTable().getTableId();
            UserTableSettings userTableSettings0 = otableHome0.getUserTableSettings();
            if(userTableSettings0 == null) {
                favoriteState0 = None.INSTANCE;
            }
            else {
                favoriteState0 = userTableSettings0.getFavoriteState();
                if(favoriteState0 == null) {
                    favoriteState0 = None.INSTANCE;
                }
            }
            this.setResultWithIntent(new A(v, favoriteState0, 1));
        }
        super.finish();
    }

    public final q getBinding() {
        q q0 = this.binding;
        if(q0 != null) {
            return q0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final Handler getHandler() {
        Handler handler0 = this.handler;
        if(handler0 != null) {
            return handler0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("handler");
        return null;
    }

    public final OcafeFavoriteEventHandler getOcafeFavoriteEventHandler() {
        OcafeFavoriteEventHandler ocafeFavoriteEventHandler0 = this.ocafeFavoriteEventHandler;
        if(ocafeFavoriteEventHandler0 != null) {
            return ocafeFavoriteEventHandler0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("ocafeFavoriteEventHandler");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final androidx.activity.G getOnBackPressedCallback() {
        return this.z;
    }

    public final c getOtableEventBus() {
        c c0 = this.otableEventBus;
        if(c0 != null) {
            return c0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("otableEventBus");
        return null;
    }

    public final I0 getSelectProfileResultListener() {
        return this.A;
    }

    public final y getUserStatusEventCollector() {
        y y0 = this.userStatusEventCollector;
        if(y0 != null) {
            return y0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("userStatusEventCollector");
        return null;
    }

    public final void h() {
        this.i().checkPublicProfile(new x(false, new m(this, 0), null, null, 13, null), new n(this, 1));
    }

    public final OtableViewModel i() {
        return (OtableViewModel)this.x.getValue(this, OtableActivity.D[0]);
    }

    @Override  // net.daum.android.cafe.a
    public void onApplicationStop() {
        J j0 = this.getSupportFragmentManager().findFragmentById(T0.content_view);
        if(j0 != null) {
            A0 a00 = j0.getChildFragmentManager();
            if(a00 != null) {
                List list0 = a00.getFragments();
                if(list0 != null) {
                    J j1 = (J)list0.get(0);
                    if(j1 != null && j1 instanceof a) {
                        ((a)j1).onApplicationStop();
                    }
                }
            }
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        FlowKt.launchWithLifecycle$default(this.getOtableEventBus().getEvents(), this, null, new OtableActivity.observeEventBus.1(this, null), 2, null);
        Window window0 = this.getWindow();
        if(window0 != null) {
            window0.setStatusBarColor(this.getColor(0x106000D));
        }
        Window window1 = this.getWindow();
        if(window1 != null) {
            window1.setBackgroundDrawableResource(0x106000D);
        }
        q q0 = q.inflate(this.getLayoutInflater());
        kotlin.jvm.internal.A.checkNotNullExpressionValue(q0, "inflate(...)");
        this.setBinding(q0);
        this.setContentView(this.getBinding().getRoot());
        this.getUserStatusEventCollector().setListener(new net.daum.android.cafe.v5.presentation.screen.otable.q(this));
        OtableViewModel otableViewModel0 = this.i();
        n n0 = new n(this, 0);
        n n1 = new n(this, 2);
        m m0 = new m(this, 1);
        r.Companion.invoke(this, otableViewModel0, n0, n1, m0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.drawer.b
    public void openDrawer(int v) {
        this.getBinding().drawerLayout.openDrawer(0x800005);
    }

    public final void setBinding(q q0) {
        kotlin.jvm.internal.A.checkNotNullParameter(q0, "<set-?>");
        this.binding = q0;
    }

    public final void setHandler(Handler handler0) {
        kotlin.jvm.internal.A.checkNotNullParameter(handler0, "<set-?>");
        this.handler = handler0;
    }

    public final void setOcafeFavoriteEventHandler(OcafeFavoriteEventHandler ocafeFavoriteEventHandler0) {
        kotlin.jvm.internal.A.checkNotNullParameter(ocafeFavoriteEventHandler0, "<set-?>");
        this.ocafeFavoriteEventHandler = ocafeFavoriteEventHandler0;
    }

    public final void setOtableEventBus(c c0) {
        kotlin.jvm.internal.A.checkNotNullParameter(c0, "<set-?>");
        this.otableEventBus = c0;
    }

    public final void setResultWithIntent(l l0) {
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "intentSupplier");
        l0.invoke(this.B);
        this.setResult(-1, this.B);
    }

    public final void setUserStatusEventCollector(y y0) {
        kotlin.jvm.internal.A.checkNotNullParameter(y0, "<set-?>");
        this.userStatusEventCollector = y0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.drawer.b
    public void updateDrawer(int v) {
        this.i().updateJoinedProfile();
    }
}

