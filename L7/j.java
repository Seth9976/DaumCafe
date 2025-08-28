package L7;

import Z7.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.B;
import kotlin.D;
import kotlin.F;
import kotlin.I;
import kotlin.K;
import kotlin.collections.G;
import kotlin.collections.X0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.p0;
import kotlin.collections.s0;
import kotlin.collections.y0;
import kotlin.jvm.internal.A;
import kotlin.random.g;
import kotlin.t;
import kotlin.v;
import kotlin.x;
import kotlin.z;

public class j extends e {
    public j() {
        super();
    }

    public static boolean contentEquals-FGO6Aew(short[] arr_v, short[] arr_v1) {
        if(arr_v == null) {
            arr_v = null;
        }
        if(arr_v1 == null) {
            arr_v1 = null;
        }
        return Arrays.equals(arr_v, arr_v1);
    }

    public static boolean contentEquals-KJPZfPQ(int[] arr_v, int[] arr_v1) {
        if(arr_v == null) {
            arr_v = null;
        }
        if(arr_v1 == null) {
            arr_v1 = null;
        }
        return Arrays.equals(arr_v, arr_v1);
    }

    public static boolean contentEquals-kV0jMPg(byte[] arr_b, byte[] arr_b1) {
        if(arr_b == null) {
            arr_b = null;
        }
        if(arr_b1 == null) {
            arr_b1 = null;
        }
        return Arrays.equals(arr_b, arr_b1);
    }

    public static boolean contentEquals-lec5QzE(long[] arr_v, long[] arr_v1) {
        if(arr_v == null) {
            arr_v = null;
        }
        if(arr_v1 == null) {
            arr_v1 = null;
        }
        return Arrays.equals(arr_v, arr_v1);
    }

    public static final int contentHashCode-2csIQuQ(byte[] arr_b) {
        if(arr_b == null) {
            arr_b = null;
        }
        return Arrays.hashCode(arr_b);
    }

    public static final int contentHashCode-XUkPCBk(int[] arr_v) {
        if(arr_v == null) {
            arr_v = null;
        }
        return Arrays.hashCode(arr_v);
    }

    public static final int contentHashCode-d-6D3K8(short[] arr_v) {
        if(arr_v == null) {
            arr_v = null;
        }
        return Arrays.hashCode(arr_v);
    }

    public static final int contentHashCode-uLth9ew(long[] arr_v) {
        if(arr_v == null) {
            arr_v = null;
        }
        return Arrays.hashCode(arr_v);
    }

    public static String contentToString-2csIQuQ(byte[] arr_b) {
        if(arr_b != null) {
            String s = s0.joinToString$default(x.box-impl(arr_b), ", ", "[", "]", 0, null, null, 56, null);
            return s == null ? "null" : s;
        }
        return "null";
    }

    public static String contentToString-XUkPCBk(int[] arr_v) {
        if(arr_v != null) {
            String s = s0.joinToString$default(B.box-impl(arr_v), ", ", "[", "]", 0, null, null, 56, null);
            return s == null ? "null" : s;
        }
        return "null";
    }

    public static String contentToString-d-6D3K8(short[] arr_v) {
        if(arr_v != null) {
            String s = s0.joinToString$default(K.box-impl(arr_v), ", ", "[", "]", 0, null, null, 56, null);
            return s == null ? "null" : s;
        }
        return "null";
    }

    public static String contentToString-uLth9ew(long[] arr_v) {
        if(arr_v != null) {
            String s = s0.joinToString$default(F.box-impl(arr_v), ", ", "[", "]", 0, null, null, 56, null);
            return s == null ? "null" : s;
        }
        return "null";
    }

    public static final List drop-PpDY95g(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "$this$drop");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return j.takeLast-PpDY95g(arr_b, Z7.B.coerceAtLeast(x.getSize-impl(arr_b) - v, 0));
    }

    public static final List drop-nggk6HY(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$drop");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return j.takeLast-nggk6HY(arr_v, Z7.B.coerceAtLeast(K.getSize-impl(arr_v) - v, 0));
    }

    public static final List drop-qFRl0hI(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$drop");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return j.takeLast-qFRl0hI(arr_v, Z7.B.coerceAtLeast(B.getSize-impl(arr_v) - v, 0));
    }

    public static final List drop-r7IrZao(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$drop");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return j.takeLast-r7IrZao(arr_v, Z7.B.coerceAtLeast(F.getSize-impl(arr_v) - v, 0));
    }

    public static final List dropLast-PpDY95g(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "$this$dropLast");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return j.take-PpDY95g(arr_b, Z7.B.coerceAtLeast(x.getSize-impl(arr_b) - v, 0));
    }

    public static final List dropLast-nggk6HY(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$dropLast");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return j.take-nggk6HY(arr_v, Z7.B.coerceAtLeast(K.getSize-impl(arr_v) - v, 0));
    }

    public static final List dropLast-qFRl0hI(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$dropLast");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return j.take-qFRl0hI(arr_v, Z7.B.coerceAtLeast(B.getSize-impl(arr_v) - v, 0));
    }

    public static final List dropLast-r7IrZao(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$dropLast");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        return j.take-r7IrZao(arr_v, Z7.B.coerceAtLeast(F.getSize-impl(arr_v) - v, 0));
    }

    public static final void fill-2fe2U9s(int[] arr_v, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "$this$fill");
        G.fill(arr_v, v, v1, v2);
    }

    public static void fill-2fe2U9s$default(int[] arr_v, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = B.getSize-impl(arr_v);
        }
        j.fill-2fe2U9s(arr_v, v, v1, v2);
    }

    public static final void fill-EtDCXyQ(short[] arr_v, short v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "$this$fill");
        G.fill(arr_v, v, v1, v2);
    }

    public static void fill-EtDCXyQ$default(short[] arr_v, short v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = K.getSize-impl(arr_v);
        }
        j.fill-EtDCXyQ(arr_v, v, v1, v2);
    }

    public static final void fill-K6DWlUc(long[] arr_v, long v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "$this$fill");
        G.fill(arr_v, v, v1, v2);
    }

    public static void fill-K6DWlUc$default(long[] arr_v, long v, int v1, int v2, int v3, Object object0) {
        if((v3 & 2) != 0) {
            v1 = 0;
        }
        if((v3 & 4) != 0) {
            v2 = F.getSize-impl(arr_v);
        }
        j.fill-K6DWlUc(arr_v, v, v1, v2);
    }

    public static final void fill-WpHrYlw(byte[] arr_b, byte b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "$this$fill");
        G.fill(arr_b, b, v, v1);
    }

    public static void fill-WpHrYlw$default(byte[] arr_b, byte b, int v, int v1, int v2, Object object0) {
        if((v2 & 2) != 0) {
            v = 0;
        }
        if((v2 & 4) != 0) {
            v1 = x.getSize-impl(arr_b);
        }
        j.fill-WpHrYlw(arr_b, b, v, v1);
    }

    public static final z firstOrNull--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$firstOrNull");
        return B.isEmpty-impl(arr_v) ? null : z.box-impl(B.get-pVg5ArA(arr_v, 0));
    }

    public static final v firstOrNull-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$firstOrNull");
        return x.isEmpty-impl(arr_b) ? null : v.box-impl(x.get-w2LRezQ(arr_b, 0));
    }

    public static final D firstOrNull-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$firstOrNull");
        return F.isEmpty-impl(arr_v) ? null : D.box-impl(F.get-s-VKNKU(arr_v, 0));
    }

    public static final I firstOrNull-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$firstOrNull");
        return K.isEmpty-impl(arr_v) ? null : I.box-impl(K.get-Mh2AYeg(arr_v, 0));
    }

    public static final q getIndices--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$indices");
        return b0.getIndices(arr_v);
    }

    public static void getIndices--ajY-9A$annotations(int[] arr_v) {
    }

    public static final q getIndices-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$indices");
        return b0.getIndices(arr_b);
    }

    public static void getIndices-GBYM_sE$annotations(byte[] arr_b) {
    }

    public static final q getIndices-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$indices");
        return b0.getIndices(arr_v);
    }

    public static void getIndices-QwZRm1k$annotations(long[] arr_v) {
    }

    public static final q getIndices-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$indices");
        return b0.getIndices(arr_v);
    }

    public static void getIndices-rL5Bavg$annotations(short[] arr_v) {
    }

    public static final int getLastIndex--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$lastIndex");
        return b0.getLastIndex(arr_v);
    }

    public static void getLastIndex--ajY-9A$annotations(int[] arr_v) {
    }

    public static final int getLastIndex-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$lastIndex");
        return b0.getLastIndex(arr_b);
    }

    public static void getLastIndex-GBYM_sE$annotations(byte[] arr_b) {
    }

    public static final int getLastIndex-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$lastIndex");
        return b0.getLastIndex(arr_v);
    }

    public static void getLastIndex-QwZRm1k$annotations(long[] arr_v) {
    }

    public static final int getLastIndex-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$lastIndex");
        return b0.getLastIndex(arr_v);
    }

    public static void getLastIndex-rL5Bavg$annotations(short[] arr_v) {
    }

    public static final v getOrNull-PpDY95g(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "$this$getOrNull");
        return v < 0 || v >= x.getSize-impl(arr_b) ? null : v.box-impl(x.get-w2LRezQ(arr_b, v));
    }

    public static final I getOrNull-nggk6HY(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$getOrNull");
        return v < 0 || v >= K.getSize-impl(arr_v) ? null : I.box-impl(K.get-Mh2AYeg(arr_v, v));
    }

    public static final z getOrNull-qFRl0hI(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$getOrNull");
        return v < 0 || v >= B.getSize-impl(arr_v) ? null : z.box-impl(B.get-pVg5ArA(arr_v, v));
    }

    public static final D getOrNull-r7IrZao(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$getOrNull");
        return v < 0 || v >= F.getSize-impl(arr_v) ? null : D.box-impl(F.get-s-VKNKU(arr_v, v));
    }

    public static final z lastOrNull--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$lastOrNull");
        return B.isEmpty-impl(arr_v) ? null : z.box-impl(B.get-pVg5ArA(arr_v, B.getSize-impl(arr_v) - 1));
    }

    public static final v lastOrNull-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$lastOrNull");
        return x.isEmpty-impl(arr_b) ? null : v.box-impl(x.get-w2LRezQ(arr_b, x.getSize-impl(arr_b) - 1));
    }

    public static final D lastOrNull-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$lastOrNull");
        return F.isEmpty-impl(arr_v) ? null : D.box-impl(F.get-s-VKNKU(arr_v, F.getSize-impl(arr_v) - 1));
    }

    public static final I lastOrNull-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$lastOrNull");
        return K.isEmpty-impl(arr_v) ? null : I.box-impl(K.get-Mh2AYeg(arr_v, K.getSize-impl(arr_v) - 1));
    }

    public static final z maxOrNull--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$maxOrNull");
        if(B.isEmpty-impl(arr_v)) {
            return null;
        }
        int v = B.get-pVg5ArA(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = B.get-pVg5ArA(arr_v, v2);
                if(Integer.compareUnsigned(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return z.box-impl(v);
    }

    public static final v maxOrNull-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$maxOrNull");
        if(x.isEmpty-impl(arr_b)) {
            return null;
        }
        int v = x.get-w2LRezQ(arr_b, 0);
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = x.get-w2LRezQ(arr_b, v2);
                if(A.compare(v & 0xFF, v3 & 0xFF) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v.box-impl(((byte)v));
    }

    public static final D maxOrNull-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$maxOrNull");
        if(F.isEmpty-impl(arr_v)) {
            return null;
        }
        long v = F.get-s-VKNKU(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = F.get-s-VKNKU(arr_v, v2);
                if(Long.compareUnsigned(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return D.box-impl(v);
    }

    public static final I maxOrNull-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$maxOrNull");
        if(K.isEmpty-impl(arr_v)) {
            return null;
        }
        int v = K.get-Mh2AYeg(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = K.get-Mh2AYeg(arr_v, v2);
                if(A.compare(v & 0xFFFF, 0xFFFF & v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return I.box-impl(((short)v));
    }

    public static final byte maxOrThrow-U(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$max");
        if(x.isEmpty-impl(arr_b)) {
            throw new NoSuchElementException();
        }
        byte b = x.get-w2LRezQ(arr_b, 0);
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = x.get-w2LRezQ(arr_b, v1);
                if(A.compare(b & 0xFF, b1 & 0xFF) < 0) {
                    b = b1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final int maxOrThrow-U(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$max");
        if(B.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        int v = B.get-pVg5ArA(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = B.get-pVg5ArA(arr_v, v2);
                if(Integer.compareUnsigned(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long maxOrThrow-U(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$max");
        if(F.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        long v = F.get-s-VKNKU(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = F.get-s-VKNKU(arr_v, v2);
                if(Long.compareUnsigned(v, v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final short maxOrThrow-U(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$max");
        if(K.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        short v = K.get-Mh2AYeg(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = K.get-Mh2AYeg(arr_v, v2);
                if(A.compare(v & 0xFFFF, 0xFFFF & v3) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final v maxWithOrNull-XMRcp5o(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "$this$maxWithOrNull");
        A.checkNotNullParameter(comparator0, "comparator");
        if(x.isEmpty-impl(arr_b)) {
            return null;
        }
        int v = x.get-w2LRezQ(arr_b, 0);
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = x.get-w2LRezQ(arr_b, v2);
                if(comparator0.compare(v.box-impl(((byte)v)), v.box-impl(((byte)v3))) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v.box-impl(((byte)v));
    }

    public static final z maxWithOrNull-YmdZ_VM(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWithOrNull");
        A.checkNotNullParameter(comparator0, "comparator");
        if(B.isEmpty-impl(arr_v)) {
            return null;
        }
        int v = B.get-pVg5ArA(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = B.get-pVg5ArA(arr_v, v2);
                if(comparator0.compare(z.box-impl(v), z.box-impl(v3)) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return z.box-impl(v);
    }

    public static final I maxWithOrNull-eOHTfZs(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWithOrNull");
        A.checkNotNullParameter(comparator0, "comparator");
        if(K.isEmpty-impl(arr_v)) {
            return null;
        }
        int v = K.get-Mh2AYeg(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = K.get-Mh2AYeg(arr_v, v2);
                if(comparator0.compare(I.box-impl(((short)v)), I.box-impl(((short)v3))) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return I.box-impl(((short)v));
    }

    public static final D maxWithOrNull-zrEWJaI(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWithOrNull");
        A.checkNotNullParameter(comparator0, "comparator");
        if(F.isEmpty-impl(arr_v)) {
            return null;
        }
        long v = F.get-s-VKNKU(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = F.get-s-VKNKU(arr_v, v2);
                if(comparator0.compare(D.box-impl(v), D.box-impl(v3)) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return D.box-impl(v);
    }

    public static final byte maxWithOrThrow-U(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "$this$maxWith");
        A.checkNotNullParameter(comparator0, "comparator");
        if(x.isEmpty-impl(arr_b)) {
            throw new NoSuchElementException();
        }
        byte b = x.get-w2LRezQ(arr_b, 0);
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = x.get-w2LRezQ(arr_b, v1);
                if(comparator0.compare(v.box-impl(b), v.box-impl(b1)) < 0) {
                    b = b1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final int maxWithOrThrow-U(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWith");
        A.checkNotNullParameter(comparator0, "comparator");
        if(B.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        int v = B.get-pVg5ArA(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = B.get-pVg5ArA(arr_v, v2);
                if(comparator0.compare(z.box-impl(v), z.box-impl(v3)) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long maxWithOrThrow-U(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWith");
        A.checkNotNullParameter(comparator0, "comparator");
        if(F.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        long v = F.get-s-VKNKU(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = F.get-s-VKNKU(arr_v, v2);
                if(comparator0.compare(D.box-impl(v), D.box-impl(v3)) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final short maxWithOrThrow-U(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$maxWith");
        A.checkNotNullParameter(comparator0, "comparator");
        if(K.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        short v = K.get-Mh2AYeg(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = K.get-Mh2AYeg(arr_v, v2);
                if(comparator0.compare(I.box-impl(v), I.box-impl(v3)) < 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final z minOrNull--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$minOrNull");
        if(B.isEmpty-impl(arr_v)) {
            return null;
        }
        int v = B.get-pVg5ArA(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = B.get-pVg5ArA(arr_v, v2);
                if(Integer.compareUnsigned(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return z.box-impl(v);
    }

    public static final v minOrNull-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$minOrNull");
        if(x.isEmpty-impl(arr_b)) {
            return null;
        }
        int v = x.get-w2LRezQ(arr_b, 0);
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = x.get-w2LRezQ(arr_b, v2);
                if(A.compare(v & 0xFF, v3 & 0xFF) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v.box-impl(((byte)v));
    }

    public static final D minOrNull-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$minOrNull");
        if(F.isEmpty-impl(arr_v)) {
            return null;
        }
        long v = F.get-s-VKNKU(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = F.get-s-VKNKU(arr_v, v2);
                if(Long.compareUnsigned(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return D.box-impl(v);
    }

    public static final I minOrNull-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$minOrNull");
        if(K.isEmpty-impl(arr_v)) {
            return null;
        }
        int v = K.get-Mh2AYeg(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = K.get-Mh2AYeg(arr_v, v2);
                if(A.compare(v & 0xFFFF, 0xFFFF & v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return I.box-impl(((short)v));
    }

    public static final byte minOrThrow-U(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$min");
        if(x.isEmpty-impl(arr_b)) {
            throw new NoSuchElementException();
        }
        byte b = x.get-w2LRezQ(arr_b, 0);
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = x.get-w2LRezQ(arr_b, v1);
                if(A.compare(b & 0xFF, b1 & 0xFF) > 0) {
                    b = b1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final int minOrThrow-U(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$min");
        if(B.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        int v = B.get-pVg5ArA(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = B.get-pVg5ArA(arr_v, v2);
                if(Integer.compareUnsigned(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long minOrThrow-U(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$min");
        if(F.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        long v = F.get-s-VKNKU(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = F.get-s-VKNKU(arr_v, v2);
                if(Long.compareUnsigned(v, v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final short minOrThrow-U(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$min");
        if(K.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        short v = K.get-Mh2AYeg(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = K.get-Mh2AYeg(arr_v, v2);
                if(A.compare(v & 0xFFFF, 0xFFFF & v3) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final v minWithOrNull-XMRcp5o(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "$this$minWithOrNull");
        A.checkNotNullParameter(comparator0, "comparator");
        if(x.isEmpty-impl(arr_b)) {
            return null;
        }
        int v = x.get-w2LRezQ(arr_b, 0);
        int v1 = b0.getLastIndex(arr_b);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = x.get-w2LRezQ(arr_b, v2);
                if(comparator0.compare(v.box-impl(((byte)v)), v.box-impl(((byte)v3))) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v.box-impl(((byte)v));
    }

    public static final z minWithOrNull-YmdZ_VM(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWithOrNull");
        A.checkNotNullParameter(comparator0, "comparator");
        if(B.isEmpty-impl(arr_v)) {
            return null;
        }
        int v = B.get-pVg5ArA(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = B.get-pVg5ArA(arr_v, v2);
                if(comparator0.compare(z.box-impl(v), z.box-impl(v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return z.box-impl(v);
    }

    public static final I minWithOrNull-eOHTfZs(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWithOrNull");
        A.checkNotNullParameter(comparator0, "comparator");
        if(K.isEmpty-impl(arr_v)) {
            return null;
        }
        int v = K.get-Mh2AYeg(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = K.get-Mh2AYeg(arr_v, v2);
                if(comparator0.compare(I.box-impl(((short)v)), I.box-impl(((short)v3))) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return I.box-impl(((short)v));
    }

    public static final D minWithOrNull-zrEWJaI(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWithOrNull");
        A.checkNotNullParameter(comparator0, "comparator");
        if(F.isEmpty-impl(arr_v)) {
            return null;
        }
        long v = F.get-s-VKNKU(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = F.get-s-VKNKU(arr_v, v2);
                if(comparator0.compare(D.box-impl(v), D.box-impl(v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return D.box-impl(v);
    }

    public static final byte minWithOrThrow-U(byte[] arr_b, Comparator comparator0) {
        A.checkNotNullParameter(arr_b, "$this$minWith");
        A.checkNotNullParameter(comparator0, "comparator");
        if(x.isEmpty-impl(arr_b)) {
            throw new NoSuchElementException();
        }
        byte b = x.get-w2LRezQ(arr_b, 0);
        int v = b0.getLastIndex(arr_b);
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                byte b1 = x.get-w2LRezQ(arr_b, v1);
                if(comparator0.compare(v.box-impl(b), v.box-impl(b1)) > 0) {
                    b = b1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        return b;
    }

    public static final int minWithOrThrow-U(int[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWith");
        A.checkNotNullParameter(comparator0, "comparator");
        if(B.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        int v = B.get-pVg5ArA(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                int v3 = B.get-pVg5ArA(arr_v, v2);
                if(comparator0.compare(z.box-impl(v), z.box-impl(v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final long minWithOrThrow-U(long[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWith");
        A.checkNotNullParameter(comparator0, "comparator");
        if(F.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        long v = F.get-s-VKNKU(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                long v3 = F.get-s-VKNKU(arr_v, v2);
                if(comparator0.compare(D.box-impl(v), D.box-impl(v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final short minWithOrThrow-U(short[] arr_v, Comparator comparator0) {
        A.checkNotNullParameter(arr_v, "$this$minWith");
        A.checkNotNullParameter(comparator0, "comparator");
        if(K.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException();
        }
        short v = K.get-Mh2AYeg(arr_v, 0);
        int v1 = b0.getLastIndex(arr_v);
        if(1 <= v1) {
            for(int v2 = 1; true; ++v2) {
                short v3 = K.get-Mh2AYeg(arr_v, v2);
                if(comparator0.compare(I.box-impl(v), I.box-impl(v3)) > 0) {
                    v = v3;
                }
                if(v2 == v1) {
                    break;
                }
            }
        }
        return v;
    }

    public static final int[] plus-CFIt9YE(int[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "$this$plus");
        A.checkNotNullParameter(collection0, "elements");
        int v = B.getSize-impl(arr_v);
        int[] arr_v1 = Arrays.copyOf(arr_v, collection0.size() + B.getSize-impl(arr_v));
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        for(Object object0: collection0) {
            arr_v1[v] = ((z)object0).unbox-impl();
            ++v;
        }
        return B.constructor-impl(arr_v1);
    }

    public static final long[] plus-kzHmqpY(long[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "$this$plus");
        A.checkNotNullParameter(collection0, "elements");
        int v = F.getSize-impl(arr_v);
        long[] arr_v1 = Arrays.copyOf(arr_v, collection0.size() + F.getSize-impl(arr_v));
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        for(Object object0: collection0) {
            arr_v1[v] = ((D)object0).unbox-impl();
            ++v;
        }
        return F.constructor-impl(arr_v1);
    }

    public static final short[] plus-ojwP5H8(short[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "$this$plus");
        A.checkNotNullParameter(collection0, "elements");
        int v = K.getSize-impl(arr_v);
        short[] arr_v1 = Arrays.copyOf(arr_v, collection0.size() + K.getSize-impl(arr_v));
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        for(Object object0: collection0) {
            arr_v1[v] = ((I)object0).unbox-impl();
            ++v;
        }
        return K.constructor-impl(arr_v1);
    }

    public static final byte[] plus-xo_DsdI(byte[] arr_b, Collection collection0) {
        A.checkNotNullParameter(arr_b, "$this$plus");
        A.checkNotNullParameter(collection0, "elements");
        int v = x.getSize-impl(arr_b);
        byte[] arr_b1 = Arrays.copyOf(arr_b, collection0.size() + x.getSize-impl(arr_b));
        A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
        for(Object object0: collection0) {
            arr_b1[v] = ((v)object0).unbox-impl();
            ++v;
        }
        return x.constructor-impl(arr_b1);
    }

    public static final int random-2D5oskM(int[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$random");
        A.checkNotNullParameter(g0, "random");
        if(B.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return B.get-pVg5ArA(arr_v, g0.nextInt(B.getSize-impl(arr_v)));
    }

    public static final long random-JzugnMA(long[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$random");
        A.checkNotNullParameter(g0, "random");
        if(F.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return F.get-s-VKNKU(arr_v, g0.nextInt(F.getSize-impl(arr_v)));
    }

    public static final byte random-oSF2wD8(byte[] arr_b, g g0) {
        A.checkNotNullParameter(arr_b, "$this$random");
        A.checkNotNullParameter(g0, "random");
        if(x.isEmpty-impl(arr_b)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return x.get-w2LRezQ(arr_b, g0.nextInt(x.getSize-impl(arr_b)));
    }

    public static final short random-s5X_as8(short[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$random");
        A.checkNotNullParameter(g0, "random");
        if(K.isEmpty-impl(arr_v)) {
            throw new NoSuchElementException("Array is empty.");
        }
        return K.get-Mh2AYeg(arr_v, g0.nextInt(K.getSize-impl(arr_v)));
    }

    public static final z randomOrNull-2D5oskM(int[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$randomOrNull");
        A.checkNotNullParameter(g0, "random");
        return B.isEmpty-impl(arr_v) ? null : z.box-impl(B.get-pVg5ArA(arr_v, g0.nextInt(B.getSize-impl(arr_v))));
    }

    public static final D randomOrNull-JzugnMA(long[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$randomOrNull");
        A.checkNotNullParameter(g0, "random");
        return F.isEmpty-impl(arr_v) ? null : D.box-impl(F.get-s-VKNKU(arr_v, g0.nextInt(F.getSize-impl(arr_v))));
    }

    public static final v randomOrNull-oSF2wD8(byte[] arr_b, g g0) {
        A.checkNotNullParameter(arr_b, "$this$randomOrNull");
        A.checkNotNullParameter(g0, "random");
        return x.isEmpty-impl(arr_b) ? null : v.box-impl(x.get-w2LRezQ(arr_b, g0.nextInt(x.getSize-impl(arr_b))));
    }

    public static final I randomOrNull-s5X_as8(short[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$randomOrNull");
        A.checkNotNullParameter(g0, "random");
        return K.isEmpty-impl(arr_v) ? null : I.box-impl(K.get-Mh2AYeg(arr_v, g0.nextInt(K.getSize-impl(arr_v))));
    }

    public static final List reversed--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$reversed");
        if(B.isEmpty-impl(arr_v)) {
            return h0.emptyList();
        }
        List list0 = s0.toMutableList(B.box-impl(arr_v));
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$reversed");
        if(x.isEmpty-impl(arr_b)) {
            return h0.emptyList();
        }
        List list0 = s0.toMutableList(x.box-impl(arr_b));
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$reversed");
        if(F.isEmpty-impl(arr_v)) {
            return h0.emptyList();
        }
        List list0 = s0.toMutableList(F.box-impl(arr_v));
        p0.reverse(list0);
        return list0;
    }

    public static final List reversed-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$reversed");
        if(K.isEmpty-impl(arr_v)) {
            return h0.emptyList();
        }
        List list0 = s0.toMutableList(K.box-impl(arr_v));
        p0.reverse(list0);
        return list0;
    }

    public static final void shuffle--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$shuffle");
        j.shuffle-2D5oskM(arr_v, g.Default);
    }

    public static final void shuffle-2D5oskM(int[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$shuffle");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_v); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            int v2 = B.get-pVg5ArA(arr_v, v);
            B.set-VXSXFK8(arr_v, v, B.get-pVg5ArA(arr_v, v1));
            B.set-VXSXFK8(arr_v, v1, v2);
        }
    }

    public static final void shuffle-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$shuffle");
        j.shuffle-oSF2wD8(arr_b, g.Default);
    }

    public static final void shuffle-JzugnMA(long[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$shuffle");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_v); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            long v2 = F.get-s-VKNKU(arr_v, v);
            F.set-k8EXiF4(arr_v, v, F.get-s-VKNKU(arr_v, v1));
            F.set-k8EXiF4(arr_v, v1, v2);
        }
    }

    public static final void shuffle-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$shuffle");
        j.shuffle-JzugnMA(arr_v, g.Default);
    }

    public static final void shuffle-oSF2wD8(byte[] arr_b, g g0) {
        A.checkNotNullParameter(arr_b, "$this$shuffle");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_b); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            int v2 = x.get-w2LRezQ(arr_b, v);
            x.set-VurrAj0(arr_b, v, x.get-w2LRezQ(arr_b, v1));
            x.set-VurrAj0(arr_b, v1, ((byte)v2));
        }
    }

    public static final void shuffle-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$shuffle");
        j.shuffle-s5X_as8(arr_v, g.Default);
    }

    public static final void shuffle-s5X_as8(short[] arr_v, g g0) {
        A.checkNotNullParameter(arr_v, "$this$shuffle");
        A.checkNotNullParameter(g0, "random");
        for(int v = b0.getLastIndex(arr_v); v > 0; --v) {
            int v1 = g0.nextInt(v + 1);
            int v2 = K.get-Mh2AYeg(arr_v, v);
            K.set-01HTLdE(arr_v, v, K.get-Mh2AYeg(arr_v, v1));
            K.set-01HTLdE(arr_v, v1, ((short)v2));
        }
    }

    public static final z singleOrNull--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$singleOrNull");
        return B.getSize-impl(arr_v) == 1 ? z.box-impl(B.get-pVg5ArA(arr_v, 0)) : null;
    }

    public static final v singleOrNull-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$singleOrNull");
        return x.getSize-impl(arr_b) == 1 ? v.box-impl(x.get-w2LRezQ(arr_b, 0)) : null;
    }

    public static final D singleOrNull-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$singleOrNull");
        return F.getSize-impl(arr_v) == 1 ? D.box-impl(F.get-s-VKNKU(arr_v, 0)) : null;
    }

    public static final I singleOrNull-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$singleOrNull");
        return K.getSize-impl(arr_v) == 1 ? I.box-impl(K.get-Mh2AYeg(arr_v, 0)) : null;
    }

    public static final List slice-F7u83W8(long[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "$this$slice");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(D.box-impl(F.get-s-VKNKU(arr_v, ((Number)object0).intValue())));
        }
        return list0;
    }

    public static final List slice-HwE9HBo(int[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "$this$slice");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(z.box-impl(B.get-pVg5ArA(arr_v, ((Number)object0).intValue())));
        }
        return list0;
    }

    public static final List slice-JGPC0-M(short[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "$this$slice");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(I.box-impl(K.get-Mh2AYeg(arr_v, ((Number)object0).intValue())));
        }
        return list0;
    }

    public static final List slice-JQknh5Q(byte[] arr_b, Iterable iterable0) {
        A.checkNotNullParameter(arr_b, "$this$slice");
        A.checkNotNullParameter(iterable0, "indices");
        int v = i0.collectionSizeOrDefault(iterable0, 10);
        if(v == 0) {
            return h0.emptyList();
        }
        List list0 = new ArrayList(v);
        for(Object object0: iterable0) {
            ((ArrayList)list0).add(v.box-impl(x.get-w2LRezQ(arr_b, ((Number)object0).intValue())));
        }
        return list0;
    }

    public static final List slice-Q6IL4kU(short[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "$this$slice");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : e.asList-rL5Bavg(K.constructor-impl(G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1)));
    }

    public static final List slice-ZRhS8yI(long[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "$this$slice");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : e.asList-QwZRm1k(F.constructor-impl(G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1)));
    }

    public static final List slice-c0bezYM(byte[] arr_b, q q0) {
        A.checkNotNullParameter(arr_b, "$this$slice");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : e.asList-GBYM_sE(x.constructor-impl(G.copyOfRange(arr_b, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1)));
    }

    public static final List slice-tAntMlw(int[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "$this$slice");
        A.checkNotNullParameter(q0, "indices");
        return q0.isEmpty() ? h0.emptyList() : e.asList--ajY-9A(B.constructor-impl(G.copyOfRange(arr_v, ((int)q0.getStart()), ((int)q0.getEndInclusive()) + 1)));
    }

    public static final int[] sliceArray-CFIt9YE(int[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "$this$sliceArray");
        A.checkNotNullParameter(collection0, "indices");
        return B.constructor-impl(b0.sliceArray(arr_v, collection0));
    }

    public static final short[] sliceArray-Q6IL4kU(short[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "$this$sliceArray");
        A.checkNotNullParameter(q0, "indices");
        return K.constructor-impl(b0.sliceArray(arr_v, q0));
    }

    public static final long[] sliceArray-ZRhS8yI(long[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "$this$sliceArray");
        A.checkNotNullParameter(q0, "indices");
        return F.constructor-impl(b0.sliceArray(arr_v, q0));
    }

    public static final byte[] sliceArray-c0bezYM(byte[] arr_b, q q0) {
        A.checkNotNullParameter(arr_b, "$this$sliceArray");
        A.checkNotNullParameter(q0, "indices");
        return x.constructor-impl(b0.sliceArray(arr_b, q0));
    }

    public static final long[] sliceArray-kzHmqpY(long[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "$this$sliceArray");
        A.checkNotNullParameter(collection0, "indices");
        return F.constructor-impl(b0.sliceArray(arr_v, collection0));
    }

    public static final short[] sliceArray-ojwP5H8(short[] arr_v, Collection collection0) {
        A.checkNotNullParameter(arr_v, "$this$sliceArray");
        A.checkNotNullParameter(collection0, "indices");
        return K.constructor-impl(b0.sliceArray(arr_v, collection0));
    }

    public static final int[] sliceArray-tAntMlw(int[] arr_v, q q0) {
        A.checkNotNullParameter(arr_v, "$this$sliceArray");
        A.checkNotNullParameter(q0, "indices");
        return B.constructor-impl(b0.sliceArray(arr_v, q0));
    }

    public static final byte[] sliceArray-xo_DsdI(byte[] arr_b, Collection collection0) {
        A.checkNotNullParameter(arr_b, "$this$sliceArray");
        A.checkNotNullParameter(collection0, "indices");
        return x.constructor-impl(b0.sliceArray(arr_b, collection0));
    }

    public static final void sort--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sort");
        if(B.getSize-impl(arr_v) > 1) {
            X0.sortArray-oBK06Vg(arr_v, 0, B.getSize-impl(arr_v));
        }
    }

    public static final void sort--nroSd4(long[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "$this$sort");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, F.getSize-impl(arr_v));
        if(v < v1 - 1) {
            X0.sortArray--nroSd4(arr_v, v, v1);
        }
    }

    public static void sort--nroSd4$default(long[] arr_v, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = F.getSize-impl(arr_v);
        }
        j.sort--nroSd4(arr_v, v, v1);
    }

    public static final void sort-4UcCI2c(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "$this$sort");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, x.getSize-impl(arr_b));
        if(v < v1 - 1) {
            X0.sortArray-4UcCI2c(arr_b, v, v1);
        }
    }

    public static void sort-4UcCI2c$default(byte[] arr_b, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = x.getSize-impl(arr_b);
        }
        j.sort-4UcCI2c(arr_b, v, v1);
    }

    public static final void sort-Aa5vz7o(short[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "$this$sort");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, K.getSize-impl(arr_v));
        if(v < v1 - 1) {
            X0.sortArray-Aa5vz7o(arr_v, v, v1);
        }
    }

    public static void sort-Aa5vz7o$default(short[] arr_v, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = K.getSize-impl(arr_v);
        }
        j.sort-Aa5vz7o(arr_v, v, v1);
    }

    public static final void sort-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$sort");
        if(x.getSize-impl(arr_b) > 1) {
            X0.sortArray-4UcCI2c(arr_b, 0, x.getSize-impl(arr_b));
        }
    }

    public static final void sort-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sort");
        if(F.getSize-impl(arr_v) > 1) {
            X0.sortArray--nroSd4(arr_v, 0, F.getSize-impl(arr_v));
        }
    }

    public static final void sort-oBK06Vg(int[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "$this$sort");
        kotlin.collections.g.Companion.checkRangeIndexes$kotlin_stdlib(v, v1, B.getSize-impl(arr_v));
        if(v < v1 - 1) {
            X0.sortArray-oBK06Vg(arr_v, v, v1);
        }
    }

    public static void sort-oBK06Vg$default(int[] arr_v, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = B.getSize-impl(arr_v);
        }
        j.sort-oBK06Vg(arr_v, v, v1);
    }

    public static final void sort-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sort");
        if(K.getSize-impl(arr_v) > 1) {
            X0.sortArray-Aa5vz7o(arr_v, 0, K.getSize-impl(arr_v));
        }
    }

    public static final void sortDescending--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortDescending");
        if(B.getSize-impl(arr_v) > 1) {
            j.sort--ajY-9A(arr_v);
            b0.reverse(arr_v);
        }
    }

    public static final void sortDescending--nroSd4(long[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "$this$sortDescending");
        j.sort--nroSd4(arr_v, v, v1);
        b0.reverse(arr_v, v, v1);
    }

    public static final void sortDescending-4UcCI2c(byte[] arr_b, int v, int v1) {
        A.checkNotNullParameter(arr_b, "$this$sortDescending");
        j.sort-4UcCI2c(arr_b, v, v1);
        b0.reverse(arr_b, v, v1);
    }

    public static final void sortDescending-Aa5vz7o(short[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "$this$sortDescending");
        j.sort-Aa5vz7o(arr_v, v, v1);
        b0.reverse(arr_v, v, v1);
    }

    public static final void sortDescending-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$sortDescending");
        if(x.getSize-impl(arr_b) > 1) {
            j.sort-GBYM_sE(arr_b);
            b0.reverse(arr_b);
        }
    }

    public static final void sortDescending-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortDescending");
        if(F.getSize-impl(arr_v) > 1) {
            j.sort-QwZRm1k(arr_v);
            b0.reverse(arr_v);
        }
    }

    public static final void sortDescending-oBK06Vg(int[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "$this$sortDescending");
        j.sort-oBK06Vg(arr_v, v, v1);
        b0.reverse(arr_v, v, v1);
    }

    public static final void sortDescending-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortDescending");
        if(K.getSize-impl(arr_v) > 1) {
            j.sort-rL5Bavg(arr_v);
            b0.reverse(arr_v);
        }
    }

    public static final List sorted--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sorted");
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        int[] arr_v2 = B.constructor-impl(arr_v1);
        j.sort--ajY-9A(arr_v2);
        return e.asList--ajY-9A(arr_v2);
    }

    public static final List sorted-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$sorted");
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
        byte[] arr_b2 = x.constructor-impl(arr_b1);
        j.sort-GBYM_sE(arr_b2);
        return e.asList-GBYM_sE(arr_b2);
    }

    public static final List sorted-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sorted");
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        long[] arr_v2 = F.constructor-impl(arr_v1);
        j.sort-QwZRm1k(arr_v2);
        return e.asList-QwZRm1k(arr_v2);
    }

    public static final List sorted-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sorted");
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        short[] arr_v2 = K.constructor-impl(arr_v1);
        j.sort-rL5Bavg(arr_v2);
        return e.asList-rL5Bavg(arr_v2);
    }

    public static final int[] sortedArray--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedArray");
        if(B.isEmpty-impl(arr_v)) {
            return arr_v;
        }
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        int[] arr_v2 = B.constructor-impl(arr_v1);
        j.sort--ajY-9A(arr_v2);
        return arr_v2;
    }

    public static final byte[] sortedArray-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$sortedArray");
        if(x.isEmpty-impl(arr_b)) {
            return arr_b;
        }
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
        byte[] arr_b2 = x.constructor-impl(arr_b1);
        j.sort-GBYM_sE(arr_b2);
        return arr_b2;
    }

    public static final long[] sortedArray-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedArray");
        if(F.isEmpty-impl(arr_v)) {
            return arr_v;
        }
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        long[] arr_v2 = F.constructor-impl(arr_v1);
        j.sort-QwZRm1k(arr_v2);
        return arr_v2;
    }

    public static final short[] sortedArray-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedArray");
        if(K.isEmpty-impl(arr_v)) {
            return arr_v;
        }
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        short[] arr_v2 = K.constructor-impl(arr_v1);
        j.sort-rL5Bavg(arr_v2);
        return arr_v2;
    }

    public static final int[] sortedArrayDescending--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedArrayDescending");
        if(B.isEmpty-impl(arr_v)) {
            return arr_v;
        }
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        int[] arr_v2 = B.constructor-impl(arr_v1);
        j.sortDescending--ajY-9A(arr_v2);
        return arr_v2;
    }

    public static final byte[] sortedArrayDescending-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$sortedArrayDescending");
        if(x.isEmpty-impl(arr_b)) {
            return arr_b;
        }
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
        byte[] arr_b2 = x.constructor-impl(arr_b1);
        j.sortDescending-GBYM_sE(arr_b2);
        return arr_b2;
    }

    public static final long[] sortedArrayDescending-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedArrayDescending");
        if(F.isEmpty-impl(arr_v)) {
            return arr_v;
        }
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        long[] arr_v2 = F.constructor-impl(arr_v1);
        j.sortDescending-QwZRm1k(arr_v2);
        return arr_v2;
    }

    public static final short[] sortedArrayDescending-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedArrayDescending");
        if(K.isEmpty-impl(arr_v)) {
            return arr_v;
        }
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        short[] arr_v2 = K.constructor-impl(arr_v1);
        j.sortDescending-rL5Bavg(arr_v2);
        return arr_v2;
    }

    public static final List sortedDescending--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedDescending");
        int[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        int[] arr_v2 = B.constructor-impl(arr_v1);
        j.sort--ajY-9A(arr_v2);
        return j.reversed--ajY-9A(arr_v2);
    }

    public static final List sortedDescending-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$sortedDescending");
        byte[] arr_b1 = Arrays.copyOf(arr_b, arr_b.length);
        A.checkNotNullExpressionValue(arr_b1, "copyOf(...)");
        byte[] arr_b2 = x.constructor-impl(arr_b1);
        j.sort-GBYM_sE(arr_b2);
        return j.reversed-GBYM_sE(arr_b2);
    }

    public static final List sortedDescending-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedDescending");
        long[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        long[] arr_v2 = F.constructor-impl(arr_v1);
        j.sort-QwZRm1k(arr_v2);
        return j.reversed-QwZRm1k(arr_v2);
    }

    public static final List sortedDescending-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$sortedDescending");
        short[] arr_v1 = Arrays.copyOf(arr_v, arr_v.length);
        A.checkNotNullExpressionValue(arr_v1, "copyOf(...)");
        short[] arr_v2 = K.constructor-impl(arr_v1);
        j.sort-rL5Bavg(arr_v2);
        return j.reversed-rL5Bavg(arr_v2);
    }

    public static final int sumOfUByte(v[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_v.length; ++v) {
            v1 = z.constructor-impl(z.constructor-impl(arr_v[v].unbox-impl() & 0xFF) + v1);
        }
        return v1;
    }

    public static final int sumOfUInt(z[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_z.length; ++v) {
            v1 = z.constructor-impl(arr_z[v].unbox-impl() + v1);
        }
        return v1;
    }

    public static final long sumOfULong(D[] arr_d) {
        A.checkNotNullParameter(arr_d, "<this>");
        long v = 0L;
        for(int v1 = 0; v1 < arr_d.length; ++v1) {
            v = D.constructor-impl(arr_d[v1].unbox-impl() + v);
        }
        return v;
    }

    public static final int sumOfUShort(I[] arr_i) {
        A.checkNotNullParameter(arr_i, "<this>");
        int v1 = 0;
        for(int v = 0; v < arr_i.length; ++v) {
            v1 = z.constructor-impl(z.constructor-impl(arr_i[v].unbox-impl() & 0xFFFF) + v1);
        }
        return v1;
    }

    public static final List take-PpDY95g(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "$this$take");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= x.getSize-impl(arr_b)) {
            return s0.toList(x.box-impl(arr_b));
        }
        if(v == 1) {
            return f0.listOf(v.box-impl(x.get-w2LRezQ(arr_b, 0)));
        }
        List list0 = new ArrayList(v);
        int v2 = x.getSize-impl(arr_b);
        int v3 = 0;
        for(int v1 = 0; v1 < v2; ++v1) {
            ((ArrayList)list0).add(v.box-impl(x.get-w2LRezQ(arr_b, v1)));
            ++v3;
            if(v3 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take-nggk6HY(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$take");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= K.getSize-impl(arr_v)) {
            return s0.toList(K.box-impl(arr_v));
        }
        if(v == 1) {
            return f0.listOf(I.box-impl(K.get-Mh2AYeg(arr_v, 0)));
        }
        List list0 = new ArrayList(v);
        int v2 = K.getSize-impl(arr_v);
        int v3 = 0;
        for(int v1 = 0; v1 < v2; ++v1) {
            ((ArrayList)list0).add(I.box-impl(K.get-Mh2AYeg(arr_v, v1)));
            ++v3;
            if(v3 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take-qFRl0hI(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$take");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= B.getSize-impl(arr_v)) {
            return s0.toList(B.box-impl(arr_v));
        }
        if(v == 1) {
            return f0.listOf(z.box-impl(B.get-pVg5ArA(arr_v, 0)));
        }
        List list0 = new ArrayList(v);
        int v2 = B.getSize-impl(arr_v);
        int v3 = 0;
        for(int v1 = 0; v1 < v2; ++v1) {
            ((ArrayList)list0).add(z.box-impl(B.get-pVg5ArA(arr_v, v1)));
            ++v3;
            if(v3 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List take-r7IrZao(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$take");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        if(v >= F.getSize-impl(arr_v)) {
            return s0.toList(F.box-impl(arr_v));
        }
        if(v == 1) {
            return f0.listOf(D.box-impl(F.get-s-VKNKU(arr_v, 0)));
        }
        List list0 = new ArrayList(v);
        int v2 = F.getSize-impl(arr_v);
        int v3 = 0;
        for(int v1 = 0; v1 < v2; ++v1) {
            ((ArrayList)list0).add(D.box-impl(F.get-s-VKNKU(arr_v, v1)));
            ++v3;
            if(v3 == v) {
                break;
            }
        }
        return list0;
    }

    public static final List takeLast-PpDY95g(byte[] arr_b, int v) {
        A.checkNotNullParameter(arr_b, "$this$takeLast");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        int v1 = x.getSize-impl(arr_b);
        if(v >= v1) {
            return s0.toList(x.box-impl(arr_b));
        }
        if(v == 1) {
            return f0.listOf(v.box-impl(x.get-w2LRezQ(arr_b, v1 - 1)));
        }
        List list0 = new ArrayList(v);
        for(int v2 = v1 - v; v2 < v1; ++v2) {
            ((ArrayList)list0).add(v.box-impl(x.get-w2LRezQ(arr_b, v2)));
        }
        return list0;
    }

    public static final List takeLast-nggk6HY(short[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$takeLast");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        int v1 = K.getSize-impl(arr_v);
        if(v >= v1) {
            return s0.toList(K.box-impl(arr_v));
        }
        if(v == 1) {
            return f0.listOf(I.box-impl(K.get-Mh2AYeg(arr_v, v1 - 1)));
        }
        List list0 = new ArrayList(v);
        for(int v2 = v1 - v; v2 < v1; ++v2) {
            ((ArrayList)list0).add(I.box-impl(K.get-Mh2AYeg(arr_v, v2)));
        }
        return list0;
    }

    public static final List takeLast-qFRl0hI(int[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$takeLast");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        int v1 = B.getSize-impl(arr_v);
        if(v >= v1) {
            return s0.toList(B.box-impl(arr_v));
        }
        if(v == 1) {
            return f0.listOf(z.box-impl(B.get-pVg5ArA(arr_v, v1 - 1)));
        }
        List list0 = new ArrayList(v);
        for(int v2 = v1 - v; v2 < v1; ++v2) {
            ((ArrayList)list0).add(z.box-impl(B.get-pVg5ArA(arr_v, v2)));
        }
        return list0;
    }

    public static final List takeLast-r7IrZao(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "$this$takeLast");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return h0.emptyList();
        }
        int v1 = F.getSize-impl(arr_v);
        if(v >= v1) {
            return s0.toList(F.box-impl(arr_v));
        }
        if(v == 1) {
            return f0.listOf(D.box-impl(F.get-s-VKNKU(arr_v, v1 - 1)));
        }
        List list0 = new ArrayList(v);
        for(int v2 = v1 - v; v2 < v1; ++v2) {
            ((ArrayList)list0).add(D.box-impl(F.get-s-VKNKU(arr_v, v2)));
        }
        return list0;
    }

    public static final z[] toTypedArray--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$toTypedArray");
        int v = B.getSize-impl(arr_v);
        z[] arr_z = new z[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_z[v1] = z.box-impl(B.get-pVg5ArA(arr_v, v1));
        }
        return arr_z;
    }

    public static final v[] toTypedArray-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$toTypedArray");
        int v = x.getSize-impl(arr_b);
        v[] arr_v = new v[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_v[v1] = v.box-impl(x.get-w2LRezQ(arr_b, v1));
        }
        return arr_v;
    }

    public static final D[] toTypedArray-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$toTypedArray");
        int v = F.getSize-impl(arr_v);
        D[] arr_d = new D[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_d[v1] = D.box-impl(F.get-s-VKNKU(arr_v, v1));
        }
        return arr_d;
    }

    public static final I[] toTypedArray-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$toTypedArray");
        int v = K.getSize-impl(arr_v);
        I[] arr_i = new I[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_i[v1] = I.box-impl(K.get-Mh2AYeg(arr_v, v1));
        }
        return arr_i;
    }

    public static final byte[] toUByteArray(v[] arr_v) {
        A.checkNotNullParameter(arr_v, "<this>");
        byte[] arr_b = new byte[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_b[v] = arr_v[v].unbox-impl();
        }
        return x.constructor-impl(arr_b);
    }

    public static final int[] toUIntArray(z[] arr_z) {
        A.checkNotNullParameter(arr_z, "<this>");
        int[] arr_v = new int[arr_z.length];
        for(int v = 0; v < arr_z.length; ++v) {
            arr_v[v] = arr_z[v].unbox-impl();
        }
        return B.constructor-impl(arr_v);
    }

    public static final long[] toULongArray(D[] arr_d) {
        A.checkNotNullParameter(arr_d, "<this>");
        long[] arr_v = new long[arr_d.length];
        for(int v = 0; v < arr_d.length; ++v) {
            arr_v[v] = arr_d[v].unbox-impl();
        }
        return F.constructor-impl(arr_v);
    }

    public static final short[] toUShortArray(I[] arr_i) {
        A.checkNotNullParameter(arr_i, "<this>");
        short[] arr_v = new short[arr_i.length];
        for(int v = 0; v < arr_i.length; ++v) {
            arr_v[v] = arr_i[v].unbox-impl();
        }
        return K.constructor-impl(arr_v);
    }

    public static final Iterable withIndex--ajY-9A(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$withIndex");
        return new y0(new f(arr_v, 0));
    }

    public static final Iterable withIndex-GBYM_sE(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "$this$withIndex");
        return new y0(new h(arr_b, 0));
    }

    public static final Iterable withIndex-QwZRm1k(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$withIndex");
        return new y0(new L7.g(arr_v, 0));
    }

    public static final Iterable withIndex-rL5Bavg(short[] arr_v) {
        A.checkNotNullParameter(arr_v, "$this$withIndex");
        return new y0(new i(arr_v, 0));
    }

    public static final List zip-C-E_24M(int[] arr_v, Object[] arr_object) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(B.getSize-impl(arr_v), arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = B.get-pVg5ArA(arr_v, v1);
            Object object0 = arr_object[v1];
            ((ArrayList)list0).add(t.to(z.box-impl(v2), object0));
        }
        return list0;
    }

    public static final List zip-F7u83W8(long[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(iterable0, "other");
        int v = F.getSize-impl(arr_v);
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), v));
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v1 >= v) {
                break;
            }
            ((ArrayList)list0).add(t.to(D.box-impl(F.get-s-VKNKU(arr_v, v1)), object0));
            ++v1;
        }
        return list0;
    }

    public static final List zip-HwE9HBo(int[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(iterable0, "other");
        int v = B.getSize-impl(arr_v);
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), v));
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v1 >= v) {
                break;
            }
            ((ArrayList)list0).add(t.to(z.box-impl(B.get-pVg5ArA(arr_v, v1)), object0));
            ++v1;
        }
        return list0;
    }

    public static final List zip-JGPC0-M(short[] arr_v, Iterable iterable0) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(iterable0, "other");
        int v = K.getSize-impl(arr_v);
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), v));
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v1 >= v) {
                break;
            }
            ((ArrayList)list0).add(t.to(I.box-impl(K.get-Mh2AYeg(arr_v, v1)), object0));
            ++v1;
        }
        return list0;
    }

    public static final List zip-JQknh5Q(byte[] arr_b, Iterable iterable0) {
        A.checkNotNullParameter(arr_b, "$this$zip");
        A.checkNotNullParameter(iterable0, "other");
        int v = x.getSize-impl(arr_b);
        List list0 = new ArrayList(Math.min(i0.collectionSizeOrDefault(iterable0, 10), v));
        int v1 = 0;
        for(Object object0: iterable0) {
            if(v1 >= v) {
                break;
            }
            ((ArrayList)list0).add(t.to(v.box-impl(x.get-w2LRezQ(arr_b, v1)), object0));
            ++v1;
        }
        return list0;
    }

    public static final List zip-ctEhBpI(int[] arr_v, int[] arr_v1) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(arr_v1, "other");
        int v = Math.min(B.getSize-impl(arr_v), B.getSize-impl(arr_v1));
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = B.get-pVg5ArA(arr_v, v1);
            int v3 = B.get-pVg5ArA(arr_v1, v1);
            ((ArrayList)list0).add(t.to(z.box-impl(v2), z.box-impl(v3)));
        }
        return list0;
    }

    public static final List zip-f7H3mmw(long[] arr_v, Object[] arr_object) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(F.getSize-impl(arr_v), arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            long v2 = F.get-s-VKNKU(arr_v, v1);
            Object object0 = arr_object[v1];
            ((ArrayList)list0).add(t.to(D.box-impl(v2), object0));
        }
        return list0;
    }

    public static final List zip-kdPth3s(byte[] arr_b, byte[] arr_b1) {
        A.checkNotNullParameter(arr_b, "$this$zip");
        A.checkNotNullParameter(arr_b1, "other");
        int v = Math.min(x.getSize-impl(arr_b), x.getSize-impl(arr_b1));
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = x.get-w2LRezQ(arr_b, v1);
            int v3 = x.get-w2LRezQ(arr_b1, v1);
            ((ArrayList)list0).add(t.to(v.box-impl(((byte)v2)), v.box-impl(((byte)v3))));
        }
        return list0;
    }

    public static final List zip-mazbYpA(short[] arr_v, short[] arr_v1) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(arr_v1, "other");
        int v = Math.min(K.getSize-impl(arr_v), K.getSize-impl(arr_v1));
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = K.get-Mh2AYeg(arr_v, v1);
            int v3 = K.get-Mh2AYeg(arr_v1, v1);
            ((ArrayList)list0).add(t.to(I.box-impl(((short)v2)), I.box-impl(((short)v3))));
        }
        return list0;
    }

    public static final List zip-nl983wc(byte[] arr_b, Object[] arr_object) {
        A.checkNotNullParameter(arr_b, "$this$zip");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(x.getSize-impl(arr_b), arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = x.get-w2LRezQ(arr_b, v1);
            Object object0 = arr_object[v1];
            ((ArrayList)list0).add(t.to(v.box-impl(((byte)v2)), object0));
        }
        return list0;
    }

    public static final List zip-uaTIQ5s(short[] arr_v, Object[] arr_object) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(arr_object, "other");
        int v = Math.min(K.getSize-impl(arr_v), arr_object.length);
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = K.get-Mh2AYeg(arr_v, v1);
            Object object0 = arr_object[v1];
            ((ArrayList)list0).add(t.to(I.box-impl(((short)v2)), object0));
        }
        return list0;
    }

    public static final List zip-us8wMrg(long[] arr_v, long[] arr_v1) {
        A.checkNotNullParameter(arr_v, "$this$zip");
        A.checkNotNullParameter(arr_v1, "other");
        int v = Math.min(F.getSize-impl(arr_v), F.getSize-impl(arr_v1));
        List list0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            long v2 = F.get-s-VKNKU(arr_v, v1);
            long v3 = F.get-s-VKNKU(arr_v1, v1);
            ((ArrayList)list0).add(t.to(D.box-impl(v2), D.box-impl(v3)));
        }
        return list0;
    }
}

