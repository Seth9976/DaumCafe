package androidx.compose.material3;

import G.c;
import G.q;
import U7.a;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.z;
import androidx.compose.animation.m0;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.p1;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.material3.internal.Q;
import androidx.compose.runtime.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class BottomAppBarDefaults {
    public static final int $stable;
    public static final BottomAppBarDefaults INSTANCE;
    public static final float a;
    public static final O0 b;

    static {
        BottomAppBarDefaults.INSTANCE = new BottomAppBarDefaults();  // 初始化器: Ljava/lang/Object;-><init>()V
        BottomAppBarDefaults.a = 0.0f;
        BottomAppBarDefaults.b = PaddingKt.PaddingValues-a9UjIt4$default(AppBarKt.a, AppBarKt.getBottomAppBarVerticalPadding(), AppBarKt.a, 0.0f, 8, null);
    }

    public final g exitAlwaysScrollBehavior(i i0, a a0, e e0, z z0, o o0, int v, int v1) {
        if((v1 & 1) != 0) {
            i0 = AppBarKt.rememberBottomAppBarState(0.0f, 0.0f, 0.0f, o0, 0, 7);
        }
        if((v1 & 2) != 0) {
            a0 = androidx.compose.material3.BottomAppBarDefaults.exitAlwaysScrollBehavior.1.INSTANCE;
        }
        if((v1 & 4) != 0) {
            e0 = f.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if((v1 & 8) != 0) {
            z0 = m0.rememberSplineBasedDecay(o0, 0);
        }
        return new ExitAlwaysScrollBehavior(i0, e0, z0, a0);

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.material3.BottomAppBarDefaults.exitAlwaysScrollBehavior.1 extends Lambda implements a {
            public static final androidx.compose.material3.BottomAppBarDefaults.exitAlwaysScrollBehavior.1 INSTANCE;

            static {
                androidx.compose.material3.BottomAppBarDefaults.exitAlwaysScrollBehavior.1.INSTANCE = new androidx.compose.material3.BottomAppBarDefaults.exitAlwaysScrollBehavior.1();
            }

            public androidx.compose.material3.BottomAppBarDefaults.exitAlwaysScrollBehavior.1() {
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

    public final long getBottomAppBarFabColor(o o0, int v) {
        return I.getValue(q.INSTANCE.getContainerColor(), o0, 6);
    }

    public final long getContainerColor(o o0, int v) {
        return I.getValue(c.INSTANCE.getContainerColor(), o0, 6);
    }

    public final float getContainerElevation-D9Ej5fM() {
        return BottomAppBarDefaults.a;
    }

    public final O0 getContentPadding() {
        return BottomAppBarDefaults.b;
    }

    public final p1 getWindowInsets(o o0, int v) {
        p1 p10 = Q.getSystemBarsForVisualComponents(p1.Companion, o0, 6);
        int v1 = v1.Companion.getBottom-JoeWqyM();
        return t1.only-bOOhFvg(p10, v1.plus-gK_yJZ4(v1.Companion.getHorizontal-JoeWqyM(), v1));
    }
}

