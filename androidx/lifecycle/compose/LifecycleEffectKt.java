package androidx.lifecycle.compose;

import U7.a;
import U7.l;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Y;
import androidx.compose.runtime.a0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import java.util.Arrays;
import kotlin.L;
import kotlin.f;
import kotlin.jvm.internal.K;

public abstract class LifecycleEffectKt {
    public static final void LifecycleEventEffect(Lifecycle.Event lifecycle$Event0, F f0, a a0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(-709389590);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(lifecycle$Event0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changedInstance(f0) ? 16 : 0x20);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(a0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) == 0x92 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
        }
        else {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
            }
            else if((v1 & 2) != 0) {
                f0 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= 0xFFFFFF8F;
            }
            ((s)o1).endDefaults();
            if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
                throw new IllegalArgumentException("LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked.");
            }
            a2 a20 = N1.rememberUpdatedState(a0, ((s)o1), v2 >> 6 & 14);
            boolean z = ((s)o1).changed(a20);
            boolean z1 = ((s)o1).changedInstance(f0);
            Object object0 = ((s)o1).rememberedValue();
            if(((v2 & 14) == 4 | z | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new l(f0, lifecycle$Event0, a20) {
                    final a2 $currentOnEvent$delegate;
                    final Lifecycle.Event $event;
                    final F $lifecycleOwner;

                    {
                        this.$lifecycleOwner = f0;
                        this.$event = lifecycle$Event0;
                        this.$currentOnEvent$delegate = a20;
                        super(1);
                    }

                    public final Y invoke(a0 a00) {
                        c c0 = new c(this.$event, this.$currentOnEvent$delegate);
                        this.$lifecycleOwner.getLifecycle().addObserver(c0);
                        return new d(this.$lifecycleOwner, c0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((a0)object0));
                    }

                    private static final void invoke$lambda$0(Lifecycle.Event lifecycle$Event0, a2 a20, F f0, Lifecycle.Event lifecycle$Event1) {
                        if(lifecycle$Event1 == lifecycle$Event0) {
                            LifecycleEffectKt.access$LifecycleEventEffect$lambda$0(a20).invoke();
                        }
                    }
                };
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.DisposableEffect(f0, ((l)object0), ((s)o1), v2 >> 3 & 14);
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(lifecycle$Event0, f0, a0, v, v1) {
                final int $$changed;
                final int $$default;
                final Lifecycle.Event $event;
                final F $lifecycleOwner;
                final a $onEvent;

                {
                    this.$event = lifecycle$Event0;
                    this.$lifecycleOwner = f0;
                    this.$onEvent = a0;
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
                    LifecycleEffectKt.LifecycleEventEffect(this.$event, this.$lifecycleOwner, this.$onEvent, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LifecycleResumeEffect(F f0, l l0, o o0, int v, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xD3726B0E);
        if((v & 1) == 0 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new U7.p(f0, l0, v, v1) {
                    final int $$changed;
                    final int $$default;
                    final l $effects;
                    final F $lifecycleOwner;

                    {
                        this.$lifecycleOwner = f0;
                        this.$effects = l0;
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
                        LifecycleEffectKt.LifecycleResumeEffect(this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                    }
                });
            }
            return;
        }
        ((s)o1).startDefaults();
        if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
            ((s)o1).skipToGroupEnd();
        }
        else if((v1 & 1) != 0) {
            F f1 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
        }
        ((s)o1).endDefaults();
        throw new IllegalStateException("LifecycleResumeEffect must provide one or more \'key\' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
    }

    public static final void LifecycleResumeEffect(Object object0, F f0, l l0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(1220373486);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(object0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changedInstance(f0) ? 16 : 0x20);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
            }
            else if((v1 & 2) != 0) {
                f0 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= 0xFFFFFF8F;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(object0);
            boolean z1 = ((s)o1).changed(f0);
            Object object1 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new androidx.lifecycle.compose.l(f0.getLifecycle());
                ((s)o1).updateRememberedValue(object1);
            }
            LifecycleEffectKt.a(f0, ((androidx.lifecycle.compose.l)object1), l0, ((s)o1), v2 >> 3 & 14 | v2 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(object0, f0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $effects;
                final Object $key1;
                final F $lifecycleOwner;

                {
                    this.$key1 = object0;
                    this.$lifecycleOwner = f0;
                    this.$effects = l0;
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
                    LifecycleEffectKt.LifecycleResumeEffect(this.$key1, this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LifecycleResumeEffect(Object object0, Object object1, F f0, l l0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x2CDCFCCE);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(object0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(object1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changedInstance(f0) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
            }
            else if((v1 & 4) != 0) {
                f0 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= -897;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(object0);
            boolean z1 = ((s)o1).changed(object1);
            boolean z2 = ((s)o1).changed(f0);
            Object object2 = ((s)o1).rememberedValue();
            if((z | z1 | z2) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new androidx.lifecycle.compose.l(f0.getLifecycle());
                ((s)o1).updateRememberedValue(object2);
            }
            LifecycleEffectKt.a(f0, ((androidx.lifecycle.compose.l)object2), l0, ((s)o1), v2 >> 6 & 14 | v2 >> 3 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(object0, object1, f0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $effects;
                final Object $key1;
                final Object $key2;
                final F $lifecycleOwner;

                {
                    this.$key1 = object0;
                    this.$key2 = object1;
                    this.$lifecycleOwner = f0;
                    this.$effects = l0;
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
                    LifecycleEffectKt.LifecycleResumeEffect(this.$key1, this.$key2, this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LifecycleResumeEffect(Object object0, Object object1, Object object2, F f0, l l0, o o0, int v, int v1) {
        int v3;
        F f1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xE3091DAE);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(object0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(object1) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(object2) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                f1 = f0;
                v3 = ((s)o1).changedInstance(f0) ? 0x800 : 0x400;
            }
            else {
                f1 = f0;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            f1 = f0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
            }
            else if((v1 & 8) != 0) {
                f1 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= 0xFFFFE3FF;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(object0);
            boolean z1 = ((s)o1).changed(object1);
            boolean z2 = ((s)o1).changed(object2);
            boolean z3 = ((s)o1).changed(f1);
            Object object3 = ((s)o1).rememberedValue();
            if((z | z1 | z2 | z3) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new androidx.lifecycle.compose.l(f1.getLifecycle());
                ((s)o1).updateRememberedValue(object3);
            }
            LifecycleEffectKt.a(f1, ((androidx.lifecycle.compose.l)object3), l0, ((s)o1), v2 >> 9 & 14 | v2 >> 6 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(object0, object1, object2, f1, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $effects;
                final Object $key1;
                final Object $key2;
                final Object $key3;
                final F $lifecycleOwner;

                {
                    this.$key1 = object0;
                    this.$key2 = object1;
                    this.$key3 = object2;
                    this.$lifecycleOwner = f0;
                    this.$effects = l0;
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
                    LifecycleEffectKt.LifecycleResumeEffect(this.$key1, this.$key2, this.$key3, this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LifecycleResumeEffect(Object[] arr_object, F f0, l l0, o o0, int v, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xD1675621);
        int v2 = (v & 0x30) == 0 ? ((v1 & 2) != 0 || !((s)o1).changedInstance(f0) ? 16 : 0x20) | v : v;
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        ((s)o1).startMovableGroup(0x57A2D6F4, ((int)arr_object.length));
        for(int v4 = 0; v4 < arr_object.length; ++v4) {
            v2 |= (((s)o1).changedInstance(arr_object[v4]) ? 4 : 0);
        }
        ((s)o1).endMovableGroup();
        if((v2 & 14) == 0) {
            v2 |= 2;
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
            }
            else if((v1 & 2) != 0) {
                f0 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= 0xFFFFFF8F;
            }
            ((s)o1).endDefaults();
            K k0 = new K(2);
            k0.addSpread(arr_object);
            k0.add(f0);
            Object[] arr_object1 = k0.toArray(new Object[k0.size()]);
            boolean z = false;
            for(int v3 = 0; v3 < arr_object1.length; ++v3) {
                z |= ((s)o1).changed(arr_object1[v3]);
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new androidx.lifecycle.compose.l(f0.getLifecycle());
                ((s)o1).updateRememberedValue(object0);
            }
            LifecycleEffectKt.a(f0, ((androidx.lifecycle.compose.l)object0), l0, ((s)o1), v2 & 0x380 | v2 >> 3 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(arr_object, f0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $effects;
                final Object[] $keys;
                final F $lifecycleOwner;

                {
                    this.$keys = arr_object;
                    this.$lifecycleOwner = f0;
                    this.$effects = l0;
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
                    LifecycleEffectKt.LifecycleResumeEffect(Arrays.copyOf(this.$keys, this.$keys.length), this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    @f
    public static final void LifecycleStartEffect(F f0, l l0, o o0, int v, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xFCF8BB71);
        if((v & 1) == 0 && ((s)o1).getSkipping()) {
            ((s)o1).skipToGroupEnd();
            u1 u10 = ((s)o1).endRestartGroup();
            if(u10 != null) {
                ((RecomposeScopeImpl)u10).updateScope(new U7.p(f0, l0, v, v1) {
                    final int $$changed;
                    final int $$default;
                    final l $effects;
                    final F $lifecycleOwner;

                    {
                        this.$lifecycleOwner = f0;
                        this.$effects = l0;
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
                        LifecycleEffectKt.LifecycleStartEffect(this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                    }
                });
            }
            return;
        }
        ((s)o1).startDefaults();
        if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
            ((s)o1).skipToGroupEnd();
        }
        else if((v1 & 1) != 0) {
            F f1 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
        }
        ((s)o1).endDefaults();
        throw new IllegalStateException("LifecycleStartEffect must provide one or more \'key\' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.");
    }

    public static final void LifecycleStartEffect(Object object0, F f0, l l0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xAC0ED2D1);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(object0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= ((v1 & 2) != 0 || !((s)o1).changedInstance(f0) ? 16 : 0x20);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
            }
            else if((v1 & 2) != 0) {
                f0 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= 0xFFFFFF8F;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(object0);
            boolean z1 = ((s)o1).changed(f0);
            Object object1 = ((s)o1).rememberedValue();
            if((z | z1) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new n(f0.getLifecycle());
                ((s)o1).updateRememberedValue(object1);
            }
            LifecycleEffectKt.b(f0, ((n)object1), l0, ((s)o1), v2 >> 3 & 14 | v2 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(object0, f0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $effects;
                final Object $key1;
                final F $lifecycleOwner;

                {
                    this.$key1 = object0;
                    this.$lifecycleOwner = f0;
                    this.$effects = l0;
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
                    LifecycleEffectKt.LifecycleStartEffect(this.$key1, this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LifecycleStartEffect(Object object0, Object object1, F f0, l l0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x298A3A31);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(object0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(object1) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v2 |= ((v1 & 4) != 0 || !((s)o1).changedInstance(f0) ? 0x80 : 0x100);
        }
        if((v1 & 8) != 0) {
            v2 |= 0xC00;
        }
        else if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 4) != 0) {
                    v2 &= -897;
                }
            }
            else if((v1 & 4) != 0) {
                f0 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= -897;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(object0);
            boolean z1 = ((s)o1).changed(object1);
            boolean z2 = ((s)o1).changed(f0);
            Object object2 = ((s)o1).rememberedValue();
            if((z | z1 | z2) != 0 || object2 == o.Companion.getEmpty()) {
                object2 = new n(f0.getLifecycle());
                ((s)o1).updateRememberedValue(object2);
            }
            LifecycleEffectKt.b(f0, ((n)object2), l0, ((s)o1), v2 >> 6 & 14 | v2 >> 3 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(object0, object1, f0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $effects;
                final Object $key1;
                final Object $key2;
                final F $lifecycleOwner;

                {
                    this.$key1 = object0;
                    this.$key2 = object1;
                    this.$lifecycleOwner = f0;
                    this.$effects = l0;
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
                    LifecycleEffectKt.LifecycleStartEffect(this.$key1, this.$key2, this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LifecycleStartEffect(Object object0, Object object1, Object object2, F f0, l l0, o o0, int v, int v1) {
        int v3;
        F f1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x2242F191);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changedInstance(object0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changedInstance(object1) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(object2) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            if((v1 & 8) == 0) {
                f1 = f0;
                v3 = ((s)o1).changedInstance(f0) ? 0x800 : 0x400;
            }
            else {
                f1 = f0;
                v3 = 0x400;
            }
            v2 |= v3;
        }
        else {
            f1 = f0;
        }
        if((v1 & 16) != 0) {
            v2 |= 0x6000;
        }
        else if((v & 0x6000) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x4000 : 0x2000);
        }
        if((v2 & 9363) != 9362 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 8) != 0) {
                    v2 &= 0xFFFFE3FF;
                }
            }
            else if((v1 & 8) != 0) {
                f1 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= 0xFFFFE3FF;
            }
            ((s)o1).endDefaults();
            boolean z = ((s)o1).changed(object0);
            boolean z1 = ((s)o1).changed(object1);
            boolean z2 = ((s)o1).changed(object2);
            boolean z3 = ((s)o1).changed(f1);
            Object object3 = ((s)o1).rememberedValue();
            if((z | z1 | z2 | z3) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new n(f1.getLifecycle());
                ((s)o1).updateRememberedValue(object3);
            }
            LifecycleEffectKt.b(f1, ((n)object3), l0, ((s)o1), v2 >> 9 & 14 | v2 >> 6 & 0x380);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(object0, object1, object2, f1, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $effects;
                final Object $key1;
                final Object $key2;
                final Object $key3;
                final F $lifecycleOwner;

                {
                    this.$key1 = object0;
                    this.$key2 = object1;
                    this.$key3 = object2;
                    this.$lifecycleOwner = f0;
                    this.$effects = l0;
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
                    LifecycleEffectKt.LifecycleStartEffect(this.$key1, this.$key2, this.$key3, this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void LifecycleStartEffect(Object[] arr_object, F f0, l l0, o o0, int v, int v1) {
        o o1 = ((s)o0).startRestartGroup(0xA5FA9044);
        int v2 = (v & 0x30) == 0 ? ((v1 & 2) != 0 || !((s)o1).changedInstance(f0) ? 16 : 0x20) | v : v;
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        ((s)o1).startMovableGroup(0x9014CE1F, ((int)arr_object.length));
        for(int v4 = 0; v4 < arr_object.length; ++v4) {
            v2 |= (((s)o1).changedInstance(arr_object[v4]) ? 4 : 0);
        }
        ((s)o1).endMovableGroup();
        if((v2 & 14) == 0) {
            v2 |= 2;
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v & 1) != 0 && !((s)o1).getDefaultsInvalid()) {
                ((s)o1).skipToGroupEnd();
                if((v1 & 2) != 0) {
                    v2 &= 0xFFFFFF8F;
                }
            }
            else if((v1 & 2) != 0) {
                f0 = (F)((s)o1).consume(p.getLocalLifecycleOwner());
                v2 &= 0xFFFFFF8F;
            }
            ((s)o1).endDefaults();
            K k0 = new K(2);
            k0.addSpread(arr_object);
            k0.add(f0);
            Object[] arr_object1 = k0.toArray(new Object[k0.size()]);
            boolean z = false;
            for(int v3 = 0; v3 < arr_object1.length; ++v3) {
                z |= ((s)o1).changed(arr_object1[v3]);
            }
            Object object0 = ((s)o1).rememberedValue();
            if(z || object0 == o.Companion.getEmpty()) {
                object0 = new n(f0.getLifecycle());
                ((s)o1).updateRememberedValue(object0);
            }
            LifecycleEffectKt.b(f0, ((n)object0), l0, ((s)o1), v2 & 0x380 | v2 >> 3 & 14);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U7.p(arr_object, f0, l0, v, v1) {
                final int $$changed;
                final int $$default;
                final l $effects;
                final Object[] $keys;
                final F $lifecycleOwner;

                {
                    this.$keys = arr_object;
                    this.$lifecycleOwner = f0;
                    this.$effects = l0;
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
                    LifecycleEffectKt.LifecycleStartEffect(Arrays.copyOf(this.$keys, this.$keys.length), this.$lifecycleOwner, this.$effects, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public static final void a(F f0, androidx.lifecycle.compose.l l0, l l1, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x366893C6);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(f0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(l0);
            boolean z1 = ((s)o1).changedInstance(f0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | (v1 & 0x380) == 0x100 | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new LifecycleEffectKt.LifecycleResumeEffectImpl.1.1(f0, l0, l1);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.DisposableEffect(f0, l0, ((l)object0), ((s)o1), v1 & 0x7E);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new LifecycleEffectKt.LifecycleResumeEffectImpl.2(f0, l0, l1, v));
        }
    }

    public static final a access$LifecycleEventEffect$lambda$0(a2 a20) {
        return (a)a20.getValue();
    }

    public static final void access$LifecycleResumeEffectImpl(F f0, androidx.lifecycle.compose.l l0, l l1, o o0, int v) {
        LifecycleEffectKt.a(f0, l0, l1, o0, v);
    }

    public static final void access$LifecycleStartEffectImpl(F f0, n n0, l l0, o o0, int v) {
        LifecycleEffectKt.b(f0, n0, l0, o0, v);
    }

    public static final void b(F f0, n n0, l l0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0xD9CAC4E);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(f0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(n0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            boolean z = ((s)o1).changedInstance(n0);
            boolean z1 = ((s)o1).changedInstance(f0);
            Object object0 = ((s)o1).rememberedValue();
            if((z | (v1 & 0x380) == 0x100 | z1) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new LifecycleEffectKt.LifecycleStartEffectImpl.1.1(f0, n0, l0);
                ((s)o1).updateRememberedValue(object0);
            }
            EffectsKt.DisposableEffect(f0, n0, ((l)object0), ((s)o1), v1 & 0x7E);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new LifecycleEffectKt.LifecycleStartEffectImpl.2(f0, n0, l0, v));
        }
    }
}

