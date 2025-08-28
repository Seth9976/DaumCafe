package androidx.compose.material3;

import Z7.q;
import androidx.compose.material3.internal.m;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import java.util.Locale;
import kotlin.jvm.internal.s;

public final class h0 extends f implements g0 {
    public static final DatePickerStateImpl.Companion Companion;
    public final D0 e;
    public final D0 f;

    static {
        h0.Companion = new DatePickerStateImpl.Companion(null);
    }

    public h0(Long long0, Long long1, q q0, int v, Z1 z10, Locale locale0, s s0) {
        super(long1, q0, z10, locale0);
        m m0;
        if(long0 == null) {
            m0 = null;
        }
        else {
            m0 = this.getCalendarModel().getCanonicalDate(((long)long0));
            if(!q0.contains(m0.getYear())) {
                throw new IllegalArgumentException(("The provided initial date\'s year (" + m0.getYear() + ") is out of the years range of " + q0 + '.').toString());
            }
        }
        this.e = S1.mutableStateOf$default(m0, null, 2, null);
        this.f = S1.mutableStateOf$default(q0.box-impl(v), null, 2, null);
    }

    @Override  // androidx.compose.material3.g0
    public int getDisplayMode-jFl-4v0() {
        return ((q0)this.f.getValue()).unbox-impl();
    }

    @Override  // androidx.compose.material3.g0
    public Long getSelectedDateMillis() {
        m m0 = (m)this.e.getValue();
        return m0 == null ? null : m0.getUtcTimeMillis();
    }

    @Override  // androidx.compose.material3.g0
    public void setDisplayMode-vCnGnXg(int v) {
        Long long0 = this.getSelectedDateMillis();
        if(long0 != null) {
            this.setDisplayedMonthMillis(this.getCalendarModel().getMonth(long0.longValue()).getStartUtcTimeMillis());
        }
        q0 q00 = q0.box-impl(v);
        this.f.setValue(q00);
    }

    @Override  // androidx.compose.material3.g0
    public void setSelectedDateMillis(Long long0) {
        D0 d00 = this.e;
        if(long0 != null) {
            m m0 = this.getCalendarModel().getCanonicalDate(((long)long0));
            if(!this.getYearRange().contains(m0.getYear())) {
                throw new IllegalArgumentException(("The provided date\'s year (" + m0.getYear() + ") is out of the years range of " + this.getYearRange() + '.').toString());
            }
            d00.setValue(m0);
            return;
        }
        d00.setValue(null);
    }
}

