package net.daum.android.cafe.v5.di.components.homemain;

import U7.a;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import n1.c;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$7", "net/daum/android/cafe/v5/presentation/base/CafeViewModelsKt$_createViewModel$1$getValue$$inlined$viewModels$3"}, k = 3, mv = {2, 2, 0}, xi = 0xB0)
public final class HomeMainViewModelStoreOwnerKt.homeMainViewModel..inlined._createViewModel.1.4 extends Lambda implements a {
    final a $extrasProducer;
    final l $owner$delegate;

    public HomeMainViewModelStoreOwnerKt.homeMainViewModel..inlined._createViewModel.1.4(a a0, l l0) {
        this.$extrasProducer = a0;
        this.$owner$delegate = l0;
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
            if(c0 != null) {
                return c0;
            }
        }
        P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
        r r0 = p00 instanceof r ? ((r)p00) : null;
        return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
    }
}

