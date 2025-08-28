package androidx.lifecycle.viewmodel.compose;

import U7.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.lifecycle.D0;
import androidx.lifecycle.H0;
import androidx.lifecycle.J0;
import androidx.lifecycle.N0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import n1.a;
import n1.c;
import n1.e;

public abstract class d {
    public static final D0 get(P0 p00, kotlin.reflect.d d0, String s, J0 j00, c c0) {
        N0 n00;
        A.checkNotNullParameter(p00, "<this>");
        A.checkNotNullParameter(d0, "modelClass");
        A.checkNotNullParameter(c0, "extras");
        if(j00 != null) {
            O0 o00 = p00.getViewModelStore();
            n00 = N0.Companion.create(o00, j00, c0);
            return s == null ? n00.get(d0) : n00.get(s, d0);
        }
        if(p00 instanceof r) {
            O0 o01 = p00.getViewModelStore();
            J0 j01 = ((r)p00).getDefaultViewModelProviderFactory();
            n00 = N0.Companion.create(o01, j01, c0);
            return s == null ? n00.get(d0) : n00.get(s, d0);
        }
        n00 = H0.create$default(N0.Companion, p00, null, null, 6, null);
        return s == null ? n00.get(d0) : n00.get(s, d0);
    }

    public static D0 get$default(P0 p00, kotlin.reflect.d d0, String s, J0 j00, c c0, int v, Object object0) {
        if((v & 2) != 0) {
            s = null;
        }
        if((v & 4) != 0) {
            j00 = null;
        }
        if((v & 8) != 0) {
            if(p00 instanceof r) {
                return androidx.lifecycle.viewmodel.compose.c.get(p00, d0, s, j00, ((r)p00).getDefaultViewModelCreationExtras());
            }
            c0 = a.INSTANCE;
        }
        return androidx.lifecycle.viewmodel.compose.c.get(p00, d0, s, j00, c0);
    }

    public static final D0 viewModel(P0 p00, String s, l l0, o o0, int v, int v1) {
        A.checkNotNullParameter(l0, "initializer");
        ((s)o0).startReplaceableGroup(0x18FF324A);
        if((v1 & 1) != 0) {
            p00 = androidx.lifecycle.viewmodel.compose.a.INSTANCE.getCurrent(((s)o0), 6);
            if(p00 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        }
        if((v1 & 2) != 0) {
            s = null;
        }
        A.reifiedOperationMarker(4, "VM");
        kotlin.reflect.d d0 = G.getOrCreateKotlinClass(D0.class);
        e e0 = new e();
        A.reifiedOperationMarker(4, "VM");
        e0.addInitializer(G.getOrCreateKotlinClass(D0.class), l0);
        J0 j00 = e0.build();
        c c0 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : a.INSTANCE;
        D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(d0, p00, s, j00, c0, ((s)o0), v << 3 & 0x3F0, 0);
        ((s)o0).endReplaceableGroup();
        return d00;
    }

    public static final D0 viewModel(P0 p00, String s, J0 j00, c c0, o o0, int v, int v1) {
        ((s)o0).startReplaceableGroup(0x671A9C9B);
        if((v1 & 1) != 0) {
            p00 = androidx.lifecycle.viewmodel.compose.a.INSTANCE.getCurrent(((s)o0), 6);
            if(p00 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        }
        if((v1 & 8) != 0) {
            c c1 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : a.INSTANCE;
            c0 = c1;
        }
        A.reifiedOperationMarker(4, "VM");
        D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(G.getOrCreateKotlinClass(D0.class), p00, ((v1 & 2) == 0 ? s : null), ((v1 & 4) == 0 ? j00 : null), c0, ((s)o0), v << 3 & 0xFFF0, 0);
        ((s)o0).endReplaceableGroup();
        return d00;
    }

    public static final D0 viewModel(kotlin.reflect.d d0, P0 p00, String s, J0 j00, c c0, o o0, int v, int v1) {
        A.checkNotNullParameter(d0, "modelClass");
        ((s)o0).startReplaceableGroup(0x63C16600);
        if((v1 & 2) != 0) {
            p00 = androidx.lifecycle.viewmodel.compose.a.INSTANCE.getCurrent(((s)o0), 6);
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
            c0 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : a.INSTANCE;
        }
        D0 d00 = androidx.lifecycle.viewmodel.compose.c.get(p00, d0, s, j00, c0);
        ((s)o0).endReplaceableGroup();
        return d00;
    }
}

