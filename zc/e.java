package Zc;

import U7.a;
import U7.l;
import androidx.compose.runtime.D0;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.CertifiedTableYearOfBirth.YearPair;

public final class e implements a {
    public final l b;
    public final D0 c;
    public final int d;
    public final D0 e;
    public final int f;

    public e(l l0, D0 d00, int v, D0 d01, int v1) {
        super();
        this.b = l0;
        this.c = d00;
        this.d = v;
        this.e = d01;
        this.f = v1;
    }

    @Override  // U7.a
    public final Object invoke() {
        int v = ((Number)this.c.getValue()).intValue();
        Integer integer0 = v;
        Integer integer1 = null;
        if(v == this.d) {
            integer0 = null;
        }
        int v1 = ((Number)this.e.getValue()).intValue();
        Integer integer2 = v1;
        if(v1 != this.f) {
            integer1 = integer2;
        }
        YearPair certifiedTableYearOfBirth$YearPair0 = new YearPair(integer0, integer1);
        this.b.invoke(certifiedTableYearOfBirth$YearPair0);
        return L.INSTANCE;
    }
}

