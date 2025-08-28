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
import net.daum.android.cafe.v5.domain.model.AttachLinkInfoModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000212BC\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001A\u00020\u0004\u0012\u0006\u0010\n\u001A\u00020\u0004\u00A2\u0006\u0004\b\u000B\u0010\fBa\b\u0010\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u000B\u0010\u0011J\b\u0010\u001A\u001A\u00020\u0002H\u0016J\t\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003J\u000B\u0010\u001E\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003J\u000B\u0010\u001F\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003J\t\u0010 \u001A\u00020\u0004H\u00C6\u0003J\t\u0010!\u001A\u00020\u0004H\u00C6\u0003JS\u0010\"\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001A\u00020\u00042\b\b\u0002\u0010\n\u001A\u00020\u0004H\u00C6\u0001J\u0013\u0010#\u001A\u00020$2\b\u0010%\u001A\u0004\u0018\u00010&H\u00D6\u0003J\t\u0010\'\u001A\u00020\u000EH\u00D6\u0001J\t\u0010(\u001A\u00020\u0004H\u00D6\u0001J%\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\u00002\u0006\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020/H\u0001\u00A2\u0006\u0002\b0R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0013R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0013R\u0011\u0010\t\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0013R\u0011\u0010\n\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0013\u00A8\u00063"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/AttachLinkInfoDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/AttachLinkInfoModel;", "url", "", "title", "description", "imageUrl", "videoUrl", "siteName", "host", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getDescription", "getImageUrl", "getVideoUrl", "getSiteName", "getHost", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class AttachLinkInfoDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/AttachLinkInfoDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/AttachLinkInfoDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer attachLinkInfoDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = attachLinkInfoDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.AttachLinkInfoDTO", attachLinkInfoDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("url", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("videoUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("siteName", false);
            pluginGeneratedSerialDescriptor0.addElement("host", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(I0.INSTANCE);
            b b1 = I8.a.getNullable(I0.INSTANCE);
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, b0, b1, I0.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final AttachLinkInfoDTO deserialize(j j0) {
            int v;
            String s13;
            String s12;
            String s11;
            String s10;
            String s9;
            String s8;
            String s7;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = f0.decodeStringElement(r0, 0);
                String s2 = f0.decodeStringElement(r0, 1);
                String s3 = f0.decodeStringElement(r0, 2);
                String s4 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, null);
                String s5 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, null);
                String s6 = f0.decodeStringElement(r0, 5);
                s7 = s1;
                s8 = f0.decodeStringElement(r0, 6);
                s9 = s6;
                s10 = s4;
                s11 = s5;
                s12 = s3;
                s13 = s2;
                v = 0x7F;
            }
            else {
                int v1 = 0;
                String s14 = null;
                String s15 = null;
                String s16 = null;
                String s17 = null;
                String s18 = null;
                String s19 = null;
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
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s14 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s15 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            s16 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, s16);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            s17 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, s17);
                            v1 |= 16;
                            break;
                        }
                        case 5: {
                            s18 = f0.decodeStringElement(r0, 5);
                            v1 |= 0x20;
                            break;
                        }
                        case 6: {
                            s19 = f0.decodeStringElement(r0, 6);
                            v1 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                s7 = s;
                s13 = s14;
                s12 = s15;
                s10 = s16;
                s11 = s17;
                s9 = s18;
                s8 = s19;
            }
            f0.endStructure(r0);
            return new AttachLinkInfoDTO(v, s7, s13, s12, s10, s11, s9, s8, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((AttachLinkInfoDTO)object0));
        }

        public final void serialize(l l0, AttachLinkInfoDTO attachLinkInfoDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(attachLinkInfoDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            AttachLinkInfoDTO.write$Self$app_prodRelease(attachLinkInfoDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/AttachLinkInfoDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/AttachLinkInfoDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String description;
    private final String host;
    private final String imageUrl;
    private final String siteName;
    private final String title;
    private final String url;
    private final String videoUrl;

    static {
        AttachLinkInfoDTO.Companion = new Companion(null);
    }

    public AttachLinkInfoDTO(int v, String s, String s1, String s2, String s3, String s4, String s5, String s6, D0 d00) {
        if(0x7F != (v & 0x7F)) {
            t0.throwMissingFieldException(v, 0x7F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.url = s;
        this.title = s1;
        this.description = s2;
        this.imageUrl = s3;
        this.videoUrl = s4;
        this.siteName = s5;
        this.host = s6;
    }

    public AttachLinkInfoDTO(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "description");
        A.checkNotNullParameter(s5, "siteName");
        A.checkNotNullParameter(s6, "host");
        super();
        this.url = s;
        this.title = s1;
        this.description = s2;
        this.imageUrl = s3;
        this.videoUrl = s4;
        this.siteName = s5;
        this.host = s6;
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final String component5() {
        return this.videoUrl;
    }

    public final String component6() {
        return this.siteName;
    }

    public final String component7() {
        return this.host;
    }

    public final AttachLinkInfoDTO copy(String s, String s1, String s2, String s3, String s4, String s5, String s6) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "description");
        A.checkNotNullParameter(s5, "siteName");
        A.checkNotNullParameter(s6, "host");
        return new AttachLinkInfoDTO(s, s1, s2, s3, s4, s5, s6);
    }

    public static AttachLinkInfoDTO copy$default(AttachLinkInfoDTO attachLinkInfoDTO0, String s, String s1, String s2, String s3, String s4, String s5, String s6, int v, Object object0) {
        if((v & 1) != 0) {
            s = attachLinkInfoDTO0.url;
        }
        if((v & 2) != 0) {
            s1 = attachLinkInfoDTO0.title;
        }
        if((v & 4) != 0) {
            s2 = attachLinkInfoDTO0.description;
        }
        if((v & 8) != 0) {
            s3 = attachLinkInfoDTO0.imageUrl;
        }
        if((v & 16) != 0) {
            s4 = attachLinkInfoDTO0.videoUrl;
        }
        if((v & 0x20) != 0) {
            s5 = attachLinkInfoDTO0.siteName;
        }
        if((v & 0x40) != 0) {
            s6 = attachLinkInfoDTO0.host;
        }
        return attachLinkInfoDTO0.copy(s, s1, s2, s3, s4, s5, s6);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof AttachLinkInfoDTO)) {
            return false;
        }
        if(!A.areEqual(this.url, ((AttachLinkInfoDTO)object0).url)) {
            return false;
        }
        if(!A.areEqual(this.title, ((AttachLinkInfoDTO)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.description, ((AttachLinkInfoDTO)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((AttachLinkInfoDTO)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.videoUrl, ((AttachLinkInfoDTO)object0).videoUrl)) {
            return false;
        }
        return A.areEqual(this.siteName, ((AttachLinkInfoDTO)object0).siteName) ? A.areEqual(this.host, ((AttachLinkInfoDTO)object0).host) : false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getSiteName() {
        return this.siteName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(this.url.hashCode() * 0x1F, 0x1F, this.title), 0x1F, this.description);
        int v1 = 0;
        int v2 = this.imageUrl == null ? 0 : this.imageUrl.hashCode();
        String s = this.videoUrl;
        if(s != null) {
            v1 = s.hashCode();
        }
        return this.host.hashCode() + j0.e(((v + v2) * 0x1F + v1) * 0x1F, 0x1F, this.siteName);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public AttachLinkInfoModel toModel() {
        return new AttachLinkInfoModel(this.url, this.title, this.description, this.imageUrl, this.videoUrl, this.siteName, this.host);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("AttachLinkInfoDTO(url=", this.url, ", title=", this.title, ", description=");
        z.z(stringBuilder0, this.description, ", imageUrl=", this.imageUrl, ", videoUrl=");
        z.z(stringBuilder0, this.videoUrl, ", siteName=", this.siteName, ", host=");
        return j0.r(stringBuilder0, this.host, ")");
    }

    public static final void write$Self$app_prodRelease(AttachLinkInfoDTO attachLinkInfoDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, attachLinkInfoDTO0.url);
        h0.encodeStringElement(r0, 1, attachLinkInfoDTO0.title);
        h0.encodeStringElement(r0, 2, attachLinkInfoDTO0.description);
        h0.encodeNullableSerializableElement(r0, 3, I0.INSTANCE, attachLinkInfoDTO0.imageUrl);
        h0.encodeNullableSerializableElement(r0, 4, I0.INSTANCE, attachLinkInfoDTO0.videoUrl);
        h0.encodeStringElement(r0, 5, attachLinkInfoDTO0.siteName);
        h0.encodeStringElement(r0, 6, attachLinkInfoDTO0.host);
    }
}

