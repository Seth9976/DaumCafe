package androidx.datastore.preferences.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

public final class y extends A {
    public final InputStream e;
    public final byte[] f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    public y(InputStream inputStream0, int v) {
        super();
        this.l = 0x7FFFFFFF;
        j1.a(inputStream0, "input");
        this.e = inputStream0;
        this.f = new byte[v];
        this.g = 0;
        this.i = 0;
        this.k = 0;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public void checkLastTagWas(int v) {
        if(this.j != v) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public final byte[] d(int v, boolean z) {
        byte[] arr_b = this.e(v);
        if(arr_b != null) {
            return z ? ((byte[])arr_b.clone()) : arr_b;
        }
        int v1 = this.i;
        int v2 = this.g - v1;
        this.k += this.g;
        this.i = 0;
        this.g = 0;
        ArrayList arrayList0 = this.f(v - v2);
        byte[] arr_b1 = new byte[v];
        System.arraycopy(this.f, v1, arr_b1, 0, v2);
        for(Object object0: arrayList0) {
            System.arraycopy(((byte[])object0), 0, arr_b1, v2, ((byte[])object0).length);
            v2 += ((byte[])object0).length;
        }
        return arr_b1;
    }

    public final byte[] e(int v) {
        int v7;
        if(v == 0) {
            return j1.EMPTY_BYTE_ARRAY;
        }
        if(v < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int v1 = this.k;
        int v2 = this.i;
        int v3 = v1 + v2 + v;
        if(v3 - this.c > 0) {
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }
        int v4 = this.l;
        if(v3 <= v4) {
            int v5 = this.g - v2;
            int v6 = v - v5;
            InputStream inputStream0 = this.e;
            if(v6 >= 0x1000) {
                try {
                    if(v6 > inputStream0.available()) {
                        return null;
                    }
                }
                catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                    invalidProtocolBufferException0.setThrownFromInputStream();
                    throw invalidProtocolBufferException0;
                }
            }
            byte[] arr_b = new byte[v];
            System.arraycopy(this.f, this.i, arr_b, 0, v5);
            this.k += this.g;
            this.i = 0;
            this.g = 0;
            while(v5 < v) {
                try {
                    v7 = inputStream0.read(arr_b, v5, v - v5);
                }
                catch(InvalidProtocolBufferException invalidProtocolBufferException1) {
                    invalidProtocolBufferException1.setThrownFromInputStream();
                    throw invalidProtocolBufferException1;
                }
                if(v7 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.k += v7;
                v5 += v7;
            }
            return arr_b;
        }
        this.skipRawBytes(v4 - v1 - v2);
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public void enableAliasing(boolean z) {
    }

    public final ArrayList f(int v) {
        ArrayList arrayList0 = new ArrayList();
        while(v > 0) {
            int v1 = Math.min(v, 0x1000);
            byte[] arr_b = new byte[v1];
            for(int v2 = 0; v2 < v1; v2 += v3) {
                int v3 = this.e.read(arr_b, v2, v1 - v2);
                if(v3 == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.k += v3;
            }
            v -= v1;
            arrayList0.add(arr_b);
        }
        return arrayList0;
    }

    public final long g() {
        long v = 0L;
        for(int v1 = 0; v1 < 0x40; v1 += 7) {
            int v2 = this.readRawByte();
            v |= ((long)(v2 & 0x7F)) << v1;
            if((v2 & 0x80) == 0) {
                return v;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int getBytesUntilLimit() {
        return this.l == 0x7FFFFFFF ? -1 : this.l - (this.k + this.i);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int getLastTag() {
        return this.j;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int getTotalBytesRead() {
        return this.k + this.i;
    }

    public final void h() {
        int v = this.g + this.h;
        this.g = v;
        int v1 = this.k + v;
        int v2 = this.l;
        if(v1 > v2) {
            int v3 = v1 - v2;
            this.h = v3;
            this.g = v - v3;
            return;
        }
        this.h = 0;
    }

    public final void i(int v) {
        if(!this.j(v)) {
            throw v <= this.c - this.k - this.i ? InvalidProtocolBufferException.truncatedMessage() : InvalidProtocolBufferException.sizeLimitExceeded();
        }
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.datastore.preferences.protobuf.A
    public boolean isAtEnd() {
        return this.i == this.g && !this.j(1);
    }

    public final boolean j(int v) {
        int v4;
        InputStream inputStream0;
        int v1 = this.i;
        int v2 = this.g;
        if(v1 + v <= v2) {
            throw new IllegalStateException("refillBuffer() called when " + v + " bytes were already available in buffer");
        }
        int v3 = this.k;
        if(v > this.c - v3 - v1) {
            return false;
        }
        if(v3 + v1 + v > this.l) {
            return false;
        }
        byte[] arr_b = this.f;
        if(v1 > 0) {
            if(v2 > v1) {
                System.arraycopy(arr_b, v1, arr_b, 0, v2 - v1);
            }
            this.k += v1;
            this.g -= v1;
            this.i = 0;
        }
        try {
            inputStream0 = this.e;
            v4 = inputStream0.read(arr_b, this.g, Math.min(arr_b.length - this.g, this.c - this.k - this.g));
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            invalidProtocolBufferException0.setThrownFromInputStream();
            throw invalidProtocolBufferException0;
        }
        if(v4 == 0 || v4 < -1 || v4 > arr_b.length) {
            throw new IllegalStateException(inputStream0.getClass() + "#read(byte[]) returned invalid result: " + v4 + "\nThe InputStream implementation is buggy.");
        }
        if(v4 > 0) {
            this.g += v4;
            this.h();
            return this.g < v ? this.j(v) : true;
        }
        return false;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public void popLimit(int v) {
        this.l = v;
        this.h();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int pushLimit(int v) {
        if(v < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int v1 = this.k + this.i + v;
        if(v1 < 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        int v2 = this.l;
        if(v1 > v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.l = v1;
        this.h();
        return v2;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public boolean readBool() {
        return this.readRawVarint64() != 0L;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public byte[] readByteArray() {
        int v = this.readRawVarint32();
        int v1 = this.i;
        if(v <= this.g - v1 && v > 0) {
            byte[] arr_b = Arrays.copyOfRange(this.f, v1, v1 + v);
            this.i += v;
            return arr_b;
        }
        if(v < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        return this.d(v, false);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public ByteBuffer readByteBuffer() {
        int v = this.readRawVarint32();
        int v1 = this.i;
        if(v <= this.g - v1 && v > 0) {
            ByteBuffer byteBuffer0 = ByteBuffer.wrap(Arrays.copyOfRange(this.f, v1, v1 + v));
            this.i += v;
            return byteBuffer0;
        }
        if(v == 0) {
            return j1.EMPTY_BYTE_BUFFER;
        }
        if(v < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        return ByteBuffer.wrap(this.d(v, true));
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public ByteString readBytes() {
        int v = this.readRawVarint32();
        int v1 = this.i;
        byte[] arr_b = this.f;
        if(v <= this.g - v1 && v > 0) {
            ByteString byteString0 = ByteString.copyFrom(arr_b, v1, v);
            this.i += v;
            return byteString0;
        }
        if(v == 0) {
            return ByteString.EMPTY;
        }
        if(v < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        byte[] arr_b1 = this.e(v);
        if(arr_b1 != null) {
            return ByteString.copyFrom(arr_b1);
        }
        int v2 = this.i;
        int v3 = this.g - v2;
        this.k += this.g;
        this.i = 0;
        this.g = 0;
        ArrayList arrayList0 = this.f(v - v3);
        byte[] arr_b2 = new byte[v];
        System.arraycopy(arr_b, v2, arr_b2, 0, v3);
        for(Object object0: arrayList0) {
            System.arraycopy(((byte[])object0), 0, arr_b2, v3, ((byte[])object0).length);
            v3 += ((byte[])object0).length;
        }
        return ByteString.wrap(arr_b2);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public double readDouble() {
        return Double.longBitsToDouble(this.readRawLittleEndian64());
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readEnum() {
        return this.readRawVarint32();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readFixed32() {
        return this.readRawLittleEndian32();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public long readFixed64() {
        return this.readRawLittleEndian64();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public float readFloat() {
        return Float.intBitsToFloat(this.readRawLittleEndian32());
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public J1 readGroup(int v, V1 v10, A0 a00) {
        this.checkRecursionLimit();
        ++this.a;
        J1 j10 = (J1)((T0)v10).parsePartialFrom(this, a00);
        this.checkLastTagWas(v << 3 | 4);
        --this.a;
        return j10;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public void readGroup(int v, I1 i10, A0 a00) {
        this.checkRecursionLimit();
        ++this.a;
        i10.mergeFrom(this, a00);
        this.checkLastTagWas(v << 3 | 4);
        --this.a;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readInt32() {
        return this.readRawVarint32();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public long readInt64() {
        return this.readRawVarint64();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public J1 readMessage(V1 v10, A0 a00) {
        int v = this.readRawVarint32();
        this.checkRecursionLimit();
        int v1 = this.pushLimit(v);
        ++this.a;
        J1 j10 = (J1)((T0)v10).parsePartialFrom(this, a00);
        this.checkLastTagWas(0);
        --this.a;
        if(this.getBytesUntilLimit() != 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.popLimit(v1);
        return j10;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public void readMessage(I1 i10, A0 a00) {
        int v = this.readRawVarint32();
        this.checkRecursionLimit();
        int v1 = this.pushLimit(v);
        ++this.a;
        i10.mergeFrom(this, a00);
        this.checkLastTagWas(0);
        --this.a;
        if(this.getBytesUntilLimit() != 0) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.popLimit(v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public byte readRawByte() {
        if(this.i == this.g) {
            this.i(1);
        }
        int v = this.i;
        this.i = v + 1;
        return this.f[v];
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public byte[] readRawBytes(int v) {
        int v1 = this.i;
        if(v <= this.g - v1 && v > 0) {
            int v2 = v + v1;
            this.i = v2;
            return Arrays.copyOfRange(this.f, v1, v2);
        }
        return this.d(v, false);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readRawLittleEndian32() {
        int v = this.i;
        if(this.g - v < 4) {
            this.i(4);
            v = this.i;
        }
        this.i = v + 4;
        return (this.f[v + 3] & 0xFF) << 24 | (this.f[v] & 0xFF | (this.f[v + 1] & 0xFF) << 8 | (this.f[v + 2] & 0xFF) << 16);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public long readRawLittleEndian64() {
        int v = this.i;
        if(this.g - v < 8) {
            this.i(8);
            v = this.i;
        }
        this.i = v + 8;
        return (((long)this.f[v + 7]) & 0xFFL) << 56 | (((long)this.f[v]) & 0xFFL | (((long)this.f[v + 1]) & 0xFFL) << 8 | (((long)this.f[v + 2]) & 0xFFL) << 16 | (((long)this.f[v + 3]) & 0xFFL) << 24 | (((long)this.f[v + 4]) & 0xFFL) << 0x20 | (((long)this.f[v + 5]) & 0xFFL) << 40 | (((long)this.f[v + 6]) & 0xFFL) << 0x30);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readRawVarint32() {
        int v5;
        int v = this.i;
        int v1 = this.g;
        if(v1 != v) {
            byte[] arr_b = this.f;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.i = v + 1;
                return v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                int v4 = arr_b[v + 1] << 7 ^ v2;
                if(v4 < 0) {
                    v5 = v4 ^ 0xFFFFFF80;
                    this.i = v3;
                    return v5;
                }
                int v6 = v + 3;
                int v7 = arr_b[v3] << 14 ^ v4;
                if(v7 >= 0) {
                    v5 = v7 ^ 0x3F80;
                    v3 = v6;
                    this.i = v3;
                    return v5;
                }
                int v8 = v + 4;
                int v9 = v7 ^ arr_b[v6] << 21;
                if(v9 < 0) {
                    v5 = 0xFFE03F80 ^ v9;
                    v3 = v8;
                    this.i = v3;
                    return v5;
                }
                v6 = v + 5;
                int v10 = arr_b[v8];
                int v11 = v9 ^ v10 << 28 ^ 0xFE03F80;
                if(v10 >= 0) {
                    v3 = v6;
                    this.i = v3;
                    return v11;
                }
                v8 = v + 6;
                if(arr_b[v6] >= 0) {
                    v3 = v8;
                    this.i = v3;
                    return v11;
                }
                v6 = v + 7;
                if(arr_b[v8] >= 0) {
                    v3 = v6;
                    this.i = v3;
                    return v11;
                }
                v8 = v + 8;
                if(arr_b[v6] >= 0) {
                    v3 = v8;
                    this.i = v3;
                    return v11;
                }
                v6 = v + 9;
                if(arr_b[v8] >= 0) {
                    v3 = v6;
                    this.i = v3;
                    return v11;
                }
                else if(arr_b[v6] >= 0) {
                    v3 = v + 10;
                    this.i = v3;
                    return v11;
                }
            }
        }
        return (int)this.g();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public long readRawVarint64() {
        long v13;
        long v11;
        long v9;
        long v5;
        int v = this.i;
        int v1 = this.g;
        if(v1 != v) {
            byte[] arr_b = this.f;
            int v2 = arr_b[v];
            if(v2 >= 0) {
                this.i = v + 1;
                return (long)v2;
            }
            if(v1 - (v + 1) >= 9) {
                int v3 = v + 2;
                int v4 = arr_b[v + 1] << 7 ^ v2;
                if(v4 < 0) {
                    v5 = (long)(v4 ^ 0xFFFFFF80);
                    this.i = v3;
                    return v5;
                }
                int v6 = arr_b[v3] << 14 ^ v4;
                if(v6 >= 0) {
                    v5 = (long)(v6 ^ 0x3F80);
                    v3 = v + 3;
                    this.i = v3;
                    return v5;
                }
                int v7 = v + 4;
                int v8 = v6 ^ arr_b[v + 3] << 21;
                if(v8 < 0) {
                    v9 = (long)(0xFFE03F80 ^ v8);
                    v3 = v7;
                    this.i = v3;
                    return v9;
                }
                v3 = v + 5;
                long v10 = ((long)v8) ^ ((long)arr_b[v7]) << 28;
                if(v10 >= 0L) {
                    v11 = 0xFE03F80L;
                    v5 = v11 ^ v10;
                    this.i = v3;
                    return v5;
                }
                v7 = v + 6;
                long v12 = v10 ^ ((long)arr_b[v3]) << 35;
                if(v12 < 0L) {
                    v13 = 0xFFFFFFF80FE03F80L;
                    v9 = v13 ^ v12;
                    v3 = v7;
                    this.i = v3;
                    return v9;
                }
                v3 = v + 7;
                v10 = v12 ^ ((long)arr_b[v7]) << 42;
                if(v10 >= 0L) {
                    v11 = 0x3F80FE03F80L;
                    v5 = v11 ^ v10;
                    this.i = v3;
                    return v5;
                }
                v7 = v + 8;
                v12 = v10 ^ ((long)arr_b[v3]) << 49;
                if(v12 < 0L) {
                    v13 = 0xFFFE03F80FE03F80L;
                    v9 = v13 ^ v12;
                    v3 = v7;
                    this.i = v3;
                    return v9;
                }
                v3 = v + 9;
                long v14 = v12 ^ ((long)arr_b[v7]) << 56 ^ 0xFE03F80FE03F80L;
                boolean z = false;
                if(v14 >= 0L) {
                    z = true;
                }
                else if(((long)arr_b[v3]) >= 0L) {
                    z = true;
                    v3 = v + 10;
                }
                if(z) {
                    this.i = v3;
                    return v14;
                }
            }
        }
        return this.g();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readSFixed32() {
        return this.readRawLittleEndian32();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public long readSFixed64() {
        return this.readRawLittleEndian64();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readSInt32() {
        return A.decodeZigZag32(this.readRawVarint32());
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public long readSInt64() {
        return A.decodeZigZag64(this.readRawVarint64());
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public String readString() {
        int v = this.readRawVarint32();
        byte[] arr_b = this.f;
        if(v > 0) {
            int v1 = this.i;
            if(v <= this.g - v1) {
                String s = new String(arr_b, v1, v, j1.a);
                this.i += v;
                return s;
            }
        }
        if(v == 0) {
            return "";
        }
        if(v < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if(v <= this.g) {
            this.i(v);
            String s1 = new String(arr_b, this.i, v, j1.a);
            this.i += v;
            return s1;
        }
        return new String(this.d(v, false), j1.a);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public String readStringRequireUtf8() {
        int v = this.readRawVarint32();
        int v1 = this.i;
        int v2 = this.g;
        byte[] arr_b = this.f;
        if(v <= v2 - v1 && v > 0) {
            this.i = v1 + v;
            return F2.a.e(arr_b, v1, v);
        }
        if(v == 0) {
            return "";
        }
        if(v < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if(v <= v2) {
            this.i(v);
            this.i = v;
            return F2.a.e(arr_b, v1, v);
        }
        arr_b = this.d(v, false);
        return F2.a.e(arr_b, v1, v);
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readTag() {
        if(this.isAtEnd()) {
            this.j = 0;
            return 0;
        }
        int v = this.readRawVarint32();
        this.j = v;
        if(v >>> 3 == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        return this.j;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public int readUInt32() {
        return this.readRawVarint32();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public long readUInt64() {
        return this.readRawVarint64();
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    @Deprecated
    public void readUnknownGroup(int v, I1 i10) {
        this.readGroup(v, i10, A0.getEmptyRegistry());
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public void resetSizeCounter() {
        this.k = -this.i;
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public boolean skipField(int v) {
        int v1 = 0;
        switch(v & 7) {
            case 0: {
                if(this.g - this.i >= 10) {
                    while(v1 < 10) {
                        int v2 = this.i;
                        this.i = v2 + 1;
                        if(this.f[v2] >= 0) {
                            return true;
                        }
                        ++v1;
                    }
                    throw InvalidProtocolBufferException.malformedVarint();
                }
                while(v1 < 10) {
                    if(this.readRawByte() >= 0) {
                        return true;
                    }
                    ++v1;
                }
                throw InvalidProtocolBufferException.malformedVarint();
            }
            case 1: {
                this.skipRawBytes(8);
                return true;
            }
            default: {
                if((v & 7) != 2) {
                    switch(v & 7) {
                        case 3: {
                            this.skipMessage();
                            this.checkLastTagWas(v >>> 3 << 3 | 4);
                            return true;
                        }
                        case 4: {
                            return false;
                        }
                        default: {
                            if((v & 7) != 5) {
                                throw InvalidProtocolBufferException.invalidWireType();
                            }
                            this.skipRawBytes(4);
                            return true;
                        }
                    }
                }
                this.skipRawBytes(this.readRawVarint32());
                return true;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public boolean skipField(int v, J j0) {
        switch(v & 7) {
            case 0: {
                long v3 = this.readInt64();
                j0.writeUInt32NoTag(v);
                j0.writeUInt64NoTag(v3);
                return true;
            }
            case 1: {
                long v4 = this.readRawLittleEndian64();
                j0.writeUInt32NoTag(v);
                j0.writeFixed64NoTag(v4);
                return true;
            }
            default: {
                if((v & 7) != 2) {
                    switch(v & 7) {
                        case 3: {
                            j0.writeUInt32NoTag(v);
                            this.skipMessage(j0);
                            int v2 = v >>> 3 << 3 | 4;
                            this.checkLastTagWas(v2);
                            j0.writeUInt32NoTag(v2);
                            return true;
                        }
                        case 4: {
                            return false;
                        }
                        default: {
                            if((v & 7) != 5) {
                                throw InvalidProtocolBufferException.invalidWireType();
                            }
                            int v1 = this.readRawLittleEndian32();
                            j0.writeUInt32NoTag(v);
                            j0.writeFixed32NoTag(v1);
                            return true;
                        }
                    }
                }
                ByteString byteString0 = this.readBytes();
                j0.writeUInt32NoTag(v);
                j0.writeBytesNoTag(byteString0);
                return true;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.A
    public void skipRawBytes(int v) {
        int v11;
        long v8;
        int v1 = this.g;
        int v2 = this.i;
        if(v <= v1 - v2 && v >= 0) {
            this.i = v2 + v;
            return;
        }
        InputStream inputStream0 = this.e;
        if(v < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int v3 = this.k;
        int v4 = v3 + v2;
        int v5 = this.l;
        if(v4 + v <= v5) {
            this.k = v4;
            int v6 = v1 - v2;
            this.g = 0;
            this.i = 0;
            while(v6 < v) {
                try {
                    try {
                        long v7 = (long)(v - v6);
                        v8 = inputStream0.skip(v7);
                        int v9 = Long.compare(v8, 0L);
                    }
                    catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                        invalidProtocolBufferException0.setThrownFromInputStream();
                        throw invalidProtocolBufferException0;
                    }
                    if(v9 < 0 || v8 > v7) {
                        throw new IllegalStateException(inputStream0.getClass() + "#skip returned invalid result: " + v8 + "\nThe InputStream implementation is buggy.");
                    }
                    if(v9 == 0) {
                        break;
                    }
                    v6 += (int)v8;
                    continue;
                }
                catch(Throwable throwable0) {
                }
                this.k += v6;
                this.h();
                throw throwable0;
            }
            this.k += v6;
            this.h();
            if(v6 < v) {
                int v10 = this.g - this.i;
                this.i = this.g;
                this.i(1);
                while(true) {
                    v11 = v - v10;
                    int v12 = this.g;
                    if(v11 <= v12) {
                        break;
                    }
                    v10 += v12;
                    this.i = v12;
                    this.i(1);
                }
                this.i = v11;
            }
            return;
        }
        this.skipRawBytes(v5 - v3 - v2);
        throw InvalidProtocolBufferException.truncatedMessage();
    }
}

