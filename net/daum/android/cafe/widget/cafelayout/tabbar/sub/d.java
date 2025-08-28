package net.daum.android.cafe.widget.cafelayout.tabbar.sub;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.tabbar.TabBarButton.Type;

public final class d {
    public final TabBarButton.Type a;
    public final View b;

    public d(TabBarButton.Type tabBarButton$Type0, View view0) {
        A.checkNotNullParameter(tabBarButton$Type0, "actionType");
        A.checkNotNullParameter(view0, "view");
        super();
        this.a = tabBarButton$Type0;
        this.b = view0;
    }

    public final TabBarButton.Type component1() {
        return this.a;
    }

    public final View component2() {
        return this.b;
    }

    public final d copy(TabBarButton.Type tabBarButton$Type0, View view0) {
        A.checkNotNullParameter(tabBarButton$Type0, "actionType");
        A.checkNotNullParameter(view0, "view");
        return new d(tabBarButton$Type0, view0);
    }

    public static d copy$default(d d0, TabBarButton.Type tabBarButton$Type0, View view0, int v, Object object0) {
        if((v & 1) != 0) {
            tabBarButton$Type0 = d0.a;
        }
        if((v & 2) != 0) {
            view0 = d0.b;
        }
        return d0.copy(tabBarButton$Type0, view0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        return this.a == ((d)object0).a ? A.areEqual(this.b, ((d)object0).b) : false;
    }

    public final TabBarButton.Type getActionType() {
        return this.a;
    }

    public final View getView() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "TabBarButtonHolder(actionType=" + this.a + ", view=" + this.b + ")";
    }
}

