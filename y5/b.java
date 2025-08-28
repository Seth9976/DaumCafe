package Y5;

import com.google.firebase.encoders.proto.Protobuf.IntEncoding;

public final class b {
    public int a;
    public Protobuf.IntEncoding b;

    public b() {
        super();
        this.b = Protobuf.IntEncoding.DEFAULT;
    }

    public e build() {
        return new a(this.a, this.b);
    }

    public static b builder() {
        return new b();
    }

    public b intEncoding(Protobuf.IntEncoding protobuf$IntEncoding0) {
        this.b = protobuf$IntEncoding0;
        return this;
    }

    public b tag(int v) {
        this.a = v;
        return this;
    }
}

