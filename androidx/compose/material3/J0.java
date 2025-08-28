package androidx.compose.material3;

import Z7.q;
import androidx.compose.material3.internal.m;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import java.util.Locale;
import kotlin.jvm.internal.s;

public final class j0 extends f implements i0 {
    public static final DateRangePickerStateImpl.Companion Companion;
    public final D0 e;
    public final D0 f;
    public final D0 g;

    static {
        j0.Companion = new DateRangePickerStateImpl.Companion(null);
    }

    public j0(Long long0, Long long1, Long long2, q q0, int v, Z1 z10, Locale locale0, s s0) {
        super(long2, q0, z10, locale0);
        this.e = S1.mutableStateOf$default(null, null, 2, null);
        this.f = S1.mutableStateOf$default(null, null, 2, null);
        this.setSelection(long0, long1);
        this.g = S1.mutableStateOf$default(q0.box-impl(v), null, 2, null);
    }

    @Override  // androidx.compose.material3.i0
    public int getDisplayMode-jFl-4v0() {
        return ((q0)this.g.getValue()).unbox-impl();
    }

    @Override  // androidx.compose.material3.i0
    public Long getSelectedEndDateMillis() {
        m m0 = (m)this.f.getValue();
        return m0 == null ? null : m0.getUtcTimeMillis();
    }

    @Override  // androidx.compose.material3.i0
    public Long getSelectedStartDateMillis() {
        m m0 = (m)this.e.getValue();
        return m0 == null ? null : m0.getUtcTimeMillis();
    }

    @Override  // androidx.compose.material3.i0
    public void setDisplayMode-vCnGnXg(int v) {
        Long long0 = this.getSelectedStartDateMillis();
        if(long0 != null) {
            this.setDisplayedMonthMillis(this.getCalendarModel().getMonth(long0.longValue()).getStartUtcTimeMillis());
        }
        q0 q00 = q0.box-impl(v);
        this.g.setValue(q00);
    }

    @Override  // androidx.compose.material3.i0
    public void setSelection(Long long0, Long long1) {
        m m0 = null;
        m m1 = long0 == null ? null : this.getCalendarModel().getCanonicalDate(((long)long0));
        if(long1 != null) {
            m0 = this.getCalendarModel().getCanonicalDate(((long)long1));
        }
        if(m1 != null && !this.getYearRange().contains(m1.getYear())) {
            throw new IllegalArgumentException(("The provided start date year (" + m1.getYear() + ") is out of the years range of " + this.getYearRange() + '.').toString());
        }
        if(m0 != null && !this.getYearRange().contains(m0.getYear())) {
            throw new IllegalArgumentException(("The provided end date year (" + m0.getYear() + ") is out of the years range of " + this.getYearRange() + '.').toString());
        }
        if(m0 != null) {
            if(m1 == null) {
                throw new IllegalArgumentException("An end date was provided without a start date.");
            }
            if(m1.getUtcTimeMillis() > m0.getUtcTimeMillis()) {
                throw new IllegalArgumentException("The provided end date appears before the start date.");
            }
        }
        this.e.setValue(m1);
        this.f.setValue(m0);
    }
}

