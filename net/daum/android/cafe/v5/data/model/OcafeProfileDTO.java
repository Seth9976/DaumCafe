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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OcafeProfileModel;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;
import net.daum.android.cafe.v5.domain.model.ProfileTypeModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000256BA\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\b\u0002\u0010\f\u001A\u00020\r\u00A2\u0006\u0004\b\u000E\u0010\u000FB_\b\u0010\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013\u00A2\u0006\u0004\b\u000E\u0010\u0014J\b\u0010\u001F\u001A\u00020\u0002H\u0016J\t\u0010 \u001A\u00020\u0004H\u00C6\u0003J\t\u0010!\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0004H\u00C6\u0003J\t\u0010#\u001A\u00020\u0004H\u00C6\u0003J\t\u0010$\u001A\u00020\tH\u00C6\u0003J\t\u0010%\u001A\u00020\u000BH\u00C6\u0003J\t\u0010&\u001A\u00020\rH\u00C6\u0003JO\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\rH\u00C6\u0001J\u0013\u0010(\u001A\u00020\r2\b\u0010)\u001A\u0004\u0018\u00010*H\u00D6\u0003J\t\u0010+\u001A\u00020\u0011H\u00D6\u0001J\t\u0010,\u001A\u00020\u0004H\u00D6\u0001J%\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u00020\u00002\u0006\u00100\u001A\u0002012\u0006\u00102\u001A\u000203H\u0001\u00A2\u0006\u0002\b4R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0016R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\u001E\u00A8\u00067"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileModel;", "profileId", "", "nickname", "introduction", "imageUrl", "type", "Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;", "status", "Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "isRealName", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProfileId", "()Ljava/lang/String;", "getNickname", "getIntroduction", "getImageUrl", "getType", "()Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;", "getStatus", "()Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "()Z", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeProfileDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeProfileDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeProfileDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeProfileDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeProfileDTO", ocafeProfileDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("profileId", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("introduction", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            pluginGeneratedSerialDescriptor0.addElement("status", false);
            pluginGeneratedSerialDescriptor0.addElement("isRealName", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, ProfileTypeDTO.Companion, ProfileStatusDTO.Companion, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeProfileDTO deserialize(j j0) {
            int v;
            String s7;
            String s6;
            ProfileTypeDTO profileTypeDTO1;
            String s5;
            ProfileStatusDTO profileStatusDTO1;
            boolean z;
            String s4;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                String s3 = f0.decodeStringElement(r0, 3);
                ProfileTypeDTO profileTypeDTO0 = (ProfileTypeDTO)f0.decodeSerializableElement(r0, 4, ProfileTypeDTO.Companion, null);
                ProfileStatusDTO profileStatusDTO0 = (ProfileStatusDTO)f0.decodeSerializableElement(r0, 5, ProfileStatusDTO.Companion, null);
                s4 = s;
                z = f0.decodeBooleanElement(r0, 6);
                profileStatusDTO1 = profileStatusDTO0;
                s5 = s3;
                profileTypeDTO1 = profileTypeDTO0;
                s6 = s2;
                s7 = s1;
                v = 0x7F;
            }
            else {
                boolean z1 = false;
                String s8 = null;
                String s9 = null;
                String s10 = null;
                String s11 = null;
                ProfileTypeDTO profileTypeDTO2 = null;
                ProfileStatusDTO profileStatusDTO2 = null;
                int v1 = 0;
                boolean z2 = true;
                while(z2) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            v1 |= 1;
                            s8 = f0.decodeStringElement(r0, 0);
                            break;
                        }
                        case 1: {
                            s9 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s10 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            s11 = f0.decodeStringElement(r0, 3);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            profileTypeDTO2 = (ProfileTypeDTO)f0.decodeSerializableElement(r0, 4, ProfileTypeDTO.Companion, profileTypeDTO2);
                            v1 |= 16;
                            break;
                        }
                        case 5: {
                            profileStatusDTO2 = (ProfileStatusDTO)f0.decodeSerializableElement(r0, 5, ProfileStatusDTO.Companion, profileStatusDTO2);
                            v1 |= 0x20;
                            break;
                        }
                        case 6: {
                            z1 = f0.decodeBooleanElement(r0, 6);
                            v1 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z = z1;
                profileStatusDTO1 = profileStatusDTO2;
                v = v1;
                s4 = s8;
                s7 = s9;
                s6 = s10;
                s5 = s11;
                profileTypeDTO1 = profileTypeDTO2;
            }
            f0.endStructure(r0);
            return new OcafeProfileDTO(v, s4, s7, s6, s5, profileTypeDTO1, profileStatusDTO1, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OcafeProfileDTO)object0));
        }

        public final void serialize(l l0, OcafeProfileDTO ocafeProfileDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeProfileDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeProfileDTO.write$Self$app_prodRelease(ocafeProfileDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeProfileDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String imageUrl;
    private final String introduction;
    private final boolean isRealName;
    private final String nickname;
    private final String profileId;
    private final ProfileStatusDTO status;
    private final ProfileTypeDTO type;

    static {
        OcafeProfileDTO.Companion = new Companion(null);
    }

    public OcafeProfileDTO(int v, String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z, D0 d00) {
        if(0x3F != (v & 0x3F)) {
            t0.throwMissingFieldException(v, 0x3F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.profileId = s;
        this.nickname = s1;
        this.introduction = s2;
        this.imageUrl = s3;
        this.type = profileTypeDTO0;
        this.status = profileStatusDTO0;
        if((v & 0x40) == 0) {
            this.isRealName = false;
            return;
        }
        this.isRealName = z;
    }

    public OcafeProfileDTO(String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(profileTypeDTO0, "type");
        A.checkNotNullParameter(profileStatusDTO0, "status");
        super();
        this.profileId = s;
        this.nickname = s1;
        this.introduction = s2;
        this.imageUrl = s3;
        this.type = profileTypeDTO0;
        this.status = profileStatusDTO0;
        this.isRealName = z;
    }

    public OcafeProfileDTO(String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z, int v, s s4) {
        this(s, s1, s2, s3, profileTypeDTO0, profileStatusDTO0, ((v & 0x40) == 0 ? z : false));
    }

    public final String component1() {
        return this.profileId;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.introduction;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final ProfileTypeDTO component5() {
        return this.type;
    }

    public final ProfileStatusDTO component6() {
        return this.status;
    }

    public final boolean component7() {
        return this.isRealName;
    }

    public final OcafeProfileDTO copy(String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(profileTypeDTO0, "type");
        A.checkNotNullParameter(profileStatusDTO0, "status");
        return new OcafeProfileDTO(s, s1, s2, s3, profileTypeDTO0, profileStatusDTO0, z);
    }

    public static OcafeProfileDTO copy$default(OcafeProfileDTO ocafeProfileDTO0, String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = ocafeProfileDTO0.profileId;
        }
        if((v & 2) != 0) {
            s1 = ocafeProfileDTO0.nickname;
        }
        if((v & 4) != 0) {
            s2 = ocafeProfileDTO0.introduction;
        }
        if((v & 8) != 0) {
            s3 = ocafeProfileDTO0.imageUrl;
        }
        if((v & 16) != 0) {
            profileTypeDTO0 = ocafeProfileDTO0.type;
        }
        if((v & 0x20) != 0) {
            profileStatusDTO0 = ocafeProfileDTO0.status;
        }
        if((v & 0x40) != 0) {
            z = ocafeProfileDTO0.isRealName;
        }
        return ocafeProfileDTO0.copy(s, s1, s2, s3, profileTypeDTO0, profileStatusDTO0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeProfileDTO)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OcafeProfileDTO)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeProfileDTO)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((OcafeProfileDTO)object0).introduction)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OcafeProfileDTO)object0).imageUrl)) {
            return false;
        }
        if(this.type != ((OcafeProfileDTO)object0).type) {
            return false;
        }
        return this.status == ((OcafeProfileDTO)object0).status ? this.isRealName == ((OcafeProfileDTO)object0).isRealName : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final ProfileStatusDTO getStatus() {
        return this.status;
    }

    public final ProfileTypeDTO getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isRealName) + (this.status.hashCode() + (this.type.hashCode() + j0.e(j0.e(j0.e(this.profileId.hashCode() * 0x1F, 0x1F, this.nickname), 0x1F, this.introduction), 0x1F, this.imageUrl)) * 0x1F) * 0x1F;
    }

    public final boolean isRealName() {
        return this.isRealName;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OcafeProfileModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.type.toModel();
        net.daum.android.cafe.v5.domain.base.a a1 = this.status.toModel();
        return new OcafeProfileModel(this.profileId, this.nickname, this.introduction, this.imageUrl, ((ProfileTypeModel)a0), ((ProfileStatusModel)a1), this.isRealName);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OcafeProfileDTO(profileId=", this.profileId, ", nickname=", this.nickname, ", introduction=");
        z.z(stringBuilder0, this.introduction, ", imageUrl=", this.imageUrl, ", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", isRealName=");
        return z.l(stringBuilder0, this.isRealName, ")");
    }

    public static final void write$Self$app_prodRelease(OcafeProfileDTO ocafeProfileDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, ocafeProfileDTO0.profileId);
        h0.encodeStringElement(r0, 1, ocafeProfileDTO0.nickname);
        h0.encodeStringElement(r0, 2, ocafeProfileDTO0.introduction);
        h0.encodeStringElement(r0, 3, ocafeProfileDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 4, ProfileTypeDTO.Companion, ocafeProfileDTO0.type);
        h0.encodeSerializableElement(r0, 5, ProfileStatusDTO.Companion, ocafeProfileDTO0.status);
        if(h0.shouldEncodeElementDefault(r0, 6) || ocafeProfileDTO0.isRealName) {
            h0.encodeBooleanElement(r0, 6, ocafeProfileDTO0.isRealName);
        }
    }
}

