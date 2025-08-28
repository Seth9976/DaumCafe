package com.kakao.kandinsky.core.kdphoto;

import D8.e;
import J8.h;
import J8.j;
import J8.l;
import O.r;
import android.graphics.Matrix;
import com.kakao.kandinsky.utils.MatrixValues;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287B)\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\n\u0010\u000BBA\b\u0011\u0012\u0006\u0010\f\u001A\u00020\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\n\u0010\u000FJ(\u0010\u0018\u001A\u00020\u00152\u0006\u0010\u0010\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u0013H\u00C1\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0016\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0016\u0010 \u001A\u00020\u0006H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0010\u0010!\u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b!\u0010\"J;\u0010%\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\bH\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010\'\u001A\u00020&H\u00D6\u0001\u00A2\u0006\u0004\b\'\u0010(J\u0010\u0010)\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b)\u0010\u001AJ\u001A\u0010-\u001A\u00020,2\b\u0010+\u001A\u0004\u0018\u00010*H\u00D6\u0003\u00A2\u0006\u0004\b-\u0010.R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u0010/\u001A\u0004\b0\u0010\u001AR \u0010\u0005\u001A\u00020\u00048\u0016X\u0096\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0005\u00101\u001A\u0004\b2\u0010\u001CR \u0010\u0007\u001A\u00020\u00068\u0016X\u0096\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0007\u00103\u001A\u0004\b4\u0010\u001FR\u0017\u0010\t\u001A\u00020\b8\u0006\u00A2\u0006\f\n\u0004\b\t\u00105\u001A\u0004\b6\u0010\"\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u00069"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Text;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "", "no", "Lcom/kakao/kandinsky/utils/MatrixValues;", "matrixValues", "LO/r;", "size", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "textData", "<init>", "(ILD8/e;JLcom/kakao/kandinsky/core/kdphoto/TextData;Lkotlin/jvm/internal/s;)V", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(IILD8/e;LO/r;Lcom/kakao/kandinsky/core/kdphoto/TextData;Lkotlinx/serialization/internal/D0;Lkotlin/jvm/internal/s;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/Text;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()I", "component2-pp_Gbr8", "()LD8/e;", "component2", "component3-NH-jbRc", "()J", "component3", "component4", "()Lcom/kakao/kandinsky/core/kdphoto/TextData;", "copy-FXPwcMo", "(ILD8/e;JLcom/kakao/kandinsky/core/kdphoto/TextData;)Lcom/kakao/kandinsky/core/kdphoto/Text;", "copy", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getNo", "LD8/e;", "getMatrixValues-pp_Gbr8", "J", "getSize-NH-jbRc", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "getTextData", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class Text implements Absolute {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/Text.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/Text;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/Text;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer text$$serializer0 = new .serializer();
            .serializer.INSTANCE = text$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.Text", text$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("no", false);
            pluginGeneratedSerialDescriptor0.addElement("matrixValues", true);
            pluginGeneratedSerialDescriptor0.addElement("size", false);
            pluginGeneratedSerialDescriptor0.addElement("textData", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            b[] arr_b = Text.$childSerializers;
            return new b[]{S.INSTANCE, arr_b[1], arr_b[2], com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE};
        }

        public Text deserialize(j j0) {
            e e0;
            int v2;
            TextData textData0;
            int v1;
            r r1;
            A.checkNotNullParameter(j0, "decoder");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = Text.$childSerializers;
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                MatrixValues matrixValues0 = (MatrixValues)f0.decodeSerializableElement(r0, 1, arr_b[1], null);
                r1 = (r)f0.decodeSerializableElement(r0, 2, arr_b[2], null);
                v1 = v;
                textData0 = (TextData)f0.decodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE, null);
                v2 = 15;
                e0 = matrixValues0 == null ? null : matrixValues0.unbox-impl();
            }
            else {
                int v3 = 0;
                int v4 = 0;
                r r2 = null;
                TextData textData1 = null;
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
                            r2 = (r)f0.decodeSerializableElement(r0, 2, arr_b[2], r2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            textData1 = (TextData)f0.decodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE, textData1);
                            v4 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                r1 = r2;
                v1 = v3;
                textData0 = textData1;
                v2 = v4;
                e0 = e1;
            }
            f0.endStructure(r0);
            return new Text(v2, v1, e0, r1, textData0, null, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public kotlinx.serialization.descriptors.r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, Text text0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(text0, "value");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            Text.write$Self$kdphoto_release(text0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((Text)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Text$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Text;", "serializer", "()Lkotlinx/serialization/b;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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
    private final e matrixValues;
    private final int no;
    private final long size;
    private final TextData textData;

    static {
        Text.Companion = new Companion(null);
        Text.$childSerializers = new b[]{null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(MatrixValues.class), null, new b[0]), new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(r.class), null, new b[0]), null};
    }

    private Text(int v, int v1, e e0, r r0, TextData textData0, D0 d00) {
        if(13 != (v & 13)) {
            t0.throwMissingFieldException(v, 13, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.no = v1;
        this.matrixValues = (v & 2) == 0 ? MatrixValues.constructor-impl$default(null, 1, null) : e0;
        this.size = r0.unbox-impl();
        this.textData = textData0;
    }

    @f
    public Text(int v, int v1, e e0, r r0, TextData textData0, D0 d00, s s0) {
        this(v, v1, e0, r0, textData0, d00);
    }

    private Text(int v, e e0, long v1, TextData textData0) {
        A.checkNotNullParameter(e0, "matrixValues");
        A.checkNotNullParameter(textData0, "textData");
        super();
        this.no = v;
        this.matrixValues = e0;
        this.size = v1;
        this.textData = textData0;
    }

    public Text(int v, e e0, long v1, TextData textData0, int v2, s s0) {
        if((v2 & 2) != 0) {
            e0 = MatrixValues.constructor-impl$default(null, 1, null);
        }
        this(v, e0, v1, textData0, null);
    }

    public Text(int v, e e0, long v1, TextData textData0, s s0) {
        this(v, e0, v1, textData0);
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

    public final TextData component4() {
        return this.textData;
    }

    public final Text copy-FXPwcMo(int v, e e0, long v1, TextData textData0) {
        A.checkNotNullParameter(e0, "matrixValues");
        A.checkNotNullParameter(textData0, "textData");
        return new Text(v, e0, v1, textData0, null);
    }

    public static Text copy-FXPwcMo$default(Text text0, int v, e e0, long v1, TextData textData0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = text0.no;
        }
        if((v2 & 2) != 0) {
            e0 = text0.matrixValues;
        }
        if((v2 & 4) != 0) {
            v1 = text0.size;
        }
        if((v2 & 8) != 0) {
            textData0 = text0.textData;
        }
        return text0.copy-FXPwcMo(v, e0, v1, textData0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Text)) {
            return false;
        }
        if(this.no != ((Text)object0).no) {
            return false;
        }
        if(!MatrixValues.equals-impl0(this.matrixValues, ((Text)object0).matrixValues)) {
            return false;
        }
        return r.equals-impl0(this.size, ((Text)object0).size) ? A.areEqual(this.textData, ((Text)object0).textData) : false;
    }

    @Override  // com.kakao.kandinsky.core.kdphoto.Decoration$Absolute
    public Matrix getMatrix() {
        return DefaultImpls.getMatrix(this);
    }

    @Override  // com.kakao.kandinsky.core.kdphoto.Decoration$Absolute
    public e getMatrixValues-pp_Gbr8() {
        return this.matrixValues;
    }

    @Override  // com.kakao.kandinsky.core.kdphoto.Decoration$Absolute
    public int getNo() {
        return this.no;
    }

    @Override  // com.kakao.kandinsky.core.kdphoto.Decoration$Absolute
    public long getSize-NH-jbRc() {
        return this.size;
    }

    public final TextData getTextData() {
        return this.textData;
    }

    @Override
    public int hashCode() {
        return this.textData.hashCode() + (r.hashCode-impl(this.size) + (MatrixValues.hashCode-impl(this.matrixValues) + this.no * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        String s = r.toString-impl(this.size);
        StringBuilder stringBuilder0 = B.e.w("Text(no=", this.no, ", matrixValues=", "MatrixValues(values=" + this.matrixValues + ")", ", size=");
        stringBuilder0.append(s);
        stringBuilder0.append(", textData=");
        stringBuilder0.append(this.textData);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$kdphoto_release(Text text0, h h0, kotlinx.serialization.descriptors.r r0) {
        b[] arr_b = Text.$childSerializers;
        h0.encodeIntElement(r0, 0, text0.getNo());
        if(h0.shouldEncodeElementDefault(r0, 1) || !MatrixValues.equals-impl0(text0.getMatrixValues-pp_Gbr8(), MatrixValues.constructor-impl$default(null, 1, null))) {
            h0.encodeSerializableElement(r0, 1, arr_b[1], MatrixValues.box-impl(text0.getMatrixValues-pp_Gbr8()));
        }
        h0.encodeSerializableElement(r0, 2, arr_b[2], r.box-impl(text0.getSize-NH-jbRc()));
        h0.encodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE, text0.textData);
    }
}

