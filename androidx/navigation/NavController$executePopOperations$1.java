package androidx.navigation;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/s;", "entry", "Lkotlin/L;", "invoke", "(Landroidx/navigation/s;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavController.executePopOperations.1 extends Lambda implements l {
    final Ref.BooleanRef $popped;
    final Ref.BooleanRef $receivedPop;
    final boolean $saveState;
    final v $savedState;

    public NavController.executePopOperations.1(Ref.BooleanRef ref$BooleanRef0, Ref.BooleanRef ref$BooleanRef1, NavController navController0, boolean z, v v0) {
        this.$receivedPop = ref$BooleanRef0;
        this.$popped = ref$BooleanRef1;
        NavController.this = navController0;
        this.$saveState = z;
        this.$savedState = v0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((s)object0));
        return L.INSTANCE;
    }

    public final void invoke(s s0) {
        A.checkNotNullParameter(s0, "entry");
        this.$receivedPop.element = true;
        this.$popped.element = true;
        NavController.access$popEntryFromBackStack(NavController.this, s0, this.$saveState, this.$savedState);
    }
}

