package androidx.datastore.preferences.protobuf;

public abstract class i {
    public static volatile int a = 100;

    public static int A(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.J(arr_b, v1, h0);
        ((v1)i10).addLong(-(h0.long1 & 1L) ^ h0.long1 >>> 1);
        while(v3 < v2) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            v3 = i.J(arr_b, v4, h0);
            ((v1)i10).addLong(-(h0.long1 & 1L) ^ h0.long1 >>> 1);
        }
        return v3;
    }

    public static int B(byte[] arr_b, int v, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1;
        if(v2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if(v2 == 0) {
            h0.object1 = "";
            return v1;
        }
        h0.object1 = new String(arr_b, v1, v2, j1.a);
        return v1 + v2;
    }

    public static int C(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.H(arr_b, v1, h0);
        int v4 = h0.int1;
        if(v4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if(v4 == 0) {
            i10.add("");
            goto label_8;
        }
        else {
            i10.add(new String(arr_b, v3, v4, j1.a));
        }
    alab1:
        while(true) {
            v3 += v4;
            while(true) {
            label_8:
                if(v3 >= v2) {
                    break alab1;
                }
                int v5 = i.H(arr_b, v3, h0);
                if(v != h0.int1) {
                    break alab1;
                }
                v3 = i.H(arr_b, v5, h0);
                v4 = h0.int1;
                if(v4 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                if(v4 != 0) {
                    i10.add(new String(arr_b, v3, v4, j1.a));
                    break;
                }
                i10.add("");
            }
        }
        return v3;
    }

    public static int D(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.H(arr_b, v1, h0);
        int v4 = h0.int1;
        if(v4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if(v4 == 0) {
            i10.add("");
            goto label_10;
        }
        int v5 = v3 + v4;
        if(F2.a.l(0, arr_b, v3, v5) != 0) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        i10.add(new String(arr_b, v3, v4, j1.a));
    alab1:
        while(true) {
            v3 = v5;
            while(true) {
            label_10:
                if(v3 >= v2) {
                    return v3;
                }
                int v6 = i.H(arr_b, v3, h0);
                if(v != h0.int1) {
                    return v3;
                }
                v3 = i.H(arr_b, v6, h0);
                int v7 = h0.int1;
                if(v7 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                if(v7 != 0) {
                    v5 = v3 + v7;
                    if(F2.a.l(0, arr_b, v3, v5) != 0) {
                        break alab1;
                    }
                    i10.add(new String(arr_b, v3, v7, j1.a));
                    break;
                }
                i10.add("");
            }
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public static int E(byte[] arr_b, int v, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1;
        if(v2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if(v2 == 0) {
            h0.object1 = "";
            return v1;
        }
        h0.object1 = F2.a.e(arr_b, v1, v2);
        return v1 + v2;
    }

    public static int F(int v, byte[] arr_b, int v1, int v2, w2 w20, h h0) {
        if(v >>> 3 != 0) {
            switch(v & 7) {
                case 0: {
                    int v10 = i.J(arr_b, v1, h0);
                    w20.c(v, h0.long1);
                    return v10;
                }
                case 1: {
                    w20.c(v, i.i(v1, arr_b));
                    return v1 + 8;
                }
                case 2: {
                    int v8 = i.H(arr_b, v1, h0);
                    int v9 = h0.int1;
                    if(v9 < 0) {
                        throw InvalidProtocolBufferException.negativeSize();
                    }
                    if(v9 > arr_b.length - v8) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    if(v9 == 0) {
                        w20.c(v, ByteString.EMPTY);
                        return v8;
                    }
                    w20.c(v, ByteString.copyFrom(arr_b, v8, v9));
                    return v8 + v9;
                }
                case 3: {
                    w2 w21 = w2.b();
                    int v3 = v & -8 | 4;
                    int v4 = h0.recursionDepth + 1;
                    h0.recursionDepth = v4;
                    if(v4 >= i.a) {
                        throw InvalidProtocolBufferException.recursionLimitExceeded();
                    }
                    int v5 = 0;
                    while(v1 < v2) {
                        int v6 = i.H(arr_b, v1, h0);
                        int v7 = h0.int1;
                        if(v7 == v3) {
                            v5 = v7;
                            v1 = v6;
                            break;
                        }
                        v5 = v7;
                        v1 = i.F(v7, arr_b, v6, v2, w21, h0);
                    }
                    --h0.recursionDepth;
                    if(v1 > v2 || v5 != v3) {
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    w20.c(v, w21);
                    return v1;
                }
                case 5: {
                    w20.c(v, i.g(v1, arr_b));
                    return v1 + 4;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidTag();
                }
            }
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public static int G(int v, byte[] arr_b, int v1, h h0) {
        int v2 = arr_b[v1];
        if(v2 >= 0) {
            h0.int1 = v & 0x7F | v2 << 7;
            return v1 + 1;
        }
        int v3 = v & 0x7F | (v2 & 0x7F) << 7;
        int v4 = arr_b[v1 + 1];
        if(v4 >= 0) {
            h0.int1 = v3 | v4 << 14;
            return v1 + 2;
        }
        int v5 = v3 | (v4 & 0x7F) << 14;
        int v6 = arr_b[v1 + 2];
        if(v6 >= 0) {
            h0.int1 = v5 | v6 << 21;
            return v1 + 3;
        }
        int v7 = v5 | (v6 & 0x7F) << 21;
        int v8 = v1 + 4;
        int v9 = arr_b[v1 + 3];
        if(v9 >= 0) {
            h0.int1 = v7 | v9 << 28;
            return v8;
        }
        while(arr_b[v8] < 0) {
            ++v8;
        }
        h0.int1 = v7 | (v9 & 0x7F) << 28;
        return v8 + 1;
    }

    public static int H(byte[] arr_b, int v, h h0) {
        int v1 = arr_b[v];
        if(v1 >= 0) {
            h0.int1 = v1;
            return v + 1;
        }
        return i.G(v1, arr_b, v + 1, h0);
    }

    public static int I(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.H(arr_b, v1, h0);
        ((Z0)i10).addInt(h0.int1);
        while(v3 < v2) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            v3 = i.H(arr_b, v4, h0);
            ((Z0)i10).addInt(h0.int1);
        }
        return v3;
    }

    public static int J(byte[] arr_b, int v, h h0) {
        long v1 = (long)arr_b[v];
        if(v1 >= 0L) {
            h0.long1 = v1;
            return v + 1;
        }
        int v2 = v + 2;
        int v3 = arr_b[v + 1];
        long v4 = v1 & 0x7FL | ((long)(v3 & 0x7F)) << 7;
        int v5 = 7;
        while(v3 < 0) {
            int v6 = arr_b[v2];
            v5 += 7;
            v4 |= ((long)(v6 & 0x7F)) << v5;
            v3 = v6;
            ++v2;
        }
        h0.long1 = v4;
        return v2;
    }

    public static int K(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.J(arr_b, v1, h0);
        ((v1)i10).addLong(h0.long1);
        while(v3 < v2) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            v3 = i.J(arr_b, v4, h0);
            ((v1)i10).addLong(h0.long1);
        }
        return v3;
    }

    public static int L(Object object0, f2 f20, byte[] arr_b, int v, int v1, int v2, h h0) {
        int v3 = h0.recursionDepth + 1;
        h0.recursionDepth = v3;
        if(v3 >= i.a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int v4 = ((N1)f20).y(object0, arr_b, v, v1, v2, h0);
        --h0.recursionDepth;
        h0.object1 = object0;
        return v4;
    }

    public static int M(Object object0, f2 f20, byte[] arr_b, int v, int v1, h h0) {
        int v2 = v + 1;
        int v3 = arr_b[v];
        if(v3 < 0) {
            v2 = i.G(v3, arr_b, v2, h0);
            v3 = h0.int1;
        }
        if(v3 < 0 || v3 > v1 - v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int v4 = h0.recursionDepth + 1;
        h0.recursionDepth = v4;
        if(v4 >= i.a) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int v5 = v3 + v2;
        f20.mergeFrom(object0, arr_b, v2, v5, h0);
        --h0.recursionDepth;
        h0.object1 = object0;
        return v5;
    }

    public static int N(int v, byte[] arr_b, int v1, int v2, h h0) {
        if(v >>> 3 != 0) {
            switch(v & 7) {
                case 0: {
                    return i.J(arr_b, v1, h0);
                }
                case 1: {
                    return v1 + 8;
                }
                case 2: {
                    return i.H(arr_b, v1, h0) + h0.int1;
                }
                case 3: {
                    int v3 = v & -8 | 4;
                    int v4 = 0;
                    while(v1 < v2) {
                        v1 = i.H(arr_b, v1, h0);
                        v4 = h0.int1;
                        if(v4 == v3) {
                            break;
                        }
                        v1 = i.N(v4, arr_b, v1, v2, h0);
                    }
                    if(v1 > v2 || v4 != v3) {
                        throw InvalidProtocolBufferException.parseFailure();
                    }
                    return v1;
                }
                case 5: {
                    return v1 + 4;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidTag();
                }
            }
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public static int a(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.J(arr_b, v1, h0);
        ((j)i10).addBoolean(Long.compare(h0.long1, 0L) != 0);
        while(v3 < v2) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            v3 = i.J(arr_b, v4, h0);
            ((j)i10).addBoolean(h0.long1 != 0L);
        }
        return v3;
    }

    public static int b(byte[] arr_b, int v, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1;
        if(v2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if(v2 > arr_b.length - v1) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if(v2 == 0) {
            h0.object1 = ByteString.EMPTY;
            return v1;
        }
        h0.object1 = ByteString.copyFrom(arr_b, v1, v2);
        return v1 + v2;
    }

    public static int c(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.H(arr_b, v1, h0);
        int v4 = h0.int1;
        if(v4 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if(v4 > arr_b.length - v3) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if(v4 == 0) {
            i10.add(ByteString.EMPTY);
            goto label_9;
        }
        else {
            i10.add(ByteString.copyFrom(arr_b, v3, v4));
        }
    alab1:
        while(true) {
            v3 += v4;
            while(true) {
            label_9:
                if(v3 >= v2) {
                    return v3;
                }
                int v5 = i.H(arr_b, v3, h0);
                if(v != h0.int1) {
                    return v3;
                }
                v3 = i.H(arr_b, v5, h0);
                v4 = h0.int1;
                if(v4 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                if(v4 > arr_b.length - v3) {
                    break alab1;
                }
                if(v4 != 0) {
                    i10.add(ByteString.copyFrom(arr_b, v3, v4));
                    break;
                }
                i10.add(ByteString.EMPTY);
            }
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static double d(int v, byte[] arr_b) {
        return Double.longBitsToDouble(i.i(v, arr_b));
    }

    public static int e(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        ((v0)i10).addDouble(i.d(v1, arr_b));
        int v3;
        for(v3 = v1 + 8; v3 < v2; v3 = v4 + 8) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            ((v0)i10).addDouble(Double.longBitsToDouble(i.i(v4, arr_b)));
        }
        return v3;
    }

    public static int f(int v, byte[] arr_b, int v1, int v2, Object object0, J1 j10, v2 v20, h h0) {
        int v3;
        X0 x00 = h0.extensionRegistry.findLiteExtensionByNumber(j10, v >>> 3);
        if(x00 == null) {
            return i.F(v, arr_b, v1, v2, N1.h(object0), h0);
        }
        Object object1 = null;
        ((U0)object0).t();
        O0 o00 = ((U0)object0).extensions;
        W0 w00 = x00.d;
        boolean z = true;
        if(w00.isRepeated() && w00.isPacked()) {
            switch(g.a[x00.getLiteType().ordinal()]) {
                case 1: {
                    v0 v00 = new v0(new double[10], 0, true);
                    v3 = i.r(arr_b, v1, v00, h0);
                    o00.setField(w00, v00);
                    return v3;
                }
                case 2: {
                    Q0 q00 = new Q0(new float[10], 0, true);
                    v3 = i.u(arr_b, v1, q00, h0);
                    o00.setField(w00, q00);
                    return v3;
                }
                case 3: 
                case 4: {
                    v1 v10 = new v1();
                    v3 = i.y(arr_b, v1, v10, h0);
                    o00.setField(w00, v10);
                    return v3;
                }
                case 5: 
                case 6: {
                    Z0 z00 = new Z0();
                    v3 = i.x(arr_b, v1, z00, h0);
                    o00.setField(w00, z00);
                    return v3;
                }
                case 7: 
                case 8: {
                    v1 v11 = new v1();
                    v3 = i.t(arr_b, v1, v11, h0);
                    o00.setField(w00, v11);
                    return v3;
                }
                case 9: 
                case 10: {
                    Z0 z01 = new Z0();
                    v3 = i.s(arr_b, v1, z01, h0);
                    o00.setField(w00, z01);
                    return v3;
                }
                case 11: {
                    j j0 = new j(new boolean[10], 0, true);
                    v3 = i.q(arr_b, v1, j0, h0);
                    o00.setField(w00, j0);
                    return v3;
                }
                case 12: {
                    Z0 z02 = new Z0();
                    v3 = i.v(arr_b, v1, z02, h0);
                    o00.setField(w00, z02);
                    return v3;
                }
                case 13: {
                    v1 v12 = new v1();
                    v3 = i.w(arr_b, v1, v12, h0);
                    o00.setField(w00, v12);
                    return v3;
                }
                case 14: {
                    Z0 z03 = new Z0();
                    v3 = i.x(arr_b, v1, z03, h0);
                    h2.z(((U0)object0), v >>> 3, z03, w00.getEnumType(), null, v20);
                    o00.setField(w00, z03);
                    return v3;
                }
                default: {
                    throw new IllegalStateException("Type cannot be packed: " + w00.getLiteType());
                }
            }
        }
        if(x00.getLiteType() == WireFormat.FieldType.ENUM) {
            v1 = i.H(arr_b, v1, h0);
            if(w00.getEnumType().findValueByNumber(h0.int1) == null) {
                h2.D(((U0)object0), v >>> 3, h0.int1, null, v20);
                return v1;
            }
            object1 = h0.int1;
        }
        else {
            switch(g.a[x00.getLiteType().ordinal()]) {
                case 1: {
                    object1 = i.d(v1, arr_b);
                    v1 += 8;
                    break;
                }
                case 2: {
                    object1 = i.k(v1, arr_b);
                    v1 += 4;
                    break;
                }
                case 3: 
                case 4: {
                    v1 = i.J(arr_b, v1, h0);
                    object1 = h0.long1;
                    break;
                }
                case 5: 
                case 6: {
                    v1 = i.H(arr_b, v1, h0);
                    object1 = h0.int1;
                    break;
                }
                case 7: 
                case 8: {
                    object1 = i.i(v1, arr_b);
                    v1 += 8;
                    break;
                }
                case 9: 
                case 10: {
                    object1 = i.g(v1, arr_b);
                    v1 += 4;
                    break;
                }
                case 11: {
                    v1 = i.J(arr_b, v1, h0);
                    if(h0.long1 == 0L) {
                        z = false;
                    }
                    object1 = Boolean.valueOf(z);
                    break;
                }
                case 12: {
                    v1 = i.H(arr_b, v1, h0);
                    object1 = (int)(-(h0.int1 & 1) ^ h0.int1 >>> 1);
                    break;
                }
                case 13: {
                    v1 = i.J(arr_b, v1, h0);
                    object1 = (long)(-(h0.long1 & 1L) ^ h0.long1 >>> 1);
                    break;
                }
                case 14: {
                    throw new IllegalStateException("Shouldn\'t reach here.");
                }
                case 15: {
                    v1 = i.b(arr_b, v1, h0);
                    object1 = h0.object1;
                    break;
                }
                case 16: {
                    v1 = i.B(arr_b, v1, h0);
                    object1 = h0.object1;
                    break;
                }
                case 17: {
                    int v4 = v >>> 3 << 3 | 4;
                    f2 f20 = X1.getInstance().schemaFor(x00.getMessageDefaultInstance().getClass());
                    if(x00.isRepeated()) {
                        v3 = i.m(f20, arr_b, v1, v2, v4, h0);
                        o00.addRepeatedField(w00, h0.object1);
                        return v3;
                    }
                    Object object2 = o00.getField(w00);
                    if(object2 == null) {
                        object2 = f20.newInstance();
                        o00.setField(w00, object2);
                    }
                    return i.L(object2, f20, arr_b, v1, v2, v4, h0);
                }
                case 18: {
                    f2 f21 = X1.getInstance().schemaFor(x00.getMessageDefaultInstance().getClass());
                    if(x00.isRepeated()) {
                        v3 = i.o(f21, arr_b, v1, v2, h0);
                        o00.addRepeatedField(w00, h0.object1);
                        return v3;
                    }
                    Object object3 = o00.getField(w00);
                    if(object3 == null) {
                        object3 = f21.newInstance();
                        o00.setField(w00, object3);
                    }
                    return i.M(object3, f21, arr_b, v1, v2, h0);
                }
            }
        }
        if(x00.isRepeated()) {
            o00.addRepeatedField(w00, object1);
            return v1;
        }
        o00.setField(w00, object1);
        return v1;
    }

    public static int g(int v, byte[] arr_b) {
        return (arr_b[v + 3] & 0xFF) << 24 | (arr_b[v] & 0xFF | (arr_b[v + 1] & 0xFF) << 8 | (arr_b[v + 2] & 0xFF) << 16);
    }

    public static int h(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        ((Z0)i10).addInt(i.g(v1, arr_b));
        int v3;
        for(v3 = v1 + 4; v3 < v2; v3 = v4 + 4) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            ((Z0)i10).addInt(i.g(v4, arr_b));
        }
        return v3;
    }

    public static long i(int v, byte[] arr_b) {
        return (((long)arr_b[v + 7]) & 0xFFL) << 56 | (((long)arr_b[v]) & 0xFFL | (((long)arr_b[v + 1]) & 0xFFL) << 8 | (((long)arr_b[v + 2]) & 0xFFL) << 16 | (((long)arr_b[v + 3]) & 0xFFL) << 24 | (((long)arr_b[v + 4]) & 0xFFL) << 0x20 | (((long)arr_b[v + 5]) & 0xFFL) << 40 | (((long)arr_b[v + 6]) & 0xFFL) << 0x30);
    }

    public static int j(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        ((v1)i10).addLong(i.i(v1, arr_b));
        int v3;
        for(v3 = v1 + 8; v3 < v2; v3 = v4 + 8) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            ((v1)i10).addLong(i.i(v4, arr_b));
        }
        return v3;
    }

    public static float k(int v, byte[] arr_b) {
        return Float.intBitsToFloat(i.g(v, arr_b));
    }

    public static int l(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        ((Q0)i10).addFloat(i.k(v1, arr_b));
        int v3;
        for(v3 = v1 + 4; v3 < v2; v3 = v4 + 4) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            ((Q0)i10).addFloat(Float.intBitsToFloat(i.g(v4, arr_b)));
        }
        return v3;
    }

    public static int m(f2 f20, byte[] arr_b, int v, int v1, int v2, h h0) {
        Object object0 = f20.newInstance();
        int v3 = i.L(object0, f20, arr_b, v, v1, v2, h0);
        f20.makeImmutable(object0);
        h0.object1 = object0;
        return v3;
    }

    public static int n(f2 f20, int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = v & -8 | 4;
        int v4 = i.m(f20, arr_b, v1, v2, v3, h0);
        i10.add(h0.object1);
        while(v4 < v2) {
            int v5 = i.H(arr_b, v4, h0);
            if(v != h0.int1) {
                break;
            }
            v4 = i.m(f20, arr_b, v5, v2, v3, h0);
            i10.add(h0.object1);
        }
        return v4;
    }

    public static int o(f2 f20, byte[] arr_b, int v, int v1, h h0) {
        Object object0 = f20.newInstance();
        int v2 = i.M(object0, f20, arr_b, v, v1, h0);
        f20.makeImmutable(object0);
        h0.object1 = object0;
        return v2;
    }

    public static int p(f2 f20, int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.o(f20, arr_b, v1, v2, h0);
        i10.add(h0.object1);
        while(v3 < v2) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            v3 = i.o(f20, arr_b, v4, v2, h0);
            i10.add(h0.object1);
        }
        return v3;
    }

    public static int q(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            v1 = i.J(arr_b, v1, h0);
            ((j)i10).addBoolean(h0.long1 != 0L);
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static int r(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            ((v0)i10).addDouble(Double.longBitsToDouble(i.i(v1, arr_b)));
            v1 += 8;
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static int s(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            ((Z0)i10).addInt(i.g(v1, arr_b));
            v1 += 4;
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static void setRecursionLimit(int v) {
        i.a = v;
    }

    public static int t(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            ((v1)i10).addLong(i.i(v1, arr_b));
            v1 += 8;
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static int u(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            ((Q0)i10).addFloat(Float.intBitsToFloat(i.g(v1, arr_b)));
            v1 += 4;
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static int v(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            v1 = i.H(arr_b, v1, h0);
            ((Z0)i10).addInt(-(h0.int1 & 1) ^ h0.int1 >>> 1);
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static int w(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            v1 = i.J(arr_b, v1, h0);
            ((v1)i10).addLong(-(h0.long1 & 1L) ^ h0.long1 >>> 1);
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static int x(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            v1 = i.H(arr_b, v1, h0);
            ((Z0)i10).addInt(h0.int1);
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static int y(byte[] arr_b, int v, i1 i10, h h0) {
        int v1 = i.H(arr_b, v, h0);
        int v2 = h0.int1 + v1;
        while(v1 < v2) {
            v1 = i.J(arr_b, v1, h0);
            ((v1)i10).addLong(h0.long1);
        }
        if(v1 != v2) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        return v1;
    }

    public static int z(int v, byte[] arr_b, int v1, int v2, i1 i10, h h0) {
        int v3 = i.H(arr_b, v1, h0);
        ((Z0)i10).addInt(-(h0.int1 & 1) ^ h0.int1 >>> 1);
        while(v3 < v2) {
            int v4 = i.H(arr_b, v3, h0);
            if(v != h0.int1) {
                break;
            }
            v3 = i.H(arr_b, v4, h0);
            ((Z0)i10).addInt(-(h0.int1 & 1) ^ h0.int1 >>> 1);
        }
        return v3;
    }
}

