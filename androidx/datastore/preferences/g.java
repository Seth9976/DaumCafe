package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.A0;
import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite.MethodToInvoke;
import androidx.datastore.preferences.protobuf.MapFieldLite;
import androidx.datastore.preferences.protobuf.S0;
import androidx.datastore.preferences.protobuf.T0;
import androidx.datastore.preferences.protobuf.V1;
import androidx.datastore.preferences.protobuf.Y0;
import androidx.datastore.preferences.protobuf.Z1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

public final class g extends Y0 implements h {
    private static final g DEFAULT_INSTANCE = null;
    private static volatile V1 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private MapFieldLite preferences_;

    static {
        g g0 = new g();
        g.DEFAULT_INSTANCE = g0;
        Y0.s(g.class, g0);
    }

    public g() {
        super();
        this.preferences_ = MapFieldLite.emptyMapField();
    }

    @Override  // androidx.datastore.preferences.h
    public boolean containsPreferences(String s) {
        s.getClass();
        return this.preferences_.containsKey(s);
    }

    public static g getDefaultInstance() {
        return g.DEFAULT_INSTANCE;
    }

    @Override  // androidx.datastore.preferences.h
    @Deprecated
    public Map getPreferences() {
        return this.getPreferencesMap();
    }

    @Override  // androidx.datastore.preferences.h
    public int getPreferencesCount() {
        return this.preferences_.size();
    }

    @Override  // androidx.datastore.preferences.h
    public Map getPreferencesMap() {
        return Collections.unmodifiableMap(this.preferences_);
    }

    @Override  // androidx.datastore.preferences.h
    public m getPreferencesOrDefault(String s, m m0) {
        s.getClass();
        MapFieldLite mapFieldLite0 = this.preferences_;
        return mapFieldLite0.containsKey(s) ? ((m)mapFieldLite0.get(s)) : m0;
    }

    @Override  // androidx.datastore.preferences.h
    public m getPreferencesOrThrow(String s) {
        s.getClass();
        MapFieldLite mapFieldLite0 = this.preferences_;
        if(!mapFieldLite0.containsKey(s)) {
            throw new IllegalArgumentException();
        }
        return (m)mapFieldLite0.get(s);
    }

    @Override  // androidx.datastore.preferences.protobuf.Y0
    public final Object h(GeneratedMessageLite.MethodToInvoke generatedMessageLite$MethodToInvoke0) {
        switch(d.a[generatedMessageLite$MethodToInvoke0.ordinal()]) {
            case 1: {
                return new g();
            }
            case 2: {
                return new e(g.DEFAULT_INSTANCE);  // 初始化器: Landroidx/datastore/preferences/protobuf/S0;-><init>(Landroidx/datastore/preferences/protobuf/Y0;)V
            }
            case 3: {
                return new Z1(g.DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", f.a});
            }
            case 4: {
                return g.DEFAULT_INSTANCE;
            }
            case 5: {
                V1 v10 = g.PARSER;
                if(v10 == null) {
                    Class class0 = g.class;
                    __monitor_enter(class0);
                    try {
                        v10 = g.PARSER;
                        if(v10 == null) {
                            v10 = new T0(g.DEFAULT_INSTANCE);
                            g.PARSER = v10;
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

    public static e newBuilder() {
        g.DEFAULT_INSTANCE.getClass();
        return (e)(((S0)g.DEFAULT_INSTANCE.h(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)));
    }

    public static e newBuilder(g g0) {
        g.DEFAULT_INSTANCE.getClass();
        return (e)((S0)g.DEFAULT_INSTANCE.h(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)).mergeFrom(g0);
    }

    public static g parseDelimitedFrom(InputStream inputStream0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.p(g.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseDelimitedFrom(InputStream inputStream0, A0 a00) {
        Y0 y00 = Y0.p(g.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(A a0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(g.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(A a0, A0 a00) {
        Y0 y00 = Y0.q(g.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(ByteString byteString0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.o(g.DEFAULT_INSTANCE, byteString0, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(ByteString byteString0, A0 a00) {
        return (g)Y0.o(g.DEFAULT_INSTANCE, byteString0, a00);
    }

    public static g parseFrom(InputStream inputStream0) {
        A a0 = A.newInstance(inputStream0);
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(g.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(InputStream inputStream0, A0 a00) {
        A a0 = A.newInstance(inputStream0);
        Y0 y00 = Y0.q(g.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(ByteBuffer byteBuffer0) {
        A0 a00 = A0.getEmptyRegistry();
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.q(g.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(ByteBuffer byteBuffer0, A0 a00) {
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.q(g.DEFAULT_INSTANCE, a0, a00);
        Y0.e(y00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(byte[] arr_b) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(g.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static g parseFrom(byte[] arr_b, A0 a00) {
        Y0 y00 = Y0.r(g.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.e(y00);
        return (g)y00;
    }

    public static V1 parser() {
        return g.DEFAULT_INSTANCE.getParserForType();
    }

    public static MapFieldLite u(g g0) {
        if(!g0.preferences_.isMutable()) {
            g0.preferences_ = g0.preferences_.mutableCopy();
        }
        return g0.preferences_;
    }
}

