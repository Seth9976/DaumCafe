package com.kakao.kandinsky.core.kdphoto;

import B.e;
import J8.h;
import J8.j;
import J8.l;
import O.r;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.F;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\f\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B9\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0004\u0012\b\b\u0002\u0010\b\u001A\u00020\u0004\u00A2\u0006\u0004\b\t\u0010\nBE\b\u0011\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\t\u0010\u000FJ(\u0010\u0018\u001A\u00020\u00152\u0006\u0010\u0010\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u0013H\u00C1\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u001B\u001A\u00020\u0002H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u001C\u0010\u001DJ\u0010\u0010\u001E\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001DJ\u0010\u0010\u001F\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010\u001DJ\u0010\u0010 \u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b \u0010\u001DJE\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u0004H\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b!\u0010\"J\u0010\u0010%\u001A\u00020$H\u00D6\u0001\u00A2\u0006\u0004\b%\u0010&J\u0010\u0010\'\u001A\u00020\u000BH\u00D6\u0001\u00A2\u0006\u0004\b\'\u0010(J\u001A\u0010+\u001A\u00020*2\b\u0010)\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003\u00A2\u0006\u0004\b+\u0010,R\u001D\u0010\u0003\u001A\u00020\u00028\u0006\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0003\u0010-\u001A\u0004\b.\u0010\u001AR\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010/\u001A\u0004\b0\u0010\u001DR\u0017\u0010\u0006\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010/\u001A\u0004\b1\u0010\u001DR\u0017\u0010\u0007\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010/\u001A\u0004\b2\u0010\u001DR\u0017\u0010\b\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\b\u0010/\u001A\u0004\b3\u0010\u001D\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u00066"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "", "LO/r;", "originalSize", "", "widthRatio", "rotate", "horizontalPaddingRatio", "verticalPaddingRatio", "<init>", "(JFFFFLkotlin/jvm/internal/s;)V", "", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(ILO/r;FFFFLkotlinx/serialization/internal/D0;Lkotlin/jvm/internal/s;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1-NH-jbRc", "()J", "component1", "component2", "()F", "component3", "component4", "component5", "copy-_93gMUo", "(JFFFF)Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "copy", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getOriginalSize-NH-jbRc", "F", "getWidthRatio", "getRotate", "getHorizontalPaddingRatio", "getVerticalPaddingRatio", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class SignatureMetaData {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/SignatureMetaData.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer signatureMetaData$$serializer0 = new .serializer();
            .serializer.INSTANCE = signatureMetaData$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.SignatureMetaData", signatureMetaData$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("originalSize", true);
            pluginGeneratedSerialDescriptor0.addElement("widthRatio", true);
            pluginGeneratedSerialDescriptor0.addElement("rotate", true);
            pluginGeneratedSerialDescriptor0.addElement("horizontalPaddingRatio", true);
            pluginGeneratedSerialDescriptor0.addElement("verticalPaddingRatio", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            return new b[]{SignatureMetaData.$childSerializers[0], F.INSTANCE, F.INSTANCE, F.INSTANCE, F.INSTANCE};
        }

        public SignatureMetaData deserialize(j j0) {
            int v;
            float f6;
            float f5;
            float f4;
            float f3;
            r r2;
            A.checkNotNullParameter(j0, "decoder");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = SignatureMetaData.$childSerializers;
            if(f0.decodeSequentially()) {
                r r1 = (r)f0.decodeSerializableElement(r0, 0, arr_b[0], null);
                float f1 = f0.decodeFloatElement(r0, 1);
                float f2 = f0.decodeFloatElement(r0, 2);
                r2 = r1;
                f3 = f1;
                f4 = f0.decodeFloatElement(r0, 3);
                f5 = f0.decodeFloatElement(r0, 4);
                f6 = f2;
                v = 0x1F;
            }
            else {
                float f7 = 0.0f;
                float f8 = 0.0f;
                float f9 = 0.0f;
                int v1 = 0;
                r r3 = null;
                float f10 = 0.0f;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            r3 = (r)f0.decodeSerializableElement(r0, 0, arr_b[0], r3);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            f7 = f0.decodeFloatElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            f9 = f0.decodeFloatElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            f10 = f0.decodeFloatElement(r0, 3);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            f8 = f0.decodeFloatElement(r0, 4);
                            v1 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                f3 = f7;
                f4 = f10;
                f5 = f8;
                f6 = f9;
                v = v1;
                r2 = r3;
            }
            f0.endStructure(r0);
            return new SignatureMetaData(v, r2, f3, f6, f4, f5, null, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public kotlinx.serialization.descriptors.r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, SignatureMetaData signatureMetaData0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(signatureMetaData0, "value");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            SignatureMetaData.write$Self$kdphoto_release(signatureMetaData0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((SignatureMetaData)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "serializer", "()Lkotlinx/serialization/b;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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

    private static final b[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final float horizontalPaddingRatio;
    private final long originalSize;
    private final float rotate;
    private final float verticalPaddingRatio;
    private final float widthRatio;

    static {
        SignatureMetaData.Companion = new Companion(null);
        SignatureMetaData.$childSerializers = new b[]{new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(r.class), null, new b[0]), null, null, null, null};
    }

    private SignatureMetaData(int v, r r0, float f, float f1, float f2, float f3, D0 d00) {
        super();
        this.originalSize = (v & 1) == 0 ? r.Companion.getZero-NH-jbRc() : r0.unbox-impl();
        this.widthRatio = (v & 2) == 0 ? 0.0f : f;
        this.rotate = (v & 4) == 0 ? 0.0f : f1;
        this.horizontalPaddingRatio = (v & 8) == 0 ? 0.0f : f2;
        if((v & 16) == 0) {
            this.verticalPaddingRatio = 0.0f;
            return;
        }
        this.verticalPaddingRatio = f3;
    }

    @f
    public SignatureMetaData(int v, r r0, float f, float f1, float f2, float f3, D0 d00, s s0) {
        this(v, r0, f, f1, f2, f3, d00);
    }

    private SignatureMetaData(long v, float f, float f1, float f2, float f3) {
        super();
        this.originalSize = v;
        this.widthRatio = f;
        this.rotate = f1;
        this.horizontalPaddingRatio = f2;
        this.verticalPaddingRatio = f3;
    }

    public SignatureMetaData(long v, float f, float f1, float f2, float f3, int v1, s s0) {
        this(((v1 & 1) == 0 ? v : r.Companion.getZero-NH-jbRc()), ((v1 & 2) == 0 ? f : 0.0f), ((v1 & 4) == 0 ? f1 : 0.0f), ((v1 & 8) == 0 ? f2 : 0.0f), ((v1 & 16) == 0 ? f3 : 0.0f), null);
    }

    public SignatureMetaData(long v, float f, float f1, float f2, float f3, s s0) {
        this(v, f, f1, f2, f3);
    }

    public final long component1-NH-jbRc() {
        return this.originalSize;
    }

    public final float component2() {
        return this.widthRatio;
    }

    public final float component3() {
        return this.rotate;
    }

    public final float component4() {
        return this.horizontalPaddingRatio;
    }

    public final float component5() {
        return this.verticalPaddingRatio;
    }

    public final SignatureMetaData copy-_93gMUo(long v, float f, float f1, float f2, float f3) {
        return new SignatureMetaData(v, f, f1, f2, f3, null);
    }

    public static SignatureMetaData copy-_93gMUo$default(SignatureMetaData signatureMetaData0, long v, float f, float f1, float f2, float f3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = signatureMetaData0.originalSize;
        }
        if((v1 & 2) != 0) {
            f = signatureMetaData0.widthRatio;
        }
        if((v1 & 4) != 0) {
            f1 = signatureMetaData0.rotate;
        }
        if((v1 & 8) != 0) {
            f2 = signatureMetaData0.horizontalPaddingRatio;
        }
        if((v1 & 16) != 0) {
            f3 = signatureMetaData0.verticalPaddingRatio;
        }
        return signatureMetaData0.copy-_93gMUo(v, f, f1, f2, f3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SignatureMetaData)) {
            return false;
        }
        if(!r.equals-impl0(this.originalSize, ((SignatureMetaData)object0).originalSize)) {
            return false;
        }
        if(Float.compare(this.widthRatio, ((SignatureMetaData)object0).widthRatio) != 0) {
            return false;
        }
        if(Float.compare(this.rotate, ((SignatureMetaData)object0).rotate) != 0) {
            return false;
        }
        return Float.compare(this.horizontalPaddingRatio, ((SignatureMetaData)object0).horizontalPaddingRatio) == 0 ? Float.compare(this.verticalPaddingRatio, ((SignatureMetaData)object0).verticalPaddingRatio) == 0 : false;
    }

    public final float getHorizontalPaddingRatio() {
        return this.horizontalPaddingRatio;
    }

    public final long getOriginalSize-NH-jbRc() {
        return this.originalSize;
    }

    public final float getRotate() {
        return this.rotate;
    }

    public final float getVerticalPaddingRatio() {
        return this.verticalPaddingRatio;
    }

    public final float getWidthRatio() {
        return this.widthRatio;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.verticalPaddingRatio) + e.a(this.horizontalPaddingRatio, e.a(this.rotate, e.a(this.widthRatio, r.hashCode-impl(this.originalSize) * 0x1F, 0x1F), 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        String s = r.toString-impl(this.originalSize);
        StringBuilder stringBuilder0 = new StringBuilder("SignatureMetaData(originalSize=");
        stringBuilder0.append(s);
        stringBuilder0.append(", widthRatio=");
        stringBuilder0.append(this.widthRatio);
        stringBuilder0.append(", rotate=");
        stringBuilder0.append(this.rotate);
        stringBuilder0.append(", horizontalPaddingRatio=");
        stringBuilder0.append(this.horizontalPaddingRatio);
        stringBuilder0.append(", verticalPaddingRatio=");
        return e.h(this.verticalPaddingRatio, ")", stringBuilder0);
    }

    public static final void write$Self$kdphoto_release(SignatureMetaData signatureMetaData0, h h0, kotlinx.serialization.descriptors.r r0) {
        b[] arr_b = SignatureMetaData.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || !r.equals-impl0(signatureMetaData0.originalSize, r.Companion.getZero-NH-jbRc())) {
            h0.encodeSerializableElement(r0, 0, arr_b[0], r.box-impl(signatureMetaData0.originalSize));
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || Float.compare(signatureMetaData0.widthRatio, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 1, signatureMetaData0.widthRatio);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || Float.compare(signatureMetaData0.rotate, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 2, signatureMetaData0.rotate);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || Float.compare(signatureMetaData0.horizontalPaddingRatio, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 3, signatureMetaData0.horizontalPaddingRatio);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || Float.compare(signatureMetaData0.verticalPaddingRatio, 0.0f) != 0) {
            h0.encodeFloatElement(r0, 4, signatureMetaData0.verticalPaddingRatio);
        }
    }
}

