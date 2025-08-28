package androidx.compose.material3.internal;

import U7.a;
import U7.l;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import androidx.lifecycle.compose.p;
import kotlin.L;
import kotlin.jvm.internal.A;

public abstract class AccessibilityServiceStateProvider_androidKt {
    public static final void a(F f0, l l0, a a0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x90A396B3);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(f0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            if((v1 & 2) != 0) {
                l0 = AccessibilityServiceStateProvider_androidKt.ObserveState.1.INSTANCE;
            }
            if((v1 & 4) != 0) {
                a0 = AccessibilityServiceStateProvider_androidKt.ObserveState.2.INSTANCE;
            }
            int v3 = 0;
            boolean z = ((s)o1).changedInstance(f0);
            if((v2 & 0x380) == 0x100) {
                v3 = 1;
            }
            Object object0 = ((s)o1).rememberedValue();
            if(((v2 & 0x70) == 0x20 | z | v3) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new AccessibilityServiceStateProvider_androidKt.ObserveState.3.1(f0, l0, a0);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.DisposableEffect(f0, ((l)object0), ((s)o1), v2 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new AccessibilityServiceStateProvider_androidKt.ObserveState.4(f0, l0, a0, v, v1));
        }
    }

    public static final void access$ObserveState(F f0, l l0, a a0, o o0, int v, int v1) {
        AccessibilityServiceStateProvider_androidKt.a(f0, l0, a0, o0, v, v1);
    }

    public static final a2 rememberAccessibilityServiceState(boolean z, boolean z1, o o0, int v, int v1) {
        int v2 = 1;
        if((v1 & 1) != 0) {
            z = true;
        }
        if((v1 & 2) != 0) {
            z1 = true;
        }
        Object object0 = ((Context)((s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext())).getSystemService("accessibility");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        int v3 = ((v & 14 ^ 6) <= 4 || !((s)o0).changed(z)) && (v & 6) != 4 ? 0 : 1;
        if(((v & 0x70 ^ 0x30) <= 0x20 || !((s)o0).changed(z1)) && (v & 0x30) != 0x20) {
            v2 = 0;
        }
        Object object1 = ((s)o0).rememberedValue();
        if((v3 | v2) != 0 || object1 == o.Companion.getEmpty()) {
            object1 = new D(z, z1);
            ((s)o0).updateRememberedValue(object1);
        }
        Object object2 = ((s)o0).consume(p.getLocalLifecycleOwner());
        boolean z2 = ((s)o0).changed(((D)object1));
        boolean z3 = ((s)o0).changedInstance(((AccessibilityManager)object0));
        Object object3 = ((s)o0).rememberedValue();
        if((z2 | z3) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new l(((D)object1), ((AccessibilityManager)object0)) {
                final AccessibilityManager $accessibilityManager;
                final D $listener;

                {
                    this.$listener = d0;
                    this.$accessibilityManager = accessibilityManager0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((Lifecycle.Event)object0));
                    return L.INSTANCE;
                }

                public final void invoke(Lifecycle.Event lifecycle$Event0) {
                    if(lifecycle$Event0 == Lifecycle.Event.ON_RESUME) {
                        this.$listener.register(this.$accessibilityManager);
                    }
                }
            };
            ((s)o0).updateRememberedValue(object3);
        }
        boolean z4 = ((s)o0).changed(((D)object1));
        boolean z5 = ((s)o0).changedInstance(((AccessibilityManager)object0));
        Object object4 = ((s)o0).rememberedValue();
        if((z4 | z5) != 0 || object4 == o.Companion.getEmpty()) {
            object4 = new a(((D)object1), ((AccessibilityManager)object0)) {
                final AccessibilityManager $accessibilityManager;
                final D $listener;

                {
                    this.$listener = d0;
                    this.$accessibilityManager = accessibilityManager0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    this.invoke();
                    return L.INSTANCE;
                }

                public final void invoke() {
                    this.$listener.unregister(this.$accessibilityManager);
                }
            };
            ((s)o0).updateRememberedValue(object4);
        }
        AccessibilityServiceStateProvider_androidKt.a(((F)object2), ((l)object3), ((a)object4), ((s)o0), 0, 0);
        return (D)object1;
    }
}

