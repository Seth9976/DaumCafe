package net.daum.android.cafe.activity.webbrowser;

import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class o {
    public static final int $stable;
    public final WebBrowserType a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public o(WebBrowserType webBrowserType0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(webBrowserType0, "type");
        super();
        this.a = webBrowserType0;
        this.b = z;
        this.c = z1;
        this.d = z2;
    }

    public o(WebBrowserType webBrowserType0, boolean z, boolean z1, boolean z2, int v, s s0) {
        if((v & 2) != 0) {
            z = false;
        }
        if((v & 4) != 0) {
            z1 = false;
        }
        if((v & 8) != 0) {
            z2 = false;
        }
        this(webBrowserType0, z, z1, z2);
    }

    public final WebBrowserType component1() {
        return this.a;
    }

    public final boolean component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    public final o copy(WebBrowserType webBrowserType0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(webBrowserType0, "type");
        return new o(webBrowserType0, z, z1, z2);
    }

    public static o copy$default(o o0, WebBrowserType webBrowserType0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            webBrowserType0 = o0.a;
        }
        if((v & 2) != 0) {
            z = o0.b;
        }
        if((v & 4) != 0) {
            z1 = o0.c;
        }
        if((v & 8) != 0) {
            z2 = o0.d;
        }
        return o0.copy(webBrowserType0, z, z1, z2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof o)) {
            return false;
        }
        if(this.a != ((o)object0).a) {
            return false;
        }
        if(this.b != ((o)object0).b) {
            return false;
        }
        return this.c == ((o)object0).c ? this.d == ((o)object0).d : false;
    }

    public final boolean getBackButtonEnabled() {
        return this.c;
    }

    public final boolean getForwardButtonEnabled() {
        return this.d;
    }

    public final WebBrowserType getType() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d) + j0.f(j0.f(this.a.hashCode() * 0x1F, 0x1F, this.b), 0x1F, this.c);
    }

    public final boolean isDoNotOpen() {
        return this.b;
    }

    @Override
    public String toString() {
        return "WebBrowserBottomTabBarState(type=" + this.a + ", isDoNotOpen=" + this.b + ", backButtonEnabled=" + this.c + ", forwardButtonEnabled=" + this.d + ")";
    }
}

