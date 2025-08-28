package androidx.navigation.compose;

import U7.p;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.saveable.a;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.D0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.navigation.s;
import java.lang.ref.WeakReference;
import kotlin.L;
import kotlin.jvm.internal.G;
import n1.c;

public abstract class NavBackStackEntryProviderKt {
    public static final void LocalOwnersProvider(s s0, a a0, p p0, o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(-1579360880);
        int v1 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(s0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(a0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(p0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            CompositionLocalKt.CompositionLocalProvider(new a1[]{androidx.lifecycle.viewmodel.compose.a.INSTANCE.provides(s0), androidx.lifecycle.compose.p.getLocalLifecycleOwner().provides(s0), AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner().provides(s0)}, b.rememberComposableLambda(0xFCD860D0, true, new p(a0, p0) {
                final p $content;
                final a $saveableStateHolder;

                {
                    this.$saveableStateHolder = a0;
                    this.$content = p0;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    if((v & 3) == 2 && ((androidx.compose.runtime.s)o0).getSkipping()) {
                        ((androidx.compose.runtime.s)o0).skipToGroupEnd();
                        return;
                    }
                    NavBackStackEntryProviderKt.access$SaveableStateProvider(this.$saveableStateHolder, this.$content, o0, 0);
                }
            }, o1, 54), o1, a1.$stable | 0x30);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(s0, a0, p0, v) {
                final int $$changed;
                final p $content;
                final a $saveableStateHolder;
                final s $this_LocalOwnersProvider;

                {
                    this.$this_LocalOwnersProvider = s0;
                    this.$saveableStateHolder = a0;
                    this.$content = p0;
                    this.$$changed = v;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    NavBackStackEntryProviderKt.LocalOwnersProvider(this.$this_LocalOwnersProvider, this.$saveableStateHolder, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void access$SaveableStateProvider(a a0, p p0, o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x483B17A9);
        int v1 = (v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(a0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((androidx.compose.runtime.s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 19) == 18 && ((androidx.compose.runtime.s)o1).getSkipping()) {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        else {
            ((androidx.compose.runtime.s)o1).startReplaceableGroup(0x671A9C9B);
            P0 p00 = androidx.lifecycle.viewmodel.compose.a.INSTANCE.getCurrent(((androidx.compose.runtime.s)o1), 6);
            if(p00 == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            c c0 = p00 instanceof r ? ((r)p00).getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            D0 d00 = androidx.lifecycle.viewmodel.compose.c.viewModel(G.getOrCreateKotlinClass(androidx.navigation.compose.a.class), p00, null, null, c0, ((androidx.compose.runtime.s)o1), 0, 0);
            ((androidx.compose.runtime.s)o1).endReplaceableGroup();
            ((androidx.navigation.compose.a)d00).setSaveableStateHolderRef(new WeakReference(a0));
            a0.SaveableStateProvider(((androidx.navigation.compose.a)d00).getId(), p0, ((androidx.compose.runtime.s)o1), v1 << 6 & 0x380 | v1 & 0x70);
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new NavBackStackEntryProviderKt.SaveableStateProvider.1(a0, p0, v));
        }
    }
}

