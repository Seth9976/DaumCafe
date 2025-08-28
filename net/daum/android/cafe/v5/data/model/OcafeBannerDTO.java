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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.domain.base.a;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.BannerModel;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002%&B7\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\b\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fBS\b\u0010\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000B\u0010\u0011J\b\u0010\u001B\u001A\u00020\u001CH\u0016J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0015R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001A¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeBannerDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "bannerId", "", "name", "", "imageUrl", "url", "bgColor", "visible", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBannerId", "()J", "getName", "()Ljava/lang/String;", "getImageUrl", "getUrl", "getBgColor", "getVisible", "()Z", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$BannerModel;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeBannerDTO extends OcafeMainHomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeBannerDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeBannerDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeBannerDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeBannerDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeBannerDTO", ocafeBannerDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("bannerId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("url", false);
            pluginGeneratedSerialDescriptor0.addElement("bgColor", false);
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

        public final OcafeBannerDTO deserialize(j j0) {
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
            return new OcafeBannerDTO(v1, v2, s4, s7, s5, s6, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OcafeBannerDTO)object0));
        }

        public final void serialize(l l0, OcafeBannerDTO ocafeBannerDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeBannerDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeBannerDTO.write$Self$app_prodRelease(ocafeBannerDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeBannerDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeBannerDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
        OcafeBannerDTO.Companion = new Companion(null);
    }

    public OcafeBannerDTO(int v, long v1, String s, String s1, String s2, String s3, boolean z, D0 d00) {
        if(0x3F != (v & 0x3F)) {
            t0.throwMissingFieldException(v, 0x3F, .serializer.INSTANCE.getDescriptor());
        }
        super(null);
        this.bannerId = v1;
        this.name = s;
        this.imageUrl = s1;
        this.url = s2;
        this.bgColor = s3;
        this.visible = z;
    }

    public OcafeBannerDTO(long v, String s, String s1, String s2, String s3, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "url");
        A.checkNotNullParameter(s3, "bgColor");
        super(null);
        this.bannerId = v;
        this.name = s;
        this.imageUrl = s1;
        this.url = s2;
        this.bgColor = s3;
        this.visible = z;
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

    @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
    public a toModel() {
        return this.toModel();
    }

    public BannerModel toModel() {
        return new BannerModel(this.bannerId, this.name, this.imageUrl, this.url, this.bgColor, this.visible);
    }

    public static final void write$Self$app_prodRelease(OcafeBannerDTO ocafeBannerDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, ocafeBannerDTO0.bannerId);
        h0.encodeStringElement(r0, 1, ocafeBannerDTO0.name);
        h0.encodeStringElement(r0, 2, ocafeBannerDTO0.imageUrl);
        h0.encodeStringElement(r0, 3, ocafeBannerDTO0.url);
        h0.encodeStringElement(r0, 4, ocafeBannerDTO0.bgColor);
        h0.encodeBooleanElement(r0, 5, ocafeBannerDTO0.visible);
    }
}

