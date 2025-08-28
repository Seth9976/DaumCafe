package com.google.common.hash;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public interface u extends U {
    s hash();

    @Override
    @Deprecated
    int hashCode();

    @Override  // com.google.common.hash.U
    default U putBoolean(boolean z) {
        return this.putBoolean(z);
    }

    u putBoolean(boolean arg1);

    @Override  // com.google.common.hash.U
    default U putByte(byte b) {
        return this.putByte(b);
    }

    u putByte(byte arg1);

    @Override  // com.google.common.hash.U
    default U putBytes(ByteBuffer byteBuffer0) {
        return this.putBytes(byteBuffer0);
    }

    @Override  // com.google.common.hash.U
    default U putBytes(byte[] arr_b) {
        return this.putBytes(arr_b);
    }

    @Override  // com.google.common.hash.U
    default U putBytes(byte[] arr_b, int v, int v1) {
        return this.putBytes(arr_b, v, v1);
    }

    u putBytes(ByteBuffer arg1);

    u putBytes(byte[] arg1);

    u putBytes(byte[] arg1, int arg2, int arg3);

    @Override  // com.google.common.hash.U
    default U putChar(char c) {
        return this.putChar(c);
    }

    u putChar(char arg1);

    @Override  // com.google.common.hash.U
    default U putDouble(double f) {
        return this.putDouble(f);
    }

    u putDouble(double arg1);

    @Override  // com.google.common.hash.U
    default U putFloat(float f) {
        return this.putFloat(f);
    }

    u putFloat(float arg1);

    @Override  // com.google.common.hash.U
    default U putInt(int v) {
        return this.putInt(v);
    }

    u putInt(int arg1);

    @Override  // com.google.common.hash.U
    default U putLong(long v) {
        return this.putLong(v);
    }

    u putLong(long arg1);

    u putObject(Object arg1, Funnel arg2);

    @Override  // com.google.common.hash.U
    default U putShort(short v) {
        return this.putShort(v);
    }

    u putShort(short arg1);

    @Override  // com.google.common.hash.U
    default U putString(CharSequence charSequence0, Charset charset0) {
        return this.putString(charSequence0, charset0);
    }

    u putString(CharSequence arg1, Charset arg2);

    @Override  // com.google.common.hash.U
    default U putUnencodedChars(CharSequence charSequence0) {
        return this.putUnencodedChars(charSequence0);
    }

    u putUnencodedChars(CharSequence arg1);
}

