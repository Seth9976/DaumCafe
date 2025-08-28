package okio.internal;

import U7.q;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import okio.ByteString;
import okio.SegmentedByteString;
import okio.b;
import okio.c0;
import okio.l;

public abstract class d {
    public static final int binarySearch(int[] arr_v, int v, int v1, int v2) {
        A.checkNotNullParameter(arr_v, "<this>");
        int v3 = v2 - 1;
        while(v1 <= v3) {
            int v4 = v1 + v3 >>> 1;
            int v5 = arr_v[v4];
            if(v5 < v) {
                v1 = v4 + 1;
                continue;
            }
            if(v5 > v) {
                v3 = v4 - 1;
                continue;
            }
            return v4;
        }
        return -v1 - 1;
    }

    public static final void commonCopyInto(SegmentedByteString segmentedByteString0, int v, byte[] arr_b, int v1, int v2) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        A.checkNotNullParameter(arr_b, "target");
        b.checkOffsetAndCount(segmentedByteString0.size(), v, v2);
        b.checkOffsetAndCount(arr_b.length, v1, v2);
        int v3 = v2 + v;
        for(int v4 = d.segment(segmentedByteString0, v); v < v3; ++v4) {
            int v5 = v4 == 0 ? 0 : segmentedByteString0.getDirectory$okio()[v4 - 1];
            int v6 = Math.min(v3, segmentedByteString0.getDirectory$okio()[v4]) - v;
            int v7 = v - v5 + segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length + v4];
            G.copyInto(segmentedByteString0.getSegments$okio()[v4], arr_b, v1, v7, v7 + v6);
            v1 += v6;
            v += v6;
        }
    }

    public static final boolean commonEquals(SegmentedByteString segmentedByteString0, Object object0) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        return object0 == segmentedByteString0 || object0 instanceof ByteString && ((ByteString)object0).size() == segmentedByteString0.size() && segmentedByteString0.rangeEquals(0, ((ByteString)object0), 0, segmentedByteString0.size());
    }

    public static final int commonGetSize(SegmentedByteString segmentedByteString0) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        return segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length - 1];
    }

    public static final int commonHashCode(SegmentedByteString segmentedByteString0) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        int v = segmentedByteString0.getHashCode$okio();
        if(v != 0) {
            return v;
        }
        byte[][] arr2_b = segmentedByteString0.getSegments$okio();
        int v1 = 0;
        int v2 = 1;
        for(int v3 = 0; v1 < arr2_b.length; v3 = v5) {
            int v4 = segmentedByteString0.getDirectory$okio()[arr2_b.length + v1];
            int v5 = segmentedByteString0.getDirectory$okio()[v1];
            byte[] arr_b = segmentedByteString0.getSegments$okio()[v1];
            int v6 = v5 - v3 + v4;
            while(v4 < v6) {
                v2 = v2 * 0x1F + arr_b[v4];
                ++v4;
            }
            ++v1;
        }
        segmentedByteString0.setHashCode$okio(v2);
        return v2;
    }

    public static final byte commonInternalGet(SegmentedByteString segmentedByteString0, int v) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        b.checkOffsetAndCount(segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length - 1], v, 1L);
        int v1 = d.segment(segmentedByteString0, v);
        return v1 == 0 ? segmentedByteString0.getSegments$okio()[0][v + segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length]] : segmentedByteString0.getSegments$okio()[v1][v - segmentedByteString0.getDirectory$okio()[v1 - 1] + segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length + v1]];
    }

    public static final boolean commonRangeEquals(SegmentedByteString segmentedByteString0, int v, ByteString byteString0, int v1, int v2) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        A.checkNotNullParameter(byteString0, "other");
        if(v >= 0 && v <= segmentedByteString0.size() - v2) {
            int v3 = v2 + v;
            for(int v4 = d.segment(segmentedByteString0, v); v < v3; ++v4) {
                int v5 = v4 == 0 ? 0 : segmentedByteString0.getDirectory$okio()[v4 - 1];
                int v6 = Math.min(v3, segmentedByteString0.getDirectory$okio()[v4]) - v;
                if(!byteString0.rangeEquals(v1, segmentedByteString0.getSegments$okio()[v4], v - v5 + segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length + v4], v6)) {
                    return false;
                }
                v1 += v6;
                v += v6;
            }
            return true;
        }
        return false;
    }

    public static final boolean commonRangeEquals(SegmentedByteString segmentedByteString0, int v, byte[] arr_b, int v1, int v2) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        A.checkNotNullParameter(arr_b, "other");
        if(v >= 0 && v <= segmentedByteString0.size() - v2 && v1 >= 0 && v1 <= arr_b.length - v2) {
            int v3 = v2 + v;
            for(int v4 = d.segment(segmentedByteString0, v); v < v3; ++v4) {
                int v5 = v4 == 0 ? 0 : segmentedByteString0.getDirectory$okio()[v4 - 1];
                int v6 = Math.min(v3, segmentedByteString0.getDirectory$okio()[v4]) - v;
                if(!b.arrayRangeEquals(segmentedByteString0.getSegments$okio()[v4], v - v5 + segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length + v4], arr_b, v1, v6)) {
                    return false;
                }
                v1 += v6;
                v += v6;
            }
            return true;
        }
        return false;
    }

    public static final ByteString commonSubstring(SegmentedByteString segmentedByteString0, int v, int v1) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        int v2 = b.resolveDefaultParameter(segmentedByteString0, v1);
        if(v < 0) {
            throw new IllegalArgumentException(("beginIndex=" + v + " < 0").toString());
        }
        if(v2 <= segmentedByteString0.size()) {
            int v3 = v2 - v;
            if(v3 < 0) {
                throw new IllegalArgumentException(("endIndex=" + v2 + " < beginIndex=" + v).toString());
            }
            if(v == 0 && v2 == segmentedByteString0.size()) {
                return segmentedByteString0;
            }
            if(v == v2) {
                return ByteString.EMPTY;
            }
            int v4 = d.segment(segmentedByteString0, v);
            int v5 = d.segment(segmentedByteString0, v2 - 1);
            byte[][] arr2_b = (byte[][])G.copyOfRange(segmentedByteString0.getSegments$okio(), v4, v5 + 1);
            int[] arr_v = new int[arr2_b.length * 2];
            int v6 = 0;
            if(v4 <= v5) {
                int v7 = v4;
                for(int v8 = 0; true; ++v8) {
                    arr_v[v8] = Math.min(segmentedByteString0.getDirectory$okio()[v7] - v, v3);
                    arr_v[v8 + arr2_b.length] = segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length + v7];
                    if(v7 == v5) {
                        break;
                    }
                    ++v7;
                }
            }
            if(v4 != 0) {
                v6 = segmentedByteString0.getDirectory$okio()[v4 - 1];
            }
            arr_v[arr2_b.length] = v - v6 + arr_v[arr2_b.length];
            return new SegmentedByteString(arr2_b, arr_v);
        }
        StringBuilder stringBuilder0 = net.daum.android.cafe.widget.errorlayout.d.f(v2, "endIndex=", " > length(");
        stringBuilder0.append(segmentedByteString0.size());
        stringBuilder0.append(')');
        throw new IllegalArgumentException(stringBuilder0.toString().toString());
    }

    public static final byte[] commonToByteArray(SegmentedByteString segmentedByteString0) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        byte[] arr_b = new byte[segmentedByteString0.size()];
        byte[][] arr2_b = segmentedByteString0.getSegments$okio();
        int v = 0;
        int v2 = 0;
        for(int v1 = 0; v < arr2_b.length; v1 = v4) {
            int v3 = segmentedByteString0.getDirectory$okio()[arr2_b.length + v];
            int v4 = segmentedByteString0.getDirectory$okio()[v];
            int v5 = v4 - v1;
            G.copyInto(segmentedByteString0.getSegments$okio()[v], arr_b, v2, v3, v3 + v5);
            v2 += v5;
            ++v;
        }
        return arr_b;
    }

    public static final void commonWrite(SegmentedByteString segmentedByteString0, l l0, int v, int v1) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        A.checkNotNullParameter(l0, "buffer");
        int v2 = v + v1;
        for(int v3 = d.segment(segmentedByteString0, v); v < v2; ++v3) {
            int v4 = v3 == 0 ? 0 : segmentedByteString0.getDirectory$okio()[v3 - 1];
            int v5 = Math.min(v2, segmentedByteString0.getDirectory$okio()[v3]) - v;
            int v6 = v - v4 + segmentedByteString0.getDirectory$okio()[segmentedByteString0.getSegments$okio().length + v3];
            c0 c00 = new c0(segmentedByteString0.getSegments$okio()[v3], v6, v6 + v5, true, false);
            c0 c01 = l0.head;
            if(c01 == null) {
                c00.prev = c00;
                c00.next = c00;
                l0.head = c00;
            }
            else {
                A.checkNotNull(c01);
                c0 c02 = c01.prev;
                A.checkNotNull(c02);
                c02.push(c00);
            }
            v += v5;
        }
        l0.setSize$okio(l0.size() + ((long)v1));
    }

    public static final void forEachSegment(SegmentedByteString segmentedByteString0, q q0) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        A.checkNotNullParameter(q0, "action");
        byte[][] arr2_b = segmentedByteString0.getSegments$okio();
        int v = 0;
        for(int v1 = 0; v < arr2_b.length; v1 = v3) {
            int v2 = segmentedByteString0.getDirectory$okio()[arr2_b.length + v];
            int v3 = segmentedByteString0.getDirectory$okio()[v];
            q0.invoke(segmentedByteString0.getSegments$okio()[v], v2, ((int)(v3 - v1)));
            ++v;
        }
    }

    public static final int segment(SegmentedByteString segmentedByteString0, int v) {
        A.checkNotNullParameter(segmentedByteString0, "<this>");
        int v1 = d.binarySearch(segmentedByteString0.getDirectory$okio(), v + 1, 0, segmentedByteString0.getSegments$okio().length);
        return v1 >= 0 ? v1 : ~v1;
    }
}

