package Y5;

import com.google.firebase.encoders.proto.Protobuf.IntEncoding;

public final class a implements e {
    public final int a;
    public final Protobuf.IntEncoding b;

    public a(int v, Protobuf.IntEncoding protobuf$IntEncoding0) {
        super();
        this.a = v;
        this.b = protobuf$IntEncoding0;
    }

    @Override
    public Class annotationType() {
        return e.class;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof e)) {
            return false;
        }
        int v = ((a)(((e)object0))).tag();
        if(this.a == v) {
            Protobuf.IntEncoding protobuf$IntEncoding0 = ((a)(((e)object0))).intEncoding();
            return this.b.equals(protobuf$IntEncoding0);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return (0xDE0D66 ^ this.a) + (this.b.hashCode() ^ 2041407134);
    }

    @Override  // Y5.e
    public Protobuf.IntEncoding intEncoding() {
        return this.b;
    }

    @Override  // Y5.e
    public int tag() {
        return this.a;
    }

    @Override
    public String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.b + ')';
    }
}

