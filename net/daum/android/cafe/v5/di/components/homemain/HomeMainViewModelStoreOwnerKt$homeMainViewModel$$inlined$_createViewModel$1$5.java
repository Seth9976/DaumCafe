package net.daum.android.cafe.v5.di.components.homemain;

import U7.a;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$8", "net/daum/android/cafe/v5/presentation/base/CafeViewModelsKt$_createViewModel$1$getValue$$inlined$viewModels$4"}, k = 3, mv = {2, 2, 0}, xi = 0xB0)
public final class HomeMainViewModelStoreOwnerKt.homeMainViewModel..inlined._createViewModel.1.5 extends Lambda implements a {
    final l $owner$delegate;
    final J $this_viewModels;

    public HomeMainViewModelStoreOwnerKt.homeMainViewModel..inlined._createViewModel.1.5(J j0, l l0) {
        this.$this_viewModels = j0;
        this.$owner$delegate = l0;
        super(0);
    }

    public final J0 invoke() {
        P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
        r r0 = p00 instanceof r ? ((r)p00) : null;
        if(r0 != null) {
            J0 j00 = r0.getDefaultViewModelProviderFactory();
            return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
        }
        return this.$this_viewModels.getDefaultViewModelProviderFactory();
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }
}

