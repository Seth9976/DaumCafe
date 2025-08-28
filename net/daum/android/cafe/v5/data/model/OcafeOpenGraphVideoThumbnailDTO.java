package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0003\u001E\u001F B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$OpenGraphVideo;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$OpenGraphVideo;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$OpenGraphVideo;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$OpenGraphVideo;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "OpenGraphVideo", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeOpenGraphVideoThumbnailDTO extends OcafePostThumbnailDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeOpenGraphVideoThumbnailDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeOpenGraphVideoThumbnailDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO", ocafeOpenGraphVideoThumbnailDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("data", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeOpenGraphVideoThumbnailDTO deserialize(j j0) {
            OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0 = (OpenGraphVideo)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0 = (OpenGraphVideo)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.INSTANCE, ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0);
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
            return new OcafeOpenGraphVideoThumbnailDTO(v, ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OcafeOpenGraphVideoThumbnailDTO)object0));
        }

        public final void serialize(l l0, OcafeOpenGraphVideoThumbnailDTO ocafeOpenGraphVideoThumbnailDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeOpenGraphVideoThumbnailDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeOpenGraphVideoThumbnailDTO.write$Self$app_prodRelease(ocafeOpenGraphVideoThumbnailDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B%\b\u0010\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000BJ\b\u0010\u000E\u001A\u00020\u000FH\u0016J\t\u0010\u0010\u001A\u00020\u0004HÆ\u0003J\u0013\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\bHÖ\u0001J\t\u0010\u0017\u001A\u00020\u0004HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$OpenGraphVideo;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "videoThumbnailUrl", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVideoThumbnailUrl", "()Ljava/lang/String;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$OpenGraphVideo;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class OpenGraphVideo implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$OpenGraphVideo;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer();
                net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.INSTANCE = ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo", ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("videoThumbnailUrl", false);
                net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer() {
                super();
            }

            @Override  // kotlinx.serialization.internal.H
            public final b[] childSerializers() {
                return new b[]{I0.INSTANCE};
            }

            @Override  // kotlinx.serialization.internal.H
            public Object deserialize(j j0) {
                return this.deserialize(j0);
            }

            public final OpenGraphVideo deserialize(j j0) {
                String s;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.descriptor;
                J8.f f0 = j0.beginStructure(r0);
                int v = 1;
                if(f0.decodeSequentially()) {
                    s = f0.decodeStringElement(r0, 0);
                }
                else {
                    int v1 = 0;
                    s = null;
                    boolean z = true;
                    while(z) {
                        int v2 = f0.decodeElementIndex(r0);
                        switch(v2) {
                            case -1: {
                                z = false;
                                break;
                            }
                            case 0: {
                                s = f0.decodeStringElement(r0, 0);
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
                return new OpenGraphVideo(v, s, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((OpenGraphVideo)object0));
            }

            public final void serialize(l l0, OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.descriptor);
                OpenGraphVideo.write$Self$app_prodRelease(ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, h0, net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$OpenGraphVideo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeOpenGraphVideoThumbnailDTO$OpenGraphVideo;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo.Companion Companion;
        private final String videoThumbnailUrl;

        static {
            OpenGraphVideo.Companion = new net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo.Companion(null);
        }

        public OpenGraphVideo(int v, String s, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.videoThumbnailUrl = s;
        }

        public OpenGraphVideo(String s) {
            A.checkNotNullParameter(s, "videoThumbnailUrl");
            super();
            this.videoThumbnailUrl = s;
        }

        public final String component1() {
            return this.videoThumbnailUrl;
        }

        public final OpenGraphVideo copy(String s) {
            A.checkNotNullParameter(s, "videoThumbnailUrl");
            return new OpenGraphVideo(s);
        }

        public static OpenGraphVideo copy$default(OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0.videoThumbnailUrl;
            }
            return ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0.copy(s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof OpenGraphVideo ? A.areEqual(this.videoThumbnailUrl, ((OpenGraphVideo)object0).videoThumbnailUrl) : false;
        }

        public final String getVideoThumbnailUrl() {
            return this.videoThumbnailUrl;
        }

        @Override
        public int hashCode() {
            return this.videoThumbnailUrl.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.data.base.a
        public net.daum.android.cafe.v5.domain.base.a toModel() {
            return this.toModel();
        }

        public net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.OpenGraphVideo toModel() {
            return new net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.OpenGraphVideo(this.videoThumbnailUrl);
        }

        @Override
        public String toString() {
            return "OpenGraphVideo(videoThumbnailUrl=" + this.videoThumbnailUrl + ")";
        }

        public static final void write$Self$app_prodRelease(OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0.videoThumbnailUrl);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final OpenGraphVideo data;

    static {
        OcafeOpenGraphVideoThumbnailDTO.Companion = new Companion(null);
    }

    public OcafeOpenGraphVideoThumbnailDTO(int v, OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super(v, d00);
        this.data = ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0;
    }

    public OcafeOpenGraphVideoThumbnailDTO(OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0) {
        A.checkNotNullParameter(ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, "data");
        super(null);
        this.data = ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0;
    }

    public final OpenGraphVideo component1() {
        return this.data;
    }

    public final OcafeOpenGraphVideoThumbnailDTO copy(OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0) {
        A.checkNotNullParameter(ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, "data");
        return new OcafeOpenGraphVideoThumbnailDTO(ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0);
    }

    public static OcafeOpenGraphVideoThumbnailDTO copy$default(OcafeOpenGraphVideoThumbnailDTO ocafeOpenGraphVideoThumbnailDTO0, OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0 = ocafeOpenGraphVideoThumbnailDTO0.data;
        }
        return ocafeOpenGraphVideoThumbnailDTO0.copy(ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OcafeOpenGraphVideoThumbnailDTO ? A.areEqual(this.data, ((OcafeOpenGraphVideoThumbnailDTO)object0).data) : false;
    }

    @Override  // net.daum.android.cafe.v5.data.model.OcafePostThumbnailDTO
    public a getData() {
        return this.getData();
    }

    public OpenGraphVideo getData() {
        return this.data;
    }

    @Override
    public int hashCode() {
        return this.data.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeOpenGraphVideoThumbnailDTO(data=" + this.data + ")";
    }

    public static final void write$Self$app_prodRelease(OcafeOpenGraphVideoThumbnailDTO ocafeOpenGraphVideoThumbnailDTO0, h h0, r r0) {
        OpenGraphVideo ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0 = ocafeOpenGraphVideoThumbnailDTO0.getData();
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO.OpenGraphVideo..serializer.INSTANCE, ocafeOpenGraphVideoThumbnailDTO$OpenGraphVideo0);
    }
}

