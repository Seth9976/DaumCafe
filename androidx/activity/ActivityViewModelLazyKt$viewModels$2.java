package androidx.activity;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import n1.c;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/D0;", "VM", "Ln1/c;", "invoke", "()Ln1/c;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class ActivityViewModelLazyKt.viewModels.2 extends Lambda implements a {
    final ComponentActivity $this_viewModels;

    public ActivityViewModelLazyKt.viewModels.2(ComponentActivity componentActivity0) {
        this.$this_viewModels = componentActivity0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final c invoke() {
        return this.$this_viewModels.getDefaultViewModelCreationExtras();
    }
}

