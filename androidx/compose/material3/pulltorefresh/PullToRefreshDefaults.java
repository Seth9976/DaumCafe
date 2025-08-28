package androidx.compose.material3.pulltorefresh;

import B.j;
import B.k;
import G.l;
import U7.a;
import U7.p;
import U7.q;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.F;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class PullToRefreshDefaults {
    public static final int $stable;
    public static final PullToRefreshDefaults INSTANCE;
    public static final j a;
    public static final float b;
    public static final float c;

    static {
        PullToRefreshDefaults.INSTANCE = new PullToRefreshDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        PullToRefreshDefaults.a = k.getCircleShape();
        PullToRefreshDefaults.b = 80.0f;
        PullToRefreshDefaults.c = l.INSTANCE.getLevel2-D9Ej5fM();
    }

    public final void Indicator-2poqoh4(b b0, boolean z, w w0, long v, long v1, float f, o o0, int v2, int v3) {
        float f2;
        int v9;
        float f1;
        int v8;
        long v7;
        int v6;
        long v5;
        w w1;
        int v4;
        o o1 = ((s)o0).startRestartGroup(0xBFD04390);
        if((v3 & 1) == 0) {
            v4 = (v2 & 6) == 0 ? (((s)o1).changed(b0) ? 4 : 2) | v2 : v2;
        }
        else {
            v4 = v2 | 6;
        }
        if((v3 & 2) != 0) {
            v4 |= 0x30;
        }
        else if((v2 & 0x30) == 0) {
            v4 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v3 & 4) != 0) {
            v4 |= 0x180;
            w1 = w0;
        }
        else if((v2 & 0x180) == 0) {
            w1 = w0;
            v4 |= (((s)o1).changed(w1) ? 0x100 : 0x80);
        }
        else {
            w1 = w0;
        }
        if((v2 & 0xC00) == 0) {
            if((v3 & 8) == 0) {
                v5 = v;
                v6 = ((s)o1).changed(v5) ? 0x800 : 0x400;
            }
            else {
                v5 = v;
                v6 = 0x400;
            }
            v4 |= v6;
        }
        else {
            v5 = v;
        }
        if((v2 & 0x6000) == 0) {
            if((v3 & 16) == 0) {
                v7 = v1;
                v8 = ((s)o1).changed(v7) ? 0x4000 : 0x2000;
            }
            else {
                v7 = v1;
                v8 = 0x2000;
            }
            v4 |= v8;
        }
        else {
            v7 = v1;
        }
        if((0x30000 & v2) == 0) {
            if((v3 & 0x20) == 0) {
                f1 = f;
                v9 = ((s)o1).changed(f1) ? 0x20000 : 0x10000;
            }
            else {
                f1 = f;
                v9 = 0x10000;
            }
            v4 |= v9;
        }
        else {
            f1 = f;
        }
        if((v3 & 0x40) != 0) {
            v4 |= 0x180000;
        }
        else if((v2 & 0x180000) == 0) {
            v4 |= (((s)o1).changed(this) ? 0x100000 : 0x80000);
        }
        if((0x92493 & v4) != 0x92492 || !((s)o1).getSkipping()) {
            ((s)o1).startDefaults();
            if((v2 & 1) == 0 || ((s)o1).getDefaultsInvalid()) {
                if((v3 & 4) != 0) {
                    w1 = w.Companion;
                }
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                    v5 = PullToRefreshDefaults.INSTANCE.getContainerColor(((s)o1), 6);
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                    v7 = PullToRefreshDefaults.INSTANCE.getIndicatorColor(((s)o1), 6);
                }
                if((v3 & 0x20) == 0) {
                    f2 = f;
                }
                else {
                    v4 &= 0xFFF8FFFF;
                    f2 = PullToRefreshDefaults.b;
                }
            }
            else {
                ((s)o1).skipToGroupEnd();
                if((v3 & 8) != 0) {
                    v4 &= 0xFFFFE3FF;
                }
                if((v3 & 16) != 0) {
                    v4 &= 0xFFFF1FFF;
                }
                if((v3 & 0x20) != 0) {
                    v4 &= 0xFFF8FFFF;
                }
                f2 = f;
            }
            ((s)o1).endDefaults();
            w w2 = PullToRefreshKt.pullToRefreshIndicator-wUdLESc$default(w1, b0, z, f2, null, v5, 0.0f, 40, null);
            n0 n00 = BoxKt.maybeCachedBoxMeasurePolicy(g.Companion.getCenter(), false);
            int v10 = androidx.compose.runtime.k.getCurrentCompositeKeyHash(((s)o1), 0);
            F f3 = ((s)o1).getCurrentCompositionLocalMap();
            w w3 = n.materializeModifier(((s)o1), w2);
            f f4 = androidx.compose.ui.node.g.Companion;
            a a0 = f4.getConstructor();
            if(((s)o1).getApplier() == null) {
                androidx.compose.runtime.k.invalidApplier();
            }
            ((s)o1).startReusableNode();
            if(((s)o1).getInserting()) {
                ((s)o1).createNode(a0);
            }
            else {
                ((s)o1).useNode();
            }
            o o2 = Updater.constructor-impl(((s)o1));
            p p0 = z.e(f4, o2, n00, o2, f3);
            if(((s)o2).getInserting() || !A.areEqual(((s)o2).rememberedValue(), v10)) {
                z.w(v10, ((s)o2), v10, p0);
            }
            Updater.set-impl(((s)o2), w3, f4.getSetModifier());
            CrossfadeKt.Crossfade(Boolean.valueOf(z), null, androidx.compose.animation.core.f.tween$default(100, 0, null, 6, null), null, androidx.compose.runtime.internal.b.rememberComposableLambda(0xA008A6B, true, new q(b0) {
                final long $color;
                final b $state;

                {
                    this.$color = v;
                    this.$state = b0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke(((Boolean)object0).booleanValue(), ((o)object1), ((Number)object2).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(boolean z, o o0, int v) {
                    if((((v & 6) == 0 ? v | (((s)o0).changed(z) ? 4 : 2) : v) & 19) == 18 && ((s)o0).getSkipping()) {
                        ((s)o0).skipToGroupEnd();
                        return;
                    }
                    if(z) {
                        ((s)o0).startReplaceGroup(0x2261D09B);
                        ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(w.Companion, PullToRefreshKt.getSpinnerSize()), this.$color, PullToRefreshKt.access$getStrokeWidth$p(), 0L, 0, ((s)o0), 390, 24);
                        ((s)o0).endReplaceGroup();
                        return;
                    }
                    ((s)o0).startReplaceGroup(577079337);
                    boolean z1 = ((s)o0).changed(this.$state);
                    b b0 = this.$state;
                    Object object0 = ((s)o0).rememberedValue();
                    if(z1 || object0 == o.Companion.getEmpty()) {
                        object0 = new a() {
                            final b $state;

                            {
                                this.$state = b0;
                                super(0);
                            }

                            public final Float invoke() {
                                return ((d)this.$state).getDistanceFraction();
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                return this.invoke();
                            }
                        };
                        ((s)o0).updateRememberedValue(object0);
                    }
                    PullToRefreshKt.access$CircularArrowProgressIndicator-RPmYEkk(((a)object0), this.$color, ((s)o0), 0);
                    ((s)o0).endReplaceGroup();
                }
            }, ((s)o1), 54), ((s)o1), v4 >> 3 & 14 | 0x6180, 10);
            ((s)o1).endNode();
            f1 = f2;
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new p(b0, z, w1, v5, v7, f1, v2, v3) {
                final int $$changed;
                final int $$default;
                final long $color;
                final long $containerColor;
                final boolean $isRefreshing;
                final w $modifier;
                final b $state;
                final float $threshold;
                final PullToRefreshDefaults $tmp0_rcvr;

                {
                    this.$tmp0_rcvr = pullToRefreshDefaults0;
                    this.$state = b0;
                    this.$isRefreshing = z;
                    this.$modifier = w0;
                    this.$containerColor = v;
                    this.$color = v1;
                    this.$threshold = f;
                    this.$$changed = v2;
                    this.$$default = v3;
                    super(2);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    this.invoke(((o)object0), ((Number)object1).intValue());
                    return L.INSTANCE;
                }

                public final void invoke(o o0, int v) {
                    this.$tmp0_rcvr.Indicator-2poqoh4(this.$state, this.$isRefreshing, this.$modifier, this.$containerColor, this.$color, this.$threshold, o0, (this.$$changed | 1) & -920350135 | ((0x24924924 & (this.$$changed | 1)) >> 1 | 306783378 & (this.$$changed | 1)) | (306783378 & (this.$$changed | 1)) << 1 & (0x24924924 & (this.$$changed | 1)), this.$$default);
                }
            });
        }
    }

    public final long getContainerColor(o o0, int v) {
        return W0.INSTANCE.getColorScheme(o0, 6).getSurfaceContainerHigh-0d7_KjU();
    }

    public final float getElevation-D9Ej5fM() {
        return PullToRefreshDefaults.c;
    }

    public final long getIndicatorColor(o o0, int v) {
        return W0.INSTANCE.getColorScheme(o0, 6).getOnSurfaceVariant-0d7_KjU();
    }

    public final float getPositionalThreshold-D9Ej5fM() {
        return PullToRefreshDefaults.b;
    }

    public final w1 getShape() {
        return PullToRefreshDefaults.a;
    }
}

