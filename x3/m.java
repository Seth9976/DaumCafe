package X3;

import j4.E;
import j4.v;
import x3.F;

public abstract class m {
    public static final int USER_DATA_IDENTIFIER_GA94 = 1195456820;
    public static final int USER_DATA_TYPE_CODE_MPEG_CC = 3;

    public static void consume(long v, E e0, F[] arr_f) {
        int v12;
        int v2;
        while(e0.bytesLeft() > 1) {
            int v1 = 0;
            while(true) {
                if(e0.bytesLeft() == 0) {
                    v2 = -1;
                    break;
                }
                int v3 = e0.readUnsignedByte();
                v1 += v3;
                if(v3 != 0xFF) {
                    v2 = v1;
                    break;
                }
            }
            int v4 = 0;
            do {
                if(e0.bytesLeft() == 0) {
                    v4 = -1;
                    break;
                }
                int v5 = e0.readUnsignedByte();
                v4 += v5;
            }
            while(v5 == 0xFF);
            int v6 = e0.getPosition() + v4;
            if(v4 == -1 || v4 > e0.bytesLeft()) {
                v.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                v6 = e0.limit();
            }
            else if(v2 == 4 && v4 >= 8) {
                int v7 = e0.readUnsignedByte();
                int v8 = e0.readUnsignedShort();
                int v9 = v8 == 49 ? e0.readInt() : 0;
                int v10 = e0.readUnsignedByte();
                if(v8 == 0x2F) {
                    e0.skipBytes(1);
                }
                int v11 = v7 != 0xB5 || v8 != 0x2F && v8 != 49 || v10 != 3 ? 0 : 1;
                if(v8 == 49) {
                    if(v9 != 1195456820) {
                        v12 = 0;
                    }
                    v11 &= v12;
                }
                if(v11 != 0) {
                    m.consumeCcData(v, e0, arr_f);
                }
            }
            v12 = 1;
            e0.setPosition(v6);
        }
    }

    public static void consumeCcData(long v, E e0, F[] arr_f) {
        int v1 = e0.readUnsignedByte();
        if((v1 & 0x40) != 0) {
            e0.skipBytes(1);
            int v2 = (v1 & 0x1F) * 3;
            int v3 = e0.getPosition();
            for(int v4 = 0; v4 < arr_f.length; ++v4) {
                F f0 = arr_f[v4];
                e0.setPosition(v3);
                f0.sampleData(e0, v2);
                f0.sampleMetadata(v, 1, v2, 0, null);
            }
        }
    }
}

