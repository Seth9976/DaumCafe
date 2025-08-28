package com.kakao.kandinsky.core.kdphoto;

import D8.e;
import J8.h;
import J8.j;
import J8.l;
import O.r;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.SizeF;
import com.kakao.kandinsky.utils.MatrixValues;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.F;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0003JIKB?\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u0012\b\b\u0002\u0010\u000B\u001A\u00020\n\u0012\b\b\u0002\u0010\f\u001A\u00020\u0006\u00A2\u0006\u0004\b\r\u0010\u000EBS\b\u0011\u0012\u0006\u0010\u000F\u001A\u00020\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001A\u00020\b\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\r\u0010\u0012J(\u0010\u001B\u001A\u00020\u00182\u0006\u0010\u0013\u001A\u00020\u00002\u0006\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0017\u001A\u00020\u0016H\u00C1\u0001\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0016\u0010 \u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0016\u0010#\u001A\u00020\u0006H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\nH\u00C6\u0003\u00A2\u0006\u0004\b&\u0010\'J\u0016\u0010)\u001A\u00020\u0006H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b(\u0010\"JO\u0010,\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\b2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\u0006H\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b*\u0010+J\u0010\u0010.\u001A\u00020-H\u00D6\u0001\u00A2\u0006\u0004\b.\u0010/J\u0010\u00100\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b0\u0010\u001DJ\u001A\u00104\u001A\u0002032\b\u00102\u001A\u0004\u0018\u000101H\u00D6\u0003\u00A2\u0006\u0004\b4\u00105R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u00106\u001A\u0004\b7\u0010\u001DR \u0010\u0005\u001A\u00020\u00048\u0016X\u0096\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0005\u00108\u001A\u0004\b9\u0010\u001FR \u0010\u0007\u001A\u00020\u00068\u0016X\u0096\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0007\u0010:\u001A\u0004\b;\u0010\"R\u0017\u0010\t\u001A\u00020\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u0010<\u001A\u0004\b=\u0010%R\u0017\u0010\u000B\u001A\u00020\n8\u0006\u00A2\u0006\f\n\u0004\b\u000B\u0010>\u001A\u0004\b?\u0010\'R\u001D\u0010\f\u001A\u00020\u00068\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\f\u0010:\u001A\u0004\b@\u0010\"R\u0011\u0010D\u001A\u00020A8F\u00A2\u0006\u0006\u001A\u0004\bB\u0010CR\u0011\u0010H\u001A\u00020E8F\u00A2\u0006\u0006\u001A\u0004\bF\u0010G\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006L"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "", "no", "Lcom/kakao/kandinsky/utils/MatrixValues;", "matrixValues", "LO/r;", "size", "", "intensity", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "mosaicType", "blockSizeRatio", "<init>", "(ILD8/e;JFLcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;JLkotlin/jvm/internal/s;)V", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(IILD8/e;LO/r;FLcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;LO/r;Lkotlinx/serialization/internal/D0;Lkotlin/jvm/internal/s;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/Mosaic;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()I", "component2-pp_Gbr8", "()LD8/e;", "component2", "component3-NH-jbRc", "()J", "component3", "component4", "()F", "component5", "()Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "component6-NH-jbRc", "component6", "copy-lcW1YYU", "(ILD8/e;JFLcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;J)Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "copy", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getNo", "LD8/e;", "getMatrixValues-pp_Gbr8", "J", "getSize-NH-jbRc", "F", "getIntensity", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "getMosaicType", "getBlockSizeRatio-NH-jbRc", "Landroid/graphics/RectF;", "getAndroidRect", "()Landroid/graphics/RectF;", "androidRect", "Landroid/util/SizeF;", "getAndroidBlockSizeRatio", "()Landroid/util/SizeF;", "androidBlockSizeRatio", "Companion", "$serializer", "Type", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class Mosaic implements Absolute {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/Mosaic.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/Mosaic;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer mosaic$$serializer0 = new .serializer();
            .serializer.INSTANCE = mosaic$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.Mosaic", mosaic$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("no", false);
            pluginGeneratedSerialDescriptor0.addElement("matrixValues", true);
            pluginGeneratedSerialDescriptor0.addElement("size", false);
            pluginGeneratedSerialDescriptor0.addElement("intensity", true);
            pluginGeneratedSerialDescriptor0.addElement("mosaicType", true);
            pluginGeneratedSerialDescriptor0.addElement("blockSizeRatio", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            b[] arr_b = Mosaic.$childSerializers;
            return new b[]{S.INSTANCE, arr_b[1], arr_b[2], F.INSTANCE, arr_b[4], arr_b[5]};
        }

        public Mosaic deserialize(j j0) {
            e e0;
            r r3;
            Type mosaic$Type1;
            int v2;
            float f2;
            int v1;
            r r2;
            A.checkNotNullParameter(j0, "decoder");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = Mosaic.$childSerializers;
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                MatrixValues matrixValues0 = (MatrixValues)f0.decodeSerializableElement(r0, 1, arr_b[1], null);
                r r1 = (r)f0.decodeSerializableElement(r0, 2, arr_b[2], null);
                float f1 = f0.decodeFloatElement(r0, 3);
                Type mosaic$Type0 = (Type)f0.decodeSerializableElement(r0, 4, arr_b[4], null);
                r2 = (r)f0.decodeSerializableElement(r0, 5, arr_b[5], null);
                v1 = v;
                f2 = f1;
                v2 = 0x3F;
                mosaic$Type1 = mosaic$Type0;
                r3 = r1;
                e0 = matrixValues0 == null ? null : matrixValues0.unbox-impl();
            }
            else {
                float f3 = 0.0f;
                int v3 = 0;
                int v4 = 0;
                r r4 = null;
                Type mosaic$Type2 = null;
                r r5 = null;
                e e1 = null;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v3 = f0.decodeIntElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            MatrixValues matrixValues1 = (MatrixValues)f0.decodeSerializableElement(r0, 1, arr_b[1], (e1 == null ? null : MatrixValues.box-impl(e1)));
                            e1 = matrixValues1 == null ? null : matrixValues1.unbox-impl();
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            r5 = (r)f0.decodeSerializableElement(r0, 2, arr_b[2], r5);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            f3 = f0.decodeFloatElement(r0, 3);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            mosaic$Type2 = (Type)f0.decodeSerializableElement(r0, 4, arr_b[4], mosaic$Type2);
                            v4 |= 16;
                            break;
                        }
                        case 5: {
                            r4 = (r)f0.decodeSerializableElement(r0, 5, arr_b[5], r4);
                            v4 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                r2 = r4;
                v1 = v3;
                f2 = f3;
                v2 = v4;
                mosaic$Type1 = mosaic$Type2;
                r3 = r5;
                e0 = e1;
            }
            f0.endStructure(r0);
            return new Mosaic(v2, v1, e0, r3, f2, mosaic$Type1, r2, null, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public kotlinx.serialization.descriptors.r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, Mosaic mosaic0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(mosaic0, "value");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            Mosaic.write$Self$kdphoto_release(mosaic0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((Mosaic)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Mosaic;", "serializer", "()Lkotlinx/serialization/b;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Mosaic$Type;", "", "(Ljava/lang/String;I)V", "Circle", "Rectangle", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Type extends Enum {
        private static final a $ENTRIES;
        private static final Type[] $VALUES;
        public static final enum Type Circle;
        public static final enum Type Rectangle;

        private static final Type[] $values() [...] // Inlined contents

        static {
            Type.Circle = new Type("Circle", 0);
            Type.Rectangle = new Type("Rectangle", 1);
            Type[] arr_mosaic$Type = {Type.Circle, Type.Rectangle};
            Type.$VALUES = arr_mosaic$Type;
            A.checkNotNullParameter(arr_mosaic$Type, "entries");
            Type.$ENTRIES = new EnumEntriesList(arr_mosaic$Type);
        }

        private Type(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return Type.$ENTRIES;
        }

        public static Type valueOf(String s) {
            return (Type)Enum.valueOf(Type.class, s);
        }

        public static Type[] values() {
            return (Type[])Type.$VALUES.clone();
        }
    }

    private static final b[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final long blockSizeRatio;
    private final float intensity;
    private final e matrixValues;
    private final Type mosaicType;
    private final int no;
    private final long size;

    static {
        Mosaic.Companion = new Companion(null);
        Mosaic.$childSerializers = new b[]{null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(MatrixValues.class), null, new b[0]), new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(r.class), null, new b[0]), null, C.createSimpleEnumSerializer("com.kakao.kandinsky.core.kdphoto.Mosaic.Type", Type.values()), new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(r.class), null, new b[0])};
    }

    private Mosaic(int v, int v1, e e0, r r0, float f, Type mosaic$Type0, r r1, D0 d00) {
        if(5 != (v & 5)) {
            t0.throwMissingFieldException(v, 5, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.no = v1;
        this.matrixValues = (v & 2) == 0 ? MatrixValues.constructor-impl$default(null, 1, null) : e0;
        this.size = r0.unbox-impl();
        this.intensity = (v & 8) == 0 ? 1.0f : f;
        this.mosaicType = (v & 16) == 0 ? Type.Circle : mosaic$Type0;
        this.blockSizeRatio = (v & 0x20) == 0 ? O.s.Size(0.0f, 0.0f) : r1.unbox-impl();
    }

    @f
    public Mosaic(int v, int v1, e e0, r r0, float f, Type mosaic$Type0, r r1, D0 d00, s s0) {
        this(v, v1, e0, r0, f, mosaic$Type0, r1, d00);
    }

    private Mosaic(int v, e e0, long v1, float f, Type mosaic$Type0, long v2) {
        A.checkNotNullParameter(e0, "matrixValues");
        A.checkNotNullParameter(mosaic$Type0, "mosaicType");
        super();
        this.no = v;
        this.matrixValues = e0;
        this.size = v1;
        this.intensity = f;
        this.mosaicType = mosaic$Type0;
        this.blockSizeRatio = v2;
    }

    public Mosaic(int v, e e0, long v1, float f, Type mosaic$Type0, long v2, int v3, s s0) {
        this(v, ((v3 & 2) == 0 ? e0 : MatrixValues.constructor-impl$default(null, 1, null)), v1, ((v3 & 8) == 0 ? f : 1.0f), ((v3 & 16) == 0 ? mosaic$Type0 : Type.Circle), ((v3 & 0x20) == 0 ? v2 : O.s.Size(0.0f, 0.0f)), null);
    }

    public Mosaic(int v, e e0, long v1, float f, Type mosaic$Type0, long v2, s s0) {
        this(v, e0, v1, f, mosaic$Type0, v2);
    }

    public final int component1() {
        return this.no;
    }

    public final e component2-pp_Gbr8() {
        return this.matrixValues;
    }

    public final long component3-NH-jbRc() {
        return this.size;
    }

    public final float component4() {
        return this.intensity;
    }

    public final Type component5() {
        return this.mosaicType;
    }

    public final long component6-NH-jbRc() {
        return this.blockSizeRatio;
    }

    public final Mosaic copy-lcW1YYU(int v, e e0, long v1, float f, Type mosaic$Type0, long v2) {
        A.checkNotNullParameter(e0, "matrixValues");
        A.checkNotNullParameter(mosaic$Type0, "mosaicType");
        return new Mosaic(v, e0, v1, f, mosaic$Type0, v2, null);
    }

    public static Mosaic copy-lcW1YYU$default(Mosaic mosaic0, int v, e e0, long v1, float f, Type mosaic$Type0, long v2, int v3, Object object0) {
        int v4 = (v3 & 1) == 0 ? v : mosaic0.no;
        e e1 = (v3 & 2) == 0 ? e0 : mosaic0.matrixValues;
        long v5 = (v3 & 4) == 0 ? v1 : mosaic0.size;
        float f1 = (v3 & 8) == 0 ? f : mosaic0.intensity;
        Type mosaic$Type1 = (v3 & 16) == 0 ? mosaic$Type0 : mosaic0.mosaicType;
        return (v3 & 0x20) == 0 ? mosaic0.copy-lcW1YYU(v4, e1, v5, f1, mosaic$Type1, v2) : mosaic0.copy-lcW1YYU(v4, e1, v5, f1, mosaic$Type1, mosaic0.blockSizeRatio);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Mosaic)) {
            return false;
        }
        if(this.no != ((Mosaic)object0).no) {
            return false;
        }
        if(!MatrixValues.equals-impl0(this.matrixValues, ((Mosaic)object0).matrixValues)) {
            return false;
        }
        if(!r.equals-impl0(this.size, ((Mosaic)object0).size)) {
            return false;
        }
        if(Float.compare(this.intensity, ((Mosaic)object0).intensity) != 0) {
            return false;
        }
        return this.mosaicType == ((Mosaic)object0).mosaicType ? r.equals-impl0(this.blockSizeRatio, ((Mosaic)object0).blockSizeRatio) : false;
    }

    public final SizeF getAndroidBlockSizeRatio() {
        return new SizeF(r.getWidth-impl(this.blockSizeRatio), r.getHeight-impl(this.blockSizeRatio));
    }

    public final RectF getAndroidRect() {
        return new RectF(-r.getWidth-impl(this.getSize-NH-jbRc()) / 2.0f, -r.getHeight-impl(this.getSize-NH-jbRc()) / 2.0f, r.getWidth-impl(this.getSize-NH-jbRc()) / 2.0f, r.getHeight-impl(this.getSize-NH-jbRc()) / 2.0f);
    }

    public final long getBlockSizeRatio-NH-jbRc() {
        return this.blockSizeRatio;
    }

    public final float getIntensity() {
        return this.intensity;
    }

    @Override  // com.kakao.kandinsky.core.kdphoto.Decoration$Absolute
    public Matrix getMatrix() {
        return DefaultImpls.getMatrix(this);
    }

    @Override  // com.kakao.kandinsky.core.kdphoto.Decoration$Absolute
    public e getMatrixValues-pp_Gbr8() {
        return this.matrixValues;
    }

    public final Type getMosaicType() {
        return this.mosaicType;
    }

    @Override  // com.kakao.kandinsky.core.kdphoto.Decoration$Absolute
    public int getNo() {
        return this.no;
    }

    @Override  // com.kakao.kandinsky.core.kdphoto.Decoration$Absolute
    public long getSize-NH-jbRc() {
        return this.size;
    }

    @Override
    public int hashCode() {
        return r.hashCode-impl(this.blockSizeRatio) + (this.mosaicType.hashCode() + B.e.a(this.intensity, (r.hashCode-impl(this.size) + (MatrixValues.hashCode-impl(this.matrixValues) + this.no * 0x1F) * 0x1F) * 0x1F, 0x1F)) * 0x1F;
    }

    @Override
    public String toString() {
        String s = r.toString-impl(this.size);
        String s1 = r.toString-impl(this.blockSizeRatio);
        StringBuilder stringBuilder0 = B.e.w("Mosaic(no=", this.no, ", matrixValues=", "MatrixValues(values=" + this.matrixValues + ")", ", size=");
        stringBuilder0.append(s);
        stringBuilder0.append(", intensity=");
        stringBuilder0.append(this.intensity);
        stringBuilder0.append(", mosaicType=");
        stringBuilder0.append(this.mosaicType);
        stringBuilder0.append(", blockSizeRatio=");
        stringBuilder0.append(s1);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$kdphoto_release(Mosaic mosaic0, h h0, kotlinx.serialization.descriptors.r r0) {
        b[] arr_b = Mosaic.$childSerializers;
        h0.encodeIntElement(r0, 0, mosaic0.getNo());
        if(h0.shouldEncodeElementDefault(r0, 1) || !MatrixValues.equals-impl0(mosaic0.getMatrixValues-pp_Gbr8(), MatrixValues.constructor-impl$default(null, 1, null))) {
            h0.encodeSerializableElement(r0, 1, arr_b[1], MatrixValues.box-impl(mosaic0.getMatrixValues-pp_Gbr8()));
        }
        h0.encodeSerializableElement(r0, 2, arr_b[2], r.box-impl(mosaic0.getSize-NH-jbRc()));
        if(h0.shouldEncodeElementDefault(r0, 3) || Float.compare(mosaic0.intensity, 1.0f) != 0) {
            h0.encodeFloatElement(r0, 3, mosaic0.intensity);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || mosaic0.mosaicType != Type.Circle) {
            h0.encodeSerializableElement(r0, 4, arr_b[4], mosaic0.mosaicType);
        }
        if(h0.shouldEncodeElementDefault(r0, 5) || !r.equals-impl0(mosaic0.blockSizeRatio, O.s.Size(0.0f, 0.0f))) {
            h0.encodeSerializableElement(r0, 5, arr_b[5], r.box-impl(mosaic0.blockSizeRatio));
        }
    }
}

