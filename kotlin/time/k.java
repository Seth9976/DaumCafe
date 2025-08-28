package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public class k {
    public k() {
        super();
    }

    public static final double convertDurationUnit(double f, DurationUnit durationUnit0, DurationUnit durationUnit1) {
        A.checkNotNullParameter(durationUnit0, "sourceUnit");
        A.checkNotNullParameter(durationUnit1, "targetUnit");
        long v = durationUnit1.getTimeUnit$kotlin_stdlib().convert(1L, durationUnit0.getTimeUnit$kotlin_stdlib());
        return v <= 0L ? f / ((double)durationUnit0.getTimeUnit$kotlin_stdlib().convert(1L, durationUnit1.getTimeUnit$kotlin_stdlib())) : f * ((double)v);
    }

    public static final long convertDurationUnit(long v, DurationUnit durationUnit0, DurationUnit durationUnit1) {
        A.checkNotNullParameter(durationUnit0, "sourceUnit");
        A.checkNotNullParameter(durationUnit1, "targetUnit");
        return durationUnit1.getTimeUnit$kotlin_stdlib().convert(v, durationUnit0.getTimeUnit$kotlin_stdlib());
    }

    public static final long convertDurationUnitOverflow(long v, DurationUnit durationUnit0, DurationUnit durationUnit1) {
        A.checkNotNullParameter(durationUnit0, "sourceUnit");
        A.checkNotNullParameter(durationUnit1, "targetUnit");
        return durationUnit1.getTimeUnit$kotlin_stdlib().convert(v, durationUnit0.getTimeUnit$kotlin_stdlib());
    }

    public static final DurationUnit toDurationUnit(TimeUnit timeUnit0) {
        A.checkNotNullParameter(timeUnit0, "<this>");
        switch(j.$EnumSwitchMapping$0[timeUnit0.ordinal()]) {
            case 1: {
                return DurationUnit.NANOSECONDS;
            }
            case 2: {
                return DurationUnit.MICROSECONDS;
            }
            case 3: {
                return DurationUnit.MILLISECONDS;
            }
            case 4: {
                return DurationUnit.SECONDS;
            }
            case 5: {
                return DurationUnit.MINUTES;
            }
            case 6: {
                return DurationUnit.HOURS;
            }
            case 7: {
                return DurationUnit.DAYS;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final TimeUnit toTimeUnit(DurationUnit durationUnit0) {
        A.checkNotNullParameter(durationUnit0, "<this>");
        return durationUnit0.getTimeUnit$kotlin_stdlib();
    }
}

