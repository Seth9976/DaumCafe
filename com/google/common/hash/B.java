package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class b implements u {
    public final u[] a;
    public final c b;

    public b(c c0, u[] arr_u) {
        super();
        this.b = c0;
        this.a = arr_u;
    }

    @Override  // com.google.common.hash.u
    public s hash() {
        byte[] arr_b = new byte[((w)this.b).bits() / 8];
        u[] arr_u = this.a;
        int v1 = 0;
        for(int v = 0; v < arr_u.length; ++v) {
            s s0 = arr_u[v].hash();
            v1 += s0.writeBytesTo(arr_b, v1, s0.bits() / 8);
        }
        return s.fromBytesNoCopy(arr_b);
    }

    @Override  // com.google.common.hash.u
    public U putBoolean(boolean z) {
        return this.putBoolean(z);
    }

    @Override  // com.google.common.hash.u
    public u putBoolean(boolean z) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putBoolean(z);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putByte(byte b) {
        return this.putByte(b);
    }

    @Override  // com.google.common.hash.u
    public u putByte(byte b) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putByte(b);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putBytes(ByteBuffer byteBuffer0) {
        return this.putBytes(byteBuffer0);
    }

    @Override  // com.google.common.hash.u
    public U putBytes(byte[] arr_b) {
        return this.putBytes(arr_b);
    }

    @Override  // com.google.common.hash.u
    public U putBytes(byte[] arr_b, int v, int v1) {
        return this.putBytes(arr_b, v, v1);
    }

    @Override  // com.google.common.hash.u
    public u putBytes(ByteBuffer byteBuffer0) {
        int v = byteBuffer0.position();
        u[] arr_u = this.a;
        for(int v1 = 0; v1 < arr_u.length; ++v1) {
            u u0 = arr_u[v1];
            byteBuffer0.position(v);
            u0.putBytes(byteBuffer0);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public u putBytes(byte[] arr_b) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putBytes(arr_b);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public u putBytes(byte[] arr_b, int v, int v1) {
        u[] arr_u = this.a;
        for(int v2 = 0; v2 < arr_u.length; ++v2) {
            arr_u[v2].putBytes(arr_b, v, v1);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putChar(char c) {
        return this.putChar(c);
    }

    @Override  // com.google.common.hash.u
    public u putChar(char c) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putChar(c);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putDouble(double f) {
        return this.putDouble(f);
    }

    @Override  // com.google.common.hash.u
    public u putDouble(double f) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putDouble(f);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putFloat(float f) {
        return this.putFloat(f);
    }

    @Override  // com.google.common.hash.u
    public u putFloat(float f) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putFloat(f);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putInt(int v) {
        return this.putInt(v);
    }

    @Override  // com.google.common.hash.u
    public u putInt(int v) {
        u[] arr_u = this.a;
        for(int v1 = 0; v1 < arr_u.length; ++v1) {
            arr_u[v1].putInt(v);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putLong(long v) {
        return this.putLong(v);
    }

    @Override  // com.google.common.hash.u
    public u putLong(long v) {
        u[] arr_u = this.a;
        for(int v1 = 0; v1 < arr_u.length; ++v1) {
            arr_u[v1].putLong(v);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public u putObject(Object object0, Funnel funnel0) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putObject(object0, funnel0);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putShort(short v) {
        return this.putShort(v);
    }

    @Override  // com.google.common.hash.u
    public u putShort(short v) {
        u[] arr_u = this.a;
        for(int v1 = 0; v1 < arr_u.length; ++v1) {
            arr_u[v1].putShort(v);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putString(CharSequence charSequence0, Charset charset0) {
        return this.putString(charSequence0, charset0);
    }

    @Override  // com.google.common.hash.u
    public u putString(CharSequence charSequence0, Charset charset0) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putString(charSequence0, charset0);
        }
        return this;
    }

    @Override  // com.google.common.hash.u
    public U putUnencodedChars(CharSequence charSequence0) {
        return this.putUnencodedChars(charSequence0);
    }

    @Override  // com.google.common.hash.u
    public u putUnencodedChars(CharSequence charSequence0) {
        u[] arr_u = this.a;
        for(int v = 0; v < arr_u.length; ++v) {
            arr_u[v].putUnencodedChars(charSequence0);
        }
        return this;
    }
}

