package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.A0;
import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke;
import androidx.datastore.preferences.protobuf.S0;
import androidx.datastore.preferences.protobuf.T0;
import androidx.datastore.preferences.protobuf.V1;
import androidx.datastore.preferences.protobuf.Y0;
import androidx.datastore.preferences.protobuf.Z1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class m extends Y0 implements n {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final m DEFAULT_INSTANCE = null;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile V1 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_;
    private Object value_;

    static {
        m m0 = new m();
        m.DEFAULT_INSTANCE = m0;
        Y0.s(m.class, m0);
    }

    public m() {
        super();
        this.valueCase_ = 0;
    }

    public static void A(m m0, j j0) {
        m0.getClass();
        j0.getClass();
        m0.value_ = m0.valueCase_ != 6 || m0.value_ == j.getDefaultInstance() ? j0 : ((i)j.newBuilder(((j)m0.value_)).mergeFrom(j0)).buildPartial();
        m0.valueCase_ = 6;
    }

    public static void B(m m0) {
        if(m0.valueCase_ == 6) {
            m0.valueCase_ = 0;
            m0.value_ = null;
        }
    }

    public static void C(m m0, double f) {
        m0.valueCase_ = 7;
        m0.value_ = f;
    }

    public static void D(m m0) {
        if(m0.valueCase_ == 7) {
            m0.valueCase_ = 0;
            m0.value_ = null;
        }
    }

    public static void E(m m0, ByteString byteString0) {
        m0.getClass();
        byteString0.getClass();
        m0.valueCase_ = 8;
        m0.value_ = byteString0;
    }

    public static void F(m m0) {
        if(m0.valueCase_ == 8) {
            m0.valueCase_ = 0;
            m0.value_ = null;
        }
    }

    public static void H(m m0) {
        m0.valueCase_ = 0;
        m0.value_ = null;
    }

    public static void I(m m0, boolean z) {
        m0.valueCase_ = 1;
        m0.value_ = Boolean.valueOf(z);
    }

    public static void J(m m0) {
        if(m0.valueCase_ == 1) {
            m0.valueCase_ = 0;
            m0.value_ = null;
        }
    }

    public static void K(m m0, float f) {
        m0.valueCase_ = 2;
        m0.value_ = f;
    }

    public static void L(m m0) {
        if(m0.valueCase_ == 2) {
            m0.valueCase_ = 0;
            m0.value_ = null;
        }
    }

    public static void M(m m0, int v) {
        m0.valueCase_ = 3;
        m0.value_ = v;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean getBoolean() {
        return this.valueCase_ == 1 ? ((Boolean)this.value_).booleanValue() : false;
    }

    @Override  // androidx.datastore.preferences.n
    public ByteString getBytes() {
        return this.valueCase_ == 8 ? ((ByteString)this.value_) : ByteString.EMPTY;
    }

    public static m getDefaultInstance() {
        return m.DEFAULT_INSTANCE;
    }

    @Override  // androidx.datastore.preferences.n
    public double getDouble() {
        return this.valueCase_ == 7 ? ((double)(((Double)this.value_))) : 0.0;
    }

    @Override  // androidx.datastore.preferences.n
    public float getFloat() {
        return this.valueCase_ == 2 ? ((float)(((Float)this.value_))) : 0.0f;
    }

    @Override  // androidx.datastore.preferences.n
    public int getInteger() {
        return this.valueCase_ == 3 ? ((int)(((Integer)this.value_))) : 0;
    }

    @Override  // androidx.datastore.preferences.n
    public long getLong() {
        return this.valueCase_ == 4 ? ((long)(((Long)this.value_))) : 0L;
    }

    @Override  // androidx.datastore.preferences.n
    public String getString() {
        return this.valueCase_ == 5 ? ((String)this.value_) : "";
    }

    @Override  // androidx.datastore.preferences.n
    public ByteString getStringBytes() {
        return this.valueCase_ == 5 ? ByteString.copyFromUtf8(((String)this.value_)) : ByteString.copyFromUtf8("");
    }

    @Override  // androidx.datastore.preferences.n
    public j getStringSet() {
        return this.valueCase_ == 6 ? ((j)this.value_) : j.getDefaultInstance();
    }

    @Override  // androidx.datastore.preferences.n
    public PreferencesProto.Value.ValueCase getValueCase() {
        return PreferencesProto.Value.ValueCase.forNumber(this.valueCase_);
    }

    @Override  // androidx.datastore.preferences.protobuf.Y0
    public final Object h(GeneratedMessageLite.MethodToInvoke generatedMessageLite$MethodToInvoke0) {
        switch(d.a[generatedMessageLite$MethodToInvoke0.ordinal()]) {
            case 1: {
                return new m();
            }
            case 2: {
                return new l(m.DEFAULT_INSTANCE);  // 初始化器: Landroidx/datastore/preferences/protobuf/S0;-><init>(Landroidx/datastore/preferences/protobuf/Y0;)V
            }
            case 3: {
                return new Z1(m.DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", j.class});
            }
            case 4: {
                return m.DEFAULT_INSTANCE;
            }
            case 5: {
                V1 v10 = m.PARSER;
                if(v10 == null) {
                    Class class0 = m.class;
                    __monitor_enter(class0);
                    try {
                        v10 = m.PARSER;
                        if(v10 == null) {
                            v10 = new T0(m.DEFAULT_INSTANCE);
                            m.PARSER = v10;
                        }
                    }
                    catch(Throwable throwable0) {
                        __monitor_exit(class0);
                        throw throwable0;
                    }
                    __monitor_exit(class0);
                }
                return v10;
            }
            case 6: {
                return (byte)1;
            }
            case 7: {
                return null;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasBoolean() {
        return this.valueCase_ == 1;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasBytes() {
        return this.valueCase_ == 8;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasDouble() {
        return this.valueCase_ == 7;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasFloat() {
        return this.valueCase_ == 2;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasInteger() {
        return this.valueCase_ == 3;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasLong() {
        return this.valueCase_ == 4;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasString() {
        return this.valueCase_ == 5;
    }

    @Override  // androidx.datastore.preferences.n
    public boolean hasStringSet() {
        return this.valueCase_ == 6;
    }

    public static l newBuilder() {
        m.DEFAULT_INSTANCE.getClass();
        return (l)(((S0)m.DEFAULT_INSTANCE.h(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)));
    }

    public static l newBuilder(m m0) {
        m.DEFAULT_INSTANCE.getClass();
        return (l)((S0)m.DEFAULT_INSTANCE.h(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)).mergeFrom(m0);
    }

    public static m parseDelimitedFrom(InputStream inputStream0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.p(m.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseDelimitedFrom(InputStream inputStream0, A0 a00) {
        Y0 y00 = Y0.p(m.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(A a0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(m.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(A a0, A0 a00) {
        Y0 y00 = Y0.q(m.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(ByteString byteString0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.o(m.DEFAULT_INSTANCE, byteString0, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(ByteString byteString0, A0 a00) {
        return (m)Y0.o(m.DEFAULT_INSTANCE, byteString0, a00);
    }

    public static m parseFrom(InputStream inputStream0) {
        A a0 = A.newInstance(inputStream0);
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(m.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(InputStream inputStream0, A0 a00) {
        A a0 = A.newInstance(inputStream0);
        Y0 y00 = Y0.q(m.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(ByteBuffer byteBuffer0) {
        A0 a00 = A0.getEmptyRegistry();
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.q(m.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(ByteBuffer byteBuffer0, A0 a00) {
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.q(m.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(byte[] arr_b) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(m.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static m parseFrom(byte[] arr_b, A0 a00) {
        Y0 y00 = Y0.r(m.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.e(y00);
        return (m)y00;
    }

    public static V1 parser() {
        return m.DEFAULT_INSTANCE.getParserForType();
    }

    public static void t(m m0) {
        if(m0.valueCase_ == 3) {
            m0.valueCase_ = 0;
            m0.value_ = null;
        }
    }

    public static void u(m m0, long v) {
        m0.valueCase_ = 4;
        m0.value_ = v;
    }

    public static void v(m m0) {
        if(m0.valueCase_ == 4) {
            m0.valueCase_ = 0;
            m0.value_ = null;
        }
    }

    public static void w(String s, m m0) {
        m0.getClass();
        s.getClass();
        m0.valueCase_ = 5;
        m0.value_ = s;
    }

    public static void x(m m0) {
        if(m0.valueCase_ == 5) {
            m0.valueCase_ = 0;
            m0.value_ = null;
        }
    }

    public static void y(m m0, ByteString byteString0) {
        m0.getClass();
        m0.value_ = byteString0.toStringUtf8();
        m0.valueCase_ = 5;
    }

    public static void z(m m0, j j0) {
        m0.getClass();
        j0.getClass();
        m0.value_ = j0;
        m0.valueCase_ = 6;
    }
}

