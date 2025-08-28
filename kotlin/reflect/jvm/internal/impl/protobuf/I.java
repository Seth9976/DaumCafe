package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

public final class i {
    public final byte[] a;
    public final int b;
    public int c;
    public final OutputStream d;

    public i(OutputStream outputStream0, byte[] arr_b) {
        super();
        this.d = outputStream0;
        this.a = arr_b;
        this.c = 0;
        this.b = arr_b.length;
    }

    public final void a() {
        OutputStream outputStream0 = this.d;
        if(outputStream0 == null) {
            throw new CodedOutputStream.OutOfSpaceException();
        }
        outputStream0.write(this.a, 0, this.c);
        this.c = 0;
    }

    public static int computeBoolSize(int v, boolean z) {
        return i.computeTagSize(v) + 1;
    }

    public static int computeBoolSizeNoTag(boolean z) [...] // Inlined contents

    public static int computeByteArraySizeNoTag(byte[] arr_b) {
        return i.computeRawVarint32Size(arr_b.length) + arr_b.length;
    }

    public static int computeBytesSize(int v, g g0) {
        return i.computeBytesSizeNoTag(g0) + i.computeTagSize(v);
    }

    public static int computeBytesSizeNoTag(g g0) {
        return g0.size() + i.computeRawVarint32Size(g0.size());
    }

    public static int computeDoubleSize(int v, double f) {
        return i.computeTagSize(v) + 8;
    }

    public static int computeDoubleSizeNoTag(double f) [...] // Inlined contents

    public static int computeEnumSize(int v, int v1) {
        return i.computeEnumSizeNoTag(v1) + i.computeTagSize(v);
    }

    public static int computeEnumSizeNoTag(int v) {
        return i.computeInt32SizeNoTag(v);
    }

    public static int computeFixed32SizeNoTag(int v) {
        return 4;
    }

    public static int computeFixed64SizeNoTag(long v) {
        return 8;
    }

    public static int computeFloatSize(int v, float f) {
        return i.computeTagSize(v) + 4;
    }

    public static int computeFloatSizeNoTag(float f) [...] // Inlined contents

    public static int computeGroupSizeNoTag(E e0) {
        return e0.getSerializedSize();
    }

    public static int computeInt32Size(int v, int v1) {
        return i.computeInt32SizeNoTag(v1) + i.computeTagSize(v);
    }

    public static int computeInt32SizeNoTag(int v) {
        return v < 0 ? 10 : i.computeRawVarint32Size(v);
    }

    public static int computeInt64SizeNoTag(long v) {
        return i.computeRawVarint64Size(v);
    }

    public static int computeLazyFieldSizeNoTag(y y0) {
        throw null;
    }

    public static int computeMessageSize(int v, E e0) {
        return i.computeMessageSizeNoTag(e0) + i.computeTagSize(v);
    }

    public static int computeMessageSizeNoTag(E e0) {
        int v = e0.getSerializedSize();
        return i.computeRawVarint32Size(v) + v;
    }

    public static int computeRawVarint32Size(int v) {
        if((v & 0xFFFFFF80) == 0) {
            return 1;
        }
        if((v & 0xFFFFC000) == 0) {
            return 2;
        }
        if((0xFFE00000 & v) == 0) {
            return 3;
        }
        return (v & 0xF0000000) == 0 ? 4 : 5;
    }

    public static int computeRawVarint64Size(long v) {
        if((0xFFFFFFFFFFFFFF80L & v) == 0L) {
            return 1;
        }
        if((0xFFFFFFFFFFFFC000L & v) == 0L) {
            return 2;
        }
        if((0xFFFFFFFFFFE00000L & v) == 0L) {
            return 3;
        }
        if((0xFFFFFFFFF0000000L & v) == 0L) {
            return 4;
        }
        if((0xFFFFFFF800000000L & v) == 0L) {
            return 5;
        }
        if((0xFFFFFC0000000000L & v) == 0L) {
            return 6;
        }
        if((0xFFFE000000000000L & v) == 0L) {
            return 7;
        }
        if((0xFF00000000000000L & v) == 0L) {
            return 8;
        }
        return (v & 0x8000000000000000L) == 0L ? 9 : 10;
    }

    public static int computeSFixed32SizeNoTag(int v) {
        return 4;
    }

    public static int computeSFixed64SizeNoTag(long v) {
        return 8;
    }

    public static int computeSInt32SizeNoTag(int v) {
        return i.computeRawVarint32Size(v >> 0x1F ^ v << 1);
    }

    public static int computeSInt64Size(int v, long v1) {
        return i.computeSInt64SizeNoTag(v1) + i.computeTagSize(v);
    }

    public static int computeSInt64SizeNoTag(long v) {
        return i.computeRawVarint64Size(v >> 0x3F ^ v << 1);
    }

    public static int computeStringSizeNoTag(String s) {
        try {
            byte[] arr_b = s.getBytes("UTF-8");
            return i.computeRawVarint32Size(arr_b.length) + arr_b.length;
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("UTF-8 not supported.", unsupportedEncodingException0);
        }
    }

    public static int computeTagSize(int v) {
        return i.computeRawVarint32Size(v << 3);
    }

    public static int computeUInt32SizeNoTag(int v) {
        return i.computeRawVarint32Size(v);
    }

    public static int computeUInt64SizeNoTag(long v) {
        return i.computeRawVarint64Size(v);
    }

    public static int encodeZigZag32(int v) [...] // Inlined contents

    public static long encodeZigZag64(long v) [...] // Inlined contents

    public void flush() {
        if(this.d != null) {
            this.a();
        }
    }

    public static i newInstance(OutputStream outputStream0, int v) {
        return new i(outputStream0, new byte[v]);
    }

    public void writeBool(int v, boolean z) {
        this.writeTag(v, 0);
        this.writeBoolNoTag(z);
    }

    public void writeBoolNoTag(boolean z) {
        this.writeRawByte(((int)z));
    }

    public void writeByteArrayNoTag(byte[] arr_b) {
        this.writeRawVarint32(arr_b.length);
        this.writeRawBytes(arr_b);
    }

    public void writeBytes(int v, g g0) {
        this.writeTag(v, 2);
        this.writeBytesNoTag(g0);
    }

    public void writeBytesNoTag(g g0) {
        this.writeRawVarint32(g0.size());
        this.writeRawBytes(g0);
    }

    public void writeDouble(int v, double f) {
        this.writeTag(v, 1);
        this.writeDoubleNoTag(f);
    }

    public void writeDoubleNoTag(double f) {
        this.writeRawLittleEndian64(Double.doubleToRawLongBits(f));
    }

    public void writeEnum(int v, int v1) {
        this.writeTag(v, 0);
        this.writeEnumNoTag(v1);
    }

    public void writeEnumNoTag(int v) {
        this.writeInt32NoTag(v);
    }

    public void writeFixed32NoTag(int v) {
        this.writeRawLittleEndian32(v);
    }

    public void writeFixed64NoTag(long v) {
        this.writeRawLittleEndian64(v);
    }

    public void writeFloat(int v, float f) {
        this.writeTag(v, 5);
        this.writeFloatNoTag(f);
    }

    public void writeFloatNoTag(float f) {
        this.writeRawLittleEndian32(Float.floatToRawIntBits(f));
    }

    public void writeGroup(int v, E e0) {
        this.writeTag(v, 3);
        this.writeGroupNoTag(e0);
        this.writeTag(v, 4);
    }

    public void writeGroupNoTag(E e0) {
        e0.writeTo(this);
    }

    public void writeInt32(int v, int v1) {
        this.writeTag(v, 0);
        this.writeInt32NoTag(v1);
    }

    public void writeInt32NoTag(int v) {
        if(v >= 0) {
            this.writeRawVarint32(v);
            return;
        }
        this.writeRawVarint64(((long)v));
    }

    public void writeInt64NoTag(long v) {
        this.writeRawVarint64(v);
    }

    public void writeMessage(int v, E e0) {
        this.writeTag(v, 2);
        this.writeMessageNoTag(e0);
    }

    public void writeMessageNoTag(E e0) {
        this.writeRawVarint32(e0.getSerializedSize());
        e0.writeTo(this);
    }

    public void writeMessageSetExtension(int v, E e0) {
        this.writeTag(1, 3);
        this.writeUInt32(2, v);
        this.writeMessage(3, e0);
        this.writeTag(1, 4);
    }

    public void writeRawByte(byte b) {
        if(this.c == this.b) {
            this.a();
        }
        int v = this.c;
        this.c = v + 1;
        this.a[v] = b;
    }

    public void writeRawByte(int v) {
        this.writeRawByte(((byte)v));
    }

    public void writeRawBytes(g g0) {
        this.writeRawBytes(g0, 0, g0.size());
    }

    public void writeRawBytes(g g0, int v, int v1) {
        int v2 = this.c;
        int v3 = this.b;
        int v4 = v3 - v2;
        byte[] arr_b = this.a;
        if(v4 >= v1) {
            g0.copyTo(arr_b, v, v2, v1);
            this.c += v1;
            return;
        }
        g0.copyTo(arr_b, v, v2, v4);
        int v5 = v + v4;
        int v6 = v1 - v4;
        this.c = v3;
        this.a();
        if(v6 <= v3) {
            g0.copyTo(arr_b, v5, 0, v6);
            this.c = v6;
            return;
        }
        if(v5 < 0) {
            throw new IndexOutOfBoundsException("Source offset < 0: " + v5);
        }
        if(v6 < 0) {
            throw new IndexOutOfBoundsException("Length < 0: " + v6);
        }
        int v7 = v5 + v6;
        if(v7 > g0.size()) {
            throw new IndexOutOfBoundsException("Source end offset exceeded: " + v7);
        }
        if(v6 > 0) {
            g0.j(this.d, v5, v6);
        }
    }

    public void writeRawBytes(byte[] arr_b) {
        this.writeRawBytes(arr_b, 0, arr_b.length);
    }

    public void writeRawBytes(byte[] arr_b, int v, int v1) {
        int v2 = this.c;
        int v3 = this.b;
        int v4 = v3 - v2;
        byte[] arr_b1 = this.a;
        if(v4 >= v1) {
            System.arraycopy(arr_b, v, arr_b1, v2, v1);
            this.c += v1;
            return;
        }
        System.arraycopy(arr_b, v, arr_b1, v2, v4);
        int v5 = v + v4;
        int v6 = v1 - v4;
        this.c = v3;
        this.a();
        if(v6 <= v3) {
            System.arraycopy(arr_b, v5, arr_b1, 0, v6);
            this.c = v6;
            return;
        }
        this.d.write(arr_b, v5, v6);
    }

    public void writeRawLittleEndian32(int v) {
        this.writeRawByte(v & 0xFF);
        this.writeRawByte(v >> 8 & 0xFF);
        this.writeRawByte(v >> 16 & 0xFF);
        this.writeRawByte(v >> 24 & 0xFF);
    }

    public void writeRawLittleEndian64(long v) {
        this.writeRawByte(((int)v) & 0xFF);
        this.writeRawByte(((int)(v >> 8)) & 0xFF);
        this.writeRawByte(((int)(v >> 16)) & 0xFF);
        this.writeRawByte(((int)(v >> 24)) & 0xFF);
        this.writeRawByte(((int)(v >> 0x20)) & 0xFF);
        this.writeRawByte(((int)(v >> 40)) & 0xFF);
        this.writeRawByte(((int)(v >> 0x30)) & 0xFF);
        this.writeRawByte(((int)(v >> 56)) & 0xFF);
    }

    public void writeRawVarint32(int v) {
        while((v & 0xFFFFFF80) != 0) {
            this.writeRawByte(v & 0x7F | 0x80);
            v >>>= 7;
        }
        this.writeRawByte(v);
    }

    public void writeRawVarint64(long v) {
        while((0xFFFFFFFFFFFFFF80L & v) != 0L) {
            this.writeRawByte(((int)v) & 0x7F | 0x80);
            v >>>= 7;
        }
        this.writeRawByte(((int)v));
    }

    public void writeSFixed32NoTag(int v) {
        this.writeRawLittleEndian32(v);
    }

    public void writeSFixed64NoTag(long v) {
        this.writeRawLittleEndian64(v);
    }

    public void writeSInt32NoTag(int v) {
        this.writeRawVarint32(v >> 0x1F ^ v << 1);
    }

    public void writeSInt64(int v, long v1) {
        this.writeTag(v, 0);
        this.writeSInt64NoTag(v1);
    }

    public void writeSInt64NoTag(long v) {
        this.writeRawVarint64(v >> 0x3F ^ v << 1);
    }

    public void writeStringNoTag(String s) {
        byte[] arr_b = s.getBytes("UTF-8");
        this.writeRawVarint32(arr_b.length);
        this.writeRawBytes(arr_b);
    }

    public void writeTag(int v, int v1) {
        this.writeRawVarint32(v << 3 | v1);
    }

    public void writeUInt32(int v, int v1) {
        this.writeTag(v, 0);
        this.writeUInt32NoTag(v1);
    }

    public void writeUInt32NoTag(int v) {
        this.writeRawVarint32(v);
    }

    public void writeUInt64NoTag(long v) {
        this.writeRawVarint64(v);
    }
}

