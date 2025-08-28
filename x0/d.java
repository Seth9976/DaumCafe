package X0;

import B.e;
import android.util.Log;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class d {
    public static final long BYTES_OFFSET_UNKNOWN = -1L;
    public final byte[] bytes;
    public final long bytesOffset;
    public final int format;
    public final int numberOfComponents;

    public d(long v, byte[] arr_b, int v1, int v2) {
        super();
        this.format = v1;
        this.numberOfComponents = v2;
        this.bytesOffset = v;
        this.bytes = arr_b;
    }

    public d(byte[] arr_b, int v, int v1) {
        this(-1L, arr_b, v, v1);
    }

    public final Serializable a(ByteOrder byteOrder0) {
        Serializable serializable10;
        Serializable serializable9;
        Serializable serializable8;
        Serializable serializable7;
        Serializable serializable6;
        Serializable serializable5;
        Serializable serializable4;
        Serializable serializable3;
        Serializable serializable2;
        Serializable serializable1;
        Serializable serializable0;
        byte[] arr_b;
        b b1;
        b b0;
        int v = 0;
        try {
            b0 = null;
            b1 = null;
            b1 = new b(this.bytes);
            goto label_7;
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
        }
        goto label_140;
        try {
        label_7:
            b1.setByteOrder(byteOrder0);
            switch(this.format) {
                case 3: {
                    goto label_55;
                }
                case 4: {
                    goto label_65;
                }
                case 5: {
                    goto label_75;
                }
                case 1: 
                case 6: {
                    goto label_14;
                }
                case 2: 
                case 7: {
                    goto label_30;
                }
                case 8: {
                    goto label_85;
                }
                case 9: {
                    goto label_95;
                }
                case 10: {
                    goto label_105;
                }
                case 11: {
                    goto label_115;
                }
                case 12: {
                    goto label_125;
                }
            }
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException1) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException1);
        }
        return null;
        try {
        label_14:
            arr_b = this.bytes;
            if(arr_b.length == 1) {
                int v1 = arr_b[0];
                if(v1 >= 0 && v1 <= 1) {
                    serializable0 = new String(new char[]{((char)(v1 + 0x30))});
                    goto label_19;
                }
            }
            goto label_24;
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
        label_19:
            b1.close();
        }
        catch(IOException iOException2) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException2);
        }
        return serializable0;
        try {
        label_24:
            serializable1 = new String(arr_b, h.d0);
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException3) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException3);
        }
        return serializable1;
        try {
        label_30:
            if(this.numberOfComponents >= h.V.length) {
                for(int v2 = 0; true; ++v2) {
                    byte[] arr_b1 = h.V;
                    if(v2 >= arr_b1.length) {
                        v = arr_b1.length;
                        break;
                    }
                    if(this.bytes[v2] != arr_b1[v2]) {
                        break;
                    }
                }
            }
            StringBuilder stringBuilder0 = new StringBuilder();
            while(v < this.numberOfComponents) {
                int v3 = this.bytes[v];
                if(v3 == 0) {
                    break;
                }
                if(v3 >= 0x20) {
                    stringBuilder0.append(((char)v3));
                }
                else {
                    stringBuilder0.append('?');
                }
                ++v;
            }
            serializable2 = stringBuilder0.toString();
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException4) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException4);
        }
        return serializable2;
        try {
        label_55:
            serializable3 = new int[this.numberOfComponents];
            while(v < this.numberOfComponents) {
                serializable3[v] = b1.readUnsignedShort();
                ++v;
            }
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException5) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException5);
        }
        return serializable3;
        try {
        label_65:
            serializable4 = new long[this.numberOfComponents];
            while(v < this.numberOfComponents) {
                serializable4[v] = b1.readUnsignedInt();
                ++v;
            }
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException6) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException6);
        }
        return serializable4;
        try {
        label_75:
            serializable5 = new f[this.numberOfComponents];
            while(v < this.numberOfComponents) {
                serializable5[v] = new f(b1.readUnsignedInt(), b1.readUnsignedInt());
                ++v;
            }
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException7) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException7);
        }
        return serializable5;
        try {
        label_85:
            serializable6 = new int[this.numberOfComponents];
            while(v < this.numberOfComponents) {
                serializable6[v] = b1.readShort();
                ++v;
            }
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException8) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException8);
        }
        return serializable6;
        try {
        label_95:
            serializable7 = new int[this.numberOfComponents];
            while(v < this.numberOfComponents) {
                serializable7[v] = b1.readInt();
                ++v;
            }
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException9) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException9);
        }
        return serializable7;
        try {
        label_105:
            serializable8 = new f[this.numberOfComponents];
            while(v < this.numberOfComponents) {
                serializable8[v] = new f(((long)b1.readInt()), ((long)b1.readInt()));
                ++v;
            }
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException10) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException10);
        }
        return serializable8;
        try {
        label_115:
            serializable9 = new double[this.numberOfComponents];
            while(v < this.numberOfComponents) {
                serializable9[v] = (double)b1.readFloat();
                ++v;
            }
        }
        catch(IOException iOException0) {
            goto label_131;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
            b1.close();
        }
        catch(IOException iOException11) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException11);
        }
        return serializable9;
        try {
            try {
            label_125:
                serializable10 = new double[this.numberOfComponents];
                while(true) {
                    if(v >= this.numberOfComponents) {
                        goto label_146;
                    }
                    serializable10[v] = b1.readDouble();
                    ++v;
                }
            }
            catch(IOException iOException0) {
            }
        label_131:
            Log.w("ExifInterface", "IOException occurred during reading a value", iOException0);
            if(b1 != null) {
                goto label_133;
            }
            return null;
        }
        catch(Throwable throwable0) {
            goto label_139;
        }
        try {
        label_133:
            b1.close();
            return null;
        }
        catch(IOException iOException12) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException12);
        }
        return null;
    label_139:
        b0 = b1;
    label_140:
        if(b0 != null) {
            try {
                b0.close();
            }
            catch(IOException iOException13) {
                Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException13);
            }
        }
        throw throwable0;
        try {
        label_146:
            b1.close();
        }
        catch(IOException iOException14) {
            Log.e("ExifInterface", "IOException occurred while closing InputStream", iOException14);
        }
        return serializable10;
    }

    public static d createByte(String s) {
        if(s.length() == 1 && s.charAt(0) >= 0x30 && s.charAt(0) <= 49) {
            return new d(new byte[]{((byte)(s.charAt(0) - 0x30))}, 1, 1);
        }
        byte[] arr_b = s.getBytes(h.d0);
        return new d(arr_b, 1, arr_b.length);
    }

    public static d createDouble(double f, ByteOrder byteOrder0) {
        return d.createDouble(new double[]{f}, byteOrder0);
    }

    public static d createDouble(double[] arr_f, ByteOrder byteOrder0) {
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[h.U[12] * arr_f.length]);
        byteBuffer0.order(byteOrder0);
        for(int v = 0; v < arr_f.length; ++v) {
            byteBuffer0.putDouble(arr_f[v]);
        }
        return new d(byteBuffer0.array(), 12, arr_f.length);
    }

    public static d createSLong(int v, ByteOrder byteOrder0) {
        return d.createSLong(new int[]{v}, byteOrder0);
    }

    public static d createSLong(int[] arr_v, ByteOrder byteOrder0) {
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[h.U[9] * arr_v.length]);
        byteBuffer0.order(byteOrder0);
        for(int v = 0; v < arr_v.length; ++v) {
            byteBuffer0.putInt(arr_v[v]);
        }
        return new d(byteBuffer0.array(), 9, arr_v.length);
    }

    public static d createSRational(f f0, ByteOrder byteOrder0) {
        return d.createSRational(new f[]{f0}, byteOrder0);
    }

    public static d createSRational(f[] arr_f, ByteOrder byteOrder0) {
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[h.U[10] * arr_f.length]);
        byteBuffer0.order(byteOrder0);
        for(int v = 0; v < arr_f.length; ++v) {
            f f0 = arr_f[v];
            byteBuffer0.putInt(((int)f0.numerator));
            byteBuffer0.putInt(((int)f0.denominator));
        }
        return new d(byteBuffer0.array(), 10, arr_f.length);
    }

    public static d createString(String s) {
        byte[] arr_b = (s + '\u0000').getBytes(h.d0);
        return new d(arr_b, 2, arr_b.length);
    }

    public static d createULong(long v, ByteOrder byteOrder0) {
        return d.createULong(new long[]{v}, byteOrder0);
    }

    public static d createULong(long[] arr_v, ByteOrder byteOrder0) {
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[h.U[4] * arr_v.length]);
        byteBuffer0.order(byteOrder0);
        for(int v = 0; v < arr_v.length; ++v) {
            byteBuffer0.putInt(((int)arr_v[v]));
        }
        return new d(byteBuffer0.array(), 4, arr_v.length);
    }

    public static d createURational(f f0, ByteOrder byteOrder0) {
        return d.createURational(new f[]{f0}, byteOrder0);
    }

    public static d createURational(f[] arr_f, ByteOrder byteOrder0) {
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[h.U[5] * arr_f.length]);
        byteBuffer0.order(byteOrder0);
        for(int v = 0; v < arr_f.length; ++v) {
            f f0 = arr_f[v];
            byteBuffer0.putInt(((int)f0.numerator));
            byteBuffer0.putInt(((int)f0.denominator));
        }
        return new d(byteBuffer0.array(), 5, arr_f.length);
    }

    public static d createUShort(int v, ByteOrder byteOrder0) {
        return d.createUShort(new int[]{v}, byteOrder0);
    }

    public static d createUShort(int[] arr_v, ByteOrder byteOrder0) {
        ByteBuffer byteBuffer0 = ByteBuffer.wrap(new byte[h.U[3] * arr_v.length]);
        byteBuffer0.order(byteOrder0);
        for(int v = 0; v < arr_v.length; ++v) {
            byteBuffer0.putShort(((short)arr_v[v]));
        }
        return new d(byteBuffer0.array(), 3, arr_v.length);
    }

    public double getDoubleValue(ByteOrder byteOrder0) {
        Serializable serializable0 = this.a(byteOrder0);
        if(serializable0 == null) {
            throw new NumberFormatException("NULL can\'t be converted to a double value");
        }
        if(serializable0 instanceof String) {
            return Double.parseDouble(((String)serializable0));
        }
        if(serializable0 instanceof long[]) {
            if(((long[])serializable0).length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            return (double)((long[])serializable0)[0];
        }
        if(serializable0 instanceof int[]) {
            if(((int[])serializable0).length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            return (double)((int[])serializable0)[0];
        }
        if(serializable0 instanceof double[]) {
            if(((double[])serializable0).length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            return ((double[])serializable0)[0];
        }
        if(!(serializable0 instanceof f[])) {
            throw new NumberFormatException("Couldn\'t find a double value");
        }
        if(((f[])serializable0).length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        return ((f[])serializable0)[0].calculate();
    }

    public int getIntValue(ByteOrder byteOrder0) {
        Serializable serializable0 = this.a(byteOrder0);
        if(serializable0 == null) {
            throw new NumberFormatException("NULL can\'t be converted to a integer value");
        }
        if(serializable0 instanceof String) {
            return Integer.parseInt(((String)serializable0));
        }
        if(serializable0 instanceof long[]) {
            if(((long[])serializable0).length != 1) {
                throw new NumberFormatException("There are more than one component");
            }
            return (int)((long[])serializable0)[0];
        }
        if(!(serializable0 instanceof int[])) {
            throw new NumberFormatException("Couldn\'t find a integer value");
        }
        if(((int[])serializable0).length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        return ((int[])serializable0)[0];
    }

    public String getStringValue(ByteOrder byteOrder0) {
        Serializable serializable0 = this.a(byteOrder0);
        if(serializable0 == null) {
            return null;
        }
        if(serializable0 instanceof String) {
            return (String)serializable0;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        int v = 0;
        if(serializable0 instanceof long[]) {
            while(v < ((long[])serializable0).length) {
                stringBuilder0.append(((long[])serializable0)[v]);
                ++v;
                if(v != ((long[])serializable0).length) {
                    stringBuilder0.append(",");
                }
            }
            return stringBuilder0.toString();
        }
        if(serializable0 instanceof int[]) {
            while(v < ((int[])serializable0).length) {
                stringBuilder0.append(((int[])serializable0)[v]);
                ++v;
                if(v != ((int[])serializable0).length) {
                    stringBuilder0.append(",");
                }
            }
            return stringBuilder0.toString();
        }
        if(serializable0 instanceof double[]) {
            while(v < ((double[])serializable0).length) {
                stringBuilder0.append(((double[])serializable0)[v]);
                ++v;
                if(v != ((double[])serializable0).length) {
                    stringBuilder0.append(",");
                }
            }
            return stringBuilder0.toString();
        }
        if(serializable0 instanceof f[]) {
            while(v < ((f[])serializable0).length) {
                stringBuilder0.append(((f[])serializable0)[v].numerator);
                stringBuilder0.append('/');
                stringBuilder0.append(((f[])serializable0)[v].denominator);
                ++v;
                if(v != ((f[])serializable0).length) {
                    stringBuilder0.append(",");
                }
            }
            return stringBuilder0.toString();
        }
        return null;
    }

    public int size() {
        return h.U[this.format] * this.numberOfComponents;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("(");
        stringBuilder0.append(h.T[this.format]);
        stringBuilder0.append(", data length:");
        return e.l(this.bytes.length, ")", stringBuilder0);
    }
}

