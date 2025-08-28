package androidx.compose.material3;

import androidx.compose.material3.internal.m;
import g0.v;
import kotlin.jvm.internal.s;

public final class a2 {
    public a2(s s0) {
        super();
    }

    public final b2 calculateRangeInfo(androidx.compose.material3.internal.s s0, m m0, m m1) {
        int v1;
        if(m0.getUtcTimeMillis() <= s0.getEndUtcTimeMillis() && m1.getUtcTimeMillis() >= s0.getStartUtcTimeMillis()) {
            boolean z = Long.compare(m0.getUtcTimeMillis(), s0.getStartUtcTimeMillis()) >= 0;
            int v = z ? m0.getDayOfMonth() + s0.getDaysFromStartOfWeekToFirstOfMonth() - 1 : s0.getDaysFromStartOfWeekToFirstOfMonth();
            if(m1.getUtcTimeMillis() <= s0.getEndUtcTimeMillis()) {
                v1 = m1.getDayOfMonth() + s0.getDaysFromStartOfWeekToFirstOfMonth() - 1;
                return new b2(v.IntOffset(v % 7, v / 7), v.IntOffset(v1 % 7, v1 / 7), z, true, null);
            }
            v1 = s0.getNumberOfDays() + s0.getDaysFromStartOfWeekToFirstOfMonth() - 1;
            return new b2(v.IntOffset(v % 7, v / 7), v.IntOffset(v1 % 7, v1 / 7), z, false, null);
        }
        return null;
    }
}

