package androidx.datastore.preferences.protobuf;

public class q1 {
    public ByteString a;
    public A0 b;
    public volatile J1 c;
    public volatile ByteString d;

    public q1() {
        super();
    }

    public q1(A0 a00, ByteString byteString0) {
        super();
        if(a00 == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if(byteString0 == null) {
            throw new NullPointerException("found null ByteString");
        }
        this.b = a00;
        this.a = byteString0;
    }

    public void clear() {
        this.a = null;
        this.c = null;
        this.d = null;
    }

    public boolean containsDefaultInstance() {
        return this.d == ByteString.EMPTY || this.c == null && (this.a == null || this.a == ByteString.EMPTY);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof q1)) {
            return false;
        }
        J1 j10 = this.c;
        J1 j11 = ((q1)object0).c;
        if(j10 == null && j11 == null) {
            return this.toByteString().equals(((q1)object0).toByteString());
        }
        if(j10 != null && j11 != null) {
            return j10.equals(j11);
        }
        return j10 == null ? this.getValue(j11.getDefaultInstanceForType()).equals(j11) : j10.equals(((q1)object0).getValue(j10.getDefaultInstanceForType()));
    }

    public static q1 fromValue(J1 j10) {
        q1 q10 = new q1();
        q10.setValue(j10);
        return q10;
    }

    public int getSerializedSize() {
        if(this.d != null) {
            return this.d.size();
        }
        ByteString byteString0 = this.a;
        if(byteString0 != null) {
            return byteString0.size();
        }
        return this.c == null ? 0 : ((Y0)this.c).getSerializedSize();
    }

    public J1 getValue(J1 j10) {
        if(this.c == null) {
            __monitor_enter(this);
            try {
                if(this.c != null) {
                    goto label_3;
                }
                goto label_5;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_3:
            __monitor_exit(this);
            return this.c;
            try {
                try {
                label_5:
                    if(this.a == null) {
                        this.c = j10;
                        this.d = ByteString.EMPTY;
                    }
                    else {
                        this.c = (J1)((d)((Y0)j10).getParserForType()).parseFrom(this.a, this.b);
                        this.d = this.a;
                    }
                }
                catch(InvalidProtocolBufferException unused_ex) {
                    this.c = j10;
                    this.d = ByteString.EMPTY;
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
            __monitor_exit(this);
        }
        return this.c;
    }

    @Override
    public int hashCode() {
        return 1;
    }

    public void merge(q1 q10) {
        J1 j11;
        J1 j10;
        if(q10.containsDefaultInstance()) {
            return;
        }
        if(this.containsDefaultInstance()) {
            this.set(q10);
            return;
        }
        if(this.b == null) {
            this.b = q10.b;
        }
        ByteString byteString0 = this.a;
        if(byteString0 != null) {
            ByteString byteString1 = q10.a;
            if(byteString1 != null) {
                this.a = byteString0.concat(byteString1);
                return;
            }
        }
        if(this.c == null && q10.c != null) {
            try {
                j10 = q10.c;
                ByteString byteString2 = this.a;
                A0 a00 = this.b;
                j10 = ((S0)((b)j10.toBuilder()).mergeFrom(byteString2, a00)).build();
            }
            catch(InvalidProtocolBufferException unused_ex) {
            }
            this.setValue(j10);
            return;
        }
        if(this.c != null && q10.c == null) {
            try {
                j11 = this.c;
                ByteString byteString3 = q10.a;
                A0 a01 = q10.b;
                j11 = ((S0)((b)j11.toBuilder()).mergeFrom(byteString3, a01)).build();
            }
            catch(InvalidProtocolBufferException unused_ex) {
            }
            this.setValue(j11);
            return;
        }
        this.setValue(((S0)((b)this.c.toBuilder()).mergeFrom(q10.c)).build());
    }

    public void mergeFrom(A a0, A0 a00) {
        if(this.containsDefaultInstance()) {
            this.setByteString(a0.readBytes(), a00);
            return;
        }
        if(this.b == null) {
            this.b = a00;
        }
        ByteString byteString0 = this.a;
        if(byteString0 != null) {
            this.setByteString(byteString0.concat(a0.readBytes()), this.b);
            return;
        }
        try {
            this.setValue(((S0)this.c.toBuilder().mergeFrom(a0, a00)).build());
        }
        catch(InvalidProtocolBufferException unused_ex) {
        }
    }

    public void set(q1 q10) {
        this.a = q10.a;
        this.c = q10.c;
        this.d = q10.d;
        A0 a00 = q10.b;
        if(a00 != null) {
            this.b = a00;
        }
    }

    public void setByteString(ByteString byteString0, A0 a00) {
        if(a00 == null) {
            throw new NullPointerException("found null ExtensionRegistry");
        }
        if(byteString0 == null) {
            throw new NullPointerException("found null ByteString");
        }
        this.a = byteString0;
        this.b = a00;
        this.c = null;
        this.d = null;
    }

    public J1 setValue(J1 j10) {
        J1 j11 = this.c;
        this.a = null;
        this.d = null;
        this.c = j10;
        return j11;
    }

    public ByteString toByteString() {
        if(this.d != null) {
            return this.d;
        }
        ByteString byteString0 = this.a;
        if(byteString0 != null) {
            return byteString0;
        }
        __monitor_enter(this);
        try {
            if(this.d == null) {
                this.d = this.c == null ? ByteString.EMPTY : ((c)this.c).toByteString();
                goto label_15;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_15:
        __monitor_exit(this);
        return this.d;
    label_17:
        __monitor_exit(this);
        return this.d;
    }
}

