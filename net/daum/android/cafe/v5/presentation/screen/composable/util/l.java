package net.daum.android.cafe.v5.presentation.screen.composable.util;

import U7.p;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.navigation.M;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.extension.FlowKt;

public final class l {
    public static final int $stable = 8;
    public final k a;

    public l() {
        super();
        this.a = n.Channel$default(-1, null, null, 6, null);
    }

    public final void launchWithLifecycle(F f0, Lifecycle.State lifecycle$State0, p p0) {
        A.checkNotNullParameter(f0, "lifecycleOwner");
        A.checkNotNullParameter(lifecycle$State0, "minActiveState");
        A.checkNotNullParameter(p0, "action");
        FlowKt.launchWithLifecycle(j.receiveAsFlow(this.a), f0.getLifecycle(), lifecycle$State0, p0);
    }

    public static void launchWithLifecycle$default(l l0, F f0, Lifecycle.State lifecycle$State0, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            lifecycle$State0 = Lifecycle.State.CREATED;
        }
        l0.launchWithLifecycle(f0, lifecycle$State0, p0);
    }

    public final void navigate(M m0) {
        A.checkNotNullParameter(m0, "direction");
        this.navigate(new e(m0));
    }

    public final void navigate(net.daum.android.cafe.v5.presentation.screen.composable.util.k k0) {
        A.checkNotNullParameter(k0, "destination");
        this.a.trySend-JP2dKIU(k0);
    }
}

