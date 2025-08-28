package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import Ib.G0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.ui.contentcapture.a;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.view.o;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u001F\u001A\u0004\u0018\u00010 H\u0002J$\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$2\b\u0010%\u001A\u0004\u0018\u00010&2\b\u0010\'\u001A\u0004\u0018\u00010(H\u0016J\u001A\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\"2\b\u0010\'\u001A\u0004\u0018\u00010(H\u0016J\u0010\u0010,\u001A\u00020*2\u0006\u0010\u0012\u001A\u00020\u0011H\u0002J\f\u0010-\u001A\u00020.*\u00020/H\u0002J\f\u00100\u001A\u000201*\u00020/H\u0002J\b\u00102\u001A\u00020*H\u0002J\b\u00103\u001A\u00020*H\u0016J\b\u00104\u001A\u00020*H\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR+\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\u00118B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001E\u0010\u0019\u001A\u00020\u001A8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u001B\u0010\u001C\"\u0004\b\u001D\u0010\u001E¨\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/restricted/OtableRestrictedHomeFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/restricted/OtableRestrictedHomeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/restricted/OtableRestrictedHomeViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOtableRestrictedHomeBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOtableRestrictedHomeBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOtableRestrictedHomeBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "getProfileIconLayout", "Lnet/daum/android/cafe/v5/presentation/screen/view/OcafeProfileImageLayout;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "restrictedTableName", "", "Lnet/daum/android/cafe/v5/presentation/model/TableRestrictedType;", "errorLayoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "observeViewModel", "onResume", "onPause", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableRestrictedHomeFragment extends b {
    public static final int $stable;
    public static final f Companion;
    public MainTabBarController mainTabBarController;
    public final l r;
    public final OtableRestrictedHomeFragment.special..inlined.cafeViewModels.default.1 s;
    public final i t;
    public static final z[] u;

    static {
        OtableRestrictedHomeFragment.u = new z[]{com.google.common.base.z.t(OtableRestrictedHomeFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/restricted/OtableRestrictedHomeViewModel;", 0), a.z(OtableRestrictedHomeFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOtableRestrictedHomeBinding;", 0)};
        OtableRestrictedHomeFragment.Companion = new f(null);
        OtableRestrictedHomeFragment.$stable = 8;
    }

    public OtableRestrictedHomeFragment() {
        super();
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableViewModel.class), new U7.a() {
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
        }, new U7.a(this) {
            final U7.a $extrasProducer;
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
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new U7.a() {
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
        O o0 = new O(this);
        this.s = new OtableRestrictedHomeFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.t = k.autoCleared(this);
    }

    public static final o access$getProfileIconLayout(OtableRestrictedHomeFragment otableRestrictedHomeFragment0) {
        otableRestrictedHomeFragment0.getClass();
        View view0 = ((G0)otableRestrictedHomeFragment0.t.getValue(otableRestrictedHomeFragment0, OtableRestrictedHomeFragment.u[1])).navigationBar.findButtonByType(NavigationButtonType.PROFILE);
        return view0 == null ? null : new o(view0);
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        G0 g00 = G0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(g00, "inflate(...)");
        this.t.setValue(this, OtableRestrictedHomeFragment.u[1], g00);
        View view0 = ((G0)this.t.getValue(this, OtableRestrictedHomeFragment.u[1])).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        ((OtableViewModel)this.r.getValue()).setDrawerLockMode(1);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        ((OtableViewModel)this.r.getValue()).setDrawerLockMode(0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        ErrorLayoutType errorLayoutType0;
        int v;
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        G0 g00 = G0.bind(view0);
        A.checkNotNullExpressionValue(g00, "bind(...)");
        g00.navigationBar.setTemplate(NavigationBarTemplate.OTABLE_RESTRICTED_HOME);
        MainTabBarController mainTabBarController0 = this.getMainTabBarController();
        g00.bottomTabBar.setContent(mainTabBarController0, net.daum.android.cafe.v5.presentation.screen.otable.restricted.a.INSTANCE.getLambda$1896027259$app_prodRelease());
        e e0 = new e(this, 0);
        g00.navigationBar.setMenuClickListener(e0);
        TextView textView0 = g00.tvTableName;
        z[] arr_z = OtableRestrictedHomeFragment.u;
        OtableRestrictedHomeFragment.special..inlined.cafeViewModels.default.1 otableRestrictedHomeFragment$special$$inlined$cafeViewModels$default$10 = this.s;
        TableRestrictedType tableRestrictedType0 = ((net.daum.android.cafe.v5.presentation.screen.otable.restricted.k)otableRestrictedHomeFragment$special$$inlined$cafeViewModels$default$10.getValue(this, arr_z[0])).getRestrictedType();
        int[] arr_v = g.$EnumSwitchMapping$1;
        switch(arr_v[tableRestrictedType0.ordinal()]) {
            case 1: {
                v = Z0.OtableHomeFragment_restricted_table_I1_title;
                break;
            }
            case 2: 
            case 3: {
                v = Z0.OtableHomeFragment_restricted_table_I2_title;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        textView0.setText(v);
        ErrorLayout errorLayout0 = g00.errorLayoutRestrictedTable;
        switch(arr_v[((net.daum.android.cafe.v5.presentation.screen.otable.restricted.k)otableRestrictedHomeFragment$special$$inlined$cafeViewModels$default$10.getValue(this, arr_z[0])).getRestrictedType().ordinal()]) {
            case 1: {
                errorLayoutType0 = ErrorLayoutType.OTABLE_RESTRICTED_TABLE_BY_TEMP;
                break;
            }
            case 2: 
            case 3: {
                errorLayoutType0 = ErrorLayoutType.OTABLE_RESTRICTED_TABLE_BY_ADMIN;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        errorLayout0.show(errorLayoutType0);
        l9.f f0 = new l9.f(this, 26);
        g00.errorLayoutRestrictedTable.setOnButtonClickListener(f0);
        FlowKt.launchWithLifecycle$default(((OtableViewModel)this.r.getValue()).getRepresentProfileFlow(), this, null, new OtableRestrictedHomeFragment.observeViewModel.1(this, null), 2, null);
        T.requestPublicProfile$default(((OtableViewModel)this.r.getValue()), null, 1, null);
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }
}

