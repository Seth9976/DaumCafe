package androidx.activity.compose;

import U7.a;
import U7.l;
import U7.p;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.P;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.F;
import kotlin.L;

public abstract class BackHandlerKt {
    public static final void BackHandler(boolean z, a a0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xEA74A72A);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(z) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(a0) ? 0x20 : 16);
        }
        if((v2 & 19) == 18 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
        }
        else {
            if((v1 & 1) != 0) {
                z = true;
            }
            a2 a20 = N1.rememberUpdatedState(a0, o1, v2 >> 3 & 14);
            s s0 = (s)o1;
            s0.startReplaceableGroup(0xC61D4737);
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = new e(z, a20);
                s0.updateRememberedValue(object0);
            }
            s0.endReplaceableGroup();
            s0.startReplaceableGroup(0xC61D4847);
            boolean z1 = s0.changed(((e)object0));
            boolean z2 = s0.changed(z);
            Object object1 = s0.rememberedValue();
            if((z1 | z2) != 0 || object1 == n0.getEmpty()) {
                object1 = new a(((e)object0), z) {
                    final e $backCallback;
                    final boolean $enabled;

                    {
                        this.$backCallback = e0;
                        this.$enabled = z;
                        super(0);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.invoke();
                        return L.INSTANCE;
                    }

                    public final void invoke() {
                        this.$backCallback.setEnabled(this.$enabled);
                    }
                };
                s0.updateRememberedValue(object1);
            }
            s0.endReplaceableGroup();
            EffectsKt.SideEffect(((a)object1), s0, 0);
            P p0 = i.INSTANCE.getCurrent(s0, 6);
            if(p0 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            OnBackPressedDispatcher onBackPressedDispatcher0 = p0.getOnBackPressedDispatcher();
            F f0 = (F)s0.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            s0.startReplaceableGroup(0xC61D49B0);
            boolean z3 = s0.changed(onBackPressedDispatcher0);
            boolean z4 = s0.changed(f0);
            boolean z5 = s0.changed(((e)object0));
            Object object2 = s0.rememberedValue();
            if((z3 | z4 | z5) != 0 || object2 == n0.getEmpty()) {
                object2 = new l(onBackPressedDispatcher0, f0, ((e)object0)) {
                    final e $backCallback;
                    final OnBackPressedDispatcher $backDispatcher;
                    final F $lifecycleOwner;

                    {
                        this.$backDispatcher = onBackPressedDispatcher0;
                        this.$lifecycleOwner = f0;
                        this.$backCallback = e0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        this.$backDispatcher.addCallback(this.$lifecycleOwner, this.$backCallback);
                        return new d(this.$backCallback);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s0.updateRememberedValue(object2);
            }
            s0.endReplaceableGroup();
            EffectsKt.DisposableEffect(f0, onBackPressedDispatcher0, ((l)object2), s0, 0);
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, a0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $enabled;
                final a $onBack;

                {
                    this.$enabled = z;
                    this.$onBack = a0;
                    this.$$changed = v;
                    this.$$default = v1;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    BackHandlerKt.BackHandler(this.$enabled, this.$onBack, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }

    public static final a access$BackHandler$lambda$0(a2 a20) {
        return (a)a20.getValue();
    }
}

