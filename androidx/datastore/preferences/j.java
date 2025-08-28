package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.A0;
import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke;
import androidx.datastore.preferences.protobuf.S0;
import androidx.datastore.preferences.protobuf.T0;
import androidx.datastore.preferences.protobuf.V1;
import androidx.datastore.preferences.protobuf.W1;
import androidx.datastore.preferences.protobuf.Y0;
import androidx.datastore.preferences.protobuf.Y1;
import androidx.datastore.preferences.protobuf.Z1;
import androidx.datastore.preferences.protobuf.e;
import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.r1;
import com.google.common.base.z;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class j extends Y0 implements k {
    private static final j DEFAULT_INSTANCE = null;
    private static volatile V1 PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private i1 strings_;

    static {
        j j0 = new j();
        j.DEFAULT_INSTANCE = j0;
        Y0.s(j.class, j0);
    }

    public j() {
        super();
        this.strings_ = Y1.emptyList();
    }

    public static j getDefaultInstance() {
        return j.DEFAULT_INSTANCE;
    }

    @Override  // androidx.datastore.preferences.k
    public String getStrings(int v) {
        return (String)this.strings_.get(v);
    }

    @Override  // androidx.datastore.preferences.k
    public ByteString getStringsBytes(int v) {
        return ByteString.copyFromUtf8(((String)this.strings_.get(v)));
    }

    @Override  // androidx.datastore.preferences.k
    public int getStringsCount() {
        return this.strings_.size();
    }

    @Override  // androidx.datastore.preferences.k
    public List getStringsList() {
        return this.strings_;
    }

    @Override  // androidx.datastore.preferences.protobuf.Y0
    public final Object h(GeneratedMessageLite.MethodToInvoke generatedMessageLite$MethodToInvoke0) {
        switch(d.a[generatedMessageLite$MethodToInvoke0.ordinal()]) {
            case 1: {
                return new j();
            }
            case 2: {
                return new i(j.DEFAULT_INSTANCE);  // 初始化器: Landroidx/datastore/preferences/protobuf/S0;-><init>(Landroidx/datastore/preferences/protobuf/Y0;)V
            }
            case 3: {
                return new Z1(j.DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001A", new Object[]{"strings_"});
            }
            case 4: {
                return j.DEFAULT_INSTANCE;
            }
            case 5: {
                V1 v10 = j.PARSER;
                if(v10 == null) {
                    Class class0 = j.class;
                    __monitor_enter(class0);
                    try {
                        v10 = j.PARSER;
                        if(v10 == null) {
                            v10 = new T0(j.DEFAULT_INSTANCE);
                            j.PARSER = v10;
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

    public static i newBuilder() {
        j.DEFAULT_INSTANCE.getClass();
        return (i)(((S0)j.DEFAULT_INSTANCE.h(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)));
    }

    public static i newBuilder(j j0) {
        j.DEFAULT_INSTANCE.getClass();
        return (i)((S0)j.DEFAULT_INSTANCE.h(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)).mergeFrom(j0);
    }

    public static j parseDelimitedFrom(InputStream inputStream0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.p(j.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseDelimitedFrom(InputStream inputStream0, A0 a00) {
        Y0 y00 = Y0.p(j.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(A a0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(j.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(A a0, A0 a00) {
        Y0 y00 = Y0.q(j.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(ByteString byteString0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.o(j.DEFAULT_INSTANCE, byteString0, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(ByteString byteString0, A0 a00) {
        return (j)Y0.o(j.DEFAULT_INSTANCE, byteString0, a00);
    }

    public static j parseFrom(InputStream inputStream0) {
        A a0 = A.newInstance(inputStream0);
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(j.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(InputStream inputStream0, A0 a00) {
        A a0 = A.newInstance(inputStream0);
        Y0 y00 = Y0.q(j.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(ByteBuffer byteBuffer0) {
        A0 a00 = A0.getEmptyRegistry();
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.q(j.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(ByteBuffer byteBuffer0, A0 a00) {
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.q(j.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(byte[] arr_b) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(j.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static j parseFrom(byte[] arr_b, A0 a00) {
        Y0 y00 = Y0.r(j.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.e(y00);
        return (j)y00;
    }

    public static V1 parser() {
        return j.DEFAULT_INSTANCE.getParserForType();
    }

    public static void u(j j0, int v, String s) {
        j0.getClass();
        s.getClass();
        j0.z();
        j0.strings_.set(v, s);
    }

    public static void v(j j0, String s) {
        j0.getClass();
        s.getClass();
        j0.z();
        j0.strings_.add(s);
    }

    public static void w(j j0, Iterable iterable0) {
        j0.z();
        i1 i10 = j0.strings_;
        iterable0.getClass();
        if(iterable0 instanceof r1) {
            List list0 = ((r1)iterable0).getUnderlyingElements();
            z.y(i10);
            i10.size();
            Iterator iterator0 = list0.iterator();
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                object0.getClass();
                if(!(object0 instanceof ByteString)) {
                    if(object0 instanceof byte[]) {
                        ByteString.copyFrom(((byte[])object0));
                        throw null;
                    }
                    String s = (String)object0;
                    throw null;
                }
                ByteString byteString0 = (ByteString)object0;
                throw null;
            }
        }
        else {
            if(iterable0 instanceof W1) {
                i10.addAll(((Collection)iterable0));
                return;
            }
            if(i10 instanceof ArrayList && iterable0 instanceof Collection) {
                ((ArrayList)i10).ensureCapacity(((Collection)iterable0).size() + i10.size());
            }
            int v = i10.size();
            for(Object object1: iterable0) {
                if(object1 == null) {
                    String s1 = "Element at index " + (i10.size() - v) + " is null.";
                    for(int v1 = i10.size() - 1; v1 >= v; --v1) {
                        i10.remove(v1);
                    }
                    throw new NullPointerException(s1);
                }
                i10.add(object1);
            }
        }
    }

    public static void x(j j0) {
        j0.getClass();
        j0.strings_ = Y1.emptyList();
    }

    public static void y(j j0, ByteString byteString0) {
        j0.z();
        j0.strings_.add(byteString0.toStringUtf8());
    }

    public final void z() {
        e e0 = (e)this.strings_;
        if(!e0.isModifiable()) {
            int v = e0.size();
            this.strings_ = e0.mutableCopyWithCapacity((v == 0 ? 10 : v * 2));
        }
    }
}

