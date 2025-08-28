package androidx.navigation;

import U7.l;
import android.os.Bundle;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.IntRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/navigation/s;", "entry", "Lkotlin/L;", "invoke", "(Landroidx/navigation/s;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NavController.executeRestoreState.3 extends Lambda implements l {
    final Bundle $args;
    final List $entries;
    final Ref.IntRef $lastNavigatedIndex;
    final Ref.BooleanRef $navigated;

    public NavController.executeRestoreState.3(Ref.BooleanRef ref$BooleanRef0, List list0, Ref.IntRef ref$IntRef0, NavController navController0, Bundle bundle0) {
        this.$navigated = ref$BooleanRef0;
        this.$entries = list0;
        this.$lastNavigatedIndex = ref$IntRef0;
        NavController.this = navController0;
        this.$args = bundle0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((s)object0));
        return L.INSTANCE;
    }

    public final void invoke(s s0) {
        List list0;
        A.checkNotNullParameter(s0, "entry");
        this.$navigated.element = true;
        int v = this.$entries.indexOf(s0);
        if(v == -1) {
            list0 = h0.emptyList();
        }
        else {
            list0 = this.$entries.subList(this.$lastNavigatedIndex.element, v + 1);
            this.$lastNavigatedIndex.element = v + 1;
        }
        NavController.access$addEntryToBackStack(NavController.this, s0.getDestination(), this.$args, s0, list0);
    }
}

