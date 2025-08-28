package androidx.collection;

import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;

public abstract class x0 {
    public static final long AllEmpty = 0x8080808080808080L;
    public static final long BitmaskLsb = 0x101010101010101L;
    public static final long BitmaskMsb = 0x8080808080808080L;
    public static final int ClonedMetadataCount = 7;
    public static final int DefaultScatterCapacity = 6;
    public static final long Deleted = 0xFEL;
    public static final long Empty = 0x80L;
    public static final long[] EmptyGroup = null;
    public static final int GroupWidth = 8;
    public static final int MurmurHashC1 = 0xCC9E2D51;
    public static final long Sentinel = 0xFFL;
    public static final l0 a;

    static {
        x0.EmptyGroup = new long[]{0x80808080808080FFL, -1L};
        x0.a = new l0(0);
    }

    public static final void convertMetadataForCleanup(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "metadata");
        for(int v1 = 0; v1 < v + 7 >> 3; ++v1) {
            long v2 = arr_v[v1] & 0x8080808080808080L;
            arr_v[v1] = 0xFEFEFEFEFEFEFEFEL & ~v2 + (v2 >>> 7);
        }
        int v3 = b0.getLastIndex(arr_v);
        arr_v[v3 - 1] |= 0xFF00000000000000L;
        arr_v[v3] = arr_v[0];
    }

    public static final w0 emptyScatterMap() {
        A.checkNotNull(x0.a, "null cannot be cast to non-null type androidx.collection.ScatterMap<K of androidx.collection.ScatterMapKt.emptyScatterMap, V of androidx.collection.ScatterMapKt.emptyScatterMap>");
        return x0.a;
    }

    public static final int findEmptySlot(long[] arr_v, int v, int v1) {
        A.checkNotNullParameter(arr_v, "metadata");
        while(v < v1) {
            if((arr_v[v >> 3] >> ((v & 7) << 3) & 0xFFL) == 0x80L) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static final int get(long v) {
        return Long.numberOfTrailingZeros(v) >> 3;
    }

    public static void getBitmaskLsb$annotations() {
    }

    public static void getBitmaskMsb$annotations() {
    }

    public static void getSentinel$annotations() {
    }

    public static final long group(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "metadata");
        int v1 = (v & 7) << 3;
        return -((long)v1) >> 0x3F & arr_v[(v >> 3) + 1] << 0x40 - v1 | arr_v[v >> 3] >>> v1;
    }

    public static final int h1(int v) {
        return v >>> 7;
    }

    public static final int h2(int v) {
        return v & 0x7F;
    }

    public static final boolean hasNext(long v) {
        return v != 0L;
    }

    public static final int hash(Object object0) {
        if(object0 != null) {
            int v = object0.hashCode();
            return v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        }
        return 0;
    }

    public static final boolean isDeleted(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "metadata");
        return (arr_v[v >> 3] >> ((v & 7) << 3) & 0xFFL) == 0xFEL;
    }

    public static final boolean isEmpty(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "metadata");
        return (arr_v[v >> 3] >> ((v & 7) << 3) & 0xFFL) == 0x80L;
    }

    public static final boolean isFull(long v) {
        return v < 0x80L;
    }

    public static final boolean isFull(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "metadata");
        return (arr_v[v >> 3] >> ((v & 7) << 3) & 0xFFL) < 0x80L;
    }

    public static final int loadedCapacity(int v) {
        return v == 7 ? 6 : v - v / 8;
    }

    public static final int lowestBitSet(long v) {
        return Long.numberOfTrailingZeros(v) >> 3;
    }

    public static final long maskEmpty(long v) {
        return v & ~v << 6 & 0x8080808080808080L;
    }

    public static final long maskEmptyOrDeleted(long v) {
        return v & ~v << 7 & 0x8080808080808080L;
    }

    public static final long match(long v, int v1) {
        long v2 = v ^ ((long)v1) * 0x101010101010101L;
        return ~v2 & v2 - 0x101010101010101L & 0x8080808080808080L;
    }

    public static final l0 mutableScatterMapOf() {
        return new l0(0, 1, null);
    }

    public static final l0 mutableScatterMapOf(Pair[] arr_pair) {
        A.checkNotNullParameter(arr_pair, "pairs");
        l0 l00 = new l0(arr_pair.length);
        l00.putAll(arr_pair);
        return l00;
    }

    public static final long next(long v) {
        return v & v - 1L;
    }

    public static final int nextCapacity(int v) {
        return v == 0 ? 6 : v * 2 + 1;
    }

    public static final int normalizeCapacity(int v) {
        return v <= 0 ? 0 : -1 >>> Integer.numberOfLeadingZeros(v);
    }

    public static final long readRawMetadata(long[] arr_v, int v) {
        A.checkNotNullParameter(arr_v, "data");
        return arr_v[v >> 3] >> ((v & 7) << 3) & 0xFFL;
    }

    public static final int unloadedCapacity(int v) {
        return v == 7 ? 8 : (v - 1) / 7 + v;
    }

    public static final void writeMetadata(long[] arr_v, int v, int v1, long v2) {
        A.checkNotNullParameter(arr_v, "data");
        int v3 = (v1 & 7) << 3;
        long v4 = v2 << v3 | arr_v[v1 >> 3] & ~(0xFFL << v3);
        arr_v[v1 >> 3] = v4;
        arr_v[(v1 - 7 & v) + (v & 7) >> 3] = v4;
    }

    public static final void writeRawMetadata(long[] arr_v, int v, long v1) {
        A.checkNotNullParameter(arr_v, "data");
        int v2 = (v & 7) << 3;
        arr_v[v >> 3] = v1 << v2 | arr_v[v >> 3] & ~(0xFFL << v2);
    }
}

