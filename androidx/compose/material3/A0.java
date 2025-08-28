package androidx.compose.material3;

import Z7.q;
import androidx.compose.material3.internal.m;
import androidx.compose.material3.internal.t;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class a0 {
    public static final int $stable;
    public final q a;
    public final Z1 b;
    public final t c;
    public final d0 d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public Long i;
    public Long j;

    public a0(q q0, Z1 z10, t t0, d0 d00, String s, String s1, String s2, String s3, Long long0, Long long1) {
        super();
        this.a = q0;
        this.b = z10;
        this.c = t0;
        this.d = d00;
        this.e = s;
        this.f = s1;
        this.g = s2;
        this.h = s3;
        this.i = long0;
        this.j = long1;
    }

    public a0(q q0, Z1 z10, t t0, d0 d00, String s, String s1, String s2, String s3, Long long0, Long long1, int v, s s4) {
        this(q0, z10, t0, d00, s, s1, s2, s3, ((v & 0x100) == 0 ? long0 : null), ((v & 0x200) == 0 ? long1 : null));
    }

    public final Long getCurrentEndDateMillis$material3_release() {
        return this.j;
    }

    public final Long getCurrentStartDateMillis$material3_release() {
        return this.i;
    }

    public final void setCurrentEndDateMillis$material3_release(Long long0) {
        this.j = long0;
    }

    public final void setCurrentStartDateMillis$material3_release(Long long0) {
        this.i = long0;
    }

    public final String validate-XivgLIo(m m0, int v, Locale locale0) {
        if(m0 == null) {
            String s = this.c.getPatternWithDelimiters().toUpperCase(Locale.ROOT);
            A.checkNotNullExpressionValue(s, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            Object[] arr_object = Arrays.copyOf(new Object[]{s}, 1);
            String s1 = String.format(this.e, arr_object);
            A.checkNotNullExpressionValue(s1, "format(this, *args)");
            return s1;
        }
        q q0 = this.a;
        if(!q0.contains(m0.getYear())) {
            Object[] arr_object1 = Arrays.copyOf(new Object[]{androidx.compose.material3.s.toLocalString$default(q0.getFirst(), 0, 0, false, 7, null), androidx.compose.material3.s.toLocalString$default(q0.getLast(), 0, 0, false, 7, null)}, 2);
            String s2 = String.format(this.f, arr_object1);
            A.checkNotNullExpressionValue(s2, "format(this, *args)");
            return s2;
        }
        b0 b00 = (b0)this.b;
        if(b00.isSelectableYear(m0.getYear()) && b00.isSelectableDate(m0.getUtcTimeMillis())) {
            M0 m00 = N0.Companion;
            if(!N0.equals-impl0(v, m00.getStartDateInput-J2x2o4M()) || m0.getUtcTimeMillis() < (this.j == null ? 0x7FFFFFFFFFFFFFFFL : ((long)this.j))) {
                if(N0.equals-impl0(v, m00.getEndDateInput-J2x2o4M())) {
                    return m0.getUtcTimeMillis() >= (this.i == null ? 0x8000000000000000L : ((long)this.i)) ? "" : this.h;
                }
                return "";
            }
            return this.h;
        }
        Object[] arr_object2 = Arrays.copyOf(new Object[]{d0.formatDate$default(this.d, m0.getUtcTimeMillis(), locale0, false, 4, null)}, 1);
        String s3 = String.format(this.g, arr_object2);
        A.checkNotNullExpressionValue(s3, "format(this, *args)");
        return s3;
    }
}

