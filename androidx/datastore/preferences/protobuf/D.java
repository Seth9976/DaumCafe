package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public abstract class d implements V1 {
    public static final A0 a;

    static {
        d.a = A0.getEmptyRegistry();
    }

    public d() {
        super();
    }

    public static void a(J1 j10) {
        if(j10 != null && !((Y0)j10).isInitialized()) {
            throw (j10 instanceof c ? new UninitializedMessageException(((c)j10)) : new UninitializedMessageException(j10)).asInvalidProtocolBufferException().setUnfinishedMessage(j10);
        }
    }

    public J1 parseDelimitedFrom(InputStream inputStream0) {
        return this.parseDelimitedFrom(inputStream0, d.a);
    }

    public J1 parseDelimitedFrom(InputStream inputStream0, A0 a00) {
        J1 j10 = this.parsePartialDelimitedFrom(inputStream0, a00);
        d.a(j10);
        return j10;
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseDelimitedFrom(InputStream inputStream0) {
        return this.parseDelimitedFrom(inputStream0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseDelimitedFrom(InputStream inputStream0, A0 a00) {
        return this.parseDelimitedFrom(inputStream0, a00);
    }

    public J1 parseFrom(A a0) {
        return this.parseFrom(a0, d.a);
    }

    public J1 parseFrom(A a0, A0 a00) {
        J1 j10 = (J1)this.parsePartialFrom(a0, a00);
        d.a(j10);
        return j10;
    }

    public J1 parseFrom(ByteString byteString0) {
        return this.parseFrom(byteString0, d.a);
    }

    public J1 parseFrom(ByteString byteString0, A0 a00) {
        J1 j10 = this.parsePartialFrom(byteString0, a00);
        d.a(j10);
        return j10;
    }

    public J1 parseFrom(InputStream inputStream0) {
        return this.parseFrom(inputStream0, d.a);
    }

    public J1 parseFrom(InputStream inputStream0, A0 a00) {
        J1 j10 = this.parsePartialFrom(inputStream0, a00);
        d.a(j10);
        return j10;
    }

    public J1 parseFrom(ByteBuffer byteBuffer0) {
        return this.parseFrom(byteBuffer0, d.a);
    }

    public J1 parseFrom(ByteBuffer byteBuffer0, A0 a00) {
        A a0 = A.newInstance(byteBuffer0);
        J1 j10 = (J1)this.parsePartialFrom(a0, a00);
        try {
            a0.checkLastTagWas(0);
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0.setUnfinishedMessage(j10);
        }
        d.a(j10);
        return j10;
    }

    public J1 parseFrom(byte[] arr_b) {
        return this.parseFrom(arr_b, d.a);
    }

    public J1 parseFrom(byte[] arr_b, int v, int v1) {
        return this.parseFrom(arr_b, v, v1, d.a);
    }

    public J1 parseFrom(byte[] arr_b, int v, int v1, A0 a00) {
        J1 j10 = this.parsePartialFrom(arr_b, v, v1, a00);
        d.a(j10);
        return j10;
    }

    public J1 parseFrom(byte[] arr_b, A0 a00) {
        return this.parseFrom(arr_b, 0, arr_b.length, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(A a0) {
        return this.parseFrom(a0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(A a0, A0 a00) {
        return this.parseFrom(a0, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(ByteString byteString0) {
        return this.parseFrom(byteString0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(ByteString byteString0, A0 a00) {
        return this.parseFrom(byteString0, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(InputStream inputStream0) {
        return this.parseFrom(inputStream0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(InputStream inputStream0, A0 a00) {
        return this.parseFrom(inputStream0, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(ByteBuffer byteBuffer0) {
        return this.parseFrom(byteBuffer0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(ByteBuffer byteBuffer0, A0 a00) {
        return this.parseFrom(byteBuffer0, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(byte[] arr_b) {
        return this.parseFrom(arr_b);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(byte[] arr_b, int v, int v1) {
        return this.parseFrom(arr_b, v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(byte[] arr_b, int v, int v1, A0 a00) {
        return this.parseFrom(arr_b, v, v1, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parseFrom(byte[] arr_b, A0 a00) {
        return this.parseFrom(arr_b, a00);
    }

    public J1 parsePartialDelimitedFrom(InputStream inputStream0) {
        return this.parsePartialDelimitedFrom(inputStream0, d.a);
    }

    public J1 parsePartialDelimitedFrom(InputStream inputStream0, A0 a00) {
        try {
            int v = inputStream0.read();
            return v == -1 ? null : this.parsePartialFrom(new a(inputStream0, A.readRawVarint32(v, inputStream0)), a00);
        }
        catch(IOException iOException0) {
            throw new InvalidProtocolBufferException(iOException0);
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialDelimitedFrom(InputStream inputStream0) {
        return this.parsePartialDelimitedFrom(inputStream0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialDelimitedFrom(InputStream inputStream0, A0 a00) {
        return this.parsePartialDelimitedFrom(inputStream0, a00);
    }

    public J1 parsePartialFrom(A a0) {
        return (J1)this.parsePartialFrom(a0, d.a);
    }

    public J1 parsePartialFrom(ByteString byteString0) {
        return this.parsePartialFrom(byteString0, d.a);
    }

    public J1 parsePartialFrom(ByteString byteString0, A0 a00) {
        A a0 = byteString0.newCodedInput();
        J1 j10 = (J1)this.parsePartialFrom(a0, a00);
        try {
            a0.checkLastTagWas(0);
            return j10;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0.setUnfinishedMessage(j10);
        }
    }

    public J1 parsePartialFrom(InputStream inputStream0) {
        return this.parsePartialFrom(inputStream0, d.a);
    }

    public J1 parsePartialFrom(InputStream inputStream0, A0 a00) {
        A a0 = A.newInstance(inputStream0);
        J1 j10 = (J1)this.parsePartialFrom(a0, a00);
        try {
            a0.checkLastTagWas(0);
            return j10;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0.setUnfinishedMessage(j10);
        }
    }

    public J1 parsePartialFrom(byte[] arr_b) {
        return this.parsePartialFrom(arr_b, 0, arr_b.length, d.a);
    }

    public J1 parsePartialFrom(byte[] arr_b, int v, int v1) {
        return this.parsePartialFrom(arr_b, v, v1, d.a);
    }

    public J1 parsePartialFrom(byte[] arr_b, int v, int v1, A0 a00) {
        A a0 = A.newInstance(arr_b, v, v1);
        J1 j10 = (J1)this.parsePartialFrom(a0, a00);
        try {
            a0.checkLastTagWas(0);
            return j10;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0.setUnfinishedMessage(j10);
        }
    }

    public J1 parsePartialFrom(byte[] arr_b, A0 a00) {
        return this.parsePartialFrom(arr_b, 0, arr_b.length, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(A a0) {
        return this.parsePartialFrom(a0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public abstract Object parsePartialFrom(A arg1, A0 arg2);

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(ByteString byteString0) {
        return this.parsePartialFrom(byteString0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(ByteString byteString0, A0 a00) {
        return this.parsePartialFrom(byteString0, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(InputStream inputStream0) {
        return this.parsePartialFrom(inputStream0);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(InputStream inputStream0, A0 a00) {
        return this.parsePartialFrom(inputStream0, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(byte[] arr_b) {
        return this.parsePartialFrom(arr_b);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(byte[] arr_b, int v, int v1) {
        return this.parsePartialFrom(arr_b, v, v1);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(byte[] arr_b, int v, int v1, A0 a00) {
        return this.parsePartialFrom(arr_b, v, v1, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.V1
    public Object parsePartialFrom(byte[] arr_b, A0 a00) {
        return this.parsePartialFrom(arr_b, a00);
    }
}

