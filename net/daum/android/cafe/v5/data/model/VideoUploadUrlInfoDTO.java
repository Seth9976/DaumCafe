package net.daum.android.cafe.v5.data.model;

import B.e;
import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OcafeVideoUploadUrlInfoModel;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000212B7\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\b\u00A2\u0006\u0004\b\f\u0010\rBQ\b\u0010\u0012\u0006\u0010\u000E\u001A\u00020\n\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\b\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\f\u0010\u0011J\b\u0010\u001B\u001A\u00020\u0002H\u0016J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\bH\u00C6\u0003J\t\u0010 \u001A\u00020\nH\u00C6\u0003J\t\u0010!\u001A\u00020\bH\u00C6\u0003JE\u0010\"\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\bH\u00C6\u0001J\u0013\u0010#\u001A\u00020$2\b\u0010%\u001A\u0004\u0018\u00010&H\u00D6\u0003J\t\u0010\'\u001A\u00020\nH\u00D6\u0001J\t\u0010(\u001A\u00020\u0004H\u00D6\u0001J%\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\u00002\u0006\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020/H\u0001\u00A2\u0006\u0002\b0R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000B\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0017\u00A8\u00063"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/VideoUploadUrlInfoDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafeVideoUploadUrlInfoModel;", "vid", "", "srcUrl", "signature", "maxFileSize", "", "maxFileCount", "", "expires", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIJ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JIJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVid", "()Ljava/lang/String;", "getSrcUrl", "getSignature", "getMaxFileSize", "()J", "getMaxFileCount", "()I", "getExpires", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class VideoUploadUrlInfoDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/VideoUploadUrlInfoDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/VideoUploadUrlInfoDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer videoUploadUrlInfoDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = videoUploadUrlInfoDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.VideoUploadUrlInfoDTO", videoUploadUrlInfoDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("vid", false);
            pluginGeneratedSerialDescriptor0.addElement("srcUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("signature", false);
            pluginGeneratedSerialDescriptor0.addElement("maxFileSize", false);
            pluginGeneratedSerialDescriptor0.addElement("maxFileCount", false);
            pluginGeneratedSerialDescriptor0.addElement("expires", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, d0.INSTANCE, S.INSTANCE, d0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final VideoUploadUrlInfoDTO deserialize(j j0) {
            long v4;
            long v3;
            String s5;
            String s4;
            int v2;
            int v1;
            String s3;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                long v = f0.decodeLongElement(r0, 3);
                s3 = s;
                v1 = 0x3F;
                v2 = f0.decodeIntElement(r0, 4);
                s4 = s2;
                s5 = s1;
                v3 = v;
                v4 = f0.decodeLongElement(r0, 5);
            }
            else {
                String s6 = null;
                String s7 = null;
                String s8 = null;
                long v5 = 0L;
                long v6 = 0L;
                int v7 = 0;
                int v8 = 0;
                boolean z = true;
                while(z) {
                    int v9 = f0.decodeElementIndex(r0);
                    switch(v9) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            s6 = f0.decodeStringElement(r0, 0);
                            v7 |= 1;
                            break;
                        }
                        case 1: {
                            s8 = f0.decodeStringElement(r0, 1);
                            v7 |= 2;
                            break;
                        }
                        case 2: {
                            s7 = f0.decodeStringElement(r0, 2);
                            v7 |= 4;
                            break;
                        }
                        case 3: {
                            v5 = f0.decodeLongElement(r0, 3);
                            v7 |= 8;
                            break;
                        }
                        case 4: {
                            v8 = f0.decodeIntElement(r0, 4);
                            v7 |= 16;
                            break;
                        }
                        case 5: {
                            v6 = f0.decodeLongElement(r0, 5);
                            v7 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v9);
                        }
                    }
                }
                s3 = s6;
                v1 = v7;
                v2 = v8;
                s4 = s7;
                s5 = s8;
                v3 = v5;
                v4 = v6;
            }
            f0.endStructure(r0);
            return new VideoUploadUrlInfoDTO(v1, s3, s5, s4, v3, v2, v4, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((VideoUploadUrlInfoDTO)object0));
        }

        public final void serialize(l l0, VideoUploadUrlInfoDTO videoUploadUrlInfoDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(videoUploadUrlInfoDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            VideoUploadUrlInfoDTO.write$Self$app_prodRelease(videoUploadUrlInfoDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/VideoUploadUrlInfoDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/VideoUploadUrlInfoDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    public static final int $stable;
    public static final Companion Companion;
    private final long expires;
    private final int maxFileCount;
    private final long maxFileSize;
    private final String signature;
    private final String srcUrl;
    private final String vid;

    static {
        VideoUploadUrlInfoDTO.Companion = new Companion(null);
    }

    public VideoUploadUrlInfoDTO(int v, String s, String s1, String s2, long v1, int v2, long v3, D0 d00) {
        if(0x3F != (v & 0x3F)) {
            t0.throwMissingFieldException(v, 0x3F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.vid = s;
        this.srcUrl = s1;
        this.signature = s2;
        this.maxFileSize = v1;
        this.maxFileCount = v2;
        this.expires = v3;
    }

    public VideoUploadUrlInfoDTO(String s, String s1, String s2, long v, int v1, long v2) {
        A.checkNotNullParameter(s, "vid");
        A.checkNotNullParameter(s1, "srcUrl");
        A.checkNotNullParameter(s2, "signature");
        super();
        this.vid = s;
        this.srcUrl = s1;
        this.signature = s2;
        this.maxFileSize = v;
        this.maxFileCount = v1;
        this.expires = v2;
    }

    public final String component1() {
        return this.vid;
    }

    public final String component2() {
        return this.srcUrl;
    }

    public final String component3() {
        return this.signature;
    }

    public final long component4() {
        return this.maxFileSize;
    }

    public final int component5() {
        return this.maxFileCount;
    }

    public final long component6() {
        return this.expires;
    }

    public final VideoUploadUrlInfoDTO copy(String s, String s1, String s2, long v, int v1, long v2) {
        A.checkNotNullParameter(s, "vid");
        A.checkNotNullParameter(s1, "srcUrl");
        A.checkNotNullParameter(s2, "signature");
        return new VideoUploadUrlInfoDTO(s, s1, s2, v, v1, v2);
    }

    public static VideoUploadUrlInfoDTO copy$default(VideoUploadUrlInfoDTO videoUploadUrlInfoDTO0, String s, String s1, String s2, long v, int v1, long v2, int v3, Object object0) {
        String s3 = (v3 & 1) == 0 ? s : videoUploadUrlInfoDTO0.vid;
        String s4 = (v3 & 2) == 0 ? s1 : videoUploadUrlInfoDTO0.srcUrl;
        String s5 = (v3 & 4) == 0 ? s2 : videoUploadUrlInfoDTO0.signature;
        long v4 = (v3 & 8) == 0 ? v : videoUploadUrlInfoDTO0.maxFileSize;
        int v5 = (v3 & 16) == 0 ? v1 : videoUploadUrlInfoDTO0.maxFileCount;
        return (v3 & 0x20) == 0 ? videoUploadUrlInfoDTO0.copy(s3, s4, s5, v4, v5, v2) : videoUploadUrlInfoDTO0.copy(s3, s4, s5, v4, v5, videoUploadUrlInfoDTO0.expires);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof VideoUploadUrlInfoDTO)) {
            return false;
        }
        if(!A.areEqual(this.vid, ((VideoUploadUrlInfoDTO)object0).vid)) {
            return false;
        }
        if(!A.areEqual(this.srcUrl, ((VideoUploadUrlInfoDTO)object0).srcUrl)) {
            return false;
        }
        if(!A.areEqual(this.signature, ((VideoUploadUrlInfoDTO)object0).signature)) {
            return false;
        }
        if(this.maxFileSize != ((VideoUploadUrlInfoDTO)object0).maxFileSize) {
            return false;
        }
        return this.maxFileCount == ((VideoUploadUrlInfoDTO)object0).maxFileCount ? this.expires == ((VideoUploadUrlInfoDTO)object0).expires : false;
    }

    public final long getExpires() {
        return this.expires;
    }

    public final int getMaxFileCount() {
        return this.maxFileCount;
    }

    public final long getMaxFileSize() {
        return this.maxFileSize;
    }

    public final String getSignature() {
        return this.signature;
    }

    public final String getSrcUrl() {
        return this.srcUrl;
    }

    public final String getVid() {
        return this.vid;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.expires) + j0.c(this.maxFileCount, androidx.compose.ui.contentcapture.a.c(j0.e(j0.e(this.vid.hashCode() * 0x1F, 0x1F, this.srcUrl), 0x1F, this.signature), 0x1F, this.maxFileSize), 0x1F);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OcafeVideoUploadUrlInfoModel toModel() {
        return new OcafeVideoUploadUrlInfoModel(this.vid, this.srcUrl, this.signature, this.maxFileSize, this.maxFileCount, this.expires);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("VideoUploadUrlInfoDTO(vid=", this.vid, ", srcUrl=", this.srcUrl, ", signature=");
        stringBuilder0.append(this.signature);
        stringBuilder0.append(", maxFileSize=");
        stringBuilder0.append(this.maxFileSize);
        stringBuilder0.append(", maxFileCount=");
        stringBuilder0.append(this.maxFileCount);
        stringBuilder0.append(", expires=");
        return e.n(this.expires, ")", stringBuilder0);
    }

    public static final void write$Self$app_prodRelease(VideoUploadUrlInfoDTO videoUploadUrlInfoDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, videoUploadUrlInfoDTO0.vid);
        h0.encodeStringElement(r0, 1, videoUploadUrlInfoDTO0.srcUrl);
        h0.encodeStringElement(r0, 2, videoUploadUrlInfoDTO0.signature);
        h0.encodeLongElement(r0, 3, videoUploadUrlInfoDTO0.maxFileSize);
        h0.encodeIntElement(r0, 4, videoUploadUrlInfoDTO0.maxFileCount);
        h0.encodeLongElement(r0, 5, videoUploadUrlInfoDTO0.expires);
    }
}

