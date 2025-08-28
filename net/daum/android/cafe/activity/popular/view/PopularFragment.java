package net.daum.android.cafe.activity.popular.view;

import Ib.K0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.X0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017H\u0016J\u001A\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00112\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017H\u0016R\u001E\u0010\u0004\u001A\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\r¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/activity/popular/view/PopularFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "navHostFragment", "Landroidx/navigation/fragment/NavHostFragment;", "getNavHostFragment", "()Landroidx/navigation/fragment/NavHostFragment;", "navHostFragment$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularFragment extends a {
    public static final int $stable = 8;
    public MainTabBarController mainTabBarController;
    public final l q;

    public PopularFragment() {
        super();
        this.q = n.lazy(new d(this, 0));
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
        K0 k00 = K0.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(k00, "inflate(...)");
        View view0 = k00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        NavController navController0 = ((NavHostFragment)this.q.getValue()).getNavController();
        navController0.setGraph(X0.nav_main_popular, this.getArguments());
        navController0.addOnDestinationChangedListener(new e(this));
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }
}

