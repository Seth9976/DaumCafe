package androidx.compose.runtime;

import U7.a;
import U7.l;
import U7.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map.Entry;
import kotlin.L;

public abstract class CompositionLocalKt {
    public static final void CompositionLocalProvider(D d0, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x6E803C08);
        int v1 = (v & 6) == 0 ? (((s)o1).changed(d0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(p0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            S0 s00 = d0.getCompositionLocals$runtime_release();
            ArrayList arrayList0 = new ArrayList(s00.size());
            for(Object object0: s00.entrySet()) {
                arrayList0.add(((f2)((Map.Entry)object0).getValue()).toProvided(((B)((Map.Entry)object0).getKey())));
            }
            a1[] arr_a1 = (a1[])arrayList0.toArray(new a1[0]);
            CompositionLocalKt.CompositionLocalProvider(((a1[])Arrays.copyOf(arr_a1, arr_a1.length)), p0, o1, v1 & 0x70);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(d0, p0, v) {
                final int $$changed;
                final p $content;
                final D $context;

                {
                    this.$context = d0;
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
                    CompositionLocalKt.CompositionLocalProvider(this.$context, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void CompositionLocalProvider(a1 a10, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1350970552);
        ((s)o1).startProvider(a10);
        p0.invoke(((s)o1), ((int)(v >> 3 & 14)));
        ((s)o1).endProvider();
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(a10, p0, v) {
                final int $$changed;
                final p $content;
                final a1 $value;

                {
                    this.$value = a10;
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
                    CompositionLocalKt.CompositionLocalProvider(this.$value, this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final void CompositionLocalProvider(a1[] arr_a1, p p0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-1390796515);
        ((s)o1).startProviders(arr_a1);
        p0.invoke(((s)o1), ((int)(v >> 3 & 14)));
        ((s)o1).endProviders();
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(arr_a1, p0, v) {
                final int $$changed;
                final p $content;
                final a1[] $values;

                {
                    this.$values = arr_a1;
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
                    CompositionLocalKt.CompositionLocalProvider(((a1[])Arrays.copyOf(this.$values, this.$values.length)), this.$content, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)));
                }
            });
        }
    }

    public static final Z0 compositionLocalOf(M1 m10, a a0) {
        return new c0(m10, a0);
    }

    public static Z0 compositionLocalOf$default(M1 m10, a a0, int v, Object object0) {
        if((v & 1) != 0) {
            m10 = N1.structuralEqualityPolicy();
        }
        return CompositionLocalKt.compositionLocalOf(m10, a0);
    }

    public static final Z0 compositionLocalWithComputedDefaultOf(l l0) {
        return new ComputedProvidableCompositionLocal(l0);
    }

    public static final Z0 staticCompositionLocalOf(a a0) {
        return new b2(a0);
    }
}

