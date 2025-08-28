package b1;

import androidx.glance.appwidget.protobuf.A0;
import androidx.glance.appwidget.protobuf.A;
import androidx.glance.appwidget.protobuf.ByteString;
import androidx.glance.appwidget.protobuf.GeneratedMessageLite.MethodToInvoke;
import androidx.glance.appwidget.protobuf.S0;
import androidx.glance.appwidget.protobuf.T0;
import androidx.glance.appwidget.protobuf.V1;
import androidx.glance.appwidget.protobuf.Y0;
import androidx.glance.appwidget.protobuf.Z1;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class l extends Y0 implements m {
    private static final l DEFAULT_INSTANCE = null;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int LAYOUT_INDEX_FIELD_NUMBER = 2;
    private static volatile V1 PARSER;
    private int bitField0_;
    private int layoutIndex_;
    private o layout_;

    static {
        l l0 = new l();  // 初始化器: Landroidx/glance/appwidget/protobuf/Y0;-><init>()V
        l.DEFAULT_INSTANCE = l0;
        Y0.t(l.class, l0);
    }

    public static l getDefaultInstance() {
        return l.DEFAULT_INSTANCE;
    }

    @Override  // b1.m
    public o getLayout() {
        return this.layout_ == null ? o.getDefaultInstance() : this.layout_;
    }

    @Override  // b1.m
    public int getLayoutIndex() {
        return this.layoutIndex_;
    }

    @Override  // b1.m
    public boolean hasLayout() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override  // androidx.glance.appwidget.protobuf.Y0
    public final Object i(GeneratedMessageLite.MethodToInvoke generatedMessageLite$MethodToInvoke0) {
        switch(a.a[generatedMessageLite$MethodToInvoke0.ordinal()]) {
            case 1: {
                return new l();  // 初始化器: Landroidx/glance/appwidget/protobuf/Y0;-><init>()V
            }
            case 2: {
                return new k(l.DEFAULT_INSTANCE);  // 初始化器: Landroidx/glance/appwidget/protobuf/S0;-><init>(Landroidx/glance/appwidget/protobuf/Y0;)V
            }
            case 3: {
                return new Z1(l.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "layout_", "layoutIndex_"});
            }
            case 4: {
                return l.DEFAULT_INSTANCE;
            }
            case 5: {
                V1 v10 = l.PARSER;
                if(v10 == null) {
                    Class class0 = l.class;
                    __monitor_enter(class0);
                    try {
                        v10 = l.PARSER;
                        if(v10 == null) {
                            v10 = new T0(l.DEFAULT_INSTANCE);
                            l.PARSER = v10;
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

    public static k newBuilder() {
        l.DEFAULT_INSTANCE.getClass();
        return (k)(((S0)l.DEFAULT_INSTANCE.i(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)));
    }

    public static k newBuilder(l l0) {
        l.DEFAULT_INSTANCE.getClass();
        return (k)((S0)l.DEFAULT_INSTANCE.i(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)).mergeFrom(l0);
    }

    public static l parseDelimitedFrom(InputStream inputStream0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(l.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseDelimitedFrom(InputStream inputStream0, A0 a00) {
        Y0 y00 = Y0.q(l.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(A a0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(l.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(A a0, A0 a00) {
        Y0 y00 = Y0.r(l.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(ByteString byteString0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.p(l.DEFAULT_INSTANCE, byteString0, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(ByteString byteString0, A0 a00) {
        return (l)Y0.p(l.DEFAULT_INSTANCE, byteString0, a00);
    }

    public static l parseFrom(InputStream inputStream0) {
        A a0 = A.newInstance(inputStream0);
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(l.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(InputStream inputStream0, A0 a00) {
        A a0 = A.newInstance(inputStream0);
        Y0 y00 = Y0.r(l.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(ByteBuffer byteBuffer0) {
        A0 a00 = A0.getEmptyRegistry();
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.r(l.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(ByteBuffer byteBuffer0, A0 a00) {
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.r(l.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(byte[] arr_b) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.s(l.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static l parseFrom(byte[] arr_b, A0 a00) {
        Y0 y00 = Y0.s(l.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.f(y00);
        return (l)y00;
    }

    public static V1 parser() {
        return l.DEFAULT_INSTANCE.getParserForType();
    }

    public static void v(l l0, o o0) {
        l0.getClass();
        o0.getClass();
        l0.layout_ = o0;
        l0.bitField0_ |= 1;
    }

    public static void w(l l0, o o0) {
        l0.getClass();
        o0.getClass();
        l0.layout_ = l0.layout_ == null || l0.layout_ == o.getDefaultInstance() ? o0 : ((o)((n)o.newBuilder(l0.layout_).mergeFrom(o0)).buildPartial());
        l0.bitField0_ |= 1;
    }

    public static void x(l l0) {
        l0.layout_ = null;
        l0.bitField0_ &= -2;
    }

    public static void y(int v, l l0) {
        l0.layoutIndex_ = v;
    }

    public static void z(l l0) {
        l0.layoutIndex_ = 0;
    }
}

