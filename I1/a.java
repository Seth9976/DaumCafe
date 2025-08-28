package i1;

import U7.l;
import android.content.Context;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import dagger.hilt.android.lifecycle.HiltViewModelExtensions;
import kotlin.jvm.internal.A;
import n1.c;

public abstract class a {
    public static final J0 createHiltViewModelFactory(P0 p00, o o0, int v) {
        ((s)o0).startReplaceableGroup(1770922558);
        J0 j00 = p00 instanceof r ? h1.a.create(((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext())), ((r)p00).getDefaultViewModelProviderFactory()) : null;
        ((s)o0).endReplaceableGroup();
        return j00;
    }

    public static final D0 hiltViewModel(P0 p00, String s, l l0, o o0, int v, int v1) {
        ((s)o0).startReplaceableGroup(0xFB046115);
        if((v1 & 1) != 0) {
            p00 = androidx.lifecycle.viewmodel.compose.a.INSTANCE.getCurrent(((s)o0), androidx.lifecycle.viewmodel.compose.a.$stable);
            if(p00 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        }
        if((v1 & 2) != 0) {
            s = null;
        }
        J0 j00 = a.createHiltViewModelFactory(p00, ((s)o0), v & 14);
        c c0 = p00 instanceof r ? HiltViewModelExtensions.withCreationCallback(((r)p00).getDefaultViewModelCreationExtras(), l0) : HiltViewModelExtensions.withCreationCallback(n1.a.INSTANCE, l0);
        ((s)o0).startReplaceableGroup(0x671A9C9B);
        A.reifiedOperationMarker(4, "VM");
        D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(D0.class, p00, s, j00, c0, ((s)o0), (v & 0x7E) << 3 & 0x380 | 0x9048, 0);
        ((s)o0).endReplaceableGroup();
        ((s)o0).endReplaceableGroup();
        return d00;
    }

    public static final D0 hiltViewModel(P0 p00, String s, o o0, int v, int v1) {
        ((s)o0).startReplaceableGroup(0x70B323C8);
        if((v1 & 1) != 0) {
            p00 = androidx.lifecycle.viewmodel.compose.a.INSTANCE.getCurrent(((s)o0), androidx.lifecycle.viewmodel.compose.a.$stable);
            if(p00 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        }
        if((v1 & 2) != 0) {
            s = null;
        }
        J0 j00 = a.createHiltViewModelFactory(p00, ((s)o0), v & 14);
        ((s)o0).startReplaceableGroup(0x671A9C9B);
        c c0 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
        A.reifiedOperationMarker(4, "VM");
        D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(D0.class, p00, s, j00, c0, ((s)o0), (v & 0x7E) << 3 & 0x380 | 0x9048, 0);
        ((s)o0).endReplaceableGroup();
        ((s)o0).endReplaceableGroup();
        return d00;
    }
}

