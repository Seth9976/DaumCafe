package net.daum.android.cafe.widget.cafelayout.tabbar.sub;

import android.content.Context;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;

public final class b {
    public static final int $stable = 8;
    public final Context a;
    public c b;
    public final e c;
    public boolean d;

    public b(Context context0, c c0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = context0;
        this.b = c0;
        e e0 = new e(context0, null, 0, 6, null);
        e0.setClickListener(this.b);
        this.c = e0;
    }

    public final b addStretchButton(TabBarButton.Type tabBarButton$Type0, int v, Integer integer0, Integer integer1, Integer integer2) {
        A.checkNotNullParameter(tabBarButton$Type0, "type");
        e.access$addTextButton(this.c, tabBarButton$Type0, v, integer0, integer1, integer2);
        return this;
    }

    public static b addStretchButton$default(b b0, TabBarButton.Type tabBarButton$Type0, int v, Integer integer0, Integer integer1, Integer integer2, int v1, Object object0) {
        Integer integer3 = (v1 & 4) == 0 ? integer0 : null;
        Integer integer4 = (v1 & 8) == 0 ? integer1 : null;
        return (v1 & 16) == 0 ? b0.addStretchButton(tabBarButton$Type0, v, integer3, integer4, integer2) : b0.addStretchButton(tabBarButton$Type0, v, integer3, integer4, null);
    }

    public final e build() {
        this.b = null;
        e.access$onBuild(this.c, this.d);
        return this.c;
    }

    public final Context getContext() {
        return this.a;
    }

    public final c getListener() {
        return this.b;
    }

    public final b setBackgroundColor(int v) {
        int v1 = this.a.getColor(v);
        this.c.setBackgroundColor(v1);
        this.d = true;
        return this;
    }

    public final b setBackgroundDrawable(int v) {
        this.c.setBackgroundResource(v);
        this.d = true;
        return this;
    }

    public final void setListener(c c0) {
        this.b = c0;
    }
}

