package k4;

import com.google.android.exoplayer2.ParserException;
import j4.C;
import j4.E;
import java.util.Collections;
import java.util.List;

public final class e {
    public final List initializationData;
    public final int nalUnitLengthFieldLength;

    public e(List list0, int v) {
        super();
        this.initializationData = list0;
        this.nalUnitLengthFieldLength = v;
    }

    public static e parse(E e0) {
        try {
            e0.skipBytes(21);
            int v = e0.readUnsignedByte();
            int v1 = e0.readUnsignedByte();
            int v2 = e0.getPosition();
            int v4 = 0;
            for(int v3 = 0; v3 < v1; ++v3) {
                e0.skipBytes(1);
                int v5 = e0.readUnsignedShort();
                for(int v6 = 0; v6 < v5; ++v6) {
                    int v7 = e0.readUnsignedShort();
                    v4 += v7 + 4;
                    e0.skipBytes(v7);
                }
            }
            e0.setPosition(v2);
            byte[] arr_b = new byte[v4];
            int v9 = 0;
            for(int v8 = 0; v8 < v1; ++v8) {
                e0.skipBytes(1);
                int v10 = e0.readUnsignedShort();
                for(int v11 = 0; v11 < v10; ++v11) {
                    int v12 = e0.readUnsignedShort();
                    System.arraycopy(C.NAL_START_CODE, 0, arr_b, v9, C.NAL_START_CODE.length);
                    System.arraycopy(e0.data, e0.getPosition(), arr_b, v9 + C.NAL_START_CODE.length, v12);
                    v9 = v9 + C.NAL_START_CODE.length + v12;
                    e0.skipBytes(v12);
                }
            }
            return new e((v4 == 0 ? null : Collections.singletonList(arr_b)), (v & 3) + 1);
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
        }
        throw new ParserException("Error parsing HEVC config", arrayIndexOutOfBoundsException0);
    }
}

