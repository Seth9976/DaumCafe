package androidx.lifecycle.viewmodel.compose;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.lifecycle.D0;
import androidx.lifecycle.J0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;

public abstract class e {
    @f
    public static final D0 viewModel(P0 p00, String s, J0 j00, o o0, int v, int v1) {
        ((s)o0).startReplaceableGroup(0x11CECD5A);
        if((v1 & 1) != 0) {
            p00 = a.INSTANCE.getCurrent(((s)o0), 6);
            if(p00 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        }
        A.reifiedOperationMarker(4, "VM");
        D0 d00 = c.viewModel(G.getOrCreateKotlinClass(D0.class), p00, ((v1 & 2) == 0 ? s : null), ((v1 & 4) == 0 ? j00 : null), null, ((s)o0), v << 3 & 0x1FF0, 16);
        ((s)o0).endReplaceableGroup();
        return d00;
    }

    @f
    public static final D0 viewModel(Class class0, P0 p00, String s, J0 j00, o o0, int v, int v1) {
        A.checkNotNullParameter(class0, "modelClass");
        ((s)o0).startReplaceableGroup(0xB558CDAE);
        if((v1 & 2) != 0) {
            p00 = a.INSTANCE.getCurrent(((s)o0), 6);
            if(p00 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        }
        if((v1 & 4) != 0) {
            s = null;
        }
        D0 d00 = d.get$default(p00, T7.a.getKotlinClass(class0), s, ((v1 & 8) == 0 ? j00 : null), null, 8, null);
        ((s)o0).endReplaceableGroup();
        return d00;
    }

    public static final D0 viewModel(Class class0, P0 p00, String s, J0 j00, n1.c c0, o o0, int v, int v1) {
        A.checkNotNullParameter(class0, "modelClass");
        ((s)o0).startReplaceableGroup(0xA2A343A6);
        if((v1 & 2) != 0) {
            p00 = a.INSTANCE.getCurrent(((s)o0), 6);
            if(p00 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        }
        if((v1 & 4) != 0) {
            s = null;
        }
        if((v1 & 8) != 0) {
            j00 = null;
        }
        if((v1 & 16) != 0) {
            c0 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
        }
        D0 d00 = c.get(p00, T7.a.getKotlinClass(class0), s, j00, c0);
        ((s)o0).endReplaceableGroup();
        return d00;
    }
}

