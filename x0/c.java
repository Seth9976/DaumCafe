package X0;

import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.ByteOrder;

public final class c extends FilterOutputStream {
    public final OutputStream b;
    public ByteOrder c;

    public c(OutputStream outputStream0, ByteOrder byteOrder0) {
        super(outputStream0);
        this.b = outputStream0;
        this.c = byteOrder0;
    }

    public void setByteOrder(ByteOrder byteOrder0) {
        this.c = byteOrder0;
    }

    @Override
    public void write(byte[] arr_b) {
        this.b.write(arr_b);
    }

    @Override
    public void write(byte[] arr_b, int v, int v1) {
        this.b.write(arr_b, v, v1);
    }

    public void writeByte(int v) {
        this.b.write(v);
    }

    public void writeInt(int v) {
        ByteOrder byteOrder0 = this.c;
        OutputStream outputStream0 = this.b;
        if(byteOrder0 == ByteOrder.LITTLE_ENDIAN) {
            outputStream0.write(v & 0xFF);
            outputStream0.write(v >>> 8 & 0xFF);
            outputStream0.write(v >>> 16 & 0xFF);
            outputStream0.write(v >>> 24 & 0xFF);
            return;
        }
        if(byteOrder0 == ByteOrder.BIG_ENDIAN) {
            outputStream0.write(v >>> 24 & 0xFF);
            outputStream0.write(v >>> 16 & 0xFF);
            outputStream0.write(v >>> 8 & 0xFF);
            outputStream0.write(v & 0xFF);
        }
    }

    public void writeShort(short v) {
        ByteOrder byteOrder0 = this.c;
        OutputStream outputStream0 = this.b;
        if(byteOrder0 == ByteOrder.LITTLE_ENDIAN) {
            outputStream0.write(v & 0xFF);
            outputStream0.write(v >>> 8 & 0xFF);
            return;
        }
        if(byteOrder0 == ByteOrder.BIG_ENDIAN) {
            outputStream0.write(v >>> 8 & 0xFF);
            outputStream0.write(v & 0xFF);
        }
    }

    public void writeUnsignedInt(long v) {
        if(v > 0xFFFFFFFFL) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
        }
        this.writeInt(((int)v));
    }

    public void writeUnsignedShort(int v) {
        if(v > 0xFFFF) {
            throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
        }
        this.writeShort(((short)v));
    }
}

