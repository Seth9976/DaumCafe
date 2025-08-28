package b1;

import androidx.glance.appwidget.proto.LayoutProto.ContentScale;
import androidx.glance.appwidget.proto.LayoutProto.DimensionType;
import androidx.glance.appwidget.proto.LayoutProto.HorizontalAlignment;
import androidx.glance.appwidget.proto.LayoutProto.LayoutType;
import androidx.glance.appwidget.proto.LayoutProto.NodeIdentity;
import androidx.glance.appwidget.proto.LayoutProto.VerticalAlignment;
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

public final class o extends Y0 implements p {
    public static final int CHILDREN_FIELD_NUMBER = 7;
    private static final o DEFAULT_INSTANCE = null;
    public static final int HASACTION_FIELD_NUMBER = 9;
    public static final int HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER = 11;
    public static final int HAS_IMAGE_DESCRIPTION_FIELD_NUMBER = 10;
    public static final int HEIGHT_FIELD_NUMBER = 3;
    public static final int HORIZONTAL_ALIGNMENT_FIELD_NUMBER = 4;
    public static final int IDENTITY_FIELD_NUMBER = 8;
    public static final int IMAGE_SCALE_FIELD_NUMBER = 6;
    private static volatile V1 PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int VERTICAL_ALIGNMENT_FIELD_NUMBER = 5;
    public static final int WIDTH_FIELD_NUMBER = 2;
    private i1 children_;
    private boolean hasAction_;
    private boolean hasImageColorFilter_;
    private boolean hasImageDescription_;
    private int height_;
    private int horizontalAlignment_;
    private int identity_;
    private int imageScale_;
    private int type_;
    private int verticalAlignment_;
    private int width_;

    static {
        o o0 = new o();
        o.DEFAULT_INSTANCE = o0;
        Y0.t(o.class, o0);
    }

    public o() {
        super();
        this.children_ = Y1.emptyList();
    }

    public static void A(o o0) {
        o0.width_ = 0;
    }

    public static void B(int v, o o0) {
        o0.height_ = v;
    }

    public static void C(o o0, LayoutProto.DimensionType layoutProto$DimensionType0) {
        o0.getClass();
        o0.height_ = layoutProto$DimensionType0.getNumber();
    }

    public static void D(o o0) {
        o0.height_ = 0;
    }

    public static void E(int v, o o0) {
        o0.horizontalAlignment_ = v;
    }

    public static void F(o o0, LayoutProto.HorizontalAlignment layoutProto$HorizontalAlignment0) {
        o0.getClass();
        o0.horizontalAlignment_ = layoutProto$HorizontalAlignment0.getNumber();
    }

    public static void G(o o0) {
        o0.horizontalAlignment_ = 0;
    }

    public static void H(int v, o o0) {
        o0.verticalAlignment_ = v;
    }

    public static void I(o o0, LayoutProto.VerticalAlignment layoutProto$VerticalAlignment0) {
        o0.getClass();
        o0.verticalAlignment_ = layoutProto$VerticalAlignment0.getNumber();
    }

    public static void J(o o0) {
        o0.verticalAlignment_ = 0;
    }

    public static void K(int v, o o0) {
        o0.imageScale_ = v;
    }

    public static void L(o o0, LayoutProto.ContentScale layoutProto$ContentScale0) {
        o0.getClass();
        o0.imageScale_ = layoutProto$ContentScale0.getNumber();
    }

    public static void M(o o0) {
        o0.imageScale_ = 0;
    }

    public static void N(int v, o o0) {
        o0.identity_ = v;
    }

    public static void O(o o0, LayoutProto.NodeIdentity layoutProto$NodeIdentity0) {
        o0.getClass();
        o0.identity_ = layoutProto$NodeIdentity0.getNumber();
    }

    public static void P(o o0) {
        o0.identity_ = 0;
    }

    public static void Q(o o0, boolean z) {
        o0.hasAction_ = z;
    }

    public static void R(o o0) {
        o0.hasAction_ = false;
    }

    public static void S(o o0, int v, o o1) {
        o0.getClass();
        o1.getClass();
        o0.c0();
        o0.children_.set(v, o1);
    }

    public static void T(o o0, o o1) {
        o0.getClass();
        o1.getClass();
        o0.c0();
        o0.children_.add(o1);
    }

    public static void U(o o0, int v, o o1) {
        o0.getClass();
        o1.getClass();
        o0.c0();
        o0.children_.add(v, o1);
    }

    public static void V(o o0, Iterable iterable0) {
        o0.c0();
        c.a(o0.children_, iterable0);
    }

    public static void W(o o0) {
        o0.getClass();
        o0.children_ = Y1.emptyList();
    }

    public static void X(int v, o o0) {
        o0.c0();
        o0.children_.remove(v);
    }

    public static void Y(o o0, boolean z) {
        o0.hasImageDescription_ = z;
    }

    public static void Z(o o0) {
        o0.hasImageDescription_ = false;
    }

    public static void a0(o o0, boolean z) {
        o0.hasImageColorFilter_ = z;
    }

    public static void b0(o o0) {
        o0.hasImageColorFilter_ = false;
    }

    public final void c0() {
        e e0 = (e)this.children_;
        if(!e0.isModifiable()) {
            int v = e0.size();
            this.children_ = e0.mutableCopyWithCapacity((v == 0 ? 10 : v * 2));
        }
    }

    @Override  // b1.p
    public o getChildren(int v) {
        return (o)this.children_.get(v);
    }

    @Override  // b1.p
    public int getChildrenCount() {
        return this.children_.size();
    }

    @Override  // b1.p
    public List getChildrenList() {
        return this.children_;
    }

    public p getChildrenOrBuilder(int v) {
        return (p)this.children_.get(v);
    }

    public List getChildrenOrBuilderList() {
        return this.children_;
    }

    public static o getDefaultInstance() {
        return o.DEFAULT_INSTANCE;
    }

    @Override  // b1.p
    public boolean getHasAction() {
        return this.hasAction_;
    }

    @Override  // b1.p
    public boolean getHasImageColorFilter() {
        return this.hasImageColorFilter_;
    }

    @Override  // b1.p
    public boolean getHasImageDescription() {
        return this.hasImageDescription_;
    }

    @Override  // b1.p
    public LayoutProto.DimensionType getHeight() {
        LayoutProto.DimensionType layoutProto$DimensionType0 = LayoutProto.DimensionType.forNumber(this.height_);
        return layoutProto$DimensionType0 == null ? LayoutProto.DimensionType.UNRECOGNIZED : layoutProto$DimensionType0;
    }

    @Override  // b1.p
    public int getHeightValue() {
        return this.height_;
    }

    @Override  // b1.p
    public LayoutProto.HorizontalAlignment getHorizontalAlignment() {
        LayoutProto.HorizontalAlignment layoutProto$HorizontalAlignment0 = LayoutProto.HorizontalAlignment.forNumber(this.horizontalAlignment_);
        return layoutProto$HorizontalAlignment0 == null ? LayoutProto.HorizontalAlignment.UNRECOGNIZED : layoutProto$HorizontalAlignment0;
    }

    @Override  // b1.p
    public int getHorizontalAlignmentValue() {
        return this.horizontalAlignment_;
    }

    @Override  // b1.p
    public LayoutProto.NodeIdentity getIdentity() {
        LayoutProto.NodeIdentity layoutProto$NodeIdentity0 = LayoutProto.NodeIdentity.forNumber(this.identity_);
        return layoutProto$NodeIdentity0 == null ? LayoutProto.NodeIdentity.UNRECOGNIZED : layoutProto$NodeIdentity0;
    }

    @Override  // b1.p
    public int getIdentityValue() {
        return this.identity_;
    }

    @Override  // b1.p
    public LayoutProto.ContentScale getImageScale() {
        LayoutProto.ContentScale layoutProto$ContentScale0 = LayoutProto.ContentScale.forNumber(this.imageScale_);
        return layoutProto$ContentScale0 == null ? LayoutProto.ContentScale.UNRECOGNIZED : layoutProto$ContentScale0;
    }

    @Override  // b1.p
    public int getImageScaleValue() {
        return this.imageScale_;
    }

    @Override  // b1.p
    public LayoutProto.LayoutType getType() {
        LayoutProto.LayoutType layoutProto$LayoutType0 = LayoutProto.LayoutType.forNumber(this.type_);
        return layoutProto$LayoutType0 == null ? LayoutProto.LayoutType.UNRECOGNIZED : layoutProto$LayoutType0;
    }

    @Override  // b1.p
    public int getTypeValue() {
        return this.type_;
    }

    @Override  // b1.p
    public LayoutProto.VerticalAlignment getVerticalAlignment() {
        LayoutProto.VerticalAlignment layoutProto$VerticalAlignment0 = LayoutProto.VerticalAlignment.forNumber(this.verticalAlignment_);
        return layoutProto$VerticalAlignment0 == null ? LayoutProto.VerticalAlignment.UNRECOGNIZED : layoutProto$VerticalAlignment0;
    }

    @Override  // b1.p
    public int getVerticalAlignmentValue() {
        return this.verticalAlignment_;
    }

    @Override  // b1.p
    public LayoutProto.DimensionType getWidth() {
        LayoutProto.DimensionType layoutProto$DimensionType0 = LayoutProto.DimensionType.forNumber(this.width_);
        return layoutProto$DimensionType0 == null ? LayoutProto.DimensionType.UNRECOGNIZED : layoutProto$DimensionType0;
    }

    @Override  // b1.p
    public int getWidthValue() {
        return this.width_;
    }

    @Override  // androidx.glance.appwidget.protobuf.Y0
    public final Object i(GeneratedMessageLite.MethodToInvoke generatedMessageLite$MethodToInvoke0) {
        switch(a.a[generatedMessageLite$MethodToInvoke0.ordinal()]) {
            case 1: {
                return new o();
            }
            case 2: {
                return new n(o.DEFAULT_INSTANCE);  // 初始化器: Landroidx/glance/appwidget/protobuf/S0;-><init>(Landroidx/glance/appwidget/protobuf/Y0;)V
            }
            case 3: {
                return new Z1(o.DEFAULT_INSTANCE, "\u0000\u000B\u0000\u0000\u0001\u000B\u000B\u0000\u0001\u0000\u0001\f\u0002\f\u0003\f\u0004\f\u0005\f\u0006\f\u0007\u001B\b\f\t\u0007\n\u0007\u000B\u0007", new Object[]{"type_", "width_", "height_", "horizontalAlignment_", "verticalAlignment_", "imageScale_", "children_", o.class, "identity_", "hasAction_", "hasImageDescription_", "hasImageColorFilter_"});
            }
            case 4: {
                return o.DEFAULT_INSTANCE;
            }
            case 5: {
                V1 v10 = o.PARSER;
                if(v10 == null) {
                    Class class0 = o.class;
                    __monitor_enter(class0);
                    try {
                        v10 = o.PARSER;
                        if(v10 == null) {
                            v10 = new T0(o.DEFAULT_INSTANCE);
                            o.PARSER = v10;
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

    public static n newBuilder() {
        o.DEFAULT_INSTANCE.getClass();
        return (n)(((S0)o.DEFAULT_INSTANCE.i(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)));
    }

    public static n newBuilder(o o0) {
        o.DEFAULT_INSTANCE.getClass();
        return (n)((S0)o.DEFAULT_INSTANCE.i(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER)).mergeFrom(o0);
    }

    public static o parseDelimitedFrom(InputStream inputStream0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.q(o.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseDelimitedFrom(InputStream inputStream0, A0 a00) {
        Y0 y00 = Y0.q(o.DEFAULT_INSTANCE, inputStream0, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(A a0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(o.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(A a0, A0 a00) {
        Y0 y00 = Y0.r(o.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(ByteString byteString0) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.p(o.DEFAULT_INSTANCE, byteString0, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(ByteString byteString0, A0 a00) {
        return (o)Y0.p(o.DEFAULT_INSTANCE, byteString0, a00);
    }

    public static o parseFrom(InputStream inputStream0) {
        A a0 = A.newInstance(inputStream0);
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.r(o.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(InputStream inputStream0, A0 a00) {
        A a0 = A.newInstance(inputStream0);
        Y0 y00 = Y0.r(o.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(ByteBuffer byteBuffer0) {
        A0 a00 = A0.getEmptyRegistry();
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.r(o.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(ByteBuffer byteBuffer0, A0 a00) {
        A a0 = A.newInstance(byteBuffer0);
        Y0 y00 = Y0.r(o.DEFAULT_INSTANCE, a0, a00);
        Y0.f(y00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(byte[] arr_b) {
        A0 a00 = A0.getEmptyRegistry();
        Y0 y00 = Y0.s(o.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static o parseFrom(byte[] arr_b, A0 a00) {
        Y0 y00 = Y0.s(o.DEFAULT_INSTANCE, arr_b, 0, arr_b.length, a00);
        Y0.f(y00);
        return (o)y00;
    }

    public static V1 parser() {
        return o.DEFAULT_INSTANCE.getParserForType();
    }

    public static void v(int v, o o0) {
        o0.type_ = v;
    }

    public static void w(o o0, LayoutProto.LayoutType layoutProto$LayoutType0) {
        o0.getClass();
        o0.type_ = layoutProto$LayoutType0.getNumber();
    }

    public static void x(o o0) {
        o0.type_ = 0;
    }

    public static void y(int v, o o0) {
        o0.width_ = v;
    }

    public static void z(o o0, LayoutProto.DimensionType layoutProto$DimensionType0) {
        o0.getClass();
        o0.width_ = layoutProto$DimensionType0.getNumber();
    }
}

