package net.daum.android.cafe.v5.presentation.screen.otable.details;

import Ib.B0;
import Mc.j;
import U7.a;
import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.y;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019H\u0016J\u001A\u0010\u001A\u001A\u00020\u00172\u0006\u0010\u001B\u001A\u00020\u001C2\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019H\u0016J\r\u0010\u001D\u001A\u00020\u0017H\u0017¢\u0006\u0002\u0010\u001EJ\b\u0010\u001F\u001A\u00020\u0017H\u0002J\u0006\u0010 \u001A\u00020\u0017J\u0010\u0010!\u001A\u00020\u00172\u0006\u0010\"\u001A\u00020#H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u001E\u0010\u0010\u001A\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006$²\u0006\n\u0010%\u001A\u00020&X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableSuspendProfileListFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseComposeFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableSuspendProfileListViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableSuspendProfileListViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "profileUpdateEventBus", "Lnet/daum/android/cafe/v5/presentation/event/OtableProfileUpdateEventBus;", "getProfileUpdateEventBus", "()Lnet/daum/android/cafe/v5/presentation/event/OtableProfileUpdateEventBus;", "setProfileUpdateEventBus", "(Lnet/daum/android/cafe/v5/presentation/event/OtableProfileUpdateEventBus;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "ComposeView", "(Landroidx/compose/runtime/Composer;I)V", "initObserve", "initNavigationBar", "setTitleWithCount", "count", "", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableSuspendProfileListUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSuspendProfileListFragment extends b {
    public static final int $stable;
    public j profileUpdateEventBus;
    public final l u;
    public final OtableSuspendProfileListFragment.special..inlined.cafeViewModels.default.1 v;
    public static final z[] w;

    static {
        OtableSuspendProfileListFragment.w = new z[]{com.google.common.base.z.t(OtableSuspendProfileListFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/details/OtableSuspendProfileListViewModel;", 0)};
        OtableSuspendProfileListFragment.$stable = 8;
    }

    public OtableSuspendProfileListFragment() {
        super();
        this.u = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableViewModel.class), new a() {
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
        }, new a(this) {
            final a $extrasProducer;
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
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new a() {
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
        q q0 = new q(this, 2);
        P p0 = new P(this);
        this.v = new OtableSuspendProfileListFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, q0, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.n
    public void ComposeView(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x60A208F5);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            a2 a20 = L.collectAsStateWithLifecycle(this.p(), null, null, o1, 0, 3);
            LazyListState lazyListState0 = LazyListStateKt.rememberLazyListState(0, 0, o1, 0, 3);
            t t0 = w.Companion;
            Object object0 = a20.getValue();
            boolean z = ((s)o1).changedInstance(this);
            Object object1 = ((s)o1).rememberedValue();
            if(z || object1 == o.Companion.getEmpty()) {
                object1 = new net.daum.android.cafe.v5.presentation.screen.otable.details.w(this, 1);
                ((s)o1).updateRememberedValue(object1);
            }
            boolean z1 = ((s)o1).changedInstance(this);
            Object object2 = ((s)o1).rememberedValue();
            if(z1 || object2 == o.Companion.getEmpty()) {
                object2 = new q(this, 0);
                ((s)o1).updateRememberedValue(object2);
            }
            boolean z2 = ((s)o1).changedInstance(this);
            Object object3 = ((s)o1).rememberedValue();
            if(z2 || object3 == o.Companion.getEmpty()) {
                object3 = new q(this, 1);
                ((s)o1).updateRememberedValue(object3);
            }
            net.daum.android.cafe.v5.presentation.screen.otable.details.composable.c.OtableSuspendProfileListScreen(t0, ((v)object0), lazyListState0, ((a)object1), ((U7.l)object2), ((U7.l)object3), ((s)o1), 6, 0);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 29));
        }
    }

    public static final OtableSuspendProfileListViewModel access$getViewModel(OtableSuspendProfileListFragment otableSuspendProfileListFragment0) {
        return otableSuspendProfileListFragment0.p();
    }

    public static final void access$setTitleWithCount(OtableSuspendProfileListFragment otableSuspendProfileListFragment0, int v) {
        otableSuspendProfileListFragment0.n().navigationBar.setTitleWithCount(Z0.NavigationBar_string_title_otable_suspend_profile_list, v);
    }

    public final j getProfileUpdateEventBus() {
        j j0 = this.profileUpdateEventBus;
        if(j0 != null) {
            return j0;
        }
        A.throwUninitializedPropertyAccessException("profileUpdateEventBus");
        return null;
    }

    public final void initNavigationBar() {
        B0 b00 = this.n();
        b00.navigationBar.setTemplate(NavigationBarTemplate.OTABLE_SUSPEND_PROFILE_LIST);
        f f0 = new f(this, 1);
        b00.navigationBar.setMenuClickListener(f0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.p().setUp();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.initNavigationBar();
        FlowKt.launchWithLifecycle$default(this.p().getSuspendProfileListCount(), this, null, new OtableSuspendProfileListFragment.initObserve.1(this, null), 2, null);
        r r0 = this.getProfileUpdateEventBus().getEvents();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new OtableSuspendProfileListFragment.initObserve.2(this, null), 2, null);
    }

    public final OtableSuspendProfileListViewModel p() {
        return (OtableSuspendProfileListViewModel)this.v.getValue(this, OtableSuspendProfileListFragment.w[0]);
    }

    public final void setProfileUpdateEventBus(j j0) {
        A.checkNotNullParameter(j0, "<set-?>");
        this.profileUpdateEventBus = j0;
    }
}

