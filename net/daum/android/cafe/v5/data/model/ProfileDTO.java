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
import net.daum.android.cafe.v5.domain.model.ProfileModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()B+\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\b\u0010\u0014\u001A\u00020\u0002H\u0016J\t\u0010\u0015\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0004HÆ\u0003J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\u0004HÆ\u0003J3\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u001DHÖ\u0003J\t\u0010\u001E\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0004HÖ\u0001J%\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020\u00002\u0006\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&H\u0001¢\u0006\u0002\b\'R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0010¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/ProfileDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/ProfileModel;", "profileId", "", "imageUrl", "nickname", "suspendStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProfileId", "()Ljava/lang/String;", "getImageUrl", "getNickname", "getSuspendStatus", "toModel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class ProfileDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/ProfileDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/ProfileDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer profileDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = profileDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.ProfileDTO", profileDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("profileId", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("suspendStatus", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(I0.INSTANCE);
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, b0};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final ProfileDTO deserialize(j j0) {
            int v;
            String s7;
            String s6;
            String s5;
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
                s5 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, null);
                s6 = s3;
                s7 = s2;
                v = 15;
            }
            else {
                int v1 = 0;
                String s8 = null;
                String s9 = null;
                String s10 = null;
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
                            s8 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s9 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            s10 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, s10);
                            v1 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                s4 = s;
                s7 = s8;
                s6 = s9;
                s5 = s10;
            }
            f0.endStructure(r0);
            return new ProfileDTO(v, s4, s7, s6, s5, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((ProfileDTO)object0));
        }

        public final void serialize(l l0, ProfileDTO profileDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(profileDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            ProfileDTO.write$Self$app_prodRelease(profileDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/ProfileDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/ProfileDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String suspendStatus;

    static {
        ProfileDTO.Companion = new Companion(null);
    }

    public ProfileDTO(int v, String s, String s1, String s2, String s3, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.profileId = s;
        this.imageUrl = s1;
        this.nickname = s2;
        if((v & 8) == 0) {
            this.suspendStatus = null;
            return;
        }
        this.suspendStatus = s3;
    }

    public ProfileDTO(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "nickname");
        super();
        this.profileId = s;
        this.imageUrl = s1;
        this.nickname = s2;
        this.suspendStatus = s3;
    }

    public ProfileDTO(String s, String s1, String s2, String s3, int v, s s4) {
        if((v & 8) != 0) {
            s3 = null;
        }
        this(s, s1, s2, s3);
    }

    public final String component1() {
        return this.profileId;
    }

    public final String component2() {
        return this.imageUrl;
    }

    public final String component3() {
        return this.nickname;
    }

    public final String component4() {
        return this.suspendStatus;
    }

    public final ProfileDTO copy(String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(s2, "nickname");
        return new ProfileDTO(s, s1, s2, s3);
    }

    public static ProfileDTO copy$default(ProfileDTO profileDTO0, String s, String s1, String s2, String s3, int v, Object object0) {
        if((v & 1) != 0) {
            s = profileDTO0.profileId;
        }
        if((v & 2) != 0) {
            s1 = profileDTO0.imageUrl;
        }
        if((v & 4) != 0) {
            s2 = profileDTO0.nickname;
        }
        if((v & 8) != 0) {
            s3 = profileDTO0.suspendStatus;
        }
        return profileDTO0.copy(s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ProfileDTO)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((ProfileDTO)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((ProfileDTO)object0).imageUrl)) {
            return false;
        }
        return A.areEqual(this.nickname, ((ProfileDTO)object0).nickname) ? A.areEqual(this.suspendStatus, ((ProfileDTO)object0).suspendStatus) : false;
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

    public final String getSuspendStatus() {
        return this.suspendStatus;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(this.profileId.hashCode() * 0x1F, 0x1F, this.imageUrl), 0x1F, this.nickname);
        return this.suspendStatus == null ? v : v + this.suspendStatus.hashCode();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public ProfileModel toModel() {
        return new ProfileModel(this.profileId, this.imageUrl, this.nickname, (this.suspendStatus == null ? "" : this.suspendStatus));
    }

    @Override
    public String toString() {
        return androidx.compose.ui.contentcapture.a.t(androidx.compose.ui.contentcapture.a.w("ProfileDTO(profileId=", this.profileId, ", imageUrl=", this.imageUrl, ", nickname="), this.nickname, ", suspendStatus=", this.suspendStatus, ")");
    }

    public static final void write$Self$app_prodRelease(ProfileDTO profileDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, profileDTO0.profileId);
        h0.encodeStringElement(r0, 1, profileDTO0.imageUrl);
        h0.encodeStringElement(r0, 2, profileDTO0.nickname);
        if(h0.shouldEncodeElementDefault(r0, 3) || profileDTO0.suspendStatus != null) {
            h0.encodeNullableSerializableElement(r0, 3, I0.INSTANCE, profileDTO0.suspendStatus);
        }
    }
}

