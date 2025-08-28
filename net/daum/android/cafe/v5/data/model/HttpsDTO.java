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
import net.daum.android.cafe.v5.domain.model.HttpsModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002./B7\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\u0004\u00A2\u0006\u0004\b\n\u0010\u000BBW\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0018\u001A\u00020\u0002H\u0016J\t\u0010\u0019\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001A\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0004H\u00C6\u0003JE\u0010\u001F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\u0004H\u00C6\u0001J\u0013\u0010 \u001A\u00020!2\b\u0010\"\u001A\u0004\u0018\u00010#H\u00D6\u0003J\t\u0010$\u001A\u00020\rH\u00D6\u0001J\t\u0010%\u001A\u00020\u0004H\u00D6\u0001J%\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020\u00002\u0006\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020,H\u0001\u00A2\u0006\u0002\b-R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0012R\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0012R\u0011\u0010\t\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0012\u00A8\u00060"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/HttpsDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/HttpsModel;", "path", "", "image", "original", "download", "property", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPath", "()Ljava/lang/String;", "getImage", "getOriginal", "getDownload", "getProperty", "getInfo", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HttpsDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/HttpsDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/HttpsDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer httpsDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = httpsDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.HttpsDTO", httpsDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("path", false);
            pluginGeneratedSerialDescriptor0.addElement("image", false);
            pluginGeneratedSerialDescriptor0.addElement("original", false);
            pluginGeneratedSerialDescriptor0.addElement("download", false);
            pluginGeneratedSerialDescriptor0.addElement("property", false);
            pluginGeneratedSerialDescriptor0.addElement("info", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HttpsDTO deserialize(j j0) {
            int v;
            String s10;
            String s9;
            String s8;
            String s7;
            String s6;
            String s5;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                String s3 = f0.decodeStringElement(r0, 3);
                String s4 = f0.decodeStringElement(r0, 4);
                s5 = s;
                s6 = f0.decodeStringElement(r0, 5);
                s7 = s3;
                s8 = s4;
                s9 = s2;
                s10 = s1;
                v = 0x3F;
            }
            else {
                String s11 = null;
                String s12 = null;
                String s13 = null;
                String s14 = null;
                String s15 = null;
                String s16 = null;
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
                            s11 = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s16 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s15 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            s13 = f0.decodeStringElement(r0, 3);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            s14 = f0.decodeStringElement(r0, 4);
                            v1 |= 16;
                            break;
                        }
                        case 5: {
                            s12 = f0.decodeStringElement(r0, 5);
                            v1 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                s5 = s11;
                s6 = s12;
                s7 = s13;
                s8 = s14;
                s9 = s15;
                s10 = s16;
                v = v1;
            }
            f0.endStructure(r0);
            return new HttpsDTO(v, s5, s10, s9, s7, s8, s6, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HttpsDTO)object0));
        }

        public final void serialize(l l0, HttpsDTO httpsDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(httpsDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HttpsDTO.write$Self$app_prodRelease(httpsDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/HttpsDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/HttpsDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String download;
    private final String image;
    private final String info;
    private final String original;
    private final String path;
    private final String property;

    static {
        HttpsDTO.Companion = new Companion(null);
    }

    public HttpsDTO(int v, String s, String s1, String s2, String s3, String s4, String s5, D0 d00) {
        if(0x3F != (v & 0x3F)) {
            t0.throwMissingFieldException(v, 0x3F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.path = s;
        this.image = s1;
        this.original = s2;
        this.download = s3;
        this.property = s4;
        this.info = s5;
    }

    public HttpsDTO(String s, String s1, String s2, String s3, String s4, String s5) {
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(s1, "image");
        A.checkNotNullParameter(s2, "original");
        A.checkNotNullParameter(s3, "download");
        A.checkNotNullParameter(s4, "property");
        A.checkNotNullParameter(s5, "info");
        super();
        this.path = s;
        this.image = s1;
        this.original = s2;
        this.download = s3;
        this.property = s4;
        this.info = s5;
    }

    public final String component1() {
        return this.path;
    }

    public final String component2() {
        return this.image;
    }

    public final String component3() {
        return this.original;
    }

    public final String component4() {
        return this.download;
    }

    public final String component5() {
        return this.property;
    }

    public final String component6() {
        return this.info;
    }

    public final HttpsDTO copy(String s, String s1, String s2, String s3, String s4, String s5) {
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(s1, "image");
        A.checkNotNullParameter(s2, "original");
        A.checkNotNullParameter(s3, "download");
        A.checkNotNullParameter(s4, "property");
        A.checkNotNullParameter(s5, "info");
        return new HttpsDTO(s, s1, s2, s3, s4, s5);
    }

    public static HttpsDTO copy$default(HttpsDTO httpsDTO0, String s, String s1, String s2, String s3, String s4, String s5, int v, Object object0) {
        if((v & 1) != 0) {
            s = httpsDTO0.path;
        }
        if((v & 2) != 0) {
            s1 = httpsDTO0.image;
        }
        if((v & 4) != 0) {
            s2 = httpsDTO0.original;
        }
        if((v & 8) != 0) {
            s3 = httpsDTO0.download;
        }
        if((v & 16) != 0) {
            s4 = httpsDTO0.property;
        }
        if((v & 0x20) != 0) {
            s5 = httpsDTO0.info;
        }
        return httpsDTO0.copy(s, s1, s2, s3, s4, s5);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HttpsDTO)) {
            return false;
        }
        if(!A.areEqual(this.path, ((HttpsDTO)object0).path)) {
            return false;
        }
        if(!A.areEqual(this.image, ((HttpsDTO)object0).image)) {
            return false;
        }
        if(!A.areEqual(this.original, ((HttpsDTO)object0).original)) {
            return false;
        }
        if(!A.areEqual(this.download, ((HttpsDTO)object0).download)) {
            return false;
        }
        return A.areEqual(this.property, ((HttpsDTO)object0).property) ? A.areEqual(this.info, ((HttpsDTO)object0).info) : false;
    }

    public final String getDownload() {
        return this.download;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getOriginal() {
        return this.original;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getProperty() {
        return this.property;
    }

    @Override
    public int hashCode() {
        return this.info.hashCode() + j0.e(j0.e(j0.e(j0.e(this.path.hashCode() * 0x1F, 0x1F, this.image), 0x1F, this.original), 0x1F, this.download), 0x1F, this.property);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HttpsModel toModel() {
        return new HttpsModel(this.path, this.image, this.original, this.download, this.property, this.info);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("HttpsDTO(path=", this.path, ", image=", this.image, ", original=");
        z.z(stringBuilder0, this.original, ", download=", this.download, ", property=");
        return androidx.compose.ui.contentcapture.a.t(stringBuilder0, this.property, ", info=", this.info, ")");
    }

    public static final void write$Self$app_prodRelease(HttpsDTO httpsDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, httpsDTO0.path);
        h0.encodeStringElement(r0, 1, httpsDTO0.image);
        h0.encodeStringElement(r0, 2, httpsDTO0.original);
        h0.encodeStringElement(r0, 3, httpsDTO0.download);
        h0.encodeStringElement(r0, 4, httpsDTO0.property);
        h0.encodeStringElement(r0, 5, httpsDTO0.info);
    }
}

