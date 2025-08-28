package net.daum.android.cafe.v5.presentation.screen.composable.util;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.Z0;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.e;

public abstract class m {
    public static final Z0 a;

    static {
        m.a = CompositionLocalKt.staticCompositionLocalOf(new e(9));
    }

    public static final Z0 getLocalNavigator() {
        return m.a;
    }
}

