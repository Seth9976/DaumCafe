package me.saket.telephoto.subsamplingimage.internal;

import O.r;
import g0.B;
import g0.u;
import g0.x;
import g0.y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;

public abstract class TileGridGeneratorKt {
    public static final int access$div-XeUE6YM(int v, int v1) {
        return l.constructor-impl(v / v1);
    }

    public static final int calculateFor(k k0, float f) {
        A.checkNotNullParameter(k0, "<this>");
        if(Float.compare(f, 0.0f) == 0) {
            return 1;
        }
        int v;
        for(v = 1; ((float)(v * 2)) <= 1.0f / f; v *= 2) {
        }
        return l.constructor-impl(v);
    }

    public static final int calculateFor-OBdi1-4(k k0, long v, long v1) {
        A.checkNotNullParameter(k0, "$this$calculateFor");
        if(((float)n.getMinDimension-ozmzZPI(v)) <= 0.0f) {
            throw new IllegalStateException(("Can\'t calculate a sample size for " + g0.A.toString-impl(v)).toString());
        }
        return TileGridGeneratorKt.calculateFor(k0, Math.min(((float)g0.A.getWidth-impl(v)) / ((float)g0.A.getWidth-impl(v1)), ((float)g0.A.getHeight-impl(v)) / ((float)g0.A.getHeight-impl(v1))));
    }

    public static final j generate-JPKKBEo(i i0, long v, long v1, long v2) {
        A.checkNotNullParameter(i0, "$this$generate");
        int v3 = TileGridGeneratorKt.calculateFor-OBdi1-4(l.Companion, v, v1);
        h h0 = new h(v3, y.IntRect-VbeCjmY(u.Companion.getZero-nOcc-ac(), v1), null);
        t t0 = SequencesKt___SequencesKt.drop(SequencesKt__SequencesKt.generateSequence(l.box-impl(v3), me.saket.telephoto.subsamplingimage.internal.TileGridGeneratorKt.generate.possibleSampleSizes.1.INSTANCE), 1);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: t0) {
            int v4 = ((l)object0).unbox-impl();
            long v5 = n.coerceIn-dFh3_74(n.discardFractionalParts-uvyYCjk(r.times-7Ah8Wj8(B.toSize-ozmzZPI(v1), ((float)v4) / ((float)v3))), v2, n.coerceAtLeast-TemP2vQ(v1, v2));
            int v6 = g0.A.getWidth-impl(v1) / g0.A.getWidth-impl(v5);
            int v7 = g0.A.getHeight-impl(v1) / g0.A.getHeight-impl(v5);
            ArrayList arrayList0 = new ArrayList(v6 * v7);
            for(int v8 = 0; v8 < v6; ++v8) {
                for(int v9 = 0; v9 < v7; ++v9) {
                    arrayList0.add(new h(v4, new x(g0.A.getWidth-impl(v5) * v8, g0.A.getHeight-impl(v5) * v9, (v8 == v6 - 1 ? (v8 + 1) * g0.A.getWidth-impl(v5) : g0.A.getWidth-impl(v1)), (v9 == v7 - 1 ? (v9 + 1) * g0.A.getHeight-impl(v5) : g0.A.getHeight-impl(v1))), null));
                }
            }
            linkedHashMap0.put(object0, arrayList0);
        }
        return new j(h0, linkedHashMap0);

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lme/saket/telephoto/subsamplingimage/internal/l;", "current", "invoke-CwQEMR4", "(I)Lme/saket/telephoto/subsamplingimage/internal/l;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class me.saket.telephoto.subsamplingimage.internal.TileGridGeneratorKt.generate.possibleSampleSizes.1 extends Lambda implements U7.l {
            public static final me.saket.telephoto.subsamplingimage.internal.TileGridGeneratorKt.generate.possibleSampleSizes.1 INSTANCE;

            static {
                me.saket.telephoto.subsamplingimage.internal.TileGridGeneratorKt.generate.possibleSampleSizes.1.INSTANCE = new me.saket.telephoto.subsamplingimage.internal.TileGridGeneratorKt.generate.possibleSampleSizes.1();
            }

            public me.saket.telephoto.subsamplingimage.internal.TileGridGeneratorKt.generate.possibleSampleSizes.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke-CwQEMR4(((l)object0).unbox-impl());
            }

            public final l invoke-CwQEMR4(int v) {
                return v >= 2 ? l.box-impl(TileGridGeneratorKt.access$div-XeUE6YM(v, 2)) : null;
            }
        }

    }
}

