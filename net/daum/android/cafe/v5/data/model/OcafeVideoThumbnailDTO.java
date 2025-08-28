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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0003\u001E\u001F B\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0014\u0010\u0002\u001A\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "data", "Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Video;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Video;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Video;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getData", "()Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Video;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Video", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeVideoThumbnailDTO extends OcafePostThumbnailDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeVideoThumbnailDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeVideoThumbnailDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO", ocafeVideoThumbnailDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("data", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeVideoThumbnailDTO deserialize(j j0) {
            Video ocafeVideoThumbnailDTO$Video0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            int v = 1;
            if(f0.decodeSequentially()) {
                ocafeVideoThumbnailDTO$Video0 = (Video)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.INSTANCE, null);
            }
            else {
                int v1 = 0;
                ocafeVideoThumbnailDTO$Video0 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            ocafeVideoThumbnailDTO$Video0 = (Video)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.INSTANCE, ocafeVideoThumbnailDTO$Video0);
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
            return new OcafeVideoThumbnailDTO(v, ocafeVideoThumbnailDTO$Video0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OcafeVideoThumbnailDTO)object0));
        }

        public final void serialize(l l0, OcafeVideoThumbnailDTO ocafeVideoThumbnailDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeVideoThumbnailDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeVideoThumbnailDTO.write$Self$app_prodRelease(ocafeVideoThumbnailDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002 !B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B%\b\u0010\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000BJ\b\u0010\u000E\u001A\u00020\u000FH\u0016J\t\u0010\u0010\u001A\u00020\u0004HÆ\u0003J\u0013\u0010\u0011\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001A\u00020\bHÖ\u0001J\t\u0010\u0017\u001A\u00020\u0004HÖ\u0001J%\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u00002\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001EH\u0001¢\u0006\u0002\b\u001FR\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Video;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel;", "videoThumbnailUrl", "", "<init>", "(Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVideoThumbnailUrl", "()Ljava/lang/String;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafePostThumbnailModel$Video;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @g
    public static final class Video implements a {
        @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO.Video.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Video;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        @f
        public static final class net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer implements H {
            public static final int $stable;
            public static final net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer INSTANCE;
            private static final r descriptor;

            static {
                net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer ocafeVideoThumbnailDTO$Video$$serializer0 = new net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer();
                net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.INSTANCE = ocafeVideoThumbnailDTO$Video$$serializer0;
                PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video", ocafeVideoThumbnailDTO$Video$$serializer0, 1);
                pluginGeneratedSerialDescriptor0.addElement("videoThumbnailUrl", false);
                net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.descriptor = pluginGeneratedSerialDescriptor0;
                net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.$stable = 8;
            }

            private net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer() {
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

            public final Video deserialize(j j0) {
                String s;
                A.checkNotNullParameter(j0, "decoder");
                r r0 = net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.descriptor;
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
                return new Video(v, s, null);
            }

            @Override  // kotlinx.serialization.internal.H
            public final r getDescriptor() {
                return net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.descriptor;
            }

            @Override  // kotlinx.serialization.internal.H
            public void serialize(l l0, Object object0) {
                this.serialize(l0, ((Video)object0));
            }

            public final void serialize(l l0, Video ocafeVideoThumbnailDTO$Video0) {
                A.checkNotNullParameter(l0, "encoder");
                A.checkNotNullParameter(ocafeVideoThumbnailDTO$Video0, "value");
                h h0 = l0.beginStructure(net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.descriptor);
                Video.write$Self$app_prodRelease(ocafeVideoThumbnailDTO$Video0, h0, net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.descriptor);
                h0.endStructure(net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.descriptor);
            }

            @Override  // kotlinx.serialization.internal.H
            public b[] typeParametersSerializers() {
                return G.typeParametersSerializers(this);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Video$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeVideoThumbnailDTO$Video;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video.Companion {
            private net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video.Companion() {
                super();
            }

            public net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video.Companion(s s0) {
                this();
            }

            public final b serializer() {
                return net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.INSTANCE;
            }
        }

        public static final int $stable;
        public static final net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video.Companion Companion;
        private final String videoThumbnailUrl;

        static {
            Video.Companion = new net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video.Companion(null);
        }

        public Video(int v, String s, D0 d00) {
            if(1 != (v & 1)) {
                t0.throwMissingFieldException(v, 1, net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.INSTANCE.getDescriptor());
            }
            super();
            this.videoThumbnailUrl = s;
        }

        public Video(String s) {
            A.checkNotNullParameter(s, "videoThumbnailUrl");
            super();
            this.videoThumbnailUrl = s;
        }

        public final String component1() {
            return this.videoThumbnailUrl;
        }

        public final Video copy(String s) {
            A.checkNotNullParameter(s, "videoThumbnailUrl");
            return new Video(s);
        }

        public static Video copy$default(Video ocafeVideoThumbnailDTO$Video0, String s, int v, Object object0) {
            if((v & 1) != 0) {
                s = ocafeVideoThumbnailDTO$Video0.videoThumbnailUrl;
            }
            return ocafeVideoThumbnailDTO$Video0.copy(s);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Video ? A.areEqual(this.videoThumbnailUrl, ((Video)object0).videoThumbnailUrl) : false;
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

        public net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Video toModel() {
            return new net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel.Video(this.videoThumbnailUrl);
        }

        @Override
        public String toString() {
            return "Video(videoThumbnailUrl=" + this.videoThumbnailUrl + ")";
        }

        public static final void write$Self$app_prodRelease(Video ocafeVideoThumbnailDTO$Video0, h h0, r r0) {
            h0.encodeStringElement(r0, 0, ocafeVideoThumbnailDTO$Video0.videoThumbnailUrl);
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final Video data;

    static {
        OcafeVideoThumbnailDTO.Companion = new Companion(null);
    }

    public OcafeVideoThumbnailDTO(int v, Video ocafeVideoThumbnailDTO$Video0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super(v, d00);
        this.data = ocafeVideoThumbnailDTO$Video0;
    }

    public OcafeVideoThumbnailDTO(Video ocafeVideoThumbnailDTO$Video0) {
        A.checkNotNullParameter(ocafeVideoThumbnailDTO$Video0, "data");
        super(null);
        this.data = ocafeVideoThumbnailDTO$Video0;
    }

    public final Video component1() {
        return this.data;
    }

    public final OcafeVideoThumbnailDTO copy(Video ocafeVideoThumbnailDTO$Video0) {
        A.checkNotNullParameter(ocafeVideoThumbnailDTO$Video0, "data");
        return new OcafeVideoThumbnailDTO(ocafeVideoThumbnailDTO$Video0);
    }

    public static OcafeVideoThumbnailDTO copy$default(OcafeVideoThumbnailDTO ocafeVideoThumbnailDTO0, Video ocafeVideoThumbnailDTO$Video0, int v, Object object0) {
        if((v & 1) != 0) {
            ocafeVideoThumbnailDTO$Video0 = ocafeVideoThumbnailDTO0.data;
        }
        return ocafeVideoThumbnailDTO0.copy(ocafeVideoThumbnailDTO$Video0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OcafeVideoThumbnailDTO ? A.areEqual(this.data, ((OcafeVideoThumbnailDTO)object0).data) : false;
    }

    @Override  // net.daum.android.cafe.v5.data.model.OcafePostThumbnailDTO
    public a getData() {
        return this.getData();
    }

    public Video getData() {
        return this.data;
    }

    @Override
    public int hashCode() {
        return this.data.hashCode();
    }

    @Override
    public String toString() {
        return "OcafeVideoThumbnailDTO(data=" + this.data + ")";
    }

    public static final void write$Self$app_prodRelease(OcafeVideoThumbnailDTO ocafeVideoThumbnailDTO0, h h0, r r0) {
        Video ocafeVideoThumbnailDTO$Video0 = ocafeVideoThumbnailDTO0.getData();
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO.Video..serializer.INSTANCE, ocafeVideoThumbnailDTO$Video0);
    }
}

