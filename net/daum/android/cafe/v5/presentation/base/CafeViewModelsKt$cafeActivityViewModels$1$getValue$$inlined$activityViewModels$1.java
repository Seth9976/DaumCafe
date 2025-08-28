package net.daum.android.cafe.v5.presentation.base;

import U7.a;
import androidx.fragment.app.J;
import androidx.lifecycle.O0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$4"}, k = 3, mv = {2, 2, 0}, xi = 0xB0)
public final class CafeViewModelsKt.cafeActivityViewModels.1.getValue..inlined.activityViewModels.1 extends Lambda implements a {
    final J $this_activityViewModels;

    public CafeViewModelsKt.cafeActivityViewModels.1.getValue..inlined.activityViewModels.1(J j0) {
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
}

