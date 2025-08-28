package kotlin.time;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.jvm.internal.A;

public abstract class h {
    public static final ThreadLocal[] a;

    static {
        ThreadLocal[] arr_threadLocal = new ThreadLocal[4];
        for(int v = 0; v < 4; ++v) {
            arr_threadLocal[v] = new ThreadLocal();
        }
        h.a = arr_threadLocal;
    }

    public static final String formatToExactDecimals(double f, int v) {
        DecimalFormat decimalFormat0;
        ThreadLocal[] arr_threadLocal = h.a;
        if(v < arr_threadLocal.length) {
            ThreadLocal threadLocal0 = arr_threadLocal[v];
            Object object0 = threadLocal0.get();
            if(object0 == null) {
                object0 = new DecimalFormat("0");
                if(v > 0) {
                    ((DecimalFormat)object0).setMinimumFractionDigits(v);
                }
                ((DecimalFormat)object0).setRoundingMode(RoundingMode.HALF_UP);
                threadLocal0.set(object0);
            }
            decimalFormat0 = (DecimalFormat)object0;
        }
        else {
            decimalFormat0 = new DecimalFormat("0");
            if(v > 0) {
                decimalFormat0.setMinimumFractionDigits(v);
            }
            decimalFormat0.setRoundingMode(RoundingMode.HALF_UP);
        }
        String s = decimalFormat0.format(f);
        A.checkNotNullExpressionValue(s, "format(...)");
        return s;
    }

    public static final boolean getDurationAssertionsEnabled() [...] // Inlined contents
}

