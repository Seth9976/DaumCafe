package com.google.common.hash;

import com.google.common.primitives.n;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class BloomFilterStrategies extends Enum implements Strategy {
    private static final BloomFilterStrategies[] $VALUES;
    public static final enum BloomFilterStrategies MURMUR128_MITZ_32;
    public static final enum BloomFilterStrategies MURMUR128_MITZ_64;

    private static BloomFilterStrategies[] $values() [...] // Inlined contents

    static {
        BloomFilterStrategies.MURMUR128_MITZ_32 = new BloomFilterStrategies("MURMUR128_MITZ_32", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.hash.BloomFilter$Strategy
            public boolean mightContain(Object object0, Funnel funnel0, int v, k k0) {
                long v1 = k0.a();
                long v2 = D.murmur3_128().hashObject(object0, funnel0).asLong();
                for(int v3 = 1; v3 <= v; ++v3) {
                    int v4 = v3 * ((int)(v2 >>> 0x20)) + ((int)v2);
                    if(!k0.b(((long)(v4 >= 0 ? v3 * ((int)(v2 >>> 0x20)) + ((int)v2) : ~v4)) % v1)) {
                        return false;
                    }
                }
                return true;
            }

            @Override  // com.google.common.hash.BloomFilter$Strategy
            public boolean put(Object object0, Funnel funnel0, int v, k k0) {
                long v1 = k0.a();
                long v2 = D.murmur3_128().hashObject(object0, funnel0).asLong();
                boolean z = false;
                for(int v3 = 1; v3 <= v; ++v3) {
                    int v4 = v3 * ((int)(v2 >>> 0x20)) + ((int)v2);
                    z |= k0.d(((long)(v4 >= 0 ? v3 * ((int)(v2 >>> 0x20)) + ((int)v2) : ~v4)) % v1);
                }
                return z;
            }
        };
        BloomFilterStrategies.MURMUR128_MITZ_64 = new BloomFilterStrategies("MURMUR128_MITZ_64", 1) {
            {
                super(s, v, null);
            }

            private long lowerEight(byte[] arr_b) {
                return n.fromBytes(arr_b[7], arr_b[6], arr_b[5], arr_b[4], arr_b[3], arr_b[2], arr_b[1], arr_b[0]);
            }

            @Override  // com.google.common.hash.BloomFilter$Strategy
            public boolean mightContain(Object object0, Funnel funnel0, int v, k k0) {
                long v1 = k0.a();
                byte[] arr_b = D.murmur3_128().hashObject(object0, funnel0).getBytesInternal();
                long v2 = this.lowerEight(arr_b);
                long v3 = this.upperEight(arr_b);
                for(int v4 = 0; v4 < v; ++v4) {
                    if(!k0.b((0x7FFFFFFFFFFFFFFFL & v2) % v1)) {
                        return false;
                    }
                    v2 += v3;
                }
                return true;
            }

            @Override  // com.google.common.hash.BloomFilter$Strategy
            public boolean put(Object object0, Funnel funnel0, int v, k k0) {
                long v1 = k0.a();
                byte[] arr_b = D.murmur3_128().hashObject(object0, funnel0).getBytesInternal();
                long v2 = this.lowerEight(arr_b);
                long v3 = this.upperEight(arr_b);
                boolean z = false;
                for(int v4 = 0; v4 < v; ++v4) {
                    z |= k0.d((0x7FFFFFFFFFFFFFFFL & v2) % v1);
                    v2 += v3;
                }
                return z;
            }

            private long upperEight(byte[] arr_b) {
                return n.fromBytes(arr_b[15], arr_b[14], arr_b[13], arr_b[12], arr_b[11], arr_b[10], arr_b[9], arr_b[8]);
            }
        };
        BloomFilterStrategies.$VALUES = new BloomFilterStrategies[]{BloomFilterStrategies.MURMUR128_MITZ_32, BloomFilterStrategies.MURMUR128_MITZ_64};
    }

    private BloomFilterStrategies(String s, int v) {
        super(s, v);
    }

    public BloomFilterStrategies(String s, int v, com.google.common.hash.BloomFilterStrategies.1 bloomFilterStrategies$10) {
        this(s, v);
    }

    public static BloomFilterStrategies valueOf(String s) {
        return (BloomFilterStrategies)Enum.valueOf(BloomFilterStrategies.class, s);
    }

    public static BloomFilterStrategies[] values() {
        return (BloomFilterStrategies[])BloomFilterStrategies.$VALUES.clone();
    }
}

