package t3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import j4.D;
import j4.E;
import java.nio.ByteBuffer;

public abstract class d {
    public static final int AC40_SYNCWORD = 0xAC40;
    public static final int AC41_SYNCWORD = 44097;
    public static final int HEADER_SIZE_FOR_PARSER = 16;
    public static final int SAMPLE_HEADER_SIZE = 7;
    public static final int[] a;

    static {
        d.a = new int[]{2002, 2000, 0x780, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 0x800};
    }

    public static void getAc4SampleHeader(int v, E e0) {
        e0.reset(7);
        byte[] arr_b = e0.data;
        arr_b[0] = -84;
        arr_b[1] = 0x40;
        arr_b[2] = -1;
        arr_b[3] = -1;
        arr_b[4] = (byte)(v >> 16 & 0xFF);
        arr_b[5] = (byte)(v >> 8 & 0xFF);
        arr_b[6] = (byte)(v & 0xFF);
    }

    public static Format parseAc4AnnexEFormat(E e0, String s, String s1, DrmInitData drmInitData0) {
        e0.skipBytes(1);
        return (e0.readUnsignedByte() & 0x20) >> 5 == 1 ? Format.createAudioSampleFormat(s, "audio/ac4", null, -1, -1, 2, 48000, null, drmInitData0, 0, s1) : Format.createAudioSampleFormat(s, "audio/ac4", null, -1, -1, 2, 44100, null, drmInitData0, 0, s1);
    }

    public static int parseAc4SyncframeAudioSampleCount(ByteBuffer byteBuffer0) {
        byte[] arr_b = new byte[16];
        byteBuffer0.get(arr_b);
        byteBuffer0.position(byteBuffer0.position());
        return d.parseAc4SyncframeInfo(new D(arr_b)).sampleCount;
    }

    public static c parseAc4SyncframeInfo(D d0) {
        int v6;
        int v2;
        int v = d0.readBits(16);
        int v1 = d0.readBits(16);
        if(v1 == 0xFFFF) {
            v1 = d0.readBits(24);
            v2 = 7;
        }
        else {
            v2 = 4;
        }
        int v3 = v == 44097 ? v1 + v2 + 2 : v1 + v2;
        int v4 = d0.readBits(2);
        if(v4 == 3) {
            for(int v5 = 0; true; v5 = v6 + 1 << 2) {
                v6 = d0.readBits(2) + v5;
                if(!d0.readBit()) {
                    break;
                }
            }
            v4 = v6 + 3;
        }
        int v7 = d0.readBits(10);
        if(d0.readBit() && d0.readBits(3) > 0) {
            d0.skipBits(2);
        }
        int v8 = d0.readBit() ? 48000 : 44100;
        int v9 = d0.readBits(4);
        int[] arr_v = d.a;
        if(v8 == 44100 && v9 == 13) {
            return new c(v4, v8, v3, arr_v[13]);
        }
        if(v8 == 48000 && v9 < 14) {
            int v10 = arr_v[v9];
            if(v7 % 5 != 1) {
                switch(v7 % 5) {
                    case 2: {
                        return v9 != 8 && v9 != 11 ? new c(v4, v8, v3, v10) : new c(v4, v8, v3, v10 + 1);
                    }
                    case 3: {
                        break;
                    }
                    case 4: {
                        return v9 != 3 && v9 != 8 && v9 != 11 ? new c(v4, v8, v3, v10) : new c(v4, v8, v3, v10 + 1);
                    }
                    default: {
                        return new c(v4, v8, v3, v10);
                    }
                }
            }
            return v9 == 3 || v9 == 8 ? new c(v4, v8, v3, v10 + 1) : new c(v4, v8, v3, v10);
        }
        return new c(v4, v8, v3, 0);
    }

    public static int parseAc4SyncframeSize(byte[] arr_b, int v) {
        int v1 = 7;
        if(arr_b.length < 7) {
            return -1;
        }
        int v2 = (arr_b[2] & 0xFF) << 8 | arr_b[3] & 0xFF;
        if(v2 == 0xFFFF) {
            v2 = (arr_b[4] & 0xFF) << 16 | (arr_b[5] & 0xFF) << 8 | arr_b[6] & 0xFF;
        }
        else {
            v1 = 4;
        }
        if(v == 44097) {
            v1 += 2;
        }
        return v2 + v1;
    }
}

