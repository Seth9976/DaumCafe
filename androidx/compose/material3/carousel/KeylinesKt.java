package androidx.compose.material3.carousel;

import U7.l;
import Z7.B;
import g0.e;
import kotlin.L;
import kotlin.collections.b0;

public abstract class KeylinesKt {
    public static final r createLeftAlignedKeylineList(float f, float f1, float f2, float f3, b b0) {
        return s.keylineListOf-WNYm7Xg(f, f1, d.Companion.getStart-NUL3oTo(), new l(f2, b0, f3) {
            final b $arrangement;
            final float $leftAnchorSize;
            final float $rightAnchorSize;

            {
                this.$leftAnchorSize = f;
                this.$arrangement = b0;
                this.$rightAnchorSize = f1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((t)object0));
                return L.INSTANCE;
            }

            public final void invoke(t t0) {
                ((v)t0).add(this.$leftAnchorSize, true);
                int v = this.$arrangement.getLargeCount();
                b b0 = this.$arrangement;
                for(int v1 = 0; v1 < v; ++v1) {
                    t.add$default(((v)t0), b0.getLargeSize(), false, 2, null);
                }
                int v2 = this.$arrangement.getMediumCount();
                b b1 = this.$arrangement;
                for(int v3 = 0; v3 < v2; ++v3) {
                    t.add$default(((v)t0), b1.getMediumSize(), false, 2, null);
                }
                int v4 = this.$arrangement.getSmallCount();
                b b2 = this.$arrangement;
                for(int v5 = 0; v5 < v4; ++v5) {
                    t.add$default(((v)t0), b2.getSmallSize(), false, 2, null);
                }
                ((v)t0).add(this.$rightAnchorSize, true);
            }
        });
    }

    public static final r multiBrowseKeylineList(e e0, float f, float f1, float f2, int v, float f3, float f4) {
        if(f == 0.0f || f1 == 0.0f) {
            return s.emptyKeylineList();
        }
        int[] arr_v = {1, 0};
        float f5 = Math.min(f1, f);
        float f6 = B.coerceIn(f5 / 3.0f, f3, f4);
        float f7 = (f5 + f6) / 2.0f;
        int[] arr_v1 = f < 2.0f * f3 ? new int[]{0} : new int[]{1};
        int v2 = Math.max(1, ((int)(((float)Math.floor((f - ((float)b0.maxOrThrow(arr_v)) * f7 - ((float)b0.maxOrThrow(arr_v1)) * f4) / f5)))));
        int v3 = (int)(((float)Math.ceil(f / f5)));
        int v4 = v3 - v2 + 1;
        int[] arr_v2 = new int[v4];
        for(int v1 = 0; v1 < v4; ++v1) {
            arr_v2[v1] = v3 - v1;
        }
        float f8 = e0.toPx-0680j_4(g.INSTANCE.getAnchorSize-D9Ej5fM$material3_release());
        b b0 = b.Companion.findLowestCostArrangement(f, f2, f6, f3, f4, arr_v1, f7, arr_v, f5, arr_v2);
        if(b0 != null && b0.itemCount() > v) {
            int v5 = b0.itemCount() - v;
            int v6 = b0.getSmallCount();
            int v7 = b0.getMediumCount();
            while(v5 > 0) {
                if(v6 > 0) {
                    --v6;
                }
                else if(v7 > 1) {
                    --v7;
                }
                --v5;
            }
            b0 = b.Companion.findLowestCostArrangement(f, f2, f6, f3, f4, new int[]{v6}, f7, new int[]{v7}, f5, arr_v2);
        }
        return b0 == null ? s.emptyKeylineList() : KeylinesKt.createLeftAlignedKeylineList(f, f2, f8, f8, b0);
    }

    public static r multiBrowseKeylineList$default(e e0, float f, float f1, float f2, int v, float f3, float f4, int v1, Object object0) {
        if((v1 & 0x20) != 0) {
            f3 = e0.toPx-0680j_4(g.INSTANCE.getMinSmallItemSize-D9Ej5fM$material3_release());
        }
        if((v1 & 0x40) != 0) {
            f4 = e0.toPx-0680j_4(g.INSTANCE.getMaxSmallItemSize-D9Ej5fM$material3_release());
        }
        return KeylinesKt.multiBrowseKeylineList(e0, f, f1, f2, v, f3, f4);
    }

    public static final r uncontainedKeylineList(e e0, float f, float f1, float f2) {
        if(f == 0.0f || f1 == 0.0f) {
            return s.emptyKeylineList();
        }
        float f3 = Math.min(f1 + f2, f);
        int v = Math.max(1, ((int)(((float)Math.floor(f / f3)))));
        float f4 = f - ((float)v) * f3;
        float f5 = e0.toPx-0680j_4(g.INSTANCE.getAnchorSize-D9Ej5fM$material3_release());
        float f6 = Math.max(1.5f * f4, f5) > 0.85f * f3 ? Math.max(0.85f * f3, f4 * 1.2f) : Math.max(1.5f * f4, f5);
        return KeylinesKt.createLeftAlignedKeylineList(f, f2, Math.max(Math.min(f5, f1), f6 * 0.5f), f5, new b(0, 0.0f, 0, f6, (f4 > 0.0f ? 1 : 0), f3, v));
    }
}

