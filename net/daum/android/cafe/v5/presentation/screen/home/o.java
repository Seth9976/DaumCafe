package net.daum.android.cafe.v5.presentation.screen.home;

import android.os.Build.VERSION;
import androidx.compose.material3.W2;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.b0;
import dev.chrisbanes.haze.e;
import dev.chrisbanes.haze.h;
import dev.chrisbanes.haze.j;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.screen.composable.util.a;

public final class o {
    public static final int $stable;
    public final h a;
    public final W2 b;
    public final long c;
    public final a2 d;
    public final a2 e;
    public final j f;
    public final a2 g;
    public final a2 h;

    public o(h h0, W2 w20, long v, boolean z, boolean z1, s s0) {
        A.checkNotNullParameter(h0, "hazeState");
        A.checkNotNullParameter(w20, "topAppBarState");
        super();
        this.a = h0;
        this.b = w20;
        this.c = v;
        this.d = N1.derivedStateOf(new m(this, 0));
        this.e = N1.derivedStateOf(new m(this, 1));
        long v1 = b0.copy-wmQWz5c$default(v, 0.75f, 0.0f, 0.0f, 0.0f, 14, null);
        this.f = e.style-gs-jSAA$default(e.INSTANCE, 0L, v1, 15.0f, 0.0f, 9, null);
        this.g = N1.derivedStateOf(new n(this, z, z1));
        this.h = N1.derivedStateOf(new m(this, 2));
    }

    public final long getDefaultNavigationColor-0d7_KjU() {
        return this.c;
    }

    public final boolean getHazeEnabled() {
        return ((Boolean)this.e.getValue()).booleanValue();
    }

    public final h getHazeState() {
        return this.a;
    }

    public final j getHazeStyle() {
        return this.f;
    }

    public final long getNavigationColor-0d7_KjU() {
        float f = a.animateFadeIn$default(this.b.getCollapsedFraction(), (Build.VERSION.SDK_INT < 0x1F ? 1.0f : 0.75f), 0.0f, 0.3f, 2, null);
        return b0.copy-wmQWz5c$default(this.c, f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public final boolean getScrollExpanded() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    public final W2 getTopAppBarState() {
        return this.b;
    }

    public final boolean isNavThemeNight() {
        return ((Boolean)this.g.getValue()).booleanValue();
    }

    public final boolean isTopAnimationPlaying() {
        return ((Boolean)this.h.getValue()).booleanValue();
    }
}

