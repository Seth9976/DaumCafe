package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.io.InputStream;

public abstract class b implements I1 {
    public b() {
        super();
    }

    public final String a(String s) {
        return "Reading " + this.getClass().getName() + " from a " + s + " threw an IOException (should never happen).";
    }

    public abstract S0 b(c arg1);

    @Override  // androidx.glance.appwidget.protobuf.I1
    public abstract J1 build();

    @Override  // androidx.glance.appwidget.protobuf.I1
    public abstract J1 buildPartial();

    @Override  // androidx.glance.appwidget.protobuf.I1
    public abstract I1 clear();

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 clone() {
        return this.clone();
    }

    public abstract b clone();

    @Override
    public Object clone() {
        return this.clone();
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public abstract J1 getDefaultInstanceForType();

    @Override  // androidx.glance.appwidget.protobuf.I1
    public abstract boolean isInitialized();

    @Override  // androidx.glance.appwidget.protobuf.I1
    public boolean mergeDelimitedFrom(InputStream inputStream0) {
        return this.mergeDelimitedFrom(inputStream0, A0.getEmptyRegistry());
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public boolean mergeDelimitedFrom(InputStream inputStream0, A0 a00) {
        int v = inputStream0.read();
        if(v == -1) {
            return false;
        }
        this.mergeFrom(new a(inputStream0, A.readRawVarint32(v, inputStream0)), a00);
        return true;
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(A a0) {
        return this.mergeFrom(a0);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(A a0, A0 a00) {
        return this.mergeFrom(a0, a00);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(ByteString byteString0) {
        return this.mergeFrom(byteString0);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(ByteString byteString0, A0 a00) {
        return this.mergeFrom(byteString0, a00);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(J1 j10) {
        return this.mergeFrom(j10);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(InputStream inputStream0) {
        return this.mergeFrom(inputStream0);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(InputStream inputStream0, A0 a00) {
        return this.mergeFrom(inputStream0, a00);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(byte[] arr_b) {
        return this.mergeFrom(arr_b);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(byte[] arr_b, int v, int v1) {
        return this.mergeFrom(arr_b, v, v1);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(byte[] arr_b, int v, int v1, A0 a00) {
        return this.mergeFrom(arr_b, v, v1, a00);
    }

    @Override  // androidx.glance.appwidget.protobuf.I1
    public I1 mergeFrom(byte[] arr_b, A0 a00) {
        return this.mergeFrom(arr_b, a00);
    }

    public b mergeFrom(A a0) {
        return this.mergeFrom(a0, A0.getEmptyRegistry());
    }

    public abstract b mergeFrom(A arg1, A0 arg2);

    public b mergeFrom(ByteString byteString0) {
        try {
            A a0 = byteString0.newCodedInput();
            this.mergeFrom(a0);
            a0.checkLastTagWas(0);
            return this;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.a("ByteString"), iOException0);
        }
    }

    public b mergeFrom(ByteString byteString0, A0 a00) {
        try {
            A a0 = byteString0.newCodedInput();
            this.mergeFrom(a0, a00);
            a0.checkLastTagWas(0);
            return this;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.a("ByteString"), iOException0);
        }
    }

    public b mergeFrom(J1 j10) {
        if(!this.getDefaultInstanceForType().getClass().isInstance(j10)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        return this.b(((c)j10));
    }

    public b mergeFrom(InputStream inputStream0) {
        A a0 = A.newInstance(inputStream0);
        this.mergeFrom(a0);
        a0.checkLastTagWas(0);
        return this;
    }

    public b mergeFrom(InputStream inputStream0, A0 a00) {
        A a0 = A.newInstance(inputStream0);
        this.mergeFrom(a0, a00);
        a0.checkLastTagWas(0);
        return this;
    }

    public b mergeFrom(byte[] arr_b) {
        return this.mergeFrom(arr_b, 0, arr_b.length);
    }

    public b mergeFrom(byte[] arr_b, int v, int v1) {
        try {
            A a0 = A.newInstance(arr_b, v, v1);
            this.mergeFrom(a0);
            a0.checkLastTagWas(0);
            return this;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.a("byte array"), iOException0);
        }
    }

    public b mergeFrom(byte[] arr_b, int v, int v1, A0 a00) {
        try {
            A a0 = A.newInstance(arr_b, v, v1);
            this.mergeFrom(a0, a00);
            a0.checkLastTagWas(0);
            return this;
        }
        catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
            throw invalidProtocolBufferException0;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.a("byte array"), iOException0);
        }
    }

    public b mergeFrom(byte[] arr_b, A0 a00) {
        return this.mergeFrom(arr_b, 0, arr_b.length, a00);
    }
}

