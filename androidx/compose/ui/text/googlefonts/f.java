package androidx.compose.ui.text.googlefonts;

import D0.h;
import androidx.compose.ui.text.font.E;
import androidx.compose.ui.text.font.H;
import androidx.compose.ui.text.font.L;
import androidx.compose.ui.text.font.P;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.font.b;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f extends b {
    public static final int $stable;
    public final String d;
    public final d e;
    public final T f;
    public final int g;
    public final boolean h;

    public f(String s, d d0, T t0, int v, boolean z, s s1) {
        int v1 = E.Companion.getAsync-PKNRLFQ();
        P p0 = new P(new L[0]);
        super(v1, i.INSTANCE, p0, null);
        this.d = s;
        this.e = d0;
        this.f = t0;
        this.g = v;
        this.h = z;
    }

    public final String component1() {
        return this.d;
    }

    public final T component3() {
        return this.f;
    }

    public final int component4-_-LCdwA() {
        return this.g;
    }

    public final boolean component5() {
        return this.h;
    }

    public final f copy-MuC2MFs(String s, d d0, T t0, int v, boolean z) {
        return new f(s, d0, t0, v, z, null);
    }

    public static f copy-MuC2MFs$default(f f0, String s, d d0, T t0, int v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = f0.d;
        }
        if((v1 & 2) != 0) {
            d0 = f0.e;
        }
        if((v1 & 4) != 0) {
            t0 = f0.f;
        }
        if((v1 & 8) != 0) {
            v = f0.g;
        }
        if((v1 & 16) != 0) {
            z = f0.h;
        }
        return f0.copy-MuC2MFs(s, d0, t0, v, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        if(!A.areEqual(this.d, ((f)object0).d)) {
            return false;
        }
        if(!A.areEqual(this.e, ((f)object0).e)) {
            return false;
        }
        if(!A.areEqual(this.getWeight(), ((f)object0).getWeight())) {
            return false;
        }
        return H.equals-impl0(this.getStyle-_-LCdwA(), ((f)object0).getStyle-_-LCdwA()) ? this.h == ((f)object0).h : false;
    }

    public final boolean getBestEffort() {
        return this.h;
    }

    public final String getName() {
        return this.d;
    }

    @Override  // androidx.compose.ui.text.font.b
    public int getStyle-_-LCdwA() {
        return this.g;
    }

    @Override  // androidx.compose.ui.text.font.b
    public T getWeight() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.h) + (H.hashCode-impl(this.getStyle-_-LCdwA()) + (this.getWeight().hashCode() + (this.e.hashCode() + this.d.hashCode() * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }

    public final h toFontRequest() {
        String s = "name=" + this.d + "&weight=" + this.getWeight().getWeight() + "&italic=" + ((int)H.equals-impl0(this.getStyle-_-LCdwA(), H.Companion.getItalic-_-LCdwA())) + "&besteffort=" + (this.h ? "true" : "false");
        List list0 = this.e.getCertificates$ui_text_google_fonts_release();
        return list0 == null ? new h(this.e.getProviderAuthority$ui_text_google_fonts_release(), this.e.getProviderPackage$ui_text_google_fonts_release(), s, this.e.getCertificatesRes$ui_text_google_fonts_release()) : new h(this.e.getProviderAuthority$ui_text_google_fonts_release(), this.e.getProviderPackage$ui_text_google_fonts_release(), s, list0);
    }

    @Override
    public String toString() {
        return "Font(GoogleFont(\"" + this.d + "\", bestEffort=" + this.h + "), weight=" + this.getWeight() + ", style=" + H.toString-impl(this.getStyle-_-LCdwA()) + ')';
    }

    public final int toTypefaceStyle() {
        boolean z = H.equals-impl0(this.getStyle-_-LCdwA(), H.Companion.getItalic-_-LCdwA());
        boolean z1 = this.getWeight().compareTo(T.Companion.getBold()) >= 0;
        if(z && z1) {
            return 3;
        }
        if(z) {
            return 2;
        }
        return z1 ? 1 : 0;
    }
}

