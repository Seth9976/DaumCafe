package ud;

import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.k0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public static final int $stable;
    public final k0 a;
    public final k0 b;
    public final k0 c;
    public final k0 d;
    public final k0 e;
    public final k0 f;
    public final k0 g;
    public final k0 h;
    public final k0 i;
    public final k0 j;

    public d(t t0, k0 k00, k0 k01, k0 k02, k0 k03, k0 k04, k0 k05, k0 k06, k0 k07, k0 k08, k0 k09) {
        A.checkNotNullParameter(t0, "defaultFontFamily");
        A.checkNotNullParameter(k00, "title1");
        A.checkNotNullParameter(k01, "title2");
        A.checkNotNullParameter(k02, "title3");
        A.checkNotNullParameter(k03, "title4");
        A.checkNotNullParameter(k04, "body1");
        A.checkNotNullParameter(k05, "body2");
        A.checkNotNullParameter(k06, "body3");
        A.checkNotNullParameter(k07, "body4");
        A.checkNotNullParameter(k08, "body5");
        A.checkNotNullParameter(k09, "caption");
        this(k.access$withFontStyle(k00, t0), k.access$withFontStyle(k01, t0), k.access$withFontStyle(k02, t0), k.access$withFontStyle(k03, t0), k.access$withFontStyle(k04, t0), k.access$withFontStyle(k05, t0), k.access$withFontStyle(k06, t0), k.access$withFontStyle(k07, t0), k.access$withFontStyle(k08, t0), k.access$withFontStyle(k09, t0));
    }

    public d(t t0, k0 k00, k0 k01, k0 k02, k0 k03, k0 k04, k0 k05, k0 k06, k0 k07, k0 k08, k0 k09, int v, s s0) {
        t t1 = (v & 1) == 0 ? t0 : t.Companion.getDefault();
        this(t1, k00, k01, k02, k03, k04, k05, k06, k07, k08, k09);
    }

    public d(k0 k00, k0 k01, k0 k02, k0 k03, k0 k04, k0 k05, k0 k06, k0 k07, k0 k08, k0 k09) {
        super();
        this.a = k00;
        this.b = k01;
        this.c = k02;
        this.d = k03;
        this.e = k04;
        this.f = k05;
        this.g = k06;
        this.h = k07;
        this.i = k08;
        this.j = k09;
    }

    public final d copy(k0 k00, k0 k01, k0 k02, k0 k03, k0 k04, k0 k05, k0 k06, k0 k07, k0 k08, k0 k09) {
        A.checkNotNullParameter(k00, "title1");
        A.checkNotNullParameter(k01, "title2");
        A.checkNotNullParameter(k02, "title3");
        A.checkNotNullParameter(k03, "title4");
        A.checkNotNullParameter(k04, "body1");
        A.checkNotNullParameter(k05, "body2");
        A.checkNotNullParameter(k06, "body3");
        A.checkNotNullParameter(k07, "body4");
        A.checkNotNullParameter(k08, "body5");
        A.checkNotNullParameter(k09, "caption");
        return new d(k00, k01, k02, k03, k04, k05, k06, k07, k08, k09);
    }

    public final k0 getBody1() {
        return this.e;
    }

    public final k0 getBody2() {
        return this.f;
    }

    public final k0 getBody3() {
        return this.g;
    }

    public final k0 getBody4() {
        return this.h;
    }

    public final k0 getBody5() {
        return this.i;
    }

    public final k0 getCaption() {
        return this.j;
    }

    public final k0 getTitle1() {
        return this.a;
    }

    public final k0 getTitle2() {
        return this.b;
    }

    public final k0 getTitle3() {
        return this.c;
    }

    public final k0 getTitle4() {
        return this.d;
    }
}

