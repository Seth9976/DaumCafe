package X0;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

public class b extends InputStream implements DataInput {
    public static final int LENGTH_UNSET = -1;
    public final DataInputStream b;
    public int c;
    public ByteOrder d;
    public byte[] e;
    public final int f;

    public b(InputStream inputStream0) {
        this(inputStream0, ByteOrder.BIG_ENDIAN);
    }

    public b(InputStream inputStream0, ByteOrder byteOrder0) {
        super();
        DataInputStream dataInputStream0 = new DataInputStream(inputStream0);
        this.b = dataInputStream0;
        dataInputStream0.mark(0);
        this.c = 0;
        this.d = byteOrder0;
        this.f = inputStream0 instanceof b ? ((b)inputStream0).length() : -1;
    }

    public b(byte[] arr_b) {
        this(new ByteArrayInputStream(arr_b), ByteOrder.BIG_ENDIAN);
        this.f = arr_b.length;
    }

    @Override
    public int available() {
        return this.b.available();
    }

    public int length() {
        return this.f;
    }

    @Override
    public void mark(int v) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    public int position() {
        return this.c;
    }

    @Override
    public int read() {
        ++this.c;
        return this.b.read();
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        int v2 = this.b.read(arr_b, v, v1);
        this.c += v2;
        return v2;
    }

    @Override
    public boolean readBoolean() {
        ++this.c;
        return this.b.readBoolean();
    }

    @Override
    public byte readByte() {
        ++this.c;
        int v = this.b.read();
        if(v < 0) {
            throw new EOFException();
        }
        return (byte)v;
    }

    @Override
    public char readChar() {
        this.c += 2;
        return this.b.readChar();
    }

    @Override
    public double readDouble() {
        return Double.longBitsToDouble(this.readLong());
    }

    @Override
    public float readFloat() {
        return Float.intBitsToFloat(this.readInt());
    }

    @Override
    public void readFully(byte[] arr_b) {
        this.c += arr_b.length;
        this.b.readFully(arr_b);
    }

    @Override
    public void readFully(byte[] arr_b, int v, int v1) {
        this.c += v1;
        this.b.readFully(arr_b, v, v1);
    }

    @Override
    public int readInt() {
        this.c += 4;
        int v = this.b.read();
        int v1 = this.b.read();
        int v2 = this.b.read();
        int v3 = this.b.read();
        if((v | v1 | v2 | v3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder0 = this.d;
        if(byteOrder0 == ByteOrder.LITTLE_ENDIAN) {
            return (v3 << 24) + (v2 << 16) + (v1 << 8) + v;
        }
        if(byteOrder0 != ByteOrder.BIG_ENDIAN) {
            throw new IOException("Invalid byte order: " + this.d);
        }
        return (v << 24) + (v1 << 16) + (v2 << 8) + v3;
    }

    @Override
    public String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override
    public long readLong() {
        this.c += 8;
        int v = this.b.read();
        int v1 = this.b.read();
        int v2 = this.b.read();
        int v3 = this.b.read();
        int v4 = this.b.read();
        int v5 = this.b.read();
        int v6 = this.b.read();
        int v7 = this.b.read();
        if((v | v1 | v2 | v3 | v4 | v5 | v6 | v7) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder0 = this.d;
        if(byteOrder0 == ByteOrder.LITTLE_ENDIAN) {
            return (((long)v7) << 56) + (((long)v6) << 0x30) + (((long)v5) << 40) + (((long)v4) << 0x20) + (((long)v3) << 24) + (((long)v2) << 16) + (((long)v1) << 8) + ((long)v);
        }
        if(byteOrder0 != ByteOrder.BIG_ENDIAN) {
            throw new IOException("Invalid byte order: " + this.d);
        }
        return (((long)v) << 56) + (((long)v1) << 0x30) + (((long)v2) << 40) + (((long)v3) << 0x20) + (((long)v4) << 24) + (((long)v5) << 16) + (((long)v6) << 8) + ((long)v7);
    }

    @Override
    public short readShort() {
        this.c += 2;
        int v = this.b.read();
        int v1 = this.b.read();
        if((v | v1) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder0 = this.d;
        if(byteOrder0 == ByteOrder.LITTLE_ENDIAN) {
            return (short)((v1 << 8) + v);
        }
        if(byteOrder0 != ByteOrder.BIG_ENDIAN) {
            throw new IOException("Invalid byte order: " + this.d);
        }
        return (short)((v << 8) + v1);
    }

    @Override
    public String readUTF() {
        this.c += 2;
        return this.b.readUTF();
    }

    @Override
    public int readUnsignedByte() {
        ++this.c;
        return this.b.readUnsignedByte();
    }

    public long readUnsignedInt() {
        return ((long)this.readInt()) & 0xFFFFFFFFL;
    }

    @Override
    public int readUnsignedShort() {
        this.c += 2;
        int v = this.b.read();
        int v1 = this.b.read();
        if((v | v1) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder0 = this.d;
        if(byteOrder0 == ByteOrder.LITTLE_ENDIAN) {
            return (v1 << 8) + v;
        }
        if(byteOrder0 != ByteOrder.BIG_ENDIAN) {
            throw new IOException("Invalid byte order: " + this.d);
        }
        return (v << 8) + v1;
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    public void setByteOrder(ByteOrder byteOrder0) {
        this.d = byteOrder0;
    }

    @Override
    public int skipBytes(int v) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public void skipFully(int v) {
        int v1;
        for(v1 = 0; v1 < v; v1 += v3) {
            DataInputStream dataInputStream0 = this.b;
            int v2 = v - v1;
            int v3 = (int)dataInputStream0.skip(((long)v2));
            if(v3 <= 0) {
                if(this.e == null) {
                    this.e = new byte[0x2000];
                }
                v3 = dataInputStream0.read(this.e, 0, Math.min(0x2000, v2));
                if(v3 == -1) {
                    throw new EOFException("Reached EOF while skipping " + v + " bytes.");
                }
            }
        }
        this.c += v1;
    }
}

