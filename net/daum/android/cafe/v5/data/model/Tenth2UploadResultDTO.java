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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.Tenth2UploadResultModel;
import r6.c;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000245B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u00A2\u0006\u0004\b\u000B\u0010\fBC\b\u0010\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u000B\u0010\u0011J\b\u0010\u001F\u001A\u00020\u0002H\u0016J\t\u0010 \u001A\u00020\u0004H\u00C6\u0003J\t\u0010!\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\"\u001A\u00020\bH\u00C6\u0003J\t\u0010#\u001A\u00020\nH\u00C6\u0003J1\u0010$\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\nH\u00C6\u0001J\u0013\u0010%\u001A\u00020&2\b\u0010\'\u001A\u0004\u0018\u00010(H\u00D6\u0003J\t\u0010)\u001A\u00020\u000EH\u00D6\u0001J\t\u0010*\u001A\u00020+H\u00D6\u0001J%\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020\u00002\u0006\u0010/\u001A\u0002002\u0006\u00101\u001A\u000202H\u0001\u00A2\u0006\u0002\b3R\u001C\u0010\u0003\u001A\u00020\u00048\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0014\u0010\u0015R\u001C\u0010\u0005\u001A\u00020\u00068\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b\u0016\u0010\u0013\u001A\u0004\b\u0017\u0010\u0018R\u001C\u0010\u0007\u001A\u00020\b8\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b\u0019\u0010\u0013\u001A\u0004\b\u001A\u0010\u001BR\u001C\u0010\t\u001A\u00020\n8\u0006X\u0087\u0004\u00A2\u0006\u000E\n\u0000\u0012\u0004\b\u001C\u0010\u0013\u001A\u0004\b\u001D\u0010\u001E\u00A8\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/Tenth2UploadResultModel;", "fileSize", "Lnet/daum/android/cafe/v5/data/model/FileSizeDTO;", "url", "Lnet/daum/android/cafe/v5/data/model/UrlDTO;", "https", "Lnet/daum/android/cafe/v5/data/model/HttpsDTO;", "property", "Lnet/daum/android/cafe/v5/data/model/PropertyDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/FileSizeDTO;Lnet/daum/android/cafe/v5/data/model/UrlDTO;Lnet/daum/android/cafe/v5/data/model/HttpsDTO;Lnet/daum/android/cafe/v5/data/model/PropertyDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/FileSizeDTO;Lnet/daum/android/cafe/v5/data/model/UrlDTO;Lnet/daum/android/cafe/v5/data/model/HttpsDTO;Lnet/daum/android/cafe/v5/data/model/PropertyDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFileSize$annotations", "()V", "getFileSize", "()Lnet/daum/android/cafe/v5/data/model/FileSizeDTO;", "getUrl$annotations", "getUrl", "()Lnet/daum/android/cafe/v5/data/model/UrlDTO;", "getHttps$annotations", "getHttps", "()Lnet/daum/android/cafe/v5/data/model/HttpsDTO;", "getProperty$annotations", "getProperty", "()Lnet/daum/android/cafe/v5/data/model/PropertyDTO;", "toModel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class Tenth2UploadResultDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer tenth2UploadResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = tenth2UploadResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.Tenth2UploadResultDTO", tenth2UploadResultDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("filesize", false);
            pluginGeneratedSerialDescriptor0.addElement("url", false);
            pluginGeneratedSerialDescriptor0.addElement("https", false);
            pluginGeneratedSerialDescriptor0.addElement("property", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.FileSizeDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.UrlDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.HttpsDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.PropertyDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final Tenth2UploadResultDTO deserialize(j j0) {
            int v;
            UrlDTO urlDTO1;
            HttpsDTO httpsDTO1;
            PropertyDTO propertyDTO0;
            FileSizeDTO fileSizeDTO2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            FileSizeDTO fileSizeDTO0 = null;
            if(f0.decodeSequentially()) {
                FileSizeDTO fileSizeDTO1 = (FileSizeDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.FileSizeDTO..serializer.INSTANCE, null);
                UrlDTO urlDTO0 = (UrlDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.UrlDTO..serializer.INSTANCE, null);
                HttpsDTO httpsDTO0 = (HttpsDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.HttpsDTO..serializer.INSTANCE, null);
                fileSizeDTO2 = fileSizeDTO1;
                propertyDTO0 = (PropertyDTO)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.PropertyDTO..serializer.INSTANCE, null);
                httpsDTO1 = httpsDTO0;
                urlDTO1 = urlDTO0;
                v = 15;
            }
            else {
                int v1 = 0;
                UrlDTO urlDTO2 = null;
                HttpsDTO httpsDTO2 = null;
                PropertyDTO propertyDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            fileSizeDTO0 = (FileSizeDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.FileSizeDTO..serializer.INSTANCE, fileSizeDTO0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            urlDTO2 = (UrlDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.UrlDTO..serializer.INSTANCE, urlDTO2);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            httpsDTO2 = (HttpsDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.HttpsDTO..serializer.INSTANCE, httpsDTO2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            propertyDTO1 = (PropertyDTO)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.PropertyDTO..serializer.INSTANCE, propertyDTO1);
                            v1 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                fileSizeDTO2 = fileSizeDTO0;
                urlDTO1 = urlDTO2;
                httpsDTO1 = httpsDTO2;
                propertyDTO0 = propertyDTO1;
            }
            f0.endStructure(r0);
            return new Tenth2UploadResultDTO(v, fileSizeDTO2, urlDTO1, httpsDTO1, propertyDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((Tenth2UploadResultDTO)object0));
        }

        public final void serialize(l l0, Tenth2UploadResultDTO tenth2UploadResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(tenth2UploadResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            Tenth2UploadResultDTO.write$Self$app_prodRelease(tenth2UploadResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/Tenth2UploadResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    @c("filesize")
    private final FileSizeDTO fileSize;
    private final HttpsDTO https;
    private final PropertyDTO property;
    private final UrlDTO url;

    static {
        Tenth2UploadResultDTO.Companion = new Companion(null);
    }

    public Tenth2UploadResultDTO(int v, FileSizeDTO fileSizeDTO0, UrlDTO urlDTO0, HttpsDTO httpsDTO0, PropertyDTO propertyDTO0, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.fileSize = fileSizeDTO0;
        this.url = urlDTO0;
        this.https = httpsDTO0;
        this.property = propertyDTO0;
    }

    public Tenth2UploadResultDTO(FileSizeDTO fileSizeDTO0, UrlDTO urlDTO0, HttpsDTO httpsDTO0, PropertyDTO propertyDTO0) {
        A.checkNotNullParameter(fileSizeDTO0, "fileSize");
        A.checkNotNullParameter(urlDTO0, "url");
        A.checkNotNullParameter(httpsDTO0, "https");
        A.checkNotNullParameter(propertyDTO0, "property");
        super();
        this.fileSize = fileSizeDTO0;
        this.url = urlDTO0;
        this.https = httpsDTO0;
        this.property = propertyDTO0;
    }

    public final FileSizeDTO component1() {
        return this.fileSize;
    }

    public final UrlDTO component2() {
        return this.url;
    }

    public final HttpsDTO component3() {
        return this.https;
    }

    public final PropertyDTO component4() {
        return this.property;
    }

    public final Tenth2UploadResultDTO copy(FileSizeDTO fileSizeDTO0, UrlDTO urlDTO0, HttpsDTO httpsDTO0, PropertyDTO propertyDTO0) {
        A.checkNotNullParameter(fileSizeDTO0, "fileSize");
        A.checkNotNullParameter(urlDTO0, "url");
        A.checkNotNullParameter(httpsDTO0, "https");
        A.checkNotNullParameter(propertyDTO0, "property");
        return new Tenth2UploadResultDTO(fileSizeDTO0, urlDTO0, httpsDTO0, propertyDTO0);
    }

    public static Tenth2UploadResultDTO copy$default(Tenth2UploadResultDTO tenth2UploadResultDTO0, FileSizeDTO fileSizeDTO0, UrlDTO urlDTO0, HttpsDTO httpsDTO0, PropertyDTO propertyDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            fileSizeDTO0 = tenth2UploadResultDTO0.fileSize;
        }
        if((v & 2) != 0) {
            urlDTO0 = tenth2UploadResultDTO0.url;
        }
        if((v & 4) != 0) {
            httpsDTO0 = tenth2UploadResultDTO0.https;
        }
        if((v & 8) != 0) {
            propertyDTO0 = tenth2UploadResultDTO0.property;
        }
        return tenth2UploadResultDTO0.copy(fileSizeDTO0, urlDTO0, httpsDTO0, propertyDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Tenth2UploadResultDTO)) {
            return false;
        }
        if(!A.areEqual(this.fileSize, ((Tenth2UploadResultDTO)object0).fileSize)) {
            return false;
        }
        if(!A.areEqual(this.url, ((Tenth2UploadResultDTO)object0).url)) {
            return false;
        }
        return A.areEqual(this.https, ((Tenth2UploadResultDTO)object0).https) ? A.areEqual(this.property, ((Tenth2UploadResultDTO)object0).property) : false;
    }

    public final FileSizeDTO getFileSize() {
        return this.fileSize;
    }

    public static void getFileSize$annotations() {
    }

    public final HttpsDTO getHttps() {
        return this.https;
    }

    public static void getHttps$annotations() {
    }

    public final PropertyDTO getProperty() {
        return this.property;
    }

    public static void getProperty$annotations() {
    }

    public final UrlDTO getUrl() {
        return this.url;
    }

    public static void getUrl$annotations() {
    }

    @Override
    public int hashCode() {
        return this.property.hashCode() + (this.https.hashCode() + (this.url.hashCode() + this.fileSize.hashCode() * 0x1F) * 0x1F) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public Tenth2UploadResultModel toModel() {
        return new Tenth2UploadResultModel(this.fileSize.toModel(), this.url.toModel(), this.https.toModel(), this.property.toModel());
    }

    @Override
    public String toString() {
        return "Tenth2UploadResultDTO(fileSize=" + this.fileSize + ", url=" + this.url + ", https=" + this.https + ", property=" + this.property + ")";
    }

    public static final void write$Self$app_prodRelease(Tenth2UploadResultDTO tenth2UploadResultDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.FileSizeDTO..serializer.INSTANCE, tenth2UploadResultDTO0.fileSize);
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.UrlDTO..serializer.INSTANCE, tenth2UploadResultDTO0.url);
        h0.encodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.HttpsDTO..serializer.INSTANCE, tenth2UploadResultDTO0.https);
        h0.encodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.PropertyDTO..serializer.INSTANCE, tenth2UploadResultDTO0.property);
    }
}

