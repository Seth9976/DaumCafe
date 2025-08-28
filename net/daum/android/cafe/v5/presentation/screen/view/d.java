package net.daum.android.cafe.v5.presentation.screen.view;

import O1.n;
import androidx.recyclerview.widget.Q0;

public final class d extends n {
    public final CafePagerIndicatorComposeView a;
    public final Q0 b;

    public d(CafePagerIndicatorComposeView cafePagerIndicatorComposeView0, Q0 q00) {
        this.a = cafePagerIndicatorComposeView0;
        this.b = q00;
        super();
    }

    @Override  // O1.n
    public void onPageScrolled(int v, float f, int v1) {
        this.a.updateIndicatorOnPagerScrolled(v, f);
    }

    @Override  // O1.n
    public void onPageSelected(int v) {
        c c0 = c.copy$default(this.a.getPagerState(), 0, 0.0f, this.b.getItemCount(), 3, null);
        this.a.setPagerState(c0);
    }
}

