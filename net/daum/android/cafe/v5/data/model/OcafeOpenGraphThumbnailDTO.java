package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0003\u001E\u001F B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$OpenGraph;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$OpenGraph;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$OpenGraph;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$OpenGraph;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "OpenGraph", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeOpenGraphThumbnailDTO extends OcafePostThumbnailDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeOpenGraphThumbnailDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeOpenGraphThumbnailDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO", ocafeOpenGraphThumbnailDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("data", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeOpenGraphThumbnailDTO deserialize(j j0) {
            OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                ocafeOpenGraphThumbnailDTO$OpenGraph0 = (OpenGraph)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                ocafeOpenGraphThumbnailDTO$OpenGraph0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            ocafeOpenGraphThumbnailDTO$OpenGraph0 = (OpenGraph)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.INSTANCE, ocafeOpenGraphThumbnailDTO$OpenGraph0);
                            v1 = 1;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
            }
            f0.endStructure(r0);
            return new OcafeOpenGraphThumbnailDTO(v, ocafeOpenGraphThumbnailDTO$OpenGraph0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OcafeOpenGraphThumbnailDTO)object0));
        }

        public final void serialize(l l0, OcafeOpenGraphThumbnailDTO ocafeOpenGraphThumbnailDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeOpenGraphThumbnailDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeOpenGraphThumbnailDTO.write$Self$app_prodRelease(ocafeOpenGraphThumbnailDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,-B/\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0004\u00A2\u0006\u0004\b\t\u0010\nBM\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\u0004\b\t\u0010\u000FJ\b\u0010\u0016\u001A\u00020\u0017H\u0016J\t\u0010\u0018\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u0019\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001A\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003J;\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u0004H\u00C6\u0001J\u0013\u0010\u001E\u001A\u00020\u001F2\b\u0010 \u001A\u0004\u0018\u00010!H\u00D6\u0003J\t\u0010\"\u001A\u00020\fH\u00D6\u0001J\t\u0010#\u001A\u00020\u0004H\u00D6\u0001J%\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\u00002\u0006\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020*H\u0001\u00A2\u0006\u0002\b+R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0011R\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0011\u00A8\u0006."}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$OpenGraph;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "title", "", "desc", "image", "url", "sourceUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getDesc", "getImage", "getUrl", "getSourceUrl", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$OpenGraph;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class OpenGraph implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO.OpenGraph.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$OpenGraph;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer ocafeOpenGraphThumbnailDTO$OpenGraph$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer();
                net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.INSTANCE = ocafeOpenGraphThumbnailDTO$OpenGraph$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph", ocafeOpenGraphThumbnailDTO$OpenGraph$$serializer0, 5);
                pluginGeneratedSerialDescriptor0.addElement("title", false);
                pluginGeneratedSerialDescriptor0.addElement("desc", false);
                pluginGeneratedSerialDescriptor0.addElement("image", false);
                pluginGeneratedSerialDescriptor0.addElement("url", false);
                pluginGeneratedSerialDescriptor0.addElement("sourceUrl", false);
                net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final OpenGraph deserialize(j j0) {
                int v;
                String s7;
                String s6;
                String s5;
                String s4;
                String s3;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                if(f0.decodeSequentially()) {
                    String s = f0.decodeStringElement(r0, 0);
                    String s1 = f0.decodeStringElement(r0, 1);
                    String s2 = f0.decodeStringElement(r0, 2);
                    s3 = s;
                    s4 = f0.decodeStringElement(r0, 3);
                    s5 = f0.decodeStringElement(r0, 4);
                    s6 = s2;
                    s7 = s1;
                    v = 0x1F;
                }
                else {
                    String s8 = null;
                    String s9 = null;
                    String s10 = null;
                    String s11 = null;
                    String s12 = null;
                    int v1 = 0;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                s8 = f0.decodeStringElement(r0, 0);
                                v1 |= 1;
                                break;
                            }
                            case 1: {
                                s12 = f0.decodeStringElement(r0, 1);
                                v1 |= 2;
                                break;
                            }
                            case 2: {
                                s11 = f0.decodeStringElement(r0, 2);
                                v1 |= 4;
                                break;
                            }
                            case 3: {
                                s9 = f0.decodeStringElement(r0, 3);
                                v1 |= 8;
                                break;
                            }
                            case 4: {
                                s10 = f0.decodeStringElement(r0, 4);
                                v1 |= 16;
                                break;
                            }
                            default: {
                                throw new UnknownFieldException(v2);
                            }
                        }
                    }
                    s3 = s8;
                    s4 = s9;
                    s5 = s10;
                    s6 = s11;
                    s7 = s12;
                    v = v1;
                }
                f0.endStructure(r0);
                return new OpenGraph(v, s3, s7, s6, s4, s5, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((OpenGraph)object0));
            }

            public final void serialize(l l0, OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeOpenGraphThumbnailDTO$OpenGraph0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.descriptor);
                OpenGraph.write$Self$app_prodRelease(ocafeOpenGraphThumbnailDTO$OpenGraph0, h0, net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$OpenGraph$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphThumbnailDTO$OpenGraph;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph.Companion Companion;
        private final String desc;
        private final String image;
        private final String sourceUrl;
        private final String title;
        private final String url;

        static {
            OpenGraph.Companion = new net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph.Companion(null);
        }

        public OpenGraph(int v, String s, String s1, String s2, String s3, String s4, D0 d00) {
            if(0x1F != (v & 0x1F)) {
                t0.throwMissingFieldException(v, 0x1F, net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.title = s;
            this.desc = s1;
            this.image = s2;
            this.url = s3;
            this.sourceUrl = s4;
        }

        public OpenGraph(String s, String s1, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "desc");
            A.checkNotNullParameter(s2, "image");
            A.checkNotNullParameter(s3, "url");
            A.checkNotNullParameter(s4, "sourceUrl");
            super();
            this.title = s;
            this.desc = s1;
            this.image = s2;
            this.url = s3;
            this.sourceUrl = s4;
        }

        public final String component1() {
            return this.title;
        }

        public final String component2() {
            return this.desc;
        }

        public final String component3() {
            return this.image;
        }

        public final String component4() {
            return this.url;
        }

        public final String component5() {
            return this.sourceUrl;
        }

        public final OpenGraph copy(String s, String s1, String s2, String s3, String s4) {
            A.checkNotNullParameter(s, "title");
            A.checkNotNullParameter(s1, "desc");
            A.checkNotNullParameter(s2, "image");
            A.checkNotNullParameter(s3, "url");
            A.checkNotNullParameter(s4, "sourceUrl");
            return new OpenGraph(s, s1, s2, s3, s4);
        }

        public static OpenGraph copy$default(OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0, String s, String s1, String s2, String s3, String s4, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafeOpenGraphThumbnailDTO$OpenGraph0.title;
            }
            if((v & 2) != 0) {
                s1 = ocafeOpenGraphThumbnailDTO$OpenGraph0.desc;
            }
            if((v & 4) != 0) {
                s2 = ocafeOpenGraphThumbnailDTO$OpenGraph0.image;
            }
            if((v & 8) != 0) {
                s3 = ocafeOpenGraphThumbnailDTO$OpenGraph0.url;
            }
            if((v & 16) != 0) {
                s4 = ocafeOpenGraphThumbnailDTO$OpenGraph0.sourceUrl;
            }
            return ocafeOpenGraphThumbnailDTO$OpenGraph0.copy(s, s1, s2, s3, s4);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof OpenGraph)) {
                return false;
            }
            if(!A.areEqual(this.title, ((OpenGraph)object0).title)) {
                return false;
            }
            if(!A.areEqual(this.desc, ((OpenGraph)object0).desc)) {
                return false;
            }
            if(!A.areEqual(this.image, ((OpenGraph)object0).image)) {
                return false;
            }
            return A.areEqual(this.url, ((OpenGraph)object0).url) ? A.areEqual(this.sourceUrl, ((OpenGraph)object0).sourceUrl) : false;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getSourceUrl() {
            return this.sourceUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            return this.sourceUrl.hashCode() + j0.e(j0.e(j0.e(this.title.hashCode() * 0x1F, 0x1F, this.desc), 0x1F, this.image), 0x1F, this.url);
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.OpenGraph toModel() {
            return new net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.OpenGraph(this.title, this.desc, this.image, this.url, this.sourceUrl);
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OpenGraph(title=", this.title, ", desc=", this.desc, ", image=");
            z.z(stringBuilder0, this.image, ", url=", this.url, ", sourceUrl=");
            return j0.r(stringBuilder0, this.sourceUrl, ")");
        }

        public static final void write$Self$app_prodRelease(OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, ocafeOpenGraphThumbnailDTO$OpenGraph0.title);
            h0.encodeStringElement(r0, 1, ocafeOpenGraphThumbnailDTO$OpenGraph0.desc);
            h0.encodeStringElement(r0, 2, ocafeOpenGraphThumbnailDTO$OpenGraph0.image);
            h0.encodeStringElement(r0, 3, ocafeOpenGraphThumbnailDTO$OpenGraph0.url);
            h0.encodeStringElement(r0, 4, ocafeOpenGraphThumbnailDTO$OpenGraph0.sourceUrl);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final OpenGraph data;

    static {
        OcafeOpenGraphThumbnailDTO.Companion = new Companion(null);
    }

    public OcafeOpenGraphThumbnailDTO(int v, OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super(v, d00);
        this.data = ocafeOpenGraphThumbnailDTO$OpenGraph0;
    }

    public OcafeOpenGraphThumbnailDTO(OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0) {
        A.checkNotNullParameter(ocafeOpenGraphThumbnailDTO$OpenGraph0, "data");
        super(null);
        this.data = ocafeOpenGraphThumbnailDTO$OpenGraph0;
    }

    public final OpenGraph component1() {
        return this.data;
    }

    public final OcafeOpenGraphThumbnailDTO copy(OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0) {
        A.checkNotNullParameter(ocafeOpenGraphThumbnailDTO$OpenGraph0, "data");
        return new OcafeOpenGraphThumbnailDTO(ocafeOpenGraphThumbnailDTO$OpenGraph0);
    }

    public static OcafeOpenGraphThumbnailDTO copy$default(OcafeOpenGraphThumbnailDTO ocafeOpenGraphThumbnailDTO0, OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeOpenGraphThumbnailDTO$OpenGraph0 = ocafeOpenGraphThumbnailDTO0.data;
        }
        return ocafeOpenGraphThumbnailDTO0.copy(ocafeOpenGraphThumbnailDTO$OpenGraph0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OcafeOpenGraphThumbnailDTO ? A.areEqual(this.data, ((OcafeOpenGraphThumbnailDTO)object0).data) : false;
    }

    @Override  // net.daum.android.cafe.v5.data.model.OcafePostThumbnailDTO
    public a getData() {
        return this.getData();
    }

    public OpenGraph getData() {
        return this.data;
    }

    @Override
    public int hashCode() {
        return this.data.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeOpenGraphThumbnailDTO(data=" + this.data + ")";
    }

    public static final void write$Self$app_prodRelease(OcafeOpenGraphThumbnailDTO ocafeOpenGraphThumbnailDTO0, h h0, r r0) {
        OpenGraph ocafeOpenGraphThumbnailDTO$OpenGraph0 = ocafeOpenGraphThumbnailDTO0.getData();
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO.OpenGraph..serializer.INSTANCE, ocafeOpenGraphThumbnailDTO$OpenGraph0);
    }
}

