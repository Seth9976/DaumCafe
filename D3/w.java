package D3;

import j4.E;
import x3.j;
import x3.n;

public abstract class w {
    public static final int[] a;

    static {
        w.a = new int[]{0x69736F6D, 0x69736F32, 0x69736F33, 0x69736F34, 0x69736F35, 0x69736F36, 0x61766331, 1752589105, 0x68657631, 0x61763031, 0x6D703431, 0x6D703432, 862401121, 862401122, 0x33677236, 0x33677336, 0x33676536, 0x33676736, 0x4D345620, 0x4D344120, 0x66347620, 1801741417, 1295275600, 0x71742020, 1297305174, 0x64627931, 0x69736D6C, 0x70696666};
    }

    public static boolean a(n n0, boolean z) {
        int v6;
        long v = ((j)n0).getLength();
        int v1 = Long.compare(v, -1L);
        int v2 = (int)(v1 == 0 || v > 0x1000L ? 0x1000L : v);
        E e0 = new E(0x40);
        int v3 = 0;
        boolean z1 = false;
        while(v3 < v2) {
            e0.reset(8);
            if(!((j)n0).peekFully(e0.data, 0, 8, true)) {
                break;
            }
            long v4 = e0.readUnsignedInt();
            int v5 = e0.readInt();
            if(v4 == 1L) {
                ((j)n0).peekFully(e0.data, 8, 8);
                e0.setLimit(16);
                v6 = 16;
                v4 = e0.readLong();
            }
            else {
                if(v4 == 0L) {
                    long v7 = ((j)n0).getLength();
                    if(v7 != -1L) {
                        v4 = v7 - ((j)n0).getPeekPosition() + 8L;
                    }
                }
                v6 = 8;
            }
            if(v4 < ((long)v6)) {
                return false;
            }
            v3 += v6;
            if(v5 == 0x6D6F6F76) {
                int v8 = v2 + ((int)v4);
                v2 = v1 != 0 && ((long)v8) > v ? ((int)v) : v8;
            }
            else {
                if(v5 == 0x6D6F6F66 || v5 == 0x6D766578) {
                    return z1 && z;
                }
                if(((long)v3) + v4 - ((long)v6) >= ((long)v2)) {
                    break;
                }
                int v9 = (int)(v4 - ((long)v6));
                v3 += v9;
                if(v5 == 0x66747970) {
                    if(v9 < 8) {
                        return false;
                    }
                    e0.reset(v9);
                    ((j)n0).peekFully(e0.data, 0, v9);
                    int v10 = v9 / 4;
                    int v11 = 0;
                    while(v11 < v10) {
                        if(v11 == 1) {
                            e0.skipBytes(4);
                            v11 = 2;
                        }
                        else {
                            int v12 = e0.readInt();
                            if(v12 >>> 8 == 0x336770) {
                            label_59:
                                z1 = true;
                                if(true) {
                                    break;
                                }
                            }
                            else {
                                int[] arr_v = w.a;
                                int v13 = 0;
                                while(v13 < 28) {
                                    if(arr_v[v13] == v12) {
                                        goto label_59;
                                    }
                                    ++v13;
                                }
                                ++v11;
                            }
                        }
                    }
                    if(z1) {
                        continue;
                    }
                    return false;
                }
                if(v9 != 0) {
                    ((j)n0).advancePeekPosition(v9);
                }
            }
        }
        return z1 && !z;
    }

    public static boolean sniffFragmented(n n0) {
        return w.a(n0, true);
    }

    public static boolean sniffUnfragmented(n n0) {
        return w.a(n0, false);
    }
}

