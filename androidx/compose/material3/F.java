package androidx.compose.material3;

import Z7.q;
import androidx.compose.material3.internal.n;
import androidx.compose.material3.internal.r;
import androidx.compose.material3.internal.s;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import java.util.Locale;

public abstract class f {
    public static final int $stable;
    public final q a;
    public final n b;
    public final D0 c;
    public final D0 d;

    public f(Long long0, q q0, Z1 z10, Locale locale0) {
        super();
        s s0;
        this.a = q0;
        n n0 = r.createCalendarModel(locale0);
        this.b = n0;
        this.c = S1.mutableStateOf$default(z10, null, 2, null);
        if(long0 == null) {
            s0 = n0.getMonth(n0.getToday());
        }
        else {
            s0 = n0.getMonth(((long)long0));
            if(!q0.contains(s0.getYear())) {
                throw new IllegalArgumentException(("The initial display month\'s year (" + s0.getYear() + ") is out of the years range of " + q0 + '.').toString());
            }
        }
        this.d = S1.mutableStateOf$default(s0, null, 2, null);
    }

    public final n getCalendarModel() {
        return this.b;
    }

    public final long getDisplayedMonthMillis() {
        return ((s)this.d.getValue()).getStartUtcTimeMillis();
    }

    public final Z1 getSelectableDates() {
        return (Z1)this.c.getValue();
    }

    public final q getYearRange() {
        return this.a;
    }

    public final void setDisplayedMonthMillis(long v) {
        s s0 = this.b.getMonth(v);
        q q0 = this.a;
        if(!q0.contains(s0.getYear())) {
            throw new IllegalArgumentException(("The display month\'s year (" + s0.getYear() + ") is out of the years range of " + q0 + '.').toString());
        }
        this.d.setValue(s0);
    }

    public final void setSelectableDates(Z1 z10) {
        this.c.setValue(z10);
    }
}

