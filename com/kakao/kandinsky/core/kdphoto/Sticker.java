package com.kakao.kandinsky.core.kdphoto;

import D8.e;
import J8.h;
import J8.j;
import J8.l;
import O.r;
import android.graphics.Matrix;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000265B)\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\n\u0010\u000BBA\b\u0011\u0012\u0006\u0010\f\u001A\u00020\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\n\u0010\u000FJ(\u0010\u0018\u001A\u00020\u00152\u0006\u0010\u0010\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u0013H\u00C1\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0016\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001E\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\u0016\u0010\"\u001A\u00020\bH\u00C6\u0003\u00F8\u0001\u0000\u00F8\u0001\u0001\u00A2\u0006\u0004\b \u0010!J;\u0010%\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\bH\u00C6\u0001\u00F8\u0001\u0001\u00A2\u0006\u0004\b#\u0010$J\u0010\u0010&\u001A\u00020\u0006H\u00D6\u0001\u00A2\u0006\u0004\b&\u0010\u001FJ\u0010\u0010\'\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\'\u0010\u001AJ\u001A\u0010+\u001A\u00020*2\b\u0010)\u001A\u0004\u0018\u00010(H\u00D6\u0003\u00A2\u0006\u0004\b+\u0010,R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u0010-\u001A\u0004\b.\u0010\u001AR \u0010\u0005\u001A\u00020\u00048\u0016X\u0096\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\u0005\u0010/\u001A\u0004\b0\u0010\u001CR\u0017\u0010\u0007\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00101\u001A\u0004\b2\u0010\u001FR \u0010\t\u001A\u00020\b8\u0016X\u0096\u0004\u00F8\u0001\u0001\u00F8\u0001\u0000\u00A2\u0006\f\n\u0004\b\t\u00103\u001A\u0004\b4\u0010!\u0082\u0002\u000B\n\u0002\b!\n\u0005\b\u00A1\u001E0\u0001\u00A8\u00067"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Absolute;", "", "no", "Lcom/kakao/kandinsky/utils/MatrixValues;", "matrixValues", "", "stickerUrl", "LO/r;", "size", "<init>", "(ILD8/e;Ljava/lang/String;JLkotlin/jvm/internal/s;)V", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(IILD8/e;Ljava/lang/String;LO/r;Lkotlinx/serialization/internal/D0;Lkotlin/jvm/internal/s;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/Sticker;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()I", "component2-pp_Gbr8", "()LD8/e;", "component2", "component3", "()Ljava/lang/String;", "component4-NH-jbRc", "()J", "component4", "copy-ZG1bdyc", "(ILD8/e;Ljava/lang/String;J)Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "copy", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getNo", "LD8/e;", "getMatrixValues-pp_Gbr8", "Ljava/lang/String;", "getStickerUrl", "J", "getSize-NH-jbRc", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public final class Sticker implements Absolute {
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/Sticker.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/Sticker;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final PluginGeneratedSerialDescriptor descriptor;

        static {
            .serializer sticker$$serializer0 = new .serializer();
            .serializer.INSTANCE = sticker$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.Sticker", sticker$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("no", false);
            pluginGeneratedSerialDescriptor0.addElement("matrixValues", true);
            pluginGeneratedSerialDescriptor0.addElement("stickerUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("size", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] childSerializers() {
            b[] arr_b = Sticker.$childSerializers;
            return new b[]{S.INSTANCE, arr_b[1], I0.INSTANCE, arr_b[3]};
        }

        public Sticker deserialize(j j0) {
            e e0;
            int v2;
            String s1;
            int v1;
            r r1;
            A.checkNotNullParameter(j0, "decoder");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            J8.f f0 = j0.beginStructure(r0);
            b[] arr_b = Sticker.$childSerializers;
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                MatrixValues matrixValues0 = (MatrixValues)f0.decodeSerializableElement(r0, 1, arr_b[1], null);
                String s = f0.decodeStringElement(r0, 2);
                r1 = (r)f0.decodeSerializableElement(r0, 3, arr_b[3], null);
                v1 = v;
                s1 = s;
                v2 = 15;
                e0 = matrixValues0 == null ? null : matrixValues0.unbox-impl();
            }
            else {
                int v3 = 0;
                int v4 = 0;
                r r2 = null;
                String s2 = null;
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
                            s2 = f0.decodeStringElement(r0, 2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            r2 = (r)f0.decodeSerializableElement(r0, 3, arr_b[3], r2);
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
                s1 = s2;
                v2 = v4;
                e0 = e1;
            }
            f0.endStructure(r0);
            return new Sticker(v2, v1, e0, s1, r1, null, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        @Override  // kotlinx.serialization.internal.H
        public kotlinx.serialization.descriptors.r getDescriptor() {
            return .serializer.descriptor;
        }

        public void serialize(l l0, Sticker sticker0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(sticker0, "value");
            kotlinx.serialization.descriptors.r r0 = this.getDescriptor();
            h h0 = l0.beginStructure(r0);
            Sticker.write$Self$kdphoto_release(sticker0, h0, r0);
            h0.endStructure(r0);
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((Sticker)object0));
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Sticker$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Sticker;", "serializer", "()Lkotlinx/serialization/b;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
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
    private final String stickerUrl;

    static {
        Sticker.Companion = new Companion(null);
        Sticker.$childSerializers = new b[]{null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(MatrixValues.class), null, new b[0]), null, new ContextualSerializer(kotlin.jvm.internal.G.getOrCreateKotlinClass(r.class), null, new b[0])};
    }

    private Sticker(int v, int v1, e e0, String s, r r0, D0 d00) {
        if(13 != (v & 13)) {
            t0.throwMissingFieldException(v, 13, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.no = v1;
        this.matrixValues = (v & 2) == 0 ? MatrixValues.constructor-impl$default(null, 1, null) : e0;
        this.stickerUrl = s;
        this.size = r0.unbox-impl();
    }

    @f
    public Sticker(int v, int v1, e e0, String s, r r0, D0 d00, s s1) {
        this(v, v1, e0, s, r0, d00);
    }

    private Sticker(int v, e e0, String s, long v1) {
        A.checkNotNullParameter(e0, "matrixValues");
        A.checkNotNullParameter(s, "stickerUrl");
        super();
        this.no = v;
        this.matrixValues = e0;
        this.stickerUrl = s;
        this.size = v1;
    }

    public Sticker(int v, e e0, String s, long v1, int v2, s s1) {
        if((v2 & 2) != 0) {
            e0 = MatrixValues.constructor-impl$default(null, 1, null);
        }
        this(v, e0, s, v1, null);
    }

    public Sticker(int v, e e0, String s, long v1, s s1) {
        this(v, e0, s, v1);
    }

    public final int component1() {
        return this.no;
    }

    public final e component2-pp_Gbr8() {
        return this.matrixValues;
    }

    public final String component3() {
        return this.stickerUrl;
    }

    public final long component4-NH-jbRc() {
        return this.size;
    }

    public final Sticker copy-ZG1bdyc(int v, e e0, String s, long v1) {
        A.checkNotNullParameter(e0, "matrixValues");
        A.checkNotNullParameter(s, "stickerUrl");
        return new Sticker(v, e0, s, v1, null);
    }

    public static Sticker copy-ZG1bdyc$default(Sticker sticker0, int v, e e0, String s, long v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            v = sticker0.no;
        }
        if((v2 & 2) != 0) {
            e0 = sticker0.matrixValues;
        }
        if((v2 & 4) != 0) {
            s = sticker0.stickerUrl;
        }
        if((v2 & 8) != 0) {
            v1 = sticker0.size;
        }
        return sticker0.copy-ZG1bdyc(v, e0, s, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Sticker)) {
            return false;
        }
        if(this.no != ((Sticker)object0).no) {
            return false;
        }
        if(!MatrixValues.equals-impl0(this.matrixValues, ((Sticker)object0).matrixValues)) {
            return false;
        }
        return A.areEqual(this.stickerUrl, ((Sticker)object0).stickerUrl) ? r.equals-impl0(this.size, ((Sticker)object0).size) : false;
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

    public final String getStickerUrl() {
        return this.stickerUrl;
    }

    @Override
    public int hashCode() {
        return r.hashCode-impl(this.size) + j0.e((MatrixValues.hashCode-impl(this.matrixValues) + this.no * 0x1F) * 0x1F, 0x1F, this.stickerUrl);
    }

    @Override
    public String toString() {
        String s = r.toString-impl(this.size);
        return a.t(B.e.w("Sticker(no=", this.no, ", matrixValues=", "MatrixValues(values=" + this.matrixValues + ")", ", stickerUrl="), this.stickerUrl, ", size=", s, ")");
    }

    public static final void write$Self$kdphoto_release(Sticker sticker0, h h0, kotlinx.serialization.descriptors.r r0) {
        b[] arr_b = Sticker.$childSerializers;
        h0.encodeIntElement(r0, 0, sticker0.getNo());
        if(h0.shouldEncodeElementDefault(r0, 1) || !MatrixValues.equals-impl0(sticker0.getMatrixValues-pp_Gbr8(), MatrixValues.constructor-impl$default(null, 1, null))) {
            h0.encodeSerializableElement(r0, 1, arr_b[1], MatrixValues.box-impl(sticker0.getMatrixValues-pp_Gbr8()));
        }
        h0.encodeStringElement(r0, 2, sticker0.stickerUrl);
        h0.encodeSerializableElement(r0, 3, arr_b[3], r.box-impl(sticker0.getSize-NH-jbRc()));
    }
}

