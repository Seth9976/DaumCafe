package androidx.activity;

import U7.a;
import androidx.lifecycle.J0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/D0;", "VM", "Landroidx/lifecycle/J0;", "invoke", "()Landroidx/lifecycle/J0;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class ActivityViewModelLazyKt.viewModels.factoryPromise.1 extends Lambda implements a {
    final ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt.viewModels.factoryPromise.1(ComponentActivity componentActivity0) {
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
}

