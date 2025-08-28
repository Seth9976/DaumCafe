package net.daum.android.cafe.v5.data.model;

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
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.BlockedUserModel;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;
import net.daum.android.cafe.v5.domain.model.ProfileTypeModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002/0B/\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u00A2\u0006\u0004\b\u000B\u0010\fBM\b\u0010\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u000B\u0010\u0011J\b\u0010\u001A\u001A\u00020\u0002H\u0016J\t\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\bH\u00C6\u0003J\t\u0010\u001F\u001A\u00020\nH\u00C6\u0003J;\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\nH\u00C6\u0001J\u0013\u0010!\u001A\u00020\"2\b\u0010#\u001A\u0004\u0018\u00010$H\u00D6\u0003J\t\u0010%\u001A\u00020\u000EH\u00D6\u0001J\t\u0010&\u001A\u00020\u0004H\u00D6\u0001J%\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020\u00002\u0006\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020-H\u0001\u00A2\u0006\u0002\b.R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019\u00A8\u00061"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/BlockedUserDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/BlockedUserModel;", "profileId", "", "nickname", "imageUrl", "type", "Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;", "status", "Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProfileId", "()Ljava/lang/String;", "getNickname", "getImageUrl", "getType", "()Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;", "getStatus", "()Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "toModel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class BlockedUserDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/BlockedUserDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/BlockedUserDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer blockedUserDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = blockedUserDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.BlockedUserDTO", blockedUserDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("profileId", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            pluginGeneratedSerialDescriptor0.addElement("status", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, ProfileTypeDTO.Companion, ProfileStatusDTO.Companion};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final BlockedUserDTO deserialize(j j0) {
            int v;
            String s6;
            String s5;
            ProfileStatusDTO profileStatusDTO0;
            ProfileTypeDTO profileTypeDTO0;
            String s4;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = f0.decodeStringElement(r0, 0);
                String s2 = f0.decodeStringElement(r0, 1);
                String s3 = f0.decodeStringElement(r0, 2);
                s4 = s1;
                profileTypeDTO0 = (ProfileTypeDTO)f0.decodeSerializableElement(r0, 3, ProfileTypeDTO.Companion, null);
                profileStatusDTO0 = (ProfileStatusDTO)f0.decodeSerializableElement(r0, 4, ProfileStatusDTO.Companion, null);
                s5 = s3;
                s6 = s2;
                v = 0x1F;
            }
            else {
                int v1 = 0;
                String s7 = null;
                String s8 = null;
                ProfileTypeDTO profileTypeDTO1 = null;
                ProfileStatusDTO profileStatusDTO1 = null;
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
                            s7 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s8 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            profileTypeDTO1 = (ProfileTypeDTO)f0.decodeSerializableElement(r0, 3, ProfileTypeDTO.Companion, profileTypeDTO1);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            profileStatusDTO1 = (ProfileStatusDTO)f0.decodeSerializableElement(r0, 4, ProfileStatusDTO.Companion, profileStatusDTO1);
                            v1 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                s4 = s;
                s6 = s7;
                s5 = s8;
                profileTypeDTO0 = profileTypeDTO1;
                profileStatusDTO0 = profileStatusDTO1;
            }
            f0.endStructure(r0);
            return new BlockedUserDTO(v, s4, s6, s5, profileTypeDTO0, profileStatusDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((BlockedUserDTO)object0));
        }

        public final void serialize(l l0, BlockedUserDTO blockedUserDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(blockedUserDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            BlockedUserDTO.write$Self$app_prodRelease(blockedUserDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/BlockedUserDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/BlockedUserDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String nickname;
    private final String profileId;
    private final ProfileStatusDTO status;
    private final ProfileTypeDTO type;

    static {
        BlockedUserDTO.Companion = new Companion(null);
    }

    public BlockedUserDTO(int v, String s, String s1, String s2, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.profileId = s;
        this.nickname = s1;
        this.imageUrl = s2;
        this.type = profileTypeDTO0;
        this.status = profileStatusDTO0;
    }

    public BlockedUserDTO(String s, String s1, String s2, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(profileTypeDTO0, "type");
        A.checkNotNullParameter(profileStatusDTO0, "status");
        super();
        this.profileId = s;
        this.nickname = s1;
        this.imageUrl = s2;
        this.type = profileTypeDTO0;
        this.status = profileStatusDTO0;
    }

    public final String component1() {
        return this.profileId;
    }

    public final String component2() {
        return this.nickname;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final ProfileTypeDTO component4() {
        return this.type;
    }

    public final ProfileStatusDTO component5() {
        return this.status;
    }

    public final BlockedUserDTO copy(String s, String s1, String s2, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(profileTypeDTO0, "type");
        A.checkNotNullParameter(profileStatusDTO0, "status");
        return new BlockedUserDTO(s, s1, s2, profileTypeDTO0, profileStatusDTO0);
    }

    public static BlockedUserDTO copy$default(BlockedUserDTO blockedUserDTO0, String s, String s1, String s2, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            s = blockedUserDTO0.profileId;
        }
        if((v & 2) != 0) {
            s1 = blockedUserDTO0.nickname;
        }
        if((v & 4) != 0) {
            s2 = blockedUserDTO0.imageUrl;
        }
        if((v & 8) != 0) {
            profileTypeDTO0 = blockedUserDTO0.type;
        }
        if((v & 16) != 0) {
            profileStatusDTO0 = blockedUserDTO0.status;
        }
        return blockedUserDTO0.copy(s, s1, s2, profileTypeDTO0, profileStatusDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof BlockedUserDTO)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((BlockedUserDTO)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((BlockedUserDTO)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((BlockedUserDTO)object0).imageUrl)) {
            return false;
        }
        return this.type == ((BlockedUserDTO)object0).type ? this.status == ((BlockedUserDTO)object0).status : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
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
        return this.status.hashCode() + (this.type.hashCode() + j0.e(j0.e(this.profileId.hashCode() * 0x1F, 0x1F, this.nickname), 0x1F, this.imageUrl)) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public BlockedUserModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.type.toModel();
        net.daum.android.cafe.v5.domain.base.a a1 = this.status.toModel();
        return new BlockedUserModel(this.profileId, this.nickname, this.imageUrl, ((ProfileTypeModel)a0), ((ProfileStatusModel)a1));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("BlockedUserDTO(profileId=", this.profileId, ", nickname=", this.nickname, ", imageUrl=");
        stringBuilder0.append(this.imageUrl);
        stringBuilder0.append(", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(BlockedUserDTO blockedUserDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, blockedUserDTO0.profileId);
        h0.encodeStringElement(r0, 1, blockedUserDTO0.nickname);
        h0.encodeStringElement(r0, 2, blockedUserDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 3, ProfileTypeDTO.Companion, blockedUserDTO0.type);
        h0.encodeSerializableElement(r0, 4, ProfileStatusDTO.Companion, blockedUserDTO0.status);
    }
}

