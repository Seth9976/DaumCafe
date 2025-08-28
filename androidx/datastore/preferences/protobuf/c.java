package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.Map;

public final class C implements a2 {
    public final A a;
    public int b;
    public int c;
    public int d;

    public C(A a0) {
        super();
        this.d = 0;
        j1.a(a0, "input");
        this.a = a0;
        a0.d = this;
    }

    public final void a(Object object0, f2 f20, A0 a00) {
        int v;
        try {
            v = this.c;
            this.c = this.b >>> 3 << 3 | 4;
            f20.mergeFrom(object0, this, a00);
            if(this.b != this.c) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            this.c = v;
        }
        catch(Throwable throwable0) {
            this.c = v;
            throw throwable0;
        }
    }

    public final void b(Object object0, f2 f20, A0 a00) {
        A a0 = this.a;
        int v = a0.readUInt32();
        if(a0.a >= a0.b) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int v1 = a0.pushLimit(v);
        ++a0.a;
        f20.mergeFrom(object0, this, a00);
        a0.checkLastTagWas(0);
        --a0.a;
        a0.popLimit(v1);
    }

    public final Object c(WireFormat.FieldType wireFormat$FieldType0, Class class0, A0 a00) {
        switch(B.a[wireFormat$FieldType0.ordinal()]) {
            case 1: {
                return Boolean.valueOf(this.readBool());
            }
            case 2: {
                return this.readBytes();
            }
            case 3: {
                return this.readDouble();
            }
            case 4: {
                return this.readEnum();
            }
            case 5: {
                return this.readFixed32();
            }
            case 6: {
                return this.readFixed64();
            }
            case 7: {
                return this.readFloat();
            }
            case 8: {
                return this.readInt32();
            }
            case 9: {
                return this.readInt64();
            }
            case 10: {
                return this.readMessage(class0, a00);
            }
            case 11: {
                return this.readSFixed32();
            }
            case 12: {
                return this.readSFixed64();
            }
            case 13: {
                return this.readSInt32();
            }
            case 14: {
                return this.readSInt64();
            }
            case 15: {
                return this.readStringRequireUtf8();
            }
            case 16: {
                return this.readUInt32();
            }
            case 17: {
                return this.readUInt64();
            }
            default: {
                throw new IllegalArgumentException("unsupported field type.");
            }
        }
    }

    public final void d(int v) {
        if(this.a.getTotalBytesRead() != v) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    public final void e(int v) {
        if((this.b & 7) != v) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    public static void f(int v) {
        if((v & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    public static C forCodedInput(A a0) {
        C c0 = a0.d;
        return c0 == null ? new C(a0) : c0;
    }

    public static void g(int v) {
        if((v & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public int getFieldNumber() {
        int v = this.d;
        if(v != 0) {
            this.b = v;
            this.d = 0;
            return this.b == 0 || this.b == this.c ? 0x7FFFFFFF : this.b >>> 3;
        }
        this.b = this.a.readTag();
        return this.b == 0 || this.b == this.c ? 0x7FFFFFFF : this.b >>> 3;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public int getTag() {
        return this.b;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void mergeGroupField(Object object0, f2 f20, A0 a00) {
        this.e(3);
        this.a(object0, f20, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void mergeMessageField(Object object0, f2 f20, A0 a00) {
        this.e(2);
        this.b(object0, f20, a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public boolean readBool() {
        this.e(0);
        return this.a.readBool();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readBoolList(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof j) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((j)list0).addBoolean(a0.readBool());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    int v2 = a0.getTotalBytesRead() + v1;
                    do {
                        ((j)list0).addBoolean(a0.readBool());
                    }
                    while(a0.getTotalBytesRead() < v2);
                    this.d(v2);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(Boolean.valueOf(a0.readBool()));
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                int v5 = a0.getTotalBytesRead() + v4;
                do {
                    list0.add(Boolean.valueOf(a0.readBool()));
                }
                while(a0.getTotalBytesRead() < v5);
                this.d(v5);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public ByteString readBytes() {
        this.e(2);
        return this.a.readBytes();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readBytesList(List list0) {
        int v;
        if((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        do {
            list0.add(this.readBytes());
            A a0 = this.a;
            if(a0.isAtEnd()) {
                return;
            }
            v = a0.readTag();
        }
        while(v == this.b);
        this.d = v;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public double readDouble() {
        this.e(1);
        return this.a.readDouble();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readDoubleList(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof v0) {
            switch(this.b & 7) {
                case 1: {
                    do {
                        ((v0)list0).addDouble(a0.readDouble());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    C.g(v1);
                    int v2 = a0.getTotalBytesRead();
                    do {
                        ((v0)list0).addDouble(a0.readDouble());
                    }
                    while(a0.getTotalBytesRead() < v2 + v1);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 1: {
                do {
                    list0.add(a0.readDouble());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                C.g(v4);
                int v5 = a0.getTotalBytesRead();
                do {
                    list0.add(a0.readDouble());
                }
                while(a0.getTotalBytesRead() < v5 + v4);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public int readEnum() {
        this.e(0);
        return this.a.readEnum();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readEnumList(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof Z0) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((Z0)list0).addInt(a0.readEnum());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    int v2 = a0.getTotalBytesRead() + v1;
                    do {
                        ((Z0)list0).addInt(a0.readEnum());
                    }
                    while(a0.getTotalBytesRead() < v2);
                    this.d(v2);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(a0.readEnum());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                int v5 = a0.getTotalBytesRead() + v4;
                do {
                    list0.add(a0.readEnum());
                }
                while(a0.getTotalBytesRead() < v5);
                this.d(v5);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public int readFixed32() {
        this.e(5);
        return this.a.readFixed32();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readFixed32List(List list0) {
        int v5;
        int v2;
        A a0 = this.a;
        if(list0 instanceof Z0) {
            switch(this.b & 7) {
                case 2: {
                    int v = a0.readUInt32();
                    C.f(v);
                    int v1 = a0.getTotalBytesRead();
                    do {
                        ((Z0)list0).addInt(a0.readFixed32());
                    }
                    while(a0.getTotalBytesRead() < v1 + v);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            do {
                ((Z0)list0).addInt(a0.readFixed32());
                if(a0.isAtEnd()) {
                    return;
                }
                v2 = a0.readTag();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 2: {
                int v3 = a0.readUInt32();
                C.f(v3);
                int v4 = a0.getTotalBytesRead();
                do {
                    list0.add(a0.readFixed32());
                }
                while(a0.getTotalBytesRead() < v4 + v3);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        do {
            list0.add(a0.readFixed32());
            if(a0.isAtEnd()) {
                return;
            }
            v5 = a0.readTag();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public long readFixed64() {
        this.e(1);
        return this.a.readFixed64();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readFixed64List(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof v1) {
            switch(this.b & 7) {
                case 1: {
                    do {
                        ((v1)list0).addLong(a0.readFixed64());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    C.g(v1);
                    int v2 = a0.getTotalBytesRead();
                    do {
                        ((v1)list0).addLong(a0.readFixed64());
                    }
                    while(a0.getTotalBytesRead() < v2 + v1);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 1: {
                do {
                    list0.add(a0.readFixed64());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                C.g(v4);
                int v5 = a0.getTotalBytesRead();
                do {
                    list0.add(a0.readFixed64());
                }
                while(a0.getTotalBytesRead() < v5 + v4);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public float readFloat() {
        this.e(5);
        return this.a.readFloat();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readFloatList(List list0) {
        int v5;
        int v2;
        A a0 = this.a;
        if(list0 instanceof Q0) {
            switch(this.b & 7) {
                case 2: {
                    int v = a0.readUInt32();
                    C.f(v);
                    int v1 = a0.getTotalBytesRead();
                    do {
                        ((Q0)list0).addFloat(a0.readFloat());
                    }
                    while(a0.getTotalBytesRead() < v1 + v);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            do {
                ((Q0)list0).addFloat(a0.readFloat());
                if(a0.isAtEnd()) {
                    return;
                }
                v2 = a0.readTag();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 2: {
                int v3 = a0.readUInt32();
                C.f(v3);
                int v4 = a0.getTotalBytesRead();
                do {
                    list0.add(a0.readFloat());
                }
                while(a0.getTotalBytesRead() < v4 + v3);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        do {
            list0.add(a0.readFloat());
            if(a0.isAtEnd()) {
                return;
            }
            v5 = a0.readTag();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    @Deprecated
    public Object readGroup(Class class0, A0 a00) {
        this.e(3);
        f2 f20 = X1.getInstance().schemaFor(class0);
        Object object0 = f20.newInstance();
        this.a(object0, f20, a00);
        f20.makeImmutable(object0);
        return object0;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    @Deprecated
    public Object readGroupBySchemaWithCheck(f2 f20, A0 a00) {
        this.e(3);
        Object object0 = f20.newInstance();
        this.a(object0, f20, a00);
        f20.makeImmutable(object0);
        return object0;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    @Deprecated
    public void readGroupList(List list0, f2 f20, A0 a00) {
        if((this.b & 7) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int v = this.b;
        while(true) {
            Object object0 = f20.newInstance();
            this.a(object0, f20, a00);
            f20.makeImmutable(object0);
            list0.add(object0);
            A a0 = this.a;
            if(a0.isAtEnd() || this.d != 0) {
                break;
            }
            int v1 = a0.readTag();
            if(v1 != v) {
                this.d = v1;
                return;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    @Deprecated
    public void readGroupList(List list0, Class class0, A0 a00) {
        this.readGroupList(list0, X1.getInstance().schemaFor(class0), a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public int readInt32() {
        this.e(0);
        return this.a.readInt32();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readInt32List(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof Z0) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((Z0)list0).addInt(a0.readInt32());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    int v2 = a0.getTotalBytesRead() + v1;
                    do {
                        ((Z0)list0).addInt(a0.readInt32());
                    }
                    while(a0.getTotalBytesRead() < v2);
                    this.d(v2);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(a0.readInt32());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                int v5 = a0.getTotalBytesRead() + v4;
                do {
                    list0.add(a0.readInt32());
                }
                while(a0.getTotalBytesRead() < v5);
                this.d(v5);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public long readInt64() {
        this.e(0);
        return this.a.readInt64();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readInt64List(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof v1) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((v1)list0).addLong(a0.readInt64());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    int v2 = a0.getTotalBytesRead() + v1;
                    do {
                        ((v1)list0).addLong(a0.readInt64());
                    }
                    while(a0.getTotalBytesRead() < v2);
                    this.d(v2);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(a0.readInt64());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                int v5 = a0.getTotalBytesRead() + v4;
                do {
                    list0.add(a0.readInt64());
                }
                while(a0.getTotalBytesRead() < v5);
                this.d(v5);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readMap(Map map0, B1 b10, A0 a00) {
        this.e(2);
        A a0 = this.a;
        int v = a0.pushLimit(a0.readUInt32());
        Object object0 = b10.defaultKey;
        Object object1 = b10.defaultValue;
    alab2:
        while(true) {
        alab1:
            while(true) {
                try {
                    int v1 = this.getFieldNumber();
                    if(v1 == 0x7FFFFFFF || a0.isAtEnd()) {
                        map0.put(object0, object1);
                        goto label_8;
                    }
                    goto label_10;
                }
                catch(Throwable throwable0) {
                    break alab2;
                }
            label_8:
                a0.popLimit(v);
                return;
                try {
                    try {
                    label_10:
                        switch(v1) {
                            case 1: {
                                goto label_13;
                            }
                            case 2: {
                                goto label_15;
                            }
                            default: {
                                if(this.skipField()) {
                                    break alab1;
                                }
                            }
                        }
                        throw new InvalidProtocolBufferException("Unable to parse map entry.");
                    label_13:
                        object0 = this.c(b10.keyType, null, null);
                        break;
                    label_15:
                        Class class0 = b10.defaultValue.getClass();
                        object1 = this.c(b10.valueType, class0, a00);
                        break;
                    }
                    catch(InvalidWireTypeException unused_ex) {
                    }
                    if(!this.skipField()) {
                        throw new InvalidProtocolBufferException("Unable to parse map entry.");
                    }
                }
                catch(Throwable throwable0) {
                    break alab2;
                }
            }
        }
        a0.popLimit(v);
        throw throwable0;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public Object readMessage(Class class0, A0 a00) {
        this.e(2);
        f2 f20 = X1.getInstance().schemaFor(class0);
        Object object0 = f20.newInstance();
        this.b(object0, f20, a00);
        f20.makeImmutable(object0);
        return object0;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public Object readMessageBySchemaWithCheck(f2 f20, A0 a00) {
        this.e(2);
        Object object0 = f20.newInstance();
        this.b(object0, f20, a00);
        f20.makeImmutable(object0);
        return object0;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readMessageList(List list0, f2 f20, A0 a00) {
        if((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int v = this.b;
        while(true) {
            Object object0 = f20.newInstance();
            this.b(object0, f20, a00);
            f20.makeImmutable(object0);
            list0.add(object0);
            A a0 = this.a;
            if(a0.isAtEnd() || this.d != 0) {
                break;
            }
            int v1 = a0.readTag();
            if(v1 != v) {
                this.d = v1;
                return;
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readMessageList(List list0, Class class0, A0 a00) {
        this.readMessageList(list0, X1.getInstance().schemaFor(class0), a00);
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public int readSFixed32() {
        this.e(5);
        return this.a.readSFixed32();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readSFixed32List(List list0) {
        int v5;
        int v2;
        A a0 = this.a;
        if(list0 instanceof Z0) {
            switch(this.b & 7) {
                case 2: {
                    int v = a0.readUInt32();
                    C.f(v);
                    int v1 = a0.getTotalBytesRead();
                    do {
                        ((Z0)list0).addInt(a0.readSFixed32());
                    }
                    while(a0.getTotalBytesRead() < v1 + v);
                    return;
                }
                case 5: {
                    break;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
            do {
                ((Z0)list0).addInt(a0.readSFixed32());
                if(a0.isAtEnd()) {
                    return;
                }
                v2 = a0.readTag();
            }
            while(v2 == this.b);
            this.d = v2;
            return;
        }
        switch(this.b & 7) {
            case 2: {
                int v3 = a0.readUInt32();
                C.f(v3);
                int v4 = a0.getTotalBytesRead();
                do {
                    list0.add(a0.readSFixed32());
                }
                while(a0.getTotalBytesRead() < v4 + v3);
                return;
            }
            case 5: {
                break;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
        do {
            list0.add(a0.readSFixed32());
            if(a0.isAtEnd()) {
                return;
            }
            v5 = a0.readTag();
        }
        while(v5 == this.b);
        this.d = v5;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public long readSFixed64() {
        this.e(1);
        return this.a.readSFixed64();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readSFixed64List(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof v1) {
            switch(this.b & 7) {
                case 1: {
                    do {
                        ((v1)list0).addLong(a0.readSFixed64());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    C.g(v1);
                    int v2 = a0.getTotalBytesRead();
                    do {
                        ((v1)list0).addLong(a0.readSFixed64());
                    }
                    while(a0.getTotalBytesRead() < v2 + v1);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 1: {
                do {
                    list0.add(a0.readSFixed64());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                C.g(v4);
                int v5 = a0.getTotalBytesRead();
                do {
                    list0.add(a0.readSFixed64());
                }
                while(a0.getTotalBytesRead() < v5 + v4);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public int readSInt32() {
        this.e(0);
        return this.a.readSInt32();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readSInt32List(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof Z0) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((Z0)list0).addInt(a0.readSInt32());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    int v2 = a0.getTotalBytesRead() + v1;
                    do {
                        ((Z0)list0).addInt(a0.readSInt32());
                    }
                    while(a0.getTotalBytesRead() < v2);
                    this.d(v2);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(a0.readSInt32());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                int v5 = a0.getTotalBytesRead() + v4;
                do {
                    list0.add(a0.readSInt32());
                }
                while(a0.getTotalBytesRead() < v5);
                this.d(v5);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public long readSInt64() {
        this.e(0);
        return this.a.readSInt64();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readSInt64List(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof v1) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((v1)list0).addLong(a0.readSInt64());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    int v2 = a0.getTotalBytesRead() + v1;
                    do {
                        ((v1)list0).addLong(a0.readSInt64());
                    }
                    while(a0.getTotalBytesRead() < v2);
                    this.d(v2);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(a0.readSInt64());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                int v5 = a0.getTotalBytesRead() + v4;
                do {
                    list0.add(a0.readSInt64());
                }
                while(a0.getTotalBytesRead() < v5);
                this.d(v5);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public String readString() {
        this.e(2);
        return this.a.readString();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readStringList(List list0) {
        this.readStringListInternal(list0, false);
    }

    public void readStringListInternal(List list0, boolean z) {
        int v1;
        int v;
        if((this.b & 7) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        A a0 = this.a;
        if(list0 instanceof r1 && !z) {
            do {
                this.readBytes();
                ((r1)list0).d();
                if(a0.isAtEnd()) {
                    return;
                }
                v = a0.readTag();
            }
            while(v == this.b);
            this.d = v;
            return;
        }
        do {
            list0.add((z ? this.readStringRequireUtf8() : this.readString()));
            if(a0.isAtEnd()) {
                return;
            }
            v1 = a0.readTag();
        }
        while(v1 == this.b);
        this.d = v1;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readStringListRequireUtf8(List list0) {
        this.readStringListInternal(list0, true);
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public String readStringRequireUtf8() {
        this.e(2);
        return this.a.readStringRequireUtf8();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public int readUInt32() {
        this.e(0);
        return this.a.readUInt32();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readUInt32List(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof Z0) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((Z0)list0).addInt(a0.readUInt32());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    int v2 = a0.getTotalBytesRead() + v1;
                    do {
                        ((Z0)list0).addInt(a0.readUInt32());
                    }
                    while(a0.getTotalBytesRead() < v2);
                    this.d(v2);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(a0.readUInt32());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                int v5 = a0.getTotalBytesRead() + v4;
                do {
                    list0.add(a0.readUInt32());
                }
                while(a0.getTotalBytesRead() < v5);
                this.d(v5);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public long readUInt64() {
        this.e(0);
        return this.a.readUInt64();
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public void readUInt64List(List list0) {
        int v3;
        int v;
        A a0 = this.a;
        if(list0 instanceof v1) {
            switch(this.b & 7) {
                case 0: {
                    do {
                        ((v1)list0).addLong(a0.readUInt64());
                        if(a0.isAtEnd()) {
                            return;
                        }
                        v = a0.readTag();
                    }
                    while(v == this.b);
                    this.d = v;
                    return;
                }
                case 2: {
                    int v1 = a0.readUInt32();
                    int v2 = a0.getTotalBytesRead() + v1;
                    do {
                        ((v1)list0).addLong(a0.readUInt64());
                    }
                    while(a0.getTotalBytesRead() < v2);
                    this.d(v2);
                    return;
                }
                default: {
                    throw InvalidProtocolBufferException.invalidWireType();
                }
            }
        }
        switch(this.b & 7) {
            case 0: {
                do {
                    list0.add(a0.readUInt64());
                    if(a0.isAtEnd()) {
                        return;
                    }
                    v3 = a0.readTag();
                }
                while(v3 == this.b);
                this.d = v3;
                return;
            }
            case 2: {
                int v4 = a0.readUInt32();
                int v5 = a0.getTotalBytesRead() + v4;
                do {
                    list0.add(a0.readUInt64());
                }
                while(a0.getTotalBytesRead() < v5);
                this.d(v5);
                return;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public boolean shouldDiscardUnknownFields() {
        this.a.getClass();
        return false;
    }

    @Override  // androidx.datastore.preferences.protobuf.a2
    public boolean skipField() {
        A a0 = this.a;
        if(!a0.isAtEnd()) {
            return this.b == this.c ? false : a0.skipField(this.b);
        }
        return false;
    }
}

