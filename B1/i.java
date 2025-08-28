package b1;

import androidx.glance.appwidget.protobuf.A0;
import androidx.glance.appwidget.protobuf.A;
import androidx.glance.appwidget.protobuf.ByteString;
import androidx.glance.appwidget.protobuf.GeneratedMessageLite.MethodToInvoke;
import androidx.glance.appwidget.protobuf.S0;
import androidx.glance.appwidget.protobuf.T0;
import androidx.glance.appwidget.protobuf.V1;
import androidx.glance.appwidget.protobuf.Y0;
import androidx.glance.appwidget.protobuf.Y1;
import androidx.glance.appwidget.protobuf.Z1;
import androidx.glance.appwidget.protobuf.c;
import androidx.glance.appwidget.protobuf.e;
import androidx.glance.appwidget.protobuf.i1;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class i extends Y0 implements j {
    private static final i DEFAULT_INSTANCE = null;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int NEXT_INDEX_FIELD_NUMBER = 2;
    private static volatile V1 PARSER;
    private i1 layout_;
    private int nextIndex_;

    static {
        i i0 = new i();
        i.DEFAULT_INSTANCE = i0;
        Y0.t(i.class, i0);
    }

    public i() {
        super();
        this.layout_ = Y1.emptyList();
    }

    public static void A(i i0, int v) {
        i0.D();
        i0.layout_.remove(v);
    }

    public static void B(i i0, int v) {
        i0.nextIndex_ = v;
    }

    public static void C(i i0) {
        i0.nextIndex_ = 0;
    }

    public final void D() {
        e e0 = (e)this.layout_;
        if(!e0.isModifiable()) {
            int v = e0.size();
            this.layout_ = e0.mutableCopyWithCapacity((v == 0 ? 10 : v * 2));
        }
    }

    public static i getDefaultInstance() {
        return i.DEFAULT_INSTANCE;
    }

    @Override  // b1.j
    public l getLayout(int v) {
        return (l)this.layout_.get(v);
    }

    @Override  // b1.j
    public int getLayoutCount() {
        return this.layout_.size();
    }

    @Override  // b1.j
    public List getLayoutList() {
        return this.layout_;
    }

    public m getLayoutOrBuilder(int v) {
        return (m)this.layout_.get(v);
    }

    public List getLayoutOrBuilderList() {
        return this.layout_;
    }

    @Override  // b1.j
    public int getNextIndex() {
        return this.nextIndex_;
    }

    @Override  // androidx.glance.appwidget.protobuf.Y0
    public final Object i(GeneratedMessageLite.MethodToInvoke generatedMessageLite$MethodToInvoke0) {
        switch(a.a[generatedMessageLite$MethodToInvoke0.ordinal()]) {
            case 1: {
                return new i();
            }
            case 2: {
                return new h(i.DEFAULT_INSTANCE);  // 初始化器: Landroidx/glance/appwidget/protobuf/S0;-><init>(Landroidx/glance/appwidget/protobuf/Y0;)V
            }
            case 3: {
                return new Z1(i.DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001B\u0002\u0004", new Object[]{"layout_", l.class, "nextIndex_"});
            }
            case 4: {
                return i.DEFAULT_INSTANCE;
            }
            case 5: {
                V1 v10 = i.PARSER;
                if(v10 == null) {
                    Class class0 = i.class;
                    __monitor_enter(class0);
                    try {
                        v10 = i.PARSER;
                        if(v10 == null) {
                            v10 = new T0(i.DEFAULT_INSTANCE);
                            i.PARSER = v10;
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

    public static h newBuilder() {
        i.DEFAULT_INSTANCE.getClass();
        return (h)(((S0)i.DEFAULT_INSTANCE.i(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)));
    }

    public static h newBuilder(i i0) {
        i.DEFAULT_INSTANCE.getClass();
        return (h)((S0)i.DEFAULT_INSTANCE.i(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)).mergeFrom(i0);
    }

    public static i parseDelimitedFrom(InputStream inputStream0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(i.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseDelimitedFrom(InputStream inputStream0, A0 a00) {
        Y0 y00 = Y0.q(i.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(A a0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(i.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(A a0, A0 a00) {
        Y0 y00 = Y0.r(i.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(ByteString byteString0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.p(i.DEFAULT_INSTANCE, byteString0, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(ByteString byteString0, A0 a00) {
        return (i)Y0.p(i.DEFAULT_INSTANCE, byteString0, a00);
    }

    public static i parseFrom(InputStream inputStream0) {
        A a0 = A.newInstance(inputStream0);
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(i.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(InputStream inputStream0, A0 a00) {
        A a0 = A.newInstance(inputStream0);
        Y0 y00 = Y0.r(i.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(ByteBuffer byteBuffer0) {
        A0 a00 = A0.getEmptyRegistry();
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.r(i.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(ByteBuffer byteBuffer0, A0 a00) {
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.r(i.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(byte[] arr_b) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.s(i.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static i parseFrom(byte[] arr_b, A0 a00) {
        Y0 y00 = Y0.s(i.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.f(y00);
        return (i)y00;
    }

    public static V1 parser() {
        return i.DEFAULT_INSTANCE.getParserForType();
    }

    public static void v(i i0, int v, l l0) {
        i0.getClass();
        l0.getClass();
        i0.D();
        i0.layout_.set(v, l0);
    }

    public static void w(i i0, l l0) {
        i0.getClass();
        l0.getClass();
        i0.D();
        i0.layout_.add(l0);
    }

    public static void x(i i0, int v, l l0) {
        i0.getClass();
        l0.getClass();
        i0.D();
        i0.layout_.add(v, l0);
    }

    public static void y(i i0, Iterable iterable0) {
        i0.D();
        c.a(i0.layout_, iterable0);
    }

    public static void z(i i0) {
        i0.getClass();
        i0.layout_ = Y1.emptyList();
    }
}

