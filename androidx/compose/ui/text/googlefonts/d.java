package androidx.compose.ui.text.googlefonts;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.jvm.internal.A;

public final class d {
    public static final int $stable = 8;
    public final String a;
    public final String b;
    public final List c;
    public final int d;

    public d(int v, String s, String s1, List list0) {
        super();
        this.a = s;
        this.b = s1;
        this.c = list0;
        this.d = v;
    }

    public d(String s, String s1, int v) {
        this(v, s, s1, null);
    }

    public d(String s, String s1, List list0) {
        this(0, s, s1, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        if(!A.areEqual(this.a, ((d)object0).a)) {
            return false;
        }
        if(!A.areEqual(this.b, ((d)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((d)object0).c) ? this.d == ((d)object0).d : false;
    }

    public final List getCertificates$ui_text_google_fonts_release() {
        return this.c;
    }

    public final int getCertificatesRes$ui_text_google_fonts_release() {
        return this.d;
    }

    public final String getProviderAuthority$ui_text_google_fonts_release() {
        return this.a;
    }

    public final String getProviderPackage$ui_text_google_fonts_release() {
        return this.b;
    }

    @Override
    public int hashCode() {
        int v = j0.e(this.a.hashCode() * 0x1F, 0x1F, this.b);
        return this.c == null ? v * 0x1F + this.d : (v + this.c.hashCode()) * 0x1F + this.d;
    }
}

