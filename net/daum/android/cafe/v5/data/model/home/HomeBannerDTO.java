package net.daum.android.cafe.v5.data.model.home;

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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.home.HomeBannerModel;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000212B7\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\u000B\u00A2\u0006\u0004\b\f\u0010\rBS\b\u0010\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\u0004\b\f\u0010\u0012J\b\u0010\u001C\u001A\u00020\u0002H\u0016J\t\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0006H\u00C6\u0003J\t\u0010 \u001A\u00020\u0006H\u00C6\u0003J\t\u0010!\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\"\u001A\u00020\u000BH\u00C6\u0003JE\u0010#\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\u00062\b\b\u0002\u0010\n\u001A\u00020\u000BH\u00C6\u0001J\u0013\u0010$\u001A\u00020\u000B2\b\u0010%\u001A\u0004\u0018\u00010&H\u00D6\u0003J\t\u0010\'\u001A\u00020\u000FH\u00D6\u0001J\t\u0010(\u001A\u00020\u0006H\u00D6\u0001J%\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\u00002\u0006\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020/H\u0001\u00A2\u0006\u0002\b0R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0016R\u0011\u0010\t\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0016R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001B\u00A8\u00063"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeBannerDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeBannerModel;", "bannerId", "", "bgColor", "", "imageUrl", "name", "url", "visible", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBannerId", "()J", "getBgColor", "()Ljava/lang/String;", "getImageUrl", "getName", "getUrl", "getVisible", "()Z", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeBannerDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeBannerDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeBannerDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeBannerDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeBannerDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeBannerDTO", homeBannerDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("bannerId", false);
            pluginGeneratedSerialDescriptor0.addElement("bgColor", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("url", false);
            pluginGeneratedSerialDescriptor0.addElement("visible", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeBannerDTO deserialize(j j0) {
            long v2;
            int v1;
            String s7;
            String s6;
            String s5;
            boolean z;
            String s4;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                String s3 = f0.decodeStringElement(r0, 4);
                s4 = s;
                z = f0.decodeBooleanElement(r0, 5);
                s5 = s2;
                s6 = s3;
                s7 = s1;
                v1 = 0x3F;
                v2 = v;
            }
            else {
                String s8 = null;
                String s9 = null;
                String s10 = null;
                int v3 = 0;
                long v4 = 0L;
                String s11 = null;
                boolean z1 = false;
                boolean z2 = true;
                while(z2) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            v4 = f0.decodeLongElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s8 = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            s10 = f0.decodeStringElement(r0, 2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            s11 = f0.decodeStringElement(r0, 3);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            s9 = f0.decodeStringElement(r0, 4);
                            v3 |= 16;
                            break;
                        }
                        case 5: {
                            z1 = f0.decodeBooleanElement(r0, 5);
                            v3 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                s4 = s8;
                z = z1;
                s5 = s11;
                s6 = s9;
                s7 = s10;
                v1 = v3;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new HomeBannerDTO(v1, v2, s4, s7, s5, s6, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeBannerDTO)object0));
        }

        public final void serialize(l l0, HomeBannerDTO homeBannerDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeBannerDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeBannerDTO.write$Self$app_prodRelease(homeBannerDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeBannerDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeBannerDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final long bannerId;
    private final String bgColor;
    private final String imageUrl;
    private final String name;
    private final String url;
    private final boolean visible;

    static {
        HomeBannerDTO.Companion = new Companion(null);
    }

    public HomeBannerDTO(int v, long v1, String s, String s1, String s2, String s3, boolean z, D0 d00) {
        if(0x3F != (v & 0x3F)) {
            t0.throwMissingFieldException(v, 0x3F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.bannerId = v1;
        this.bgColor = s;
        this.imageUrl = s1;
        this.name = s2;
        this.url = s3;
        this.visible = z;
    }

    public HomeBannerDTO(long v, String s, String s1, String s2, String s3, boolean z) {
        A.checkNotNullParameter(s, "bgColor");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "name");
        A.checkNotNullParameter(s3, "url");
        super();
        this.bannerId = v;
        this.bgColor = s;
        this.imageUrl = s1;
        this.name = s2;
        this.url = s3;
        this.visible = z;
    }

    public final long component1() {
        return this.bannerId;
    }

    public final String component2() {
        return this.bgColor;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.url;
    }

    public final boolean component6() {
        return this.visible;
    }

    public final HomeBannerDTO copy(long v, String s, String s1, String s2, String s3, boolean z) {
        A.checkNotNullParameter(s, "bgColor");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "name");
        A.checkNotNullParameter(s3, "url");
        return new HomeBannerDTO(v, s, s1, s2, s3, z);
    }

    public static HomeBannerDTO copy$default(HomeBannerDTO homeBannerDTO0, long v, String s, String s1, String s2, String s3, boolean z, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : homeBannerDTO0.bannerId;
        String s4 = (v1 & 2) == 0 ? s : homeBannerDTO0.bgColor;
        String s5 = (v1 & 4) == 0 ? s1 : homeBannerDTO0.imageUrl;
        String s6 = (v1 & 8) == 0 ? s2 : homeBannerDTO0.name;
        String s7 = (v1 & 16) == 0 ? s3 : homeBannerDTO0.url;
        return (v1 & 0x20) == 0 ? homeBannerDTO0.copy(v2, s4, s5, s6, s7, z) : homeBannerDTO0.copy(v2, s4, s5, s6, s7, homeBannerDTO0.visible);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeBannerDTO)) {
            return false;
        }
        if(this.bannerId != ((HomeBannerDTO)object0).bannerId) {
            return false;
        }
        if(!A.areEqual(this.bgColor, ((HomeBannerDTO)object0).bgColor)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((HomeBannerDTO)object0).imageUrl)) {
            return false;
        }
        if(!A.areEqual(this.name, ((HomeBannerDTO)object0).name)) {
            return false;
        }
        return A.areEqual(this.url, ((HomeBannerDTO)object0).url) ? this.visible == ((HomeBannerDTO)object0).visible : false;
    }

    public final long getBannerId() {
        return this.bannerId;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.visible) + j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.bannerId) * 0x1F, 0x1F, this.bgColor), 0x1F, this.imageUrl), 0x1F, this.name), 0x1F, this.url);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeBannerModel toModel() {
        return new HomeBannerModel(this.bannerId, this.bgColor, this.imageUrl, this.name, this.url, this.visible);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("HomeBannerDTO(bannerId=", this.bannerId, ", bgColor=", this.bgColor);
        z.z(stringBuilder0, ", imageUrl=", this.imageUrl, ", name=", this.name);
        stringBuilder0.append(", url=");
        stringBuilder0.append(this.url);
        stringBuilder0.append(", visible=");
        stringBuilder0.append(this.visible);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(HomeBannerDTO homeBannerDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, homeBannerDTO0.bannerId);
        h0.encodeStringElement(r0, 1, homeBannerDTO0.bgColor);
        h0.encodeStringElement(r0, 2, homeBannerDTO0.imageUrl);
        h0.encodeStringElement(r0, 3, homeBannerDTO0.name);
        h0.encodeStringElement(r0, 4, homeBannerDTO0.url);
        h0.encodeBooleanElement(r0, 5, homeBannerDTO0.visible);
    }
}

