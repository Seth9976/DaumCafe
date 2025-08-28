package net.daum.android.cafe.widget.cafelayout.navigationbar;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;

public final class d {
    public static final int $stable = 8;
    public final Context a;
    public final e b;
    public final g c;
    public final i d;
    public boolean e;

    public d(Context context0, e e0, g g0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = e0;
        this.c = g0;
        this.d = new i(context0, null, 0, 6, null);
        this.e = true;
    }

    public final d addLeftButton(NavigationButtonType navigationButtonType0, NavigationButtonIcon navigationButtonIcon0, Integer integer0, Integer integer1, Integer integer2) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(navigationButtonIcon0, "icon");
        this.d.addLeftButton(navigationButtonType0, navigationButtonIcon0, integer0, integer1, integer2);
        return this;
    }

    public static d addLeftButton$default(d d0, NavigationButtonType navigationButtonType0, NavigationButtonIcon navigationButtonIcon0, Integer integer0, Integer integer1, Integer integer2, int v, Object object0) {
        Integer integer3 = (v & 4) == 0 ? integer0 : null;
        Integer integer4 = (v & 8) == 0 ? integer1 : null;
        return (v & 16) == 0 ? d0.addLeftButton(navigationButtonType0, navigationButtonIcon0, integer3, integer4, integer2) : d0.addLeftButton(navigationButtonType0, navigationButtonIcon0, integer3, integer4, null);
    }

    public final d addRightButton(NavigationButtonType navigationButtonType0, NavigationButtonIcon navigationButtonIcon0, Integer integer0, Integer integer1, Integer integer2) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(navigationButtonIcon0, "icon");
        this.d.addRightButton(navigationButtonType0, navigationButtonIcon0, integer0, integer1, integer2);
        return this;
    }

    public static d addRightButton$default(d d0, NavigationButtonType navigationButtonType0, NavigationButtonIcon navigationButtonIcon0, Integer integer0, Integer integer1, Integer integer2, int v, Object object0) {
        Integer integer3 = (v & 4) == 0 ? integer0 : null;
        Integer integer4 = (v & 8) == 0 ? integer1 : null;
        return (v & 16) == 0 ? d0.addRightButton(navigationButtonType0, navigationButtonIcon0, integer3, integer4, integer2) : d0.addRightButton(navigationButtonType0, navigationButtonIcon0, integer3, integer4, null);
    }

    public final d addStatusBarPadding(boolean z) {
        this.d.setUseStatusbarPadding(z);
        return this;
    }

    public final d addSubTitle(String s, Integer integer0, boolean z) {
        A.checkNotNullParameter(s, "title");
        this.d.addSubTitle(s, integer0, z);
        return this;
    }

    public static d addSubTitle$default(d d0, String s, Integer integer0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        if((v & 4) != 0) {
            z = false;
        }
        return d0.addSubTitle(s, integer0, z);
    }

    public final d addTitle(String s, Integer integer0, boolean z, NavigationBar.TitleArrangement navigationBar$TitleArrangement0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(navigationBar$TitleArrangement0, "arrangement");
        this.d.addTitle(s, integer0, z, navigationBar$TitleArrangement0);
        return this;
    }

    public static d addTitle$default(d d0, String s, Integer integer0, boolean z, NavigationBar.TitleArrangement navigationBar$TitleArrangement0, int v, Object object0) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        if((v & 4) != 0) {
            z = false;
        }
        if((v & 8) != 0) {
            navigationBar$TitleArrangement0 = NavigationBar.TitleArrangement.CENTER_PARENT;
        }
        return d0.addTitle(s, integer0, z, navigationBar$TitleArrangement0);
    }

    public final d addTitleIgnoreTheme(String s, boolean z) {
        A.checkNotNullParameter(s, "title");
        return d.addTitle$default(this, s, Q0.type_1, z, null, 8, null);
    }

    public static d addTitleIgnoreTheme$default(d d0, String s, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        return d0.addTitleIgnoreTheme(s, z);
    }

    public final d addTitleWithLeftDrawable(String s, Integer integer0, int v, boolean z) {
        A.checkNotNullParameter(s, "title");
        this.d.addTitleWithLeftDrawable(s, integer0, v, z);
        return this;
    }

    public static d addTitleWithLeftDrawable$default(d d0, String s, Integer integer0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            integer0 = null;
        }
        if((v1 & 8) != 0) {
            z = false;
        }
        return d0.addTitleWithLeftDrawable(s, integer0, v, z);
    }

    public final d addTitleWithRightDrawable(String s, Integer integer0, int v, boolean z) {
        A.checkNotNullParameter(s, "title");
        this.d.addTitleWithRightDrawable(s, integer0, v, z);
        return this;
    }

    public static d addTitleWithRightDrawable$default(d d0, String s, Integer integer0, int v, boolean z, int v1, Object object0) {
        if((v1 & 2) != 0) {
            integer0 = null;
        }
        if((v1 & 8) != 0) {
            z = false;
        }
        return d0.addTitleWithRightDrawable(s, integer0, v, z);
    }

    public final i build() {
        this.d.setTitleAsButtonForAccessibility(this.e);
        this.d.setMenuClickListener(this.b);
        this.d.setTitleClickListener(this.c);
        i.access$addTitleView(this.d);
        return this.d;
    }

    public final Context getContext() {
        return this.a;
    }

    public final d setBackground(int v) {
        i i0 = this.d;
        if(!i0.isInEditMode()) {
            i0.setBackgroundResource(v);
        }
        return this;
    }

    public final d setBorder(boolean z) {
        this.d.setHasBorder(z);
        return this;
    }

    public final d setFixedBackground(int v) {
        this.d.setFixedBackground(true);
        this.d.setBackgroundResource(v);
        return this;
    }

    public final d setTitleAsNotButtonForAccessibility() {
        this.e = false;
        return this;
    }

    public final d setTitleTextSurroundIconCount(NavigationBar.TitleSurroundIconCount navigationBar$TitleSurroundIconCount0) {
        A.checkNotNullParameter(navigationBar$TitleSurroundIconCount0, "type");
        i.access$setTitleTextSurroundIconCount$p(this.d, navigationBar$TitleSurroundIconCount0);
        return this;
    }
}

