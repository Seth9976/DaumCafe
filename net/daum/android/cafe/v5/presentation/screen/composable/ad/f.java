package net.daum.android.cafe.v5.presentation.screen.composable.ad;

import androidx.compose.runtime.Y;

public final class f implements Y {
    public final CafeAdLoader a;

    public f(CafeAdLoader cafeAdLoader0) {
        this.a = cafeAdLoader0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.dispose();
    }
}

