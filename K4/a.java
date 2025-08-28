package k4;

import com.google.android.exoplayer2.ParserException;
import j4.B;
import j4.C;
import j4.E;
import j4.e;
import java.util.ArrayList;
import java.util.List;

public final class a {
    public final int height;
    public final List initializationData;
    public final int nalUnitLengthFieldLength;
    public final float pixelWidthAspectRatio;
    public final int width;

    public a(ArrayList arrayList0, int v, int v1, int v2, float f) {
        super();
        this.initializationData = arrayList0;
        this.nalUnitLengthFieldLength = v;
        this.width = v1;
        this.height = v2;
        this.pixelWidthAspectRatio = f;
    }

    public static a parse(E e0) {
        int v8;
        int v7;
        float f;
        try {
            e0.skipBytes(4);
            int v = (e0.readUnsignedByte() & 3) + 1;
            if(v == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList0 = new ArrayList();
            int v1 = e0.readUnsignedByte();
            for(int v2 = 0; v2 < (v1 & 0x1F); ++v2) {
                int v3 = e0.readUnsignedShort();
                e0.skipBytes(v3);
                arrayList0.add(e.buildNalUnit(e0.data, e0.getPosition(), v3));
            }
            int v4 = e0.readUnsignedByte();
            for(int v5 = 0; v5 < v4; ++v5) {
                int v6 = e0.readUnsignedShort();
                e0.skipBytes(v6);
                arrayList0.add(e.buildNalUnit(e0.data, e0.getPosition(), v6));
            }
            if((v1 & 0x1F) > 0) {
                byte[] arr_b = (byte[])arrayList0.get(0);
                B b0 = C.parseSpsNalUnit(((byte[])arrayList0.get(0)), v, arr_b.length);
                f = b0.pixelWidthAspectRatio;
                v7 = b0.width;
                v8 = b0.height;
            }
            else {
                v7 = -1;
                v8 = -1;
                f = 1.0f;
            }
            return new a(arrayList0, v, v7, v8, f);
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
        }
        throw new ParserException("Error parsing AVC config", arrayIndexOutOfBoundsException0);
    }
}

