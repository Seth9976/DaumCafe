package t3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import j4.D;
import j4.E;
import java.nio.ByteBuffer;

public abstract class b {
    public static final int TRUEHD_RECHUNK_SAMPLE_COUNT = 16;
    public static final int TRUEHD_SYNCFRAME_PREFIX_LENGTH = 10;
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[] e;
    public static final int[] f;

    static {
        b.a = new int[]{1, 2, 3, 6};
        b.b = new int[]{48000, 44100, 32000};
        b.c = new int[]{24000, 22050, 16000};
        b.d = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
        b.e = new int[]{0x20, 40, 0x30, 56, 0x40, 80, 0x60, 0x70, 0x80, 0xA0, 0xC0, 0xE0, 0x100, 320, 0x180, 0x1C0, 0x200, 0x240, 640};
        b.f = new int[]{69, 87, 104, 0x79, 0x8B, 0xAE, 0xD0, 0xF3, 278, 348, 417, 487, 557, 696, 835, 0x3CF, 0x45A, 0x4E5, 0x571};
    }

    public static int a(int v, int v1) {
        if(v >= 0 && v < 3 && v1 >= 0 && v1 / 2 < 19) {
            int v2 = b.b[v];
            if(v2 == 44100) {
                return (v1 % 2 + b.f[v1 / 2]) * 2;
            }
            int v3 = b.e[v1 / 2];
            return v2 == 32000 ? v3 * 6 : v3 * 4;
        }
        return -1;
    }

    public static int findTrueHdSyncframeOffset(ByteBuffer byteBuffer0) {
        int v = byteBuffer0.position();
        int v1 = byteBuffer0.limit();
        for(int v2 = v; v2 <= v1 - 10; ++v2) {
            if((byteBuffer0.getInt(v2 + 4) & 0xFEFFFFFF) == 0xBA6F72F8) {
                return v2 - v;
            }
        }
        return -1;
    }

    public static Format parseAc3AnnexFFormat(E e0, String s, String s1, DrmInitData drmInitData0) {
        int v = b.b[(e0.readUnsignedByte() & 0xC0) >> 6];
        int v1 = e0.readUnsignedByte();
        int v2 = b.d[(v1 & 56) >> 3];
        if((v1 & 4) != 0) {
            ++v2;
        }
        return Format.createAudioSampleFormat(s, "audio/ac3", null, -1, -1, v2, v, null, drmInitData0, 0, s1);
    }

    public static int parseAc3SyncframeAudioSampleCount(ByteBuffer byteBuffer0) {
        int v = 3;
        if((byteBuffer0.get(byteBuffer0.position() + 5) & 0xF8) >> 3 > 10) {
            if((byteBuffer0.get(byteBuffer0.position() + 4) & 0xC0) >> 6 != 3) {
                v = (byteBuffer0.get(byteBuffer0.position() + 4) & 0x30) >> 4;
            }
            return b.a[v] * 0x100;
        }
        return 0x600;
    }

    public static a parseAc3SyncframeInfo(D d0) {
        int v5;
        int v4;
        int v3;
        int v1;
        d0.skipBits(40);
        boolean z = d0.readBits(5) > 10;
        d0.setPosition(d0.getPosition());
        int[] arr_v = b.d;
        int[] arr_v1 = b.b;
        int v = -1;
        if(z) {
            d0.skipBits(16);
            switch(d0.readBits(2)) {
                case 0: {
                    v = 0;
                    break;
                }
                case 1: {
                    v = 1;
                    break;
                }
                case 2: {
                    v = 2;
                }
            }
            d0.skipBits(3);
            v1 = (d0.readBits(11) + 1) * 2;
            int v2 = d0.readBits(2);
            if(v2 == 3) {
                v3 = b.c[d0.readBits(2)];
                v4 = 3;
                v5 = 6;
            }
            else {
                v4 = d0.readBits(2);
                int v6 = b.a[v4];
                v3 = arr_v1[v2];
                v5 = v6;
            }
            int v7 = d0.readBits(3);
            int v8 = d0.readBit();
            int v9 = arr_v[v7] + v8;
            d0.skipBits(10);
            if(d0.readBit()) {
                d0.skipBits(8);
            }
            if(v7 == 0) {
                d0.skipBits(5);
                if(d0.readBit()) {
                    d0.skipBits(8);
                }
            }
            if(v == 1 && d0.readBit()) {
                d0.skipBits(16);
            }
            if(d0.readBit()) {
                if(v7 > 2) {
                    d0.skipBits(2);
                }
                if((v7 & 1) != 0 && v7 > 2) {
                    d0.skipBits(6);
                }
                if((v7 & 4) != 0) {
                    d0.skipBits(6);
                }
                if(v8 != 0 && d0.readBit()) {
                    d0.skipBits(5);
                }
                if(v == 0) {
                    if(d0.readBit()) {
                        d0.skipBits(6);
                    }
                    if(v7 == 0 && d0.readBit()) {
                        d0.skipBits(6);
                    }
                    if(d0.readBit()) {
                        d0.skipBits(6);
                    }
                    int v10 = d0.readBits(2);
                    if(v10 == 1) {
                        d0.skipBits(5);
                    }
                    else if(v10 == 2) {
                        d0.skipBits(12);
                    }
                    else if(v10 == 3) {
                        int v11 = d0.readBits(5);
                        if(d0.readBit()) {
                            d0.skipBits(5);
                            if(d0.readBit()) {
                                d0.skipBits(4);
                            }
                            if(d0.readBit()) {
                                d0.skipBits(4);
                            }
                            if(d0.readBit()) {
                                d0.skipBits(4);
                            }
                            if(d0.readBit()) {
                                d0.skipBits(4);
                            }
                            if(d0.readBit()) {
                                d0.skipBits(4);
                            }
                            if(d0.readBit()) {
                                d0.skipBits(4);
                            }
                            if(d0.readBit()) {
                                d0.skipBits(4);
                            }
                            if(d0.readBit()) {
                                if(d0.readBit()) {
                                    d0.skipBits(4);
                                }
                                if(d0.readBit()) {
                                    d0.skipBits(4);
                                }
                            }
                        }
                        if(d0.readBit()) {
                            d0.skipBits(5);
                            if(d0.readBit()) {
                                d0.skipBits(7);
                                if(d0.readBit()) {
                                    d0.skipBits(8);
                                }
                            }
                        }
                        d0.skipBits((v11 + 2) * 8);
                        d0.byteAlign();
                    }
                    if(v7 < 2) {
                        if(d0.readBit()) {
                            d0.skipBits(14);
                        }
                        if(v7 == 0 && d0.readBit()) {
                            d0.skipBits(14);
                        }
                    }
                    if(d0.readBit()) {
                        if(v4 == 0) {
                            d0.skipBits(5);
                        }
                        else {
                            for(int v12 = 0; v12 < v5; ++v12) {
                                if(d0.readBit()) {
                                    d0.skipBits(5);
                                }
                            }
                        }
                    }
                }
            }
            if(d0.readBit()) {
                d0.skipBits(5);
                if(v7 == 2) {
                    d0.skipBits(4);
                }
                if(v7 >= 6) {
                    d0.skipBits(2);
                }
                if(d0.readBit()) {
                    d0.skipBits(8);
                }
                if(v7 == 0 && d0.readBit()) {
                    d0.skipBits(8);
                }
                if(v2 < 3) {
                    d0.skipBit();
                }
            }
            if(v == 0 && v4 != 3) {
                d0.skipBit();
            }
            if(v == 2 && (v4 == 3 || d0.readBit())) {
                d0.skipBits(6);
            }
            return !d0.readBit() || d0.readBits(6) != 1 || d0.readBits(8) != 1 ? new a("audio/eac3", v, v9, v3, v1, v5 * 0x100) : new a("audio/eac3-joc", v, v9, v3, v1, v5 * 0x100);
        }
        d0.skipBits(0x20);
        int v13 = d0.readBits(2);
        v1 = b.a(v13, d0.readBits(6));
        d0.skipBits(8);
        int v14 = d0.readBits(3);
        if((v14 & 1) != 0 && v14 != 1) {
            d0.skipBits(2);
        }
        if((v14 & 4) != 0) {
            d0.skipBits(2);
        }
        if(v14 == 2) {
            d0.skipBits(2);
        }
        v3 = v13 >= 3 ? -1 : arr_v1[v13];
        int v15 = d0.readBit();
        return new a((v13 == 3 ? null : "audio/ac3"), -1, arr_v[v14] + v15, v3, v1, 0x600);
    }

    public static int parseAc3SyncframeSize(byte[] arr_b) {
        if(arr_b.length < 6) {
            return -1;
        }
        return (arr_b[5] & 0xF8) >> 3 <= 10 ? b.a((arr_b[4] & 0xC0) >> 6, arr_b[4] & 0x3F) : ((arr_b[3] & 0xFF | (arr_b[2] & 7) << 8) + 1) * 2;
    }

    public static Format parseEAc3AnnexFFormat(E e0, String s, String s1, DrmInitData drmInitData0) {
        e0.skipBytes(2);
        int v = b.b[(e0.readUnsignedByte() & 0xC0) >> 6];
        int v1 = e0.readUnsignedByte();
        int v2 = b.d[(v1 & 14) >> 1];
        if((v1 & 1) != 0) {
            ++v2;
        }
        if((e0.readUnsignedByte() & 30) >> 1 > 0 && (2 & e0.readUnsignedByte()) != 0) {
            v2 += 2;
        }
        return e0.bytesLeft() <= 0 || (e0.readUnsignedByte() & 1) == 0 ? Format.createAudioSampleFormat(s, "audio/eac3", null, -1, -1, v2, v, null, drmInitData0, 0, s1) : Format.createAudioSampleFormat(s, "audio/eac3-joc", null, -1, -1, v2, v, null, drmInitData0, 0, s1);
    }

    public static int parseTrueHdSyncframeAudioSampleCount(ByteBuffer byteBuffer0, int v) {
        int v1 = byteBuffer0.position();
        return (byteBuffer0.get(byteBuffer0.position() + v + 7) & 0xFF) == 0xBB ? 40 << (byteBuffer0.get(v1 + v + 8) >> 4 & 7) : 40 << (byteBuffer0.get(v1 + v + 9) >> 4 & 7);
    }

    public static int parseTrueHdSyncframeAudioSampleCount(byte[] arr_b) {
        if(arr_b[4] == -8 && arr_b[5] == 0x72 && arr_b[6] == 0x6F) {
            int v = arr_b[7];
            if((v & 0xFE) == 0xBA) {
                return (v & 0xFF) == 0xBB ? 40 << (arr_b[9] >> 4 & 7) : 40 << (arr_b[8] >> 4 & 7);
            }
        }
        return 0;
    }
}

