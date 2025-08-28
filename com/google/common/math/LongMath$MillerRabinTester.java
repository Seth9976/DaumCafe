package com.google.common.math;

import com.google.common.primitives.x;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class LongMath.MillerRabinTester extends Enum {
    private static final LongMath.MillerRabinTester[] $VALUES;
    public static final enum LongMath.MillerRabinTester LARGE;
    public static final enum LongMath.MillerRabinTester SMALL;

    private static LongMath.MillerRabinTester[] $values() [...] // Inlined contents

    static {
        LongMath.MillerRabinTester.SMALL = new LongMath.MillerRabinTester("SMALL", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.math.LongMath$MillerRabinTester
            public long mulMod(long v, long v1, long v2) {
                return v * v1 % v2;
            }

            @Override  // com.google.common.math.LongMath$MillerRabinTester
            public long squareMod(long v, long v1) {
                return v * v % v1;
            }
        };
        LongMath.MillerRabinTester.LARGE = new LongMath.MillerRabinTester("LARGE", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.math.LongMath$MillerRabinTester
            public long mulMod(long v, long v1, long v2) {
                long v3 = (v >>> 0x20) * (v1 & 0xFFFFFFFFL) + this.times2ToThe32Mod((v >>> 0x20) * (v1 >>> 0x20), v2);
                if(v3 < 0L) {
                    v3 = x.remainder(v3, v2);
                }
                return this.plusMod(this.times2ToThe32Mod((v1 >>> 0x20) * (v & 0xFFFFFFFFL) + v3, v2), x.remainder((v & 0xFFFFFFFFL) * (v1 & 0xFFFFFFFFL), v2), v2);
            }

            private long plusMod(long v, long v1, long v2) {
                long v3 = v + v1;
                return Long.compare(v, v2 - v1) < 0 ? v3 : v3 - v2;
            }

            @Override  // com.google.common.math.LongMath$MillerRabinTester
            public long squareMod(long v, long v1) {
                long v2 = (v >>> 0x20) * (v & 0xFFFFFFFFL) * 2L;
                return this.plusMod(this.times2ToThe32Mod(this.times2ToThe32Mod((v >>> 0x20) * (v >>> 0x20), v1) + (v2 >= 0L ? (v >>> 0x20) * (v & 0xFFFFFFFFL) * 2L : x.remainder(v2, v1)), v1), x.remainder((v & 0xFFFFFFFFL) * (v & 0xFFFFFFFFL), v1), v1);
            }

            private long times2ToThe32Mod(long v, long v1) {
                int v2 = 0x20;
                do {
                    int v3 = Math.min(v2, Long.numberOfLeadingZeros(v));
                    v = x.remainder(v << v3, v1);
                    v2 -= v3;
                }
                while(v2 > 0);
                return v;
            }
        };
        LongMath.MillerRabinTester.$VALUES = new LongMath.MillerRabinTester[]{LongMath.MillerRabinTester.SMALL, LongMath.MillerRabinTester.LARGE};
    }

    private LongMath.MillerRabinTester(String s, int v) {
        super(s, v);
    }

    public LongMath.MillerRabinTester(String s, int v, j j0) {
        this(s, v);
    }

    public abstract long mulMod(long arg1, long arg2, long arg3);

    private long powMod(long v, long v1, long v2) {
        long v3 = 1L;
        while(v1 != 0L) {
            if((v1 & 1L) != 0L) {
                v3 = this.mulMod(v3, v, v2);
            }
            v = this.squareMod(v, v2);
            v1 >>= 1;
        }
        return v3;
    }

    public abstract long squareMod(long arg1, long arg2);

    public static boolean test(long v, long v1) {
        return v1 > 3037000499L ? LongMath.MillerRabinTester.LARGE.testWitness(v, v1) : LongMath.MillerRabinTester.SMALL.testWitness(v, v1);
    }

    private boolean testWitness(long v, long v1) {
        int v2 = Long.numberOfTrailingZeros(v1 - 1L);
        long v3 = v % v1;
        if(Long.compare(v3, 0L) == 0) {
            return true;
        }
        long v4 = this.powMod(v3, v1 - 1L >> v2, v1);
        if(v4 == 1L) {
            return true;
        }
        int v5 = 0;
        while(v4 != v1 - 1L) {
            ++v5;
            if(v5 == v2) {
                return false;
            }
            v4 = this.squareMod(v4, v1);
        }
        return true;
    }

    public static LongMath.MillerRabinTester valueOf(String s) {
        return (LongMath.MillerRabinTester)Enum.valueOf(LongMath.MillerRabinTester.class, s);
    }

    public static LongMath.MillerRabinTester[] values() {
        return (LongMath.MillerRabinTester[])LongMath.MillerRabinTester.$VALUES.clone();
    }
}

