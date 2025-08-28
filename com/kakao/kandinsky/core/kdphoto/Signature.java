package com.kakao.kandinsky.core.kdphoto;

import B.e;
import J8.h;
import J8.j;
import J8.l;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import androidx.compose.ui.graphics.e0;
import androidx.compose.ui.text.style.x;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.F;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00182\u00020\u0001:\u0003\u0018\u0019\u001AB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003B\u001B\b\u0017\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ(\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\t\u001A\u00020\u00002\u0006\u0010\u000B\u001A\u00020\n2\u0006\u0010\r\u001A\u00020\fHÇ\u0001¢\u0006\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0013\u001A\u00020\u00048&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001A\u00020\u00148&X¦\u0004¢\u0006\u0006\u001A\u0004\b\u0015\u0010\u0016\u0082\u0001\u0002\u001B\u001C¨\u0006\u001D"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature;", "Lcom/kakao/kandinsky/core/kdphoto/Decoration$Relative;", "<init>", "()V", "", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(ILkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self", "(Lcom/kakao/kandinsky/core/kdphoto/Signature;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "getNo", "()I", "no", "Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "getMetaData", "()Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "metaData", "Companion", "Image", "Text", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
@g
public abstract class Signature implements Relative {
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "serializer", "()Lkotlinx/serialization/b;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final b get$cachedSerializer() {
            return (b)Signature.$cachedSerializer$delegate.getValue();
        }

        public final b serializer() {
            return this.get$cachedSerializer();
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\r\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B-\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\n\u0010\u000BB?\b\u0011\u0012\u0006\u0010\f\u001A\u00020\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\n\u0010\u000FJ(\u0010\u0018\u001A\u00020\u00152\u0006\u0010\u0010\u001A\u00020\u00002\u0006\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0014\u001A\u00020\u0013H\u00C1\u0001\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\u0019\u0010\u001AJ\u0010\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001D\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0010\u0010\u001F\u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b\u001F\u0010 J8\u0010!\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\bH\u00C6\u0001\u00A2\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b#\u0010\u001CJ\u0010\u0010$\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b$\u0010\u001AJ\u001A\u0010(\u001A\u00020\'2\b\u0010&\u001A\u0004\u0018\u00010%H\u00D6\u0003\u00A2\u0006\u0004\b(\u0010)R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u0010*\u001A\u0004\b+\u0010\u001AR\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010,\u001A\u0004\b-\u0010\u001CR\u0017\u0010\u0007\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u0010.\u001A\u0004\b/\u0010\u001ER\u001A\u0010\t\u001A\u00020\b8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\t\u00100\u001A\u0004\b1\u0010 \u00A8\u00064"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "", "no", "", "uri", "", "alpha", "Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "metaData", "<init>", "(ILjava/lang/String;FLcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;)V", "seen1", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(IILjava/lang/String;FLcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;Lkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()F", "component4", "()Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "copy", "(ILjava/lang/String;FLcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;)Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getNo", "Ljava/lang/String;", "getUri", "F", "getAlpha", "Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "getMetaData", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @g
    public static final class Image extends Signature {
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/Signature.Image.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        @f
        public static final class .serializer implements H {
            public static final int $stable;
            public static final .serializer INSTANCE;
            private static final PluginGeneratedSerialDescriptor descriptor;

            static {
                .serializer signature$Image$$serializer0 = new .serializer();
                .serializer.INSTANCE = signature$Image$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.Signature.Image", signature$Image$$serializer0, 4);
                pluginGeneratedSerialDescriptor0.addElement("no", true);
                pluginGeneratedSerialDescriptor0.addElement("uri", false);
                pluginGeneratedSerialDescriptor0.addElement("alpha", true);
                pluginGeneratedSerialDescriptor0.addElement("metaData", true);
                .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            }

            private .serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] childSerializers() {
                return new b[]{S.INSTANCE, I0.INSTANCE, F.INSTANCE, com.kakao.kandinsky.core.kdphoto.SignatureMetaData..serializer.INSTANCE};
            }

            public Image deserialize(j j0) {
                int v2;
                String s1;
                float f2;
                SignatureMetaData signatureMetaData0;
                int v1;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = this.getDescriptor();
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    int v = f0.decodeIntElement(r0, 0);
                    String s = f0.decodeStringElement(r0, 1);
                    float f1 = f0.decodeFloatElement(r0, 2);
                    v1 = v;
                    signatureMetaData0 = (SignatureMetaData)f0.decodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.SignatureMetaData..serializer.INSTANCE, null);
                    f2 = f1;
                    s1 = s;
                    v2 = 15;
                }
                else {
                    int v3 = 0;
                    String s2 = null;
                    SignatureMetaData signatureMetaData1 = null;
                    float f3 = 0.0f;
                    int v4 = 0;
                    boolean z = true;
                    while(z) {
                        int v5 = f0.decodeElementIndex(r0);
                        switch(v5) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                v4 = f0.decodeIntElement(r0, 0);
                                v3 |= 1;
                                break;
                            }
                            case 1: {
                                s2 = f0.decodeStringElement(r0, 1);
                                v3 |= 2;
                                break;
                            }
                            case 2: {
                                f3 = f0.decodeFloatElement(r0, 2);
                                v3 |= 4;
                                break;
                            }
                            case 3: {
                                signatureMetaData1 = (SignatureMetaData)f0.decodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.SignatureMetaData..serializer.INSTANCE, signatureMetaData1);
                                v3 |= 8;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v5);
                            }
                        }
                    }
                    v1 = v4;
                    f2 = f3;
                    v2 = v3;
                    s1 = s2;
                    signatureMetaData0 = signatureMetaData1;
                }
                f0.endStructure(r0);
                return new Image(v2, v1, s1, f2, signatureMetaData0, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            @Override  // kotlinx.serialization.internal.H
            public r getDescriptor() {
                return .serializer.descriptor;
            }

            public void serialize(l l0, Image signature$Image0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(signature$Image0, "value");
                r r0 = this.getDescriptor();
                h h0 = l0.beginStructure(r0);
                Image.write$Self$kdphoto_release(signature$Image0, h0, r0);
                h0.endStructure(r0);
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Image)object0));
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature$Image$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Image;", "serializer", "()Lkotlinx/serialization/b;", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class com.kakao.kandinsky.core.kdphoto.Signature.Image.Companion {
            private com.kakao.kandinsky.core.kdphoto.Signature.Image.Companion() {
                super();
            }

            public com.kakao.kandinsky.core.kdphoto.Signature.Image.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return .serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final com.kakao.kandinsky.core.kdphoto.Signature.Image.Companion Companion;
        private final float alpha;
        private final SignatureMetaData metaData;
        private final int no;
        private final String uri;

        static {
            Image.Companion = new com.kakao.kandinsky.core.kdphoto.Signature.Image.Companion(null);
        }

        @f
        public Image(int v, int v1, String s, float f, SignatureMetaData signatureMetaData0, D0 d00) {
            if(2 != (v & 2)) {
                t0.throwMissingFieldException(v, 2, .serializer.INSTANCE.getDescriptor());
            }
            super(v, d00);
            if((v & 1) == 0) {
                v1 = 0;
            }
            this.no = v1;
            this.uri = s;
            this.alpha = (v & 4) == 0 ? 100.0f : f;
            if((v & 8) == 0) {
                this.metaData = new SignatureMetaData(0L, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null);
                return;
            }
            this.metaData = signatureMetaData0;
        }

        public Image(int v, String s, float f, SignatureMetaData signatureMetaData0) {
            A.checkNotNullParameter(s, "uri");
            A.checkNotNullParameter(signatureMetaData0, "metaData");
            super(null);
            this.no = v;
            this.uri = s;
            this.alpha = f;
            this.metaData = signatureMetaData0;
        }

        public Image(int v, String s, float f, SignatureMetaData signatureMetaData0, int v1, s s1) {
            if((v1 & 1) != 0) {
                v = 0;
            }
            if((v1 & 4) != 0) {
                f = 100.0f;
            }
            if((v1 & 8) != 0) {
                signatureMetaData0 = new SignatureMetaData(0L, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null);
            }
            this(v, s, f, signatureMetaData0);
        }

        public final int component1() {
            return this.no;
        }

        public final String component2() {
            return this.uri;
        }

        public final float component3() {
            return this.alpha;
        }

        public final SignatureMetaData component4() {
            return this.metaData;
        }

        public final Image copy(int v, String s, float f, SignatureMetaData signatureMetaData0) {
            A.checkNotNullParameter(s, "uri");
            A.checkNotNullParameter(signatureMetaData0, "metaData");
            return new Image(v, s, f, signatureMetaData0);
        }

        public static Image copy$default(Image signature$Image0, int v, String s, float f, SignatureMetaData signatureMetaData0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = signature$Image0.no;
            }
            if((v1 & 2) != 0) {
                s = signature$Image0.uri;
            }
            if((v1 & 4) != 0) {
                f = signature$Image0.alpha;
            }
            if((v1 & 8) != 0) {
                signatureMetaData0 = signature$Image0.metaData;
            }
            return signature$Image0.copy(v, s, f, signatureMetaData0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Image)) {
                return false;
            }
            if(this.no != ((Image)object0).no) {
                return false;
            }
            if(!A.areEqual(this.uri, ((Image)object0).uri)) {
                return false;
            }
            return Float.compare(this.alpha, ((Image)object0).alpha) == 0 ? A.areEqual(this.metaData, ((Image)object0).metaData) : false;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        @Override  // com.kakao.kandinsky.core.kdphoto.Signature
        public SignatureMetaData getMetaData() {
            return this.metaData;
        }

        @Override  // com.kakao.kandinsky.core.kdphoto.Signature
        public int getNo() {
            return this.no;
        }

        public final String getUri() {
            return this.uri;
        }

        @Override
        public int hashCode() {
            return this.metaData.hashCode() + e.a(this.alpha, j0.e(this.no * 0x1F, 0x1F, this.uri), 0x1F);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = e.w("Image(no=", this.no, ", uri=", this.uri, ", alpha=");
            stringBuilder0.append(this.alpha);
            stringBuilder0.append(", metaData=");
            stringBuilder0.append(this.metaData);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }

        public static final void write$Self$kdphoto_release(Image signature$Image0, h h0, r r0) {
            if(h0.shouldEncodeElementDefault(r0, 0) || signature$Image0.getNo() != 0) {
                h0.encodeIntElement(r0, 0, signature$Image0.getNo());
            }
            h0.encodeStringElement(r0, 1, signature$Image0.uri);
            if(h0.shouldEncodeElementDefault(r0, 2) || Float.compare(signature$Image0.alpha, 100.0f) != 0) {
                h0.encodeFloatElement(r0, 2, signature$Image0.alpha);
            }
            if(h0.shouldEncodeElementDefault(r0, 3) || !A.areEqual(signature$Image0.getMetaData(), new SignatureMetaData(0L, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null))) {
                h0.encodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.SignatureMetaData..serializer.INSTANCE, signature$Image0.getMetaData());
            }
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000F\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002<;B+\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\n\u0010\u000BBI\b\u0011\u0012\u0006\u0010\f\u001A\u00020\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\u0004\b\n\u0010\u0010J(\u0010\u0019\u001A\u00020\u00162\u0006\u0010\u0011\u001A\u00020\u00002\u0006\u0010\u0013\u001A\u00020\u00122\u0006\u0010\u0015\u001A\u00020\u0014H\u00C1\u0001\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001F\u001A\u00020\u001C2\u0006\u0010\u001B\u001A\u00020\u001A\u00F8\u0001\u0000\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u0010\u0010 \u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b \u0010!J\u0010\u0010\"\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001A\u00020\u0006H\u00C6\u0003\u00A2\u0006\u0004\b$\u0010%J\u0010\u0010&\u001A\u00020\bH\u00C6\u0003\u00A2\u0006\u0004\b&\u0010\'J8\u0010(\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\bH\u00C6\u0001\u00A2\u0006\u0004\b(\u0010)J\u0010\u0010+\u001A\u00020*H\u00D6\u0001\u00A2\u0006\u0004\b+\u0010,J\u0010\u0010-\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b-\u0010!J\u001A\u00100\u001A\u00020\u00062\b\u0010/\u001A\u0004\u0018\u00010.H\u00D6\u0003\u00A2\u0006\u0004\b0\u00101R\u001A\u0010\u0003\u001A\u00020\u00028\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\u0003\u00102\u001A\u0004\b3\u0010!R\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u00104\u001A\u0004\b5\u0010#R\u0017\u0010\u0007\u001A\u00020\u00068\u0006\u00A2\u0006\f\n\u0004\b\u0007\u00106\u001A\u0004\b7\u0010%R\u001A\u0010\t\u001A\u00020\b8\u0016X\u0096\u0004\u00A2\u0006\f\n\u0004\b\t\u00108\u001A\u0004\b9\u0010\'R\u0017\u0010\r\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\r\u00104\u001A\u0004\b:\u0010#\u0082\u0002\u0007\n\u0005\b\u00A1\u001E0\u0001\u00A8\u0006="}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "Lcom/kakao/kandinsky/core/kdphoto/Signature;", "", "no", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "editTextData", "", "watermark", "Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "metaData", "<init>", "(ILcom/kakao/kandinsky/core/kdphoto/TextData;ZLcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;)V", "seen1", "textData", "Lkotlinx/serialization/internal/D0;", "serializationConstructorMarker", "(IILcom/kakao/kandinsky/core/kdphoto/TextData;ZLcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;Lcom/kakao/kandinsky/core/kdphoto/TextData;Lkotlinx/serialization/internal/D0;)V", "self", "LJ8/h;", "output", "Lkotlinx/serialization/descriptors/r;", "serialDesc", "Lkotlin/L;", "write$Self$kdphoto_release", "(Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;LJ8/h;Lkotlinx/serialization/descriptors/r;)V", "write$Self", "LO/r;", "size", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Text$Companion$WatermarkDrawData;", "getWatermarkDrawData-uvyYCjk", "(J)Lcom/kakao/kandinsky/core/kdphoto/Signature$Text$Companion$WatermarkDrawData;", "getWatermarkDrawData", "component1", "()I", "component2", "()Lcom/kakao/kandinsky/core/kdphoto/TextData;", "component3", "()Z", "component4", "()Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "copy", "(ILcom/kakao/kandinsky/core/kdphoto/TextData;ZLcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;)Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getNo", "Lcom/kakao/kandinsky/core/kdphoto/TextData;", "getEditTextData", "Z", "getWatermark", "Lcom/kakao/kandinsky/core/kdphoto/SignatureMetaData;", "getMetaData", "getTextData", "Companion", "$serializer", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    @g
    public static final class Text extends Signature {
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001A\u0010\u0007\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000B\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\tHÖ\u0001¢\u0006\u0004\b\u000B\u0010\fJ \u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001A\u00020\u00138VXÖ\u0005¢\u0006\u0006\u001A\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"com/kakao/kandinsky/core/kdphoto/Signature.Text.$serializer", "Lkotlinx/serialization/internal/H;", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "<init>", "()V", "", "Lkotlinx/serialization/b;", "childSerializers", "()[Lkotlinx/serialization/b;", "LJ8/j;", "decoder", "deserialize", "(LJ8/j;)Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "LJ8/l;", "encoder", "value", "Lkotlin/L;", "serialize", "(LJ8/l;Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;)V", "Lkotlinx/serialization/descriptors/r;", "getDescriptor", "()Lkotlinx/serialization/descriptors/r;", "descriptor", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        @f
        public static final class com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer implements H {
            public static final int $stable;
            public static final com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer INSTANCE;
            private static final PluginGeneratedSerialDescriptor descriptor;

            static {
                com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer signature$Text$$serializer0 = new com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer();
                com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer.INSTANCE = signature$Text$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("com.kakao.kandinsky.core.kdphoto.Signature.Text", signature$Text$$serializer0, 5);
                pluginGeneratedSerialDescriptor0.addElement("no", true);
                pluginGeneratedSerialDescriptor0.addElement("editTextData", false);
                pluginGeneratedSerialDescriptor0.addElement("watermark", false);
                pluginGeneratedSerialDescriptor0.addElement("metaData", true);
                pluginGeneratedSerialDescriptor0.addElement("textData", true);
                com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer.descriptor = pluginGeneratedSerialDescriptor0;
            }

            private com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] childSerializers() {
                return new b[]{S.INSTANCE, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE, i.INSTANCE, com.kakao.kandinsky.core.kdphoto.SignatureMetaData..serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE};
            }

            public Text deserialize(j j0) {
                int v2;
                TextData textData2;
                boolean z1;
                TextData textData1;
                SignatureMetaData signatureMetaData0;
                int v1;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = this.getDescriptor();
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    int v = f0.decodeIntElement(r0, 0);
                    TextData textData0 = (TextData)f0.decodeSerializableElement(r0, 1, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE, null);
                    boolean z = f0.decodeBooleanElement(r0, 2);
                    v1 = v;
                    signatureMetaData0 = (SignatureMetaData)f0.decodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.SignatureMetaData..serializer.INSTANCE, null);
                    textData1 = (TextData)f0.decodeSerializableElement(r0, 4, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE, null);
                    z1 = z;
                    textData2 = textData0;
                    v2 = 0x1F;
                }
                else {
                    int v3 = 0;
                    int v4 = 0;
                    TextData textData3 = null;
                    SignatureMetaData signatureMetaData1 = null;
                    TextData textData4 = null;
                    boolean z2 = false;
                    boolean z3 = true;
                    while(z3) {
                        int v5 = f0.decodeElementIndex(r0);
                        switch(v5) {
                            case -1: {
                                z3 = false;
                                break;
                            }
                            case 0: {
                                v3 = f0.decodeIntElement(r0, 0);
                                v4 |= 1;
                                break;
                            }
                            case 1: {
                                textData3 = (TextData)f0.decodeSerializableElement(r0, 1, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE, textData3);
                                v4 |= 2;
                                break;
                            }
                            case 2: {
                                z2 = f0.decodeBooleanElement(r0, 2);
                                v4 |= 4;
                                break;
                            }
                            case 3: {
                                signatureMetaData1 = (SignatureMetaData)f0.decodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.SignatureMetaData..serializer.INSTANCE, signatureMetaData1);
                                v4 |= 8;
                                break;
                            }
                            case 4: {
                                textData4 = (TextData)f0.decodeSerializableElement(r0, 4, com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE, textData4);
                                v4 |= 16;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v5);
                            }
                        }
                    }
                    v1 = v3;
                    z1 = z2;
                    v2 = v4;
                    textData2 = textData3;
                    signatureMetaData0 = signatureMetaData1;
                    textData1 = textData4;
                }
                f0.endStructure(r0);
                return new Text(v2, v1, textData2, z1, signatureMetaData0, textData1, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            @Override  // kotlinx.serialization.internal.H
            public r getDescriptor() {
                return com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer.descriptor;
            }

            public void serialize(l l0, Text signature$Text0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(signature$Text0, "value");
                r r0 = this.getDescriptor();
                h h0 = l0.beginStructure(r0);
                Text.write$Self$kdphoto_release(signature$Text0, h0, r0);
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

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001A\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000B\u001A\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000B\u0010\n¨\u0006\r"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature$Text$Companion;", "", "<init>", "()V", "Lkotlinx/serialization/b;", "Lcom/kakao/kandinsky/core/kdphoto/Signature$Text;", "serializer", "()Lkotlinx/serialization/b;", "", "HEIGHT_RATIO", "F", "PADDING_RATIO", "WatermarkDrawData", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
        public static final class com.kakao.kandinsky.core.kdphoto.Signature.Text.Companion {
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0004\u001A\u00020\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\f\u001A\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000BJ\u0016\u0010\u000F\u001A\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000EJ\u0016\u0010\u0011\u001A\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u000EJ;\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0004\u001A\u00020\u00022\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u0005HÆ\u0001ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0016\u001A\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001A\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001AJ\u001A\u0010\u001D\u001A\u00020\u001C2\b\u0010\u001B\u001A\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001D\u0010\u001ER\u0017\u0010\u0003\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001F\u001A\u0004\b \u0010\u000BR\u0017\u0010\u0004\u001A\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001F\u001A\u0004\b!\u0010\u000BR\u001D\u0010\u0006\u001A\u00020\u00058\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0006\u0010\"\u001A\u0004\b#\u0010\u000ER\u001D\u0010\u0007\u001A\u00020\u00058\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u0007\u0010\"\u001A\u0004\b$\u0010\u000E\u0082\u0002\u000B\n\u0002\b!\n\u0005\b¡\u001E0\u0001¨\u0006%"}, d2 = {"Lcom/kakao/kandinsky/core/kdphoto/Signature$Text$Companion$WatermarkDrawData;", "", "", "padding", "signScale", "LO/r;", "signSize", "boundsSize", "<init>", "(FFJJLkotlin/jvm/internal/s;)V", "component1", "()F", "component2", "component3-NH-jbRc", "()J", "component3", "component4-NH-jbRc", "component4", "copy-1k2P0P4", "(FFJJ)Lcom/kakao/kandinsky/core/kdphoto/Signature$Text$Companion$WatermarkDrawData;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getPadding", "getSignScale", "J", "getSignSize-NH-jbRc", "getBoundsSize-NH-jbRc", "kdphoto_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
            public static final class WatermarkDrawData {
                public static final int $stable;
                private final long boundsSize;
                private final float padding;
                private final float signScale;
                private final long signSize;

                private WatermarkDrawData(float f, float f1, long v, long v1) {
                    super();
                    this.padding = f;
                    this.signScale = f1;
                    this.signSize = v;
                    this.boundsSize = v1;
                }

                public WatermarkDrawData(float f, float f1, long v, long v1, s s0) {
                    this(f, f1, v, v1);
                }

                public final float component1() {
                    return this.padding;
                }

                public final float component2() {
                    return this.signScale;
                }

                public final long component3-NH-jbRc() {
                    return this.signSize;
                }

                public final long component4-NH-jbRc() {
                    return this.boundsSize;
                }

                public final WatermarkDrawData copy-1k2P0P4(float f, float f1, long v, long v1) {
                    return new WatermarkDrawData(f, f1, v, v1, null);
                }

                public static WatermarkDrawData copy-1k2P0P4$default(WatermarkDrawData signature$Text$Companion$WatermarkDrawData0, float f, float f1, long v, long v1, int v2, Object object0) {
                    if((v2 & 1) != 0) {
                        f = signature$Text$Companion$WatermarkDrawData0.padding;
                    }
                    if((v2 & 2) != 0) {
                        f1 = signature$Text$Companion$WatermarkDrawData0.signScale;
                    }
                    if((v2 & 4) != 0) {
                        v = signature$Text$Companion$WatermarkDrawData0.signSize;
                    }
                    if((v2 & 8) != 0) {
                        v1 = signature$Text$Companion$WatermarkDrawData0.boundsSize;
                    }
                    return signature$Text$Companion$WatermarkDrawData0.copy-1k2P0P4(f, f1, v, v1);
                }

                @Override
                public boolean equals(Object object0) {
                    if(this == object0) {
                        return true;
                    }
                    if(!(object0 instanceof WatermarkDrawData)) {
                        return false;
                    }
                    if(Float.compare(this.padding, ((WatermarkDrawData)object0).padding) != 0) {
                        return false;
                    }
                    if(Float.compare(this.signScale, ((WatermarkDrawData)object0).signScale) != 0) {
                        return false;
                    }
                    return O.r.equals-impl0(this.signSize, ((WatermarkDrawData)object0).signSize) ? O.r.equals-impl0(this.boundsSize, ((WatermarkDrawData)object0).boundsSize) : false;
                }

                public final long getBoundsSize-NH-jbRc() {
                    return this.boundsSize;
                }

                public final float getPadding() {
                    return this.padding;
                }

                public final float getSignScale() {
                    return this.signScale;
                }

                public final long getSignSize-NH-jbRc() {
                    return this.signSize;
                }

                @Override
                public int hashCode() {
                    return O.r.hashCode-impl(this.boundsSize) + (O.r.hashCode-impl(this.signSize) + e.a(this.signScale, Float.hashCode(this.padding) * 0x1F, 0x1F)) * 0x1F;
                }

                @Override
                public String toString() {
                    String s = O.r.toString-impl(this.signSize);
                    String s1 = O.r.toString-impl(this.boundsSize);
                    StringBuilder stringBuilder0 = new StringBuilder("WatermarkDrawData(padding=");
                    stringBuilder0.append(this.padding);
                    stringBuilder0.append(", signScale=");
                    stringBuilder0.append(this.signScale);
                    stringBuilder0.append(", signSize=");
                    return a.t(stringBuilder0, s, ", boundsSize=", s1, ")");
                }
            }

            private com.kakao.kandinsky.core.kdphoto.Signature.Text.Companion() {
                super();
            }

            public com.kakao.kandinsky.core.kdphoto.Signature.Text.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer.INSTANCE;
            }
        }

        public static final int $stable = 0;
        public static final com.kakao.kandinsky.core.kdphoto.Signature.Text.Companion Companion = null;
        private static final float HEIGHT_RATIO = 0.04f;
        private static final float PADDING_RATIO = 0.1f;
        private final TextData editTextData;
        private final SignatureMetaData metaData;
        private final int no;
        private final TextData textData;
        private final boolean watermark;

        static {
            Text.Companion = new com.kakao.kandinsky.core.kdphoto.Signature.Text.Companion(null);
        }

        @f
        public Text(int v, int v1, TextData textData0, boolean z, SignatureMetaData signatureMetaData0, TextData textData1, D0 d00) {
            TextData textData2;
            if(6 != (v & 6)) {
                t0.throwMissingFieldException(v, 6, com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer.INSTANCE.getDescriptor());
            }
            super(v, d00);
            this.no = (v & 1) == 0 ? 0 : v1;
            this.editTextData = textData0;
            this.watermark = z;
            this.metaData = (v & 8) == 0 ? new SignatureMetaData(0L, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null) : signatureMetaData0;
            if((v & 16) == 0) {
                textData2 = z ? TextData.copy-A15cKkk$default(textData0, null, e0.Color(0xFF999999L), 30.0f, e0.Color(0xFF000000L), 0.0f, 0L, 0L, false, false, false, x.Companion.getCenter-e0LSkKk(), null, 0.0f, 0.0f, 0x3061, null) : textData0;
            }
            else {
                textData2 = textData1;
            }
            this.textData = textData2;
        }

        public Text(int v, TextData textData0, boolean z, SignatureMetaData signatureMetaData0) {
            TextData textData1 = textData0;
            A.checkNotNullParameter(textData1, "editTextData");
            A.checkNotNullParameter(signatureMetaData0, "metaData");
            super(null);
            this.no = v;
            this.editTextData = textData1;
            this.watermark = z;
            this.metaData = signatureMetaData0;
            if(z) {
                textData1 = TextData.copy-A15cKkk$default(textData0, null, e0.Color(0xFF999999L), 30.0f, e0.Color(0xFF000000L), 0.0f, 0L, 0L, false, false, false, x.Companion.getCenter-e0LSkKk(), null, 0.0f, 0.0f, 0x3061, null);
            }
            this.textData = textData1;
        }

        public Text(int v, TextData textData0, boolean z, SignatureMetaData signatureMetaData0, int v1, s s0) {
            if((v1 & 1) != 0) {
                v = 0;
            }
            if((v1 & 8) != 0) {
                signatureMetaData0 = new SignatureMetaData(0L, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null);
            }
            this(v, textData0, z, signatureMetaData0);
        }

        public final int component1() {
            return this.no;
        }

        public final TextData component2() {
            return this.editTextData;
        }

        public final boolean component3() {
            return this.watermark;
        }

        public final SignatureMetaData component4() {
            return this.metaData;
        }

        public final Text copy(int v, TextData textData0, boolean z, SignatureMetaData signatureMetaData0) {
            A.checkNotNullParameter(textData0, "editTextData");
            A.checkNotNullParameter(signatureMetaData0, "metaData");
            return new Text(v, textData0, z, signatureMetaData0);
        }

        public static Text copy$default(Text signature$Text0, int v, TextData textData0, boolean z, SignatureMetaData signatureMetaData0, int v1, Object object0) {
            if((v1 & 1) != 0) {
                v = signature$Text0.no;
            }
            if((v1 & 2) != 0) {
                textData0 = signature$Text0.editTextData;
            }
            if((v1 & 4) != 0) {
                z = signature$Text0.watermark;
            }
            if((v1 & 8) != 0) {
                signatureMetaData0 = signature$Text0.metaData;
            }
            return signature$Text0.copy(v, textData0, z, signatureMetaData0);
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
            if(!A.areEqual(this.editTextData, ((Text)object0).editTextData)) {
                return false;
            }
            return this.watermark == ((Text)object0).watermark ? A.areEqual(this.metaData, ((Text)object0).metaData) : false;
        }

        public final TextData getEditTextData() {
            return this.editTextData;
        }

        @Override  // com.kakao.kandinsky.core.kdphoto.Signature
        public SignatureMetaData getMetaData() {
            return this.metaData;
        }

        @Override  // com.kakao.kandinsky.core.kdphoto.Signature
        public int getNo() {
            return this.no;
        }

        public final TextData getTextData() {
            return this.textData;
        }

        public final boolean getWatermark() {
            return this.watermark;
        }

        public final WatermarkDrawData getWatermarkDrawData-uvyYCjk(long v) {
            float f = O.r.getHeight-impl(v);
            float f1 = f * 0.04f / O.r.getHeight-impl(this.textData.getBoundsSize-NH-jbRc());
            float f2 = O.r.getWidth-impl(this.textData.getBoundsSize-NH-jbRc());
            float f3 = O.r.getHeight-impl(v);
            RectF rectF0 = new RectF(0.0f, 0.0f, O.r.getWidth-impl(v), O.r.getHeight-impl(v));
            Matrix matrix0 = new Matrix();
            matrix0.postRotate(45.0f);
            matrix0.mapRect(rectF0);
            return new WatermarkDrawData(0.1f * f3, f1, O.s.Size(f2 * f1, f * 0.04f), O.s.Size(rectF0.width(), rectF0.height()), null);
        }

        @Override
        public int hashCode() {
            return this.metaData.hashCode() + j0.f((this.editTextData.hashCode() + this.no * 0x1F) * 0x1F, 0x1F, this.watermark);
        }

        @Override
        public String toString() {
            return "Text(no=" + this.no + ", editTextData=" + this.editTextData + ", watermark=" + this.watermark + ", metaData=" + this.metaData + ")";
        }

        public static final void write$Self$kdphoto_release(Text signature$Text0, h h0, r r0) {
            TextData textData1;
            if(h0.shouldEncodeElementDefault(r0, 0) || signature$Text0.getNo() != 0) {
                h0.encodeIntElement(r0, 0, signature$Text0.getNo());
            }
            com.kakao.kandinsky.core.kdphoto.TextData..serializer textData$$serializer0 = com.kakao.kandinsky.core.kdphoto.TextData..serializer.INSTANCE;
            h0.encodeSerializableElement(r0, 1, textData$$serializer0, signature$Text0.editTextData);
            h0.encodeBooleanElement(r0, 2, signature$Text0.watermark);
            if(h0.shouldEncodeElementDefault(r0, 3) || !A.areEqual(signature$Text0.getMetaData(), new SignatureMetaData(0L, 0.0f, 0.0f, 0.0f, 0.0f, 0x1F, null))) {
                h0.encodeSerializableElement(r0, 3, com.kakao.kandinsky.core.kdphoto.SignatureMetaData..serializer.INSTANCE, signature$Text0.getMetaData());
            }
            if(h0.shouldEncodeElementDefault(r0, 4)) {
                h0.encodeSerializableElement(r0, 4, textData$$serializer0, signature$Text0.textData);
            }
            else {
                TextData textData0 = signature$Text0.textData;
                if(signature$Text0.watermark) {
                    int v = x.Companion.getCenter-e0LSkKk();
                    textData1 = TextData.copy-A15cKkk$default(signature$Text0.editTextData, null, e0.Color(0xFF999999L), 30.0f, e0.Color(0xFF000000L), 0.0f, 0L, 0L, false, false, false, v, null, 0.0f, 0.0f, 0x3061, null);
                }
                else {
                    textData1 = signature$Text0.editTextData;
                }
                if(!A.areEqual(textData0, textData1)) {
                    h0.encodeSerializableElement(r0, 4, textData$$serializer0, signature$Text0.textData);
                }
            }
        }
    }

    private static final kotlin.l $cachedSerializer$delegate;
    public static final int $stable;
    public static final Companion Companion;

    static {
        Signature.Companion = new Companion(null);
        Signature.$cachedSerializer$delegate = n.lazy(LazyThreadSafetyMode.PUBLICATION, Signature.Companion.1.INSTANCE);
    }

    private Signature() {
        super();
    }

    @f
    public Signature(int v, D0 d00) {
        super();
    }

    public Signature(s s0) {
        this();
    }

    public abstract SignatureMetaData getMetaData();

    public abstract int getNo();

    public static final void write$Self(Signature signature0, h h0, r r0) {
    }
}

