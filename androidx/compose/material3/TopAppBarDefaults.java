package androidx.compose.material3;

import G.h0;
import G.i0;
import G.j0;
import G.k0;
import U7.a;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.z;
import androidx.compose.animation.m0;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.material3.internal.Q;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.b0;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class TopAppBarDefaults {
    public static final int $stable;
    public static final TopAppBarDefaults INSTANCE;
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;

    static {
        TopAppBarDefaults.INSTANCE = new TopAppBarDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        TopAppBarDefaults.a = k0.INSTANCE.getContainerHeight-D9Ej5fM();
        TopAppBarDefaults.b = k0.INSTANCE.getContainerHeight-D9Ej5fM();
        TopAppBarDefaults.c = i0.INSTANCE.getContainerHeight-D9Ej5fM();
        TopAppBarDefaults.d = k0.INSTANCE.getContainerHeight-D9Ej5fM();
        TopAppBarDefaults.e = h0.INSTANCE.getContainerHeight-D9Ej5fM();
    }

    public final T2 centerAlignedTopAppBarColors(o o0, int v) {
        return this.getDefaultCenterAlignedTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final T2 centerAlignedTopAppBarColors-zjMxDiM(long v, long v1, long v2, long v3, long v4, o o0, int v5, int v6) {
        long v7 = (v6 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v6 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v9 = (v6 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v10 = (v6 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        if((v6 & 16) != 0) {
            long v11 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultCenterAlignedTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-t635Npw(v7, v8, v9, v10, v11);
        }
        return this.getDefaultCenterAlignedTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-t635Npw(v7, v8, v9, v10, v4);
    }

    public final U2 enterAlwaysScrollBehavior(W2 w20, a a0, e e0, z z0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            w20 = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, o0, 0, 7);
        }
        if((v1 & 2) != 0) {
            a0 = androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior.1.INSTANCE;
        }
        if((v1 & 4) != 0) {
            e0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v1 & 8) != 0) {
            z0 = m0.rememberSplineBasedDecay(o0, 0);
        }
        return new EnterAlwaysScrollBehavior(w20, e0, z0, a0);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior.1 extends Lambda implements a {
            public static final androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior.1 INSTANCE;

            static {
                androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior.1.INSTANCE = new androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior.1();
            }

            public androidx.compose.material3.TopAppBarDefaults.enterAlwaysScrollBehavior.1() {
                super(0);
            }

            public final Boolean invoke() {
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final U2 exitUntilCollapsedScrollBehavior(W2 w20, a a0, e e0, z z0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            w20 = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, o0, 0, 7);
        }
        if((v1 & 2) != 0) {
            a0 = androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior.1.INSTANCE;
        }
        if((v1 & 4) != 0) {
            e0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v1 & 8) != 0) {
            z0 = m0.rememberSplineBasedDecay(o0, 0);
        }
        return new ExitUntilCollapsedScrollBehavior(w20, e0, z0, a0);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior.1 extends Lambda implements a {
            public static final androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior.1 INSTANCE;

            static {
                androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior.1.INSTANCE = new androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior.1();
            }

            public androidx.compose.material3.TopAppBarDefaults.exitUntilCollapsedScrollBehavior.1() {
                super(0);
            }

            public final Boolean invoke() {
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final T2 getDefaultCenterAlignedTopAppBarColors$material3_release(G g0) {
        T2 t20 = g0.getDefaultCenterAlignedTopAppBarColorsCached$material3_release();
        if(t20 == null) {
            t20 = new T2(I.fromToken(g0, j0.INSTANCE.getContainerColor()), I.fromToken(g0, j0.INSTANCE.getOnScrollContainerColor()), I.fromToken(g0, j0.INSTANCE.getLeadingIconColor()), I.fromToken(g0, j0.INSTANCE.getHeadlineColor()), I.fromToken(g0, j0.INSTANCE.getTrailingIconColor()), null);
            g0.setDefaultCenterAlignedTopAppBarColorsCached$material3_release(t20);
        }
        return t20;
    }

    public final T2 getDefaultLargeTopAppBarColors$material3_release(G g0) {
        T2 t20 = g0.getDefaultLargeTopAppBarColorsCached$material3_release();
        if(t20 == null) {
            t20 = new T2(I.fromToken(g0, h0.INSTANCE.getContainerColor()), I.fromToken(g0, k0.INSTANCE.getOnScrollContainerColor()), I.fromToken(g0, h0.INSTANCE.getLeadingIconColor()), I.fromToken(g0, h0.INSTANCE.getHeadlineColor()), I.fromToken(g0, h0.INSTANCE.getTrailingIconColor()), null);
            g0.setDefaultLargeTopAppBarColorsCached$material3_release(t20);
        }
        return t20;
    }

    public final T2 getDefaultMediumTopAppBarColors$material3_release(G g0) {
        T2 t20 = g0.getDefaultMediumTopAppBarColorsCached$material3_release();
        if(t20 == null) {
            t20 = new T2(I.fromToken(g0, i0.INSTANCE.getContainerColor()), I.fromToken(g0, k0.INSTANCE.getOnScrollContainerColor()), I.fromToken(g0, i0.INSTANCE.getLeadingIconColor()), I.fromToken(g0, i0.INSTANCE.getHeadlineColor()), I.fromToken(g0, i0.INSTANCE.getTrailingIconColor()), null);
            g0.setDefaultMediumTopAppBarColorsCached$material3_release(t20);
        }
        return t20;
    }

    public final T2 getDefaultTopAppBarColors$material3_release(G g0) {
        T2 t20 = g0.getDefaultTopAppBarColorsCached$material3_release();
        if(t20 == null) {
            t20 = new T2(I.fromToken(g0, k0.INSTANCE.getContainerColor()), I.fromToken(g0, k0.INSTANCE.getOnScrollContainerColor()), I.fromToken(g0, k0.INSTANCE.getLeadingIconColor()), I.fromToken(g0, k0.INSTANCE.getHeadlineColor()), I.fromToken(g0, k0.INSTANCE.getTrailingIconColor()), null);
            g0.setDefaultTopAppBarColorsCached$material3_release(t20);
        }
        return t20;
    }

    public final float getLargeAppBarCollapsedHeight-D9Ej5fM() {
        return TopAppBarDefaults.d;
    }

    public final float getLargeAppBarExpandedHeight-D9Ej5fM() {
        return TopAppBarDefaults.e;
    }

    public final float getMediumAppBarCollapsedHeight-D9Ej5fM() {
        return TopAppBarDefaults.b;
    }

    public final float getMediumAppBarExpandedHeight-D9Ej5fM() {
        return TopAppBarDefaults.c;
    }

    public final float getTopAppBarExpandedHeight-D9Ej5fM() {
        return TopAppBarDefaults.a;
    }

    public final p1 getWindowInsets(o o0, int v) {
        p1 p10 = Q.getSystemBarsForVisualComponents(p1.Companion, o0, 6);
        int v1 = v1.Companion.getTop-JoeWqyM();
        return t1.only-bOOhFvg(p10, v1.plus-gK_yJZ4(v1.Companion.getHorizontal-JoeWqyM(), v1));
    }

    public final T2 largeTopAppBarColors(o o0, int v) {
        return this.getDefaultLargeTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final T2 largeTopAppBarColors-zjMxDiM(long v, long v1, long v2, long v3, long v4, o o0, int v5, int v6) {
        long v7 = (v6 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v6 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v9 = (v6 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v10 = (v6 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        if((v6 & 16) != 0) {
            long v11 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultLargeTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-t635Npw(v7, v8, v9, v10, v11);
        }
        return this.getDefaultLargeTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-t635Npw(v7, v8, v9, v10, v4);
    }

    public final T2 mediumTopAppBarColors(o o0, int v) {
        return this.getDefaultMediumTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final T2 mediumTopAppBarColors-zjMxDiM(long v, long v1, long v2, long v3, long v4, o o0, int v5, int v6) {
        long v7 = (v6 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v6 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v9 = (v6 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v10 = (v6 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        if((v6 & 16) != 0) {
            long v11 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultMediumTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-t635Npw(v7, v8, v9, v10, v11);
        }
        return this.getDefaultMediumTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-t635Npw(v7, v8, v9, v10, v4);
    }

    public final U2 pinnedScrollBehavior(W2 w20, a a0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            w20 = AppBarKt.rememberTopAppBarState(0.0f, 0.0f, 0.0f, o0, 0, 7);
        }
        if((v1 & 2) != 0) {
            a0 = androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior.1.INSTANCE;
        }
        return new PinnedScrollBehavior(w20, a0);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior.1 extends Lambda implements a {
            public static final androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior.1 INSTANCE;

            static {
                androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior.1.INSTANCE = new androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior.1();
            }

            public androidx.compose.material3.TopAppBarDefaults.pinnedScrollBehavior.1() {
                super(0);
            }

            public final Boolean invoke() {
                return true;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final T2 topAppBarColors(o o0, int v) {
        return this.getDefaultTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6));
    }

    public final T2 topAppBarColors-zjMxDiM(long v, long v1, long v2, long v3, long v4, o o0, int v5, int v6) {
        long v7 = (v6 & 1) == 0 ? v : b0.Companion.getUnspecified-0d7_KjU();
        long v8 = (v6 & 2) == 0 ? v1 : b0.Companion.getUnspecified-0d7_KjU();
        long v9 = (v6 & 4) == 0 ? v2 : b0.Companion.getUnspecified-0d7_KjU();
        long v10 = (v6 & 8) == 0 ? v3 : b0.Companion.getUnspecified-0d7_KjU();
        if((v6 & 16) != 0) {
            long v11 = b0.Companion.getUnspecified-0d7_KjU();
            return this.getDefaultTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-t635Npw(v7, v8, v9, v10, v11);
        }
        return this.getDefaultTopAppBarColors$material3_release(W0.INSTANCE.getColorScheme(o0, 6)).copy-t635Npw(v7, v8, v9, v10, v4);
    }
}

