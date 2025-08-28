package L7;

import java.util.Comparator;
import java.util.List;
import kotlin.B;
import kotlin.D;
import kotlin.F;
import kotlin.I;
import kotlin.K;
import kotlin.M;
import kotlin.collections.g;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.v;
import kotlin.x;
import kotlin.z;

public class e {
    public e() {
        super();
    }

    public static final List asList--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$asList");
        return new a(arr_v);
    }

    public static final List asList-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$asList");
        return new c(arr_b);
    }

    public static final List asList-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$asList");
        return new b(arr_v);
    }

    public static final List asList-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$asList");
        return new d(arr_v);
    }

    public static final int binarySearch-2fe2U9s(int[] arr_v, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "$this$binarySearch");
        g.Companion.checkRangeIndexes$kotlin_stdlib(v1, v2, B.getSize-impl(arr_v));
        int v3 = v2 - 1;
        while(v1 <= v3) {
            int v4 = v1 + v3 >>> 1;
            int v5 = M.uintCompare(arr_v[v4], v);
            if(v5 < 0) {
                v1 = v4 + 1;
                continue;
            }
            if(v5 > 0) {
                v3 = v4 - 1;
                continue;
            }
            return v4;
        }
        return -(v1 + 1);
    }

    public static int binarySearch-2fe2U9s$default(int[] arr_v, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = B.getSize-impl(arr_v);
        }
        return e.binarySearch-2fe2U9s(arr_v, v, v1, v2);
    }

    public static final int binarySearch-EtDCXyQ(short[] arr_v, short v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "$this$binarySearch");
        g.Companion.checkRangeIndexes$kotlin_stdlib(v1, v2, K.getSize-impl(arr_v));
        int v3 = v2 - 1;
        while(v1 <= v3) {
            int v4 = v1 + v3 >>> 1;
            int v5 = M.uintCompare(arr_v[v4], v & 0xFFFF);
            if(v5 < 0) {
                v1 = v4 + 1;
                continue;
            }
            if(v5 > 0) {
                v3 = v4 - 1;
                continue;
            }
            return v4;
        }
        return -(v1 + 1);
    }

    public static int binarySearch-EtDCXyQ$default(short[] arr_v, short v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = K.getSize-impl(arr_v);
        }
        return e.binarySearch-EtDCXyQ(arr_v, v, v1, v2);
    }

    public static final int binarySearch-K6DWlUc(long[] arr_v, long v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "$this$binarySearch");
        g.Companion.checkRangeIndexes$kotlin_stdlib(v1, v2, F.getSize-impl(arr_v));
        int v3 = v2 - 1;
        while(v1 <= v3) {
            int v4 = v1 + v3 >>> 1;
            int v5 = M.ulongCompare(arr_v[v4], v);
            if(v5 < 0) {
                v1 = v4 + 1;
                continue;
            }
            if(v5 > 0) {
                v3 = v4 - 1;
                continue;
            }
            return v4;
        }
        return -(v1 + 1);
    }

    public static int binarySearch-K6DWlUc$default(long[] arr_v, long v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = F.getSize-impl(arr_v);
        }
        return e.binarySearch-K6DWlUc(arr_v, v, v1, v2);
    }

    public static final int binarySearch-WpHrYlw(byte[] arr_b, byte b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "$this$binarySearch");
        g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, x.getSize-impl(arr_b));
        int v2 = v1 - 1;
        while(v <= v2) {
            int v3 = v + v2 >>> 1;
            int v4 = M.uintCompare(arr_b[v3], b & 0xFF);
            if(v4 < 0) {
                v = v3 + 1;
                continue;
            }
            if(v4 > 0) {
                v2 = v3 - 1;
                continue;
            }
            return v3;
        }
        return -(v + 1);
    }

    public static int binarySearch-WpHrYlw$default(byte[] arr_b, byte b, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = x.getSize-impl(arr_b);
        }
        return e.binarySearch-WpHrYlw(arr_b, b, v, v1);
    }

    @f
    public static final z max--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$max");
        return j.maxOrNull--ajY-9A(arr_v);
    }

    @f
    public static final v max-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$max");
        return j.maxOrNull-GBYM_sE(arr_b);
    }

    @f
    public static final D max-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$max");
        return j.maxOrNull-QwZRm1k(arr_v);
    }

    @f
    public static final I max-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$max");
        return j.maxOrNull-rL5Bavg(arr_v);
    }

    @f
    public static final v maxWith-XMRcp5o(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "$this$maxWith");
        A.checkNotNullParameter(comparator0, "comparator");
        return j.maxWithOrNull-XMRcp5o(arr_b, comparator0);
    }

    @f
    public static final z maxWith-YmdZ_VM(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWith");
        A.checkNotNullParameter(comparator0, "comparator");
        return j.maxWithOrNull-YmdZ_VM(arr_v, comparator0);
    }

    @f
    public static final I maxWith-eOHTfZs(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWith");
        A.checkNotNullParameter(comparator0, "comparator");
        return j.maxWithOrNull-eOHTfZs(arr_v, comparator0);
    }

    @f
    public static final D maxWith-zrEWJaI(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWith");
        A.checkNotNullParameter(comparator0, "comparator");
        return j.maxWithOrNull-zrEWJaI(arr_v, comparator0);
    }

    @f
    public static final z min--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$min");
        return j.minOrNull--ajY-9A(arr_v);
    }

    @f
    public static final v min-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$min");
        return j.minOrNull-GBYM_sE(arr_b);
    }

    @f
    public static final D min-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$min");
        return j.minOrNull-QwZRm1k(arr_v);
    }

    @f
    public static final I min-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$min");
        return j.minOrNull-rL5Bavg(arr_v);
    }

    @f
    public static final v minWith-XMRcp5o(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "$this$minWith");
        A.checkNotNullParameter(comparator0, "comparator");
        return j.minWithOrNull-XMRcp5o(arr_b, comparator0);
    }

    @f
    public static final z minWith-YmdZ_VM(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWith");
        A.checkNotNullParameter(comparator0, "comparator");
        return j.minWithOrNull-YmdZ_VM(arr_v, comparator0);
    }

    @f
    public static final I minWith-eOHTfZs(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWith");
        A.checkNotNullParameter(comparator0, "comparator");
        return j.minWithOrNull-eOHTfZs(arr_v, comparator0);
    }

    @f
    public static final D minWith-zrEWJaI(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWith");
        A.checkNotNullParameter(comparator0, "comparator");
        return j.minWithOrNull-zrEWJaI(arr_v, comparator0);
    }
}

