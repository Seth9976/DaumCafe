package androidx.navigation;

import U7.l;
import android.os.Bundle;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/s;", "it", "Lkotlin/L;", "invoke", "(Landroidx/navigation/s;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavController.navigate.5 extends Lambda implements l {
    final Bundle $finalArgs;
    final Ref.BooleanRef $navigated;
    final NavDestination $node;

    public NavController.navigate.5(Ref.BooleanRef ref$BooleanRef0, NavController navController0, NavDestination navDestination0, Bundle bundle0) {
        this.$navigated = ref$BooleanRef0;
        NavController.this = navController0;
        this.$node = navDestination0;
        this.$finalArgs = bundle0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((s)object0));
        return L.INSTANCE;
    }

    public final void invoke(s s0) {
        A.checkNotNullParameter(s0, "it");
        this.$navigated.element = true;
        NavController.this.a(this.$node, this.$finalArgs, s0, h0.emptyList());
    }
}

