package androidx.datastore.preferences.protobuf;

public abstract class v2 {
    public static volatile int a = 100;

    public abstract w2 a(Object arg1);

    public abstract void b(Object arg1);

    public final boolean c(int v, a2 a20, Object object0) {
        int v1 = ((C)a20).getTag();
        switch(v1 & 7) {
            case 0: {
                ((w2)object0).c(v1 >>> 3 << 3, ((C)a20).readInt64());
                return true;
            }
            case 1: {
                ((w2)object0).c(v1 >>> 3 << 3 | 1, ((C)a20).readFixed64());
                return true;
            }
            case 2: {
                ((w2)object0).c(v1 >>> 3 << 3 | 2, ((C)a20).readBytes());
                return true;
            }
            case 3: {
                w2 w20 = w2.b();
                if(v + 1 >= v2.a) {
                    throw InvalidProtocolBufferException.recursionLimitExceeded();
                }
                while(((C)a20).getFieldNumber() != 0x7FFFFFFF && this.c(v + 1, ((C)a20), w20)) {
                }
                if((v1 >>> 3 << 3 | 4) != ((C)a20).getTag()) {
                    throw InvalidProtocolBufferException.invalidEndTag();
                }
                w20.makeImmutable();
                ((w2)object0).c(v1 >>> 3 << 3 | 3, w20);
                return true;
            }
            case 4: {
                return false;
            }
            case 5: {
                ((w2)object0).c(5 | v1 >>> 3 << 3, ((C)a20).readFixed32());
                return true;
            }
            default: {
                throw InvalidProtocolBufferException.invalidWireType();
            }
        }
    }

    public abstract void d(Object arg1, Object arg2);

    public void setRecursionLimit(int v) {
        v2.a = v;
    }
}

