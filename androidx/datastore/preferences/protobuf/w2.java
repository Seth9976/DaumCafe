package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

public final class w2 {
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;
    public static final w2 f;

    static {
        w2.f = new w2(0, new int[0], new Object[0], false);
    }

    public w2(int v, int[] arr_v, Object[] arr_object, boolean z) {
        super();
        this.d = -1;
        this.a = v;
        this.b = arr_v;
        this.c = arr_object;
        this.e = z;
    }

    public final void a(int v) {
        int[] arr_v = this.b;
        if(v > arr_v.length) {
            int v1 = this.a / 2 + this.a;
            if(v1 >= v) {
                v = v1;
            }
            if(v < 8) {
                v = 8;
            }
            this.b = Arrays.copyOf(arr_v, v);
            this.c = Arrays.copyOf(this.c, v);
        }
    }

    public static w2 b() {
        return new w2(0, new int[8], new Object[8], true);
    }

    public final void c(int v, Object object0) {
        if(!this.e) {
            throw new UnsupportedOperationException();
        }
        this.a(this.a + 1);
        int v1 = this.a;
        this.b[v1] = v;
        this.c[v1] = object0;
        this.a = v1 + 1;
    }

    public static void d(int v, Object object0, I2 i20) {
        switch(v & 7) {
            case 0: {
                ((L)i20).writeInt64(v >>> 3, ((long)(((Long)object0))));
                return;
            }
            case 1: {
                ((L)i20).writeFixed64(v >>> 3, ((long)(((Long)object0))));
                return;
            }
            case 2: {
                ((L)i20).writeBytes(v >>> 3, ((ByteString)object0));
                return;
            }
            case 3: {
                if(((L)i20).fieldOrder() == Writer.FieldOrder.ASCENDING) {
                    ((L)i20).writeStartGroup(v >>> 3);
                    ((w2)object0).writeTo(((L)i20));
                    ((L)i20).writeEndGroup(v >>> 3);
                    return;
                }
                ((L)i20).writeEndGroup(v >>> 3);
                ((w2)object0).writeTo(((L)i20));
                ((L)i20).writeStartGroup(v >>> 3);
                return;
            }
            case 5: {
                ((L)i20).writeFixed32(v >>> 3, ((int)(((Integer)object0))));
                return;
            }
            default: {
                throw new RuntimeException(InvalidProtocolBufferException.invalidWireType());
            }
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w2)) {
            return false;
        }
        int v = this.a;
        if(v == ((w2)object0).a) {
            int[] arr_v = this.b;
            int[] arr_v1 = ((w2)object0).b;
            for(int v1 = 0; v1 < v; ++v1) {
                if(arr_v[v1] != arr_v1[v1]) {
                    return false;
                }
            }
            Object[] arr_object = this.c;
            Object[] arr_object1 = ((w2)object0).c;
            int v2 = this.a;
            for(int v3 = 0; v3 < v2; ++v3) {
                if(!arr_object[v3].equals(arr_object1[v3])) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static w2 getDefaultInstance() {
        return w2.f;
    }

    public int getSerializedSize() {
        int v = this.d;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.a; ++v1) {
            int v3 = this.b[v1];
            int v4 = v3 >>> 3;
            switch(v3 & 7) {
                case 0: {
                    v2 = J.computeUInt64Size(v4, ((long)(((Long)this.c[v1])))) + v2;
                    break;
                }
                case 1: {
                    v2 = J.computeFixed64Size(v4, ((long)(((Long)this.c[v1])))) + v2;
                    break;
                }
                case 2: {
                    v2 = J.computeBytesSize(v4, ((ByteString)this.c[v1])) + v2;
                    break;
                }
                case 3: {
                    v2 = ((w2)this.c[v1]).getSerializedSize() + J.computeTagSize(v4) * 2 + v2;
                    break;
                }
                case 5: {
                    v2 = J.computeFixed32Size(v4, ((int)(((Integer)this.c[v1])))) + v2;
                    break;
                }
                default: {
                    throw new IllegalStateException(InvalidProtocolBufferException.invalidWireType());
                }
            }
        }
        this.d = v2;
        return v2;
    }

    public int getSerializedSizeAsMessageSet() {
        int v = this.d;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.a; ++v1) {
            v2 += J.computeRawMessageSetExtensionSize(H2.getTagFieldNumber(this.b[v1]), ((ByteString)this.c[v1]));
        }
        this.d = v2;
        return v2;
    }

    @Override
    public int hashCode() {
        int v = this.a;
        int[] arr_v = this.b;
        int v2 = 17;
        int v4 = 17;
        for(int v3 = 0; v3 < v; ++v3) {
            v4 = v4 * 0x1F + arr_v[v3];
        }
        Object[] arr_object = this.c;
        int v5 = this.a;
        for(int v1 = 0; v1 < v5; ++v1) {
            v2 = v2 * 0x1F + arr_object[v1].hashCode();
        }
        return ((v + 0x20F) * 0x1F + v4) * 0x1F + v2;
    }

    public void makeImmutable() {
        if(this.e) {
            this.e = false;
        }
    }

    public void writeAsMessageSetTo(J j0) {
        for(int v = 0; v < this.a; ++v) {
            j0.writeRawMessageSetExtension(H2.getTagFieldNumber(this.b[v]), ((ByteString)this.c[v]));
        }
    }

    public void writeTo(I2 i20) {
        if(this.a == 0) {
            return;
        }
        if(((L)i20).fieldOrder() == Writer.FieldOrder.ASCENDING) {
            for(int v = 0; v < this.a; ++v) {
                w2.d(this.b[v], this.c[v], ((L)i20));
            }
            return;
        }
        for(int v1 = this.a - 1; v1 >= 0; --v1) {
            w2.d(this.b[v1], this.c[v1], ((L)i20));
        }
    }

    public void writeTo(J j0) {
        for(int v = 0; v < this.a; ++v) {
            int v1 = this.b[v];
            int v2 = v1 >>> 3;
            switch(v1 & 7) {
                case 0: {
                    j0.writeUInt64(v2, ((long)(((Long)this.c[v]))));
                    break;
                }
                case 1: {
                    j0.writeFixed64(v2, ((long)(((Long)this.c[v]))));
                    break;
                }
                case 2: {
                    j0.writeBytes(v2, ((ByteString)this.c[v]));
                    break;
                }
                case 3: {
                    j0.writeTag(v2, 3);
                    ((w2)this.c[v]).writeTo(j0);
                    j0.writeTag(v2, 4);
                    break;
                }
                case 5: {
                    j0.writeFixed32(v2, ((int)(((Integer)this.c[v]))));
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
    }
}

