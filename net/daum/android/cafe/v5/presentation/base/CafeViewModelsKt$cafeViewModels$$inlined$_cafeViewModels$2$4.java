package net.daum.android.cafe.v5.presentation.base;

import U7.a;
import androidx.activity.ComponentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import n1.c;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0006"}, d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/activity/ActivityViewModelLazyKt$viewModels$4", "net/daum/android/cafe/v5/presentation/base/CafeViewModelsKt$_cafeViewModels$1$getValue$$inlined$viewModels$3"}, k = 3, mv = {2, 2, 0}, xi = 0xB0)
public final class CafeViewModelsKt.cafeViewModels..inlined._cafeViewModels.2.4 extends Lambda implements a {
    final a $extrasProducer;
    final ComponentActivity $this_viewModels;

    public CafeViewModelsKt.cafeViewModels..inlined._cafeViewModels.2.4(a a0, ComponentActivity componentActivity0) {
        this.$extrasProducer = a0;
        this.$this_viewModels = componentActivity0;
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
            return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
        }
        return this.$this_viewModels.getDefaultViewModelCreationExtras();
    }
}

