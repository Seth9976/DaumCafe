package com.google.common.math;

import com.bumptech.glide.h;
import com.google.common.base.j0;
import com.google.common.primitives.l;
import java.math.RoundingMode;

public abstract class d {
    public static final byte[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[] e;

    static {
        d.a = new byte[]{9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};
        d.b = new int[]{1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
        d.c = new int[]{3, 0x1F, 316, 0xC5A, 0x7B86, 0x4D343, 0x3040A5, 0x1E28678, 0x12D940B6, 0x7FFFFFFF};
        d.d = new int[]{1, 1, 2, 6, 24, 120, 720, 5040, 40320, 0x58980, 0x375F00, 0x2611500, 479001600};
        d.e = new int[]{0x7FFFFFFF, 0x7FFFFFFF, 0x10000, 0x929, 477, 0xC1, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};
    }

    public static int a(int v, int v1) [...] // Inlined contents

    public static int binomial(int v, int v1) {
        h.p(v, "n");
        h.p(v1, "k");
        int v2 = 0;
        j0.checkArgument(v1 <= v, "k (%s) > n (%s)", v1, v);
        if(v1 > v >> 1) {
            v1 = v - v1;
        }
        if(v1 < 17 && v <= d.e[v1]) {
            switch(v1) {
                case 0: {
                    return 1;
                }
                case 1: {
                    return v;
                }
                default: {
                    long v3;
                    for(v3 = 1L; v2 < v1; v3 = v4 / ((long)v2)) {
                        long v4 = v3 * ((long)(v - v2));
                        ++v2;
                    }
                    return (int)v3;
                }
            }
        }
        return 0x7FFFFFFF;
    }

    public static int ceilingPowerOfTwo(int v) {
        h.r(v);
        if(v > 0x40000000) {
            throw new ArithmeticException("ceilingPowerOfTwo(" + v + ") not representable as an int");
        }
        return 1 << -Integer.numberOfLeadingZeros(v - 1);
    }

    public static int checkedAdd(int v, int v1) {
        long v2 = ((long)v) + ((long)v1);
        h.n("checkedAdd", v, v1, v2 == ((long)(((int)v2))));
        return (int)v2;
    }

    public static int checkedMultiply(int v, int v1) {
        long v2 = ((long)v) * ((long)v1);
        h.n("checkedMultiply", v, v1, v2 == ((long)(((int)v2))));
        return (int)v2;
    }

    public static int checkedPow(int v, int v1) {
        h.p(v1, "exponent");
        boolean z = false;
        switch(v) {
            case -2: {
                if(v1 < 0x20) {
                    z = true;
                }
                h.n("checkedPow", -2, v1, z);
                return (v1 & 1) == 0 ? 1 << v1 : -1 << v1;
            }
            case -1: {
                return (v1 & 1) == 0 ? 1 : -1;
            }
            case 0: {
                return v1 == 0 ? 1 : 0;
            }
            case 1: {
                return 1;
            }
            default: {
                if(v != 2) {
                    int v2 = 1;
                    while(true) {
                        switch(v1) {
                            case 0: {
                                return v2;
                            }
                            case 1: {
                                return d.checkedMultiply(v2, v);
                            label_9:
                                if((v1 & 1) != 0) {
                                    v2 = d.checkedMultiply(v2, v);
                                }
                                v1 >>= 1;
                                if(v1 > 0) {
                                    break;
                                }
                                continue;
                            }
                            default: {
                                goto label_9;
                            }
                        }
                        h.n("checkedPow", v, v1, ((boolean)((0xFFFF4AFC > v ? 0 : 1) & (v > 0xB504 ? 0 : 1))));
                        v *= v;
                    }
                }
                if(v1 < 0x1F) {
                    z = true;
                }
                h.n("checkedPow", 2, v1, z);
                return 1 << v1;
            }
        }
    }

    public static int checkedSubtract(int v, int v1) {
        long v2 = ((long)v) - ((long)v1);
        h.n("checkedSubtract", v, v1, v2 == ((long)(((int)v2))));
        return (int)v2;
    }

    public static int divide(int v, int v1, RoundingMode roundingMode0) {
        int v5;
        j0.checkNotNull(roundingMode0);
        if(v1 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int v2 = v / v1;
        int v3 = v - v1 * v2;
        if(v3 == 0) {
            return v2;
        }
        boolean z = true;
        int v4 = (v ^ v1) >> 0x1F | 1;
        switch(c.a[roundingMode0.ordinal()]) {
            case 1: {
                h.t(false);
                return v2;
            }
            case 2: {
                return v2;
            }
            case 3: {
                return v4 >= 0 ? v2 : v2 + v4;
            }
            case 4: {
                break;
            }
            case 5: {
                return v4 <= 0 ? v2 : v2 + v4;
            }
            case 6: 
            case 7: 
            case 8: {
                v5 = Math.abs(v3) * 2 - Math.abs(v1);
                if(v5 == 0) {
                    if(roundingMode0 != RoundingMode.HALF_UP) {
                        boolean z1 = roundingMode0 == RoundingMode.HALF_EVEN;
                        if((v2 & 1) == 0) {
                            z = false;
                        }
                        return (z1 & z) == 0 ? v2 : v2 + v4;
                    }
                    break;
                }
                return v5 <= 0 ? v2 : v2 + v4;
            }
            default: {
                throw new AssertionError();
            }
        }
        return v2 + v4;
    }

    public static int factorial(int v) {
        h.p(v, "n");
        return v >= 13 ? 0x7FFFFFFF : d.d[v];
    }

    public static int floorPowerOfTwo(int v) {
        h.r(v);
        return Integer.highestOneBit(v);
    }

    public static int gcd(int v, int v1) {
        h.p(v, "a");
        h.p(v1, "b");
        if(v == 0) {
            return v1;
        }
        if(v1 == 0) {
            return v;
        }
        int v2 = Integer.numberOfTrailingZeros(v);
        int v3 = v >> v2;
        int v4 = Integer.numberOfTrailingZeros(v1);
        int v5 = v1 >> v4;
        while(v3 != v5) {
            int v6 = v3 - v5;
            int v7 = v6 >> 0x1F & v6;
            int v8 = v6 - v7 * 2;
            v5 += v7;
            v3 = v8 >> Integer.numberOfTrailingZeros(v8);
        }
        return v3 << Math.min(v2, v4);
    }

    public static boolean isPowerOfTwo(int v) {
        return (v <= 0 ? 0 : 1) & ((v & v - 1) == 0 ? 1 : 0);
    }

    public static boolean isPrime(int v) {
        return k.isPrime(v);
    }

    public static int log10(int v, RoundingMode roundingMode0) {
        h.r(v);
        int v1 = d.a[Integer.numberOfLeadingZeros(v)];
        int v2 = v1 - d.a(v, d.b[v1]);
        int v3 = d.b[v2];
        switch(c.a[roundingMode0.ordinal()]) {
            case 1: {
                h.t(v == v3);
                break;
            }
            case 2: 
            case 3: {
                break;
            }
            case 4: 
            case 5: {
                return (v3 - v >>> 0x1F) + v2;
            }
            case 6: 
            case 7: 
            case 8: {
                return d.a(d.c[v2], v) + v2;
            }
            default: {
                throw new AssertionError();
            }
        }
        return v2;
    }

    public static int log2(int v, RoundingMode roundingMode0) {
        h.r(v);
        switch(c.a[roundingMode0.ordinal()]) {
            case 1: {
                h.t(d.isPowerOfTwo(v));
                break;
            }
            case 2: 
            case 3: {
                break;
            }
            case 4: 
            case 5: {
                return 0x20 - Integer.numberOfLeadingZeros(v - 1);
            }
            case 6: 
            case 7: 
            case 8: {
                int v1 = Integer.numberOfLeadingZeros(v);
                return ((0xB504F333 >>> v1) - v >>> 0x1F) + (0x1F - v1);
            }
            default: {
                throw new AssertionError();
            }
        }
        return 0x1F - Integer.numberOfLeadingZeros(v);
    }

    public static int mean(int v, int v1) {
        return (v & v1) + ((v ^ v1) >> 1);
    }

    public static int mod(int v, int v1) {
        if(v1 <= 0) {
            throw new ArithmeticException("Modulus " + v1 + " must be > 0");
        }
        int v2 = v % v1;
        return v2 >= 0 ? v2 : v2 + v1;
    }

    public static int pow(int v, int v1) {
        h.p(v1, "exponent");
        if(v != -2) {
            switch(v) {
                case -1: {
                    return (v1 & 1) == 0 ? 1 : -1;
                }
                case 0: {
                    return v1 == 0 ? 1 : 0;
                }
                case 1: {
                    return 1;
                }
                default: {
                    if(v != 2) {
                        int v2 = 1;
                        while(true) {
                            switch(v1) {
                                case 0: {
                                    return v2;
                                }
                                case 1: {
                                    return v * v2;
                                }
                            }
                            v2 *= ((v1 & 1) == 0 ? 1 : v);
                            v *= v;
                            v1 >>= 1;
                        }
                    }
                    return v1 >= 0x20 ? 0 : 1 << v1;
                }
            }
        }
        if(v1 < 0x20) {
            return (v1 & 1) == 0 ? 1 << v1 : -(1 << v1);
        }
        return 0;
    }

    public static int saturatedAdd(int v, int v1) {
        return l.saturatedCast(((long)v) + ((long)v1));
    }

    public static int saturatedMultiply(int v, int v1) {
        return l.saturatedCast(((long)v) * ((long)v1));
    }

    public static int saturatedPow(int v, int v1) {
        h.p(v1, "exponent");
        switch(v) {
            case -2: {
                if(v1 >= 0x20) {
                    return (v1 & 1) + 0x7FFFFFFF;
                }
                return (v1 & 1) == 0 ? 1 << v1 : -1 << v1;
            }
            case -1: {
                return (v1 & 1) == 0 ? 1 : -1;
            }
            case 0: {
                return v1 == 0 ? 1 : 0;
            }
            case 1: {
                return 1;
            }
            default: {
                if(v != 2) {
                    int v2 = (v >>> 0x1F & (v1 & 1)) + 0x7FFFFFFF;
                    int v3 = 1;
                    while(true) {
                        switch(v1) {
                            case 0: {
                                return v3;
                            }
                            case 1: {
                                return d.saturatedMultiply(v3, v);
                            label_9:
                                if((v1 & 1) != 0) {
                                    v3 = d.saturatedMultiply(v3, v);
                                }
                                v1 >>= 1;
                                if(v1 <= 0) {
                                    continue;
                                }
                                if(((0xFFFF4AFC <= v ? 0 : 1) | (v <= 0xB504 ? 0 : 1)) != 0) {
                                    return v2;
                                }
                                break;
                            }
                            default: {
                                goto label_9;
                            }
                        }
                        v *= v;
                    }
                }
                return v1 < 0x1F ? 1 << v1 : 0x7FFFFFFF;
            }
        }
    }

    public static int saturatedSubtract(int v, int v1) {
        return l.saturatedCast(((long)v) - ((long)v1));
    }

    public static int sqrt(int v, RoundingMode roundingMode0) {
        h.p(v, "x");
        int v1 = (int)Math.sqrt(v);
        switch(c.a[roundingMode0.ordinal()]) {
            case 1: {
                h.t(v1 * v1 == v);
                break;
            }
            case 2: 
            case 3: {
                break;
            }
            case 4: 
            case 5: {
                return (v1 * v1 - v >>> 0x1F) + v1;
            }
            case 6: 
            case 7: 
            case 8: {
                return (v1 * v1 + v1 - v >>> 0x1F) + v1;
            }
            default: {
                throw new AssertionError();
            }
        }
        return v1;
    }
}

