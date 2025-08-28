package M7;

import kotlin.jvm.internal.A;

public class f extends e {
    public f() {
        super();
    }

    public static final byte maxOf(byte b, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "other");
        for(int v = 0; v < arr_b.length; ++v) {
            b = (byte)Math.max(b, arr_b[v]);
        }
        return b;
    }

    public static final double maxOf(double f, double[] arr_f) {
        A.checkNotNullParameter(arr_f, "other");
        for(int v = 0; v < arr_f.length; ++v) {
            f = Math.max(f, arr_f[v]);
        }
        return f;
    }

    public static final float maxOf(float f, float[] arr_f) {
        A.checkNotNullParameter(arr_f, "other");
        for(int v = 0; v < arr_f.length; ++v) {
            f = Math.max(f, arr_f[v]);
        }
        return f;
    }

    public static int maxOf(int v, int[] arr_v) {
        A.checkNotNullParameter(arr_v, "other");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            v = Math.max(v, arr_v[v1]);
        }
        return v;
    }

    public static final long maxOf(long v, long[] arr_v) {
        A.checkNotNullParameter(arr_v, "other");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            v = Math.max(v, arr_v[v1]);
        }
        return v;
    }

    public static Comparable maxOf(Comparable comparable0, Comparable comparable1) {
        A.checkNotNullParameter(comparable0, "a");
        A.checkNotNullParameter(comparable1, "b");
        return comparable0.compareTo(comparable1) >= 0 ? comparable0 : comparable1;
    }

    public static final Comparable maxOf(Comparable comparable0, Comparable comparable1, Comparable comparable2) {
        A.checkNotNullParameter(comparable0, "a");
        A.checkNotNullParameter(comparable1, "b");
        A.checkNotNullParameter(comparable2, "c");
        return f.maxOf(comparable0, f.maxOf(comparable1, comparable2));
    }

    public static final Comparable maxOf(Comparable comparable0, Comparable[] arr_comparable) {
        A.checkNotNullParameter(comparable0, "a");
        A.checkNotNullParameter(arr_comparable, "other");
        for(int v = 0; v < arr_comparable.length; ++v) {
            comparable0 = f.maxOf(comparable0, arr_comparable[v]);
        }
        return comparable0;
    }

    public static final short maxOf(short v, short[] arr_v) {
        A.checkNotNullParameter(arr_v, "other");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            v = (short)Math.max(v, arr_v[v1]);
        }
        return v;
    }

    public static final byte minOf(byte b, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "other");
        for(int v = 0; v < arr_b.length; ++v) {
            b = (byte)Math.min(b, arr_b[v]);
        }
        return b;
    }

    public static final double minOf(double f, double[] arr_f) {
        A.checkNotNullParameter(arr_f, "other");
        for(int v = 0; v < arr_f.length; ++v) {
            f = Math.min(f, arr_f[v]);
        }
        return f;
    }

    public static final float minOf(float f, float[] arr_f) {
        A.checkNotNullParameter(arr_f, "other");
        for(int v = 0; v < arr_f.length; ++v) {
            f = Math.min(f, arr_f[v]);
        }
        return f;
    }

    public static final int minOf(int v, int[] arr_v) {
        A.checkNotNullParameter(arr_v, "other");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            v = Math.min(v, arr_v[v1]);
        }
        return v;
    }

    public static final long minOf(long v, long[] arr_v) {
        A.checkNotNullParameter(arr_v, "other");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            v = Math.min(v, arr_v[v1]);
        }
        return v;
    }

    public static final Comparable minOf(Comparable comparable0, Comparable comparable1) {
        A.checkNotNullParameter(comparable0, "a");
        A.checkNotNullParameter(comparable1, "b");
        return comparable0.compareTo(comparable1) <= 0 ? comparable0 : comparable1;
    }

    public static final Comparable minOf(Comparable comparable0, Comparable comparable1, Comparable comparable2) {
        A.checkNotNullParameter(comparable0, "a");
        A.checkNotNullParameter(comparable1, "b");
        A.checkNotNullParameter(comparable2, "c");
        return f.minOf(comparable0, f.minOf(comparable1, comparable2));
    }

    public static final Comparable minOf(Comparable comparable0, Comparable[] arr_comparable) {
        A.checkNotNullParameter(comparable0, "a");
        A.checkNotNullParameter(arr_comparable, "other");
        for(int v = 0; v < arr_comparable.length; ++v) {
            comparable0 = f.minOf(comparable0, arr_comparable[v]);
        }
        return comparable0;
    }

    public static final short minOf(short v, short[] arr_v) {
        A.checkNotNullParameter(arr_v, "other");
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            v = (short)Math.min(v, arr_v[v1]);
        }
        return v;
    }
}

