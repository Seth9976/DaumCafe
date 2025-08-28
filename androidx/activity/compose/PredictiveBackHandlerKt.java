package androidx.activity.compose;

import B.e;
import U7.l;
import U7.p;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.P;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.I;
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
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.r;
import kotlinx.coroutines.V;

public abstract class PredictiveBackHandlerKt {
    public static final void PredictiveBackHandler(boolean z, p p0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(-642000585);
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
            v2 |= (((s)o1).changed(p0) ? 0x20 : 16);
        }
        if((v2 & 19) == 18 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
        }
        else {
            if((v1 & 1) != 0) {
                z = true;
            }
            a2 a20 = N1.rememberUpdatedState(p0, o1, v2 >> 3 & 14);
            s s0 = (s)o1;
            s0.startReplaceableGroup(0xD4DFE628);
            s0.startReplaceableGroup(0xFFC7BCB7);
            Object object0 = s0.rememberedValue();
            n n0 = o.Companion;
            if(object0 == n0.getEmpty()) {
                object0 = e.f(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, s0), s0);
            }
            s0.endReplaceableGroup();
            V v3 = ((I)object0).getCoroutineScope();
            s0.endReplaceableGroup();
            s0.startReplaceableGroup(0xC02100EA);
            Object object1 = s0.rememberedValue();
            if(object1 == n0.getEmpty()) {
                object1 = new k(z, v3, ((p)a20.getValue()));
                s0.updateRememberedValue(object1);
            }
            s0.endReplaceableGroup();
            p p1 = (p)a20.getValue();
            s0.startReplaceableGroup(0xC02101A7);
            if((s0.changed(p1) | s0.changed(v3)) != 0 || s0.rememberedValue() == n0.getEmpty()) {
                ((k)object1).setCurrentOnBack(((p)a20.getValue()));
                ((k)object1).setOnBackScope(v3);
                s0.updateRememberedValue(L.INSTANCE);
            }
            s0.endReplaceableGroup();
            Boolean boolean0 = Boolean.valueOf(z);
            s0.startReplaceableGroup(0xC0210253);
            boolean z1 = s0.changed(((k)object1));
            boolean z2 = s0.changed(z);
            Object object2 = s0.rememberedValue();
            if((z1 | z2) != 0 || object2 == n0.getEmpty()) {
                object2 = new p(((k)object1), z, null) {
                    final k $backCallBack;
                    final boolean $enabled;
                    int label;

                    {
                        this.$backCallBack = k0;
                        this.$enabled = z;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.activity.compose.PredictiveBackHandlerKt.PredictiveBackHandler.2.1(this.$backCallBack, this.$enabled, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.activity.compose.PredictiveBackHandlerKt.PredictiveBackHandler.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        this.$backCallBack.setIsEnabled(this.$enabled);
                        return L.INSTANCE;
                    }
                };
                s0.updateRememberedValue(object2);
            }
            s0.endReplaceableGroup();
            EffectsKt.LaunchedEffect(boolean0, ((p)object2), s0, v2 & 14);
            P p2 = i.INSTANCE.getCurrent(s0, 6);
            if(p2 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            OnBackPressedDispatcher onBackPressedDispatcher0 = p2.getOnBackPressedDispatcher();
            F f0 = (F)s0.consume(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            s0.startReplaceableGroup(0xC02103DA);
            boolean z3 = s0.changed(onBackPressedDispatcher0);
            boolean z4 = s0.changed(f0);
            boolean z5 = s0.changed(((k)object1));
            Object object3 = s0.rememberedValue();
            if((z3 | z4 | z5) != 0 || object3 == n0.getEmpty()) {
                object3 = new l(onBackPressedDispatcher0, f0, ((k)object1)) {
                    final k $backCallBack;
                    final OnBackPressedDispatcher $backDispatcher;
                    final F $lifecycleOwner;

                    {
                        this.$backDispatcher = onBackPressedDispatcher0;
                        this.$lifecycleOwner = f0;
                        this.$backCallBack = k0;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        this.$backDispatcher.addCallback(this.$lifecycleOwner, this.$backCallBack);
                        return new androidx.activity.compose.l(this.$backCallBack);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }
                };
                s0.updateRememberedValue(object3);
            }
            s0.endReplaceableGroup();
            EffectsKt.DisposableEffect(f0, onBackPressedDispatcher0, ((l)object3), s0, 0);
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(z, p0, v, v1) {
                final int $$changed;
                final int $$default;
                final boolean $enabled;
                final p $onBack;

                {
                    this.$enabled = z;
                    this.$onBack = p0;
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
                    PredictiveBackHandlerKt.PredictiveBackHandler(this.$enabled, this.$onBack, o0, this.$$changed | 1, this.$$default);
                }
            });
        }
    }
}

