package zd;

import Ib.U2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import net.daum.android.cafe.widget.cafelayout.tabbar.sub.SubTabBarTemplate;
import net.daum.android.cafe.widget.cafelayout.tabbar.sub.c;
import net.daum.android.cafe.widget.cafelayout.tabbar.sub.e;

public final class a extends FrameLayout {
    public static final int $stable = 8;
    public final U2 b;
    public e c;
    public c d;
    public final d e;

    public a(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public a(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public a(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        U2 u20 = U2.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(u20, "inflate(...)");
        this.b = u20;
        this.e = new d(this, 16);
        this.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.setBackgroundColor(context0.getColor(Q0.tabbar_sub_bg));
        this.setElevation(this.getResources().getDimension(R0.tab_bar_elevation));
    }

    public a(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final e getSubTabBar() {
        return this.c;
    }

    public final void setSubTabBar(e e0) {
        this.c = e0;
    }

    public final void setTabBar(SubTabBarTemplate subTabBarTemplate0, c c0) {
        A.checkNotNullParameter(subTabBarTemplate0, "template");
        this.setTemplate(subTabBarTemplate0);
        this.d = c0;
    }

    public final void setTemplate(SubTabBarTemplate subTabBarTemplate0) {
        A.checkNotNullParameter(subTabBarTemplate0, "template");
        U2 u20 = this.b;
        u20.tabBarSubWrapper.removeAllViews();
        if(subTabBarTemplate0 != SubTabBarTemplate.NONE) {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            e e0 = subTabBarTemplate0.create(context0, this.e);
            this.c = e0;
            u20.tabBarSubWrapper.addView(e0);
            return;
        }
        this.c = null;
    }
}

