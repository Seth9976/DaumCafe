package net.daum.android.cafe.widget.cafelayout.navigationbar;

import android.view.View;
import kotlin.jvm.internal.A;

public final class f {
    public static final int $stable = 8;
    public final NavigationButtonType a;
    public final View b;

    public f(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "view");
        super();
        this.a = navigationButtonType0;
        this.b = view0;
    }

    public final NavigationButtonType component1() {
        return this.a;
    }

    public final View component2() {
        return this.b;
    }

    public final f copy(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "view");
        return new f(navigationButtonType0, view0);
    }

    public static f copy$default(f f0, NavigationButtonType navigationButtonType0, View view0, int v, Object object0) {
        if((v & 1) != 0) {
            navigationButtonType0 = f0.a;
        }
        if((v & 2) != 0) {
            view0 = f0.b;
        }
        return f0.copy(navigationButtonType0, view0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return this.a == ((f)object0).a ? A.areEqual(this.b, ((f)object0).b) : false;
    }

    public final NavigationButtonType getType() {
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
        return "NavigationBarButtonHolder(type=" + this.a + ", view=" + this.b + ")";
    }
}

