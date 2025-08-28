package j4;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;

public abstract class e {
    public static final byte[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        e.a = new byte[]{0, 0, 0, 1};
        e.b = new int[]{96000, 88200, 0xFA00, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
        e.c = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
    }

    public static int a(D d0) {
        int v = d0.readBits(4);
        if(v == 15) {
            return d0.readBits(24);
        }
        a.checkArgument(v < 13);
        return e.b[v];
    }

    public static byte[] buildAacAudioSpecificConfig(int v, int v1, int v2) {
        return new byte[]{((byte)(v << 3 & 0xF8 | v1 >> 1 & 7)), ((byte)(v1 << 7 & 0x80 | v2 << 3 & 120))};
    }

    public static byte[] buildAacLcAudioSpecificConfig(int v, int v1) {
        int v3 = -1;
        for(int v4 = 0; v4 < 13; ++v4) {
            if(v == e.b[v4]) {
                v3 = v4;
            }
        }
        int v5 = -1;
        for(int v2 = 0; v2 < 16; ++v2) {
            if(v1 == e.c[v2]) {
                v5 = v2;
            }
        }
        if(v == -1 || v5 == -1) {
            throw new IllegalArgumentException("Invalid sample rate or number of channels: " + v + ", " + v1);
        }
        return e.buildAacAudioSpecificConfig(2, v3, v5);
    }

    public static String buildAvcCodecString(int v, int v1, int v2) {
        return String.format("avc1.%02X%02X%02X", v, v1, v2);
    }

    public static byte[] buildNalUnit(byte[] arr_b, int v, int v1) {
        byte[] arr_b1 = new byte[v1 + 4];
        System.arraycopy(e.a, 0, arr_b1, 0, 4);
        System.arraycopy(arr_b, v, arr_b1, 4, v1);
        return arr_b1;
    }

    public static Pair parseAacAudioSpecificConfig(D d0, boolean z) {
        int v = d0.readBits(5);
        if(v == 0x1F) {
            v = d0.readBits(6) + 0x20;
        }
        int v1 = e.a(d0);
        int v2 = d0.readBits(4);
        if(v == 5 || v == 29) {
            v1 = e.a(d0);
            int v3 = d0.readBits(5);
            if(v3 == 0x1F) {
                v3 = d0.readBits(6) + 0x20;
            }
            v = v3;
            if(v == 22) {
                v2 = d0.readBits(4);
            }
        }
        boolean z1 = true;
        if(z) {
            if(v != 1 && v != 2 && v != 3 && v != 4 && v != 6 && (v != 7 && v != 17) && (v != 19 && v != 20 && v != 21 && v != 22 && v != 23)) {
                throw new ParserException("Unsupported audio object type: " + v);
            }
            d0.skipBits(1);
            if(d0.readBit()) {
                d0.skipBits(14);
            }
            boolean z2 = d0.readBit();
            if(v2 == 0) {
                throw new UnsupportedOperationException();
            }
            if(v == 6 || v == 20) {
                d0.skipBits(3);
            }
            if(z2) {
                if(v == 22) {
                    d0.skipBits(16);
                }
                if(v == 17 || (v == 19 || v == 20) || v == 23) {
                    d0.skipBits(3);
                }
                d0.skipBits(1);
            }
            switch(v) {
                case 17: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: {
                    int v4 = d0.readBits(2);
                    if(v4 == 2 || v4 == 3) {
                        throw new ParserException("Unsupported epConfig: " + v4);
                    }
                }
            }
        }
        int v5 = e.c[v2];
        if(v5 == -1) {
            z1 = false;
        }
        a.checkArgument(z1);
        return Pair.create(v1, v5);
    }

    public static Pair parseAacAudioSpecificConfig(byte[] arr_b) {
        return e.parseAacAudioSpecificConfig(new D(arr_b), false);
    }

    public static Pair parseAlacAudioSpecificConfig(byte[] arr_b) {
        E e0 = new E(arr_b);
        e0.setPosition(9);
        int v = e0.readUnsignedByte();
        e0.setPosition(20);
        return Pair.create(e0.readUnsignedIntToInt(), v);
    }

    public static byte[][] splitNalUnits(byte[] arr_b) {
        if(arr_b.length > 4) {
            int v = 0;
            while(true) {
                byte[] arr_b1 = e.a;
                if(v < 4) {
                    if(arr_b[v] != arr_b1[v]) {
                        break;
                    }
                    ++v;
                    continue;
                }
                ArrayList arrayList0 = new ArrayList();
                int v1 = 0;
                do {
                    arrayList0.add(v1);
                    v1 += 4;
                    int v2 = arr_b.length - 4;
                    while(true) {
                        if(v1 > v2) {
                            v1 = -1;
                            break;
                        }
                        if(arr_b.length - v1 > 4) {
                            int v3 = 0;
                            while(v3 < 4) {
                                if(arr_b[v1 + v3] != arr_b1[v3]) {
                                    goto label_20;
                                }
                                ++v3;
                            }
                            break;
                        }
                    label_20:
                        ++v1;
                    }
                }
                while(v1 != -1);
                byte[][] arr2_b = new byte[arrayList0.size()][];
                for(int v4 = 0; v4 < arrayList0.size(); ++v4) {
                    int v5 = (int)(((Integer)arrayList0.get(v4)));
                    int v6 = (v4 >= arrayList0.size() - 1 ? arr_b.length : ((int)(((Integer)arrayList0.get(v4 + 1))))) - v5;
                    byte[] arr_b2 = new byte[v6];
                    System.arraycopy(arr_b, v5, arr_b2, 0, v6);
                    arr2_b[v4] = arr_b2;
                }
                return arr2_b;
            }
        }
        return null;
    }
}

