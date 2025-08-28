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
import net.daum.android.cafe.v5.domain.model.OcafeProfileInfoModel;
import net.daum.android.cafe.v5.domain.model.ProfileStatusModel;
import net.daum.android.cafe.v5.domain.model.ProfileTypeModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002CDBo\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\u0012\u0010\u0013B\u0087\u0001\b\u0010\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017\u00A2\u0006\u0004\b\u0012\u0010\u0018J\b\u0010(\u001A\u00020\u0002H\u0016J\t\u0010)\u001A\u00020\u0004H\u00C6\u0003J\t\u0010*\u001A\u00020\u0004H\u00C6\u0003J\t\u0010+\u001A\u00020\u0004H\u00C6\u0003J\t\u0010,\u001A\u00020\u0004H\u00C6\u0003J\t\u0010-\u001A\u00020\tH\u00C6\u0003J\t\u0010.\u001A\u00020\u000BH\u00C6\u0003J\t\u0010/\u001A\u00020\rH\u00C6\u0003J\u0010\u00100\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0002\u0010$J\u0010\u00101\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0002\u0010$J\u0010\u00102\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0002\u0010$J\u0010\u00103\u001A\u0004\u0018\u00010\rH\u00C6\u0003\u00A2\u0006\u0002\u0010$J\u0084\u0001\u00104\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\r2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\rH\u00C6\u0001\u00A2\u0006\u0002\u00105J\u0013\u00106\u001A\u00020\r2\b\u00107\u001A\u0004\u0018\u000108H\u00D6\u0003J\t\u00109\u001A\u00020\u0015H\u00D6\u0001J\t\u0010:\u001A\u00020\u0004H\u00D6\u0001J%\u0010;\u001A\u00020<2\u0006\u0010=\u001A\u00020\u00002\u0006\u0010>\u001A\u00020?2\u0006\u0010@\u001A\u00020AH\u0001\u00A2\u0006\u0002\bBR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001AR\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001AR\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001AR\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\"R\u0015\u0010\u000E\u001A\u0004\u0018\u00010\r\u00A2\u0006\n\n\u0002\u0010%\u001A\u0004\b#\u0010$R\u0015\u0010\u000F\u001A\u0004\u0018\u00010\r\u00A2\u0006\n\n\u0002\u0010%\u001A\u0004\b&\u0010$R\u0015\u0010\u0010\u001A\u0004\u0018\u00010\r\u00A2\u0006\n\n\u0002\u0010%\u001A\u0004\b\'\u0010$R\u0015\u0010\u0011\u001A\u0004\u0018\u00010\r\u00A2\u0006\n\n\u0002\u0010%\u001A\u0004\b\u0011\u0010$\u00A8\u0006E"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeProfileInfoDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafeProfileInfoModel;", "profileId", "", "nickname", "introduction", "imageUrl", "type", "Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;", "status", "Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "isMine", "", "existsBlockedProfiles", "existsCreatedTables", "existsJoinedTables", "isRealName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getProfileId", "()Ljava/lang/String;", "getNickname", "getIntroduction", "getImageUrl", "getType", "()Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;", "getStatus", "()Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;", "()Z", "getExistsBlockedProfiles", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getExistsCreatedTables", "getExistsJoinedTables", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ProfileTypeDTO;Lnet/daum/android/cafe/v5/data/model/ProfileStatusDTO;ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/daum/android/cafe/v5/data/model/OcafeProfileInfoDTO;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeProfileInfoDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeProfileInfoDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeProfileInfoDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeProfileInfoDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeProfileInfoDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeProfileInfoDTO", ocafeProfileInfoDTO$$serializer0, 11);
            pluginGeneratedSerialDescriptor0.addElement("profileId", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("introduction", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            pluginGeneratedSerialDescriptor0.addElement("status", false);
            pluginGeneratedSerialDescriptor0.addElement("isMine", false);
            pluginGeneratedSerialDescriptor0.addElement("existsBlockedProfiles", true);
            pluginGeneratedSerialDescriptor0.addElement("existsCreatedTables", true);
            pluginGeneratedSerialDescriptor0.addElement("existsJoinedTables", true);
            pluginGeneratedSerialDescriptor0.addElement("isRealName", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(i.INSTANCE);
            b b1 = I8.a.getNullable(i.INSTANCE);
            b b2 = I8.a.getNullable(i.INSTANCE);
            b b3 = I8.a.getNullable(i.INSTANCE);
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, ProfileTypeDTO.Companion, ProfileStatusDTO.Companion, i.INSTANCE, b0, b1, b2, b3};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeProfileInfoDTO deserialize(j j0) {
            int v;
            String s7;
            String s6;
            ProfileTypeDTO profileTypeDTO1;
            Boolean boolean6;
            String s5;
            ProfileStatusDTO profileStatusDTO1;
            boolean z1;
            Boolean boolean5;
            Boolean boolean4;
            Boolean boolean3;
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
                boolean z = f0.decodeBooleanElement(r0, 6);
                Boolean boolean0 = (Boolean)f0.decodeNullableSerializableElement(r0, 7, i.INSTANCE, null);
                Boolean boolean1 = (Boolean)f0.decodeNullableSerializableElement(r0, 8, i.INSTANCE, null);
                Boolean boolean2 = (Boolean)f0.decodeNullableSerializableElement(r0, 9, i.INSTANCE, null);
                s4 = s;
                boolean3 = (Boolean)f0.decodeNullableSerializableElement(r0, 10, i.INSTANCE, null);
                boolean4 = boolean2;
                boolean5 = boolean0;
                z1 = z;
                profileStatusDTO1 = profileStatusDTO0;
                s5 = s3;
                boolean6 = boolean1;
                profileTypeDTO1 = profileTypeDTO0;
                s6 = s2;
                s7 = s1;
                v = 0x7FF;
            }
            else {
                boolean z2 = false;
                Boolean boolean7 = null;
                Boolean boolean8 = null;
                Boolean boolean9 = null;
                Boolean boolean10 = null;
                ProfileStatusDTO profileStatusDTO2 = null;
                String s8 = null;
                String s9 = null;
                String s10 = null;
                String s11 = null;
                ProfileTypeDTO profileTypeDTO2 = null;
                int v1 = 0;
                boolean z3 = true;
                while(z3) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z3 = false;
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
                            z2 = f0.decodeBooleanElement(r0, 6);
                            v1 |= 0x40;
                            break;
                        }
                        case 7: {
                            boolean10 = (Boolean)f0.decodeNullableSerializableElement(r0, 7, i.INSTANCE, boolean10);
                            v1 |= 0x80;
                            break;
                        }
                        case 8: {
                            boolean8 = (Boolean)f0.decodeNullableSerializableElement(r0, 8, i.INSTANCE, boolean8);
                            v1 |= 0x100;
                            break;
                        }
                        case 9: {
                            boolean9 = (Boolean)f0.decodeNullableSerializableElement(r0, 9, i.INSTANCE, boolean9);
                            v1 |= 0x200;
                            break;
                        }
                        case 10: {
                            boolean7 = (Boolean)f0.decodeNullableSerializableElement(r0, 10, i.INSTANCE, boolean7);
                            v1 |= 0x400;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z1 = z2;
                boolean3 = boolean7;
                boolean6 = boolean8;
                boolean4 = boolean9;
                boolean5 = boolean10;
                profileStatusDTO1 = profileStatusDTO2;
                profileTypeDTO1 = profileTypeDTO2;
                v = v1;
                s4 = s8;
                s7 = s9;
                s6 = s10;
                s5 = s11;
            }
            f0.endStructure(r0);
            return new OcafeProfileInfoDTO(v, s4, s7, s6, s5, profileTypeDTO1, profileStatusDTO1, z1, boolean5, boolean6, boolean4, boolean3, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OcafeProfileInfoDTO)object0));
        }

        public final void serialize(l l0, OcafeProfileInfoDTO ocafeProfileInfoDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeProfileInfoDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeProfileInfoDTO.write$Self$app_prodRelease(ocafeProfileInfoDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeProfileInfoDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeProfileInfoDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final Boolean existsBlockedProfiles;
    private final Boolean existsCreatedTables;
    private final Boolean existsJoinedTables;
    private final String imageUrl;
    private final String introduction;
    private final boolean isMine;
    private final Boolean isRealName;
    private final String nickname;
    private final String profileId;
    private final ProfileStatusDTO status;
    private final ProfileTypeDTO type;

    static {
        OcafeProfileInfoDTO.Companion = new Companion(null);
    }

    public OcafeProfileInfoDTO(int v, String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, D0 d00) {
        if(0x7F != (v & 0x7F)) {
            t0.throwMissingFieldException(v, 0x7F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.profileId = s;
        this.nickname = s1;
        this.introduction = s2;
        this.imageUrl = s3;
        this.type = profileTypeDTO0;
        this.status = profileStatusDTO0;
        this.isMine = z;
        this.existsBlockedProfiles = (v & 0x80) == 0 ? null : boolean0;
        this.existsCreatedTables = (v & 0x100) == 0 ? null : boolean1;
        this.existsJoinedTables = (v & 0x200) == 0 ? null : boolean2;
        if((v & 0x400) == 0) {
            this.isRealName = null;
            return;
        }
        this.isRealName = boolean3;
    }

    public OcafeProfileInfoDTO(String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3) {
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
        this.isMine = z;
        this.existsBlockedProfiles = boolean0;
        this.existsCreatedTables = boolean1;
        this.existsJoinedTables = boolean2;
        this.isRealName = boolean3;
    }

    public OcafeProfileInfoDTO(String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, int v, s s4) {
        this(s, s1, s2, s3, profileTypeDTO0, profileStatusDTO0, z, ((v & 0x80) == 0 ? boolean0 : null), ((v & 0x100) == 0 ? boolean1 : null), ((v & 0x200) == 0 ? boolean2 : null), ((v & 0x400) == 0 ? boolean3 : null));
    }

    public final String component1() {
        return this.profileId;
    }

    public final Boolean component10() {
        return this.existsJoinedTables;
    }

    public final Boolean component11() {
        return this.isRealName;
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
        return this.isMine;
    }

    public final Boolean component8() {
        return this.existsBlockedProfiles;
    }

    public final Boolean component9() {
        return this.existsCreatedTables;
    }

    public final OcafeProfileInfoDTO copy(String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3) {
        A.checkNotNullParameter(s, "profileId");
        A.checkNotNullParameter(s1, "nickname");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(s3, "imageUrl");
        A.checkNotNullParameter(profileTypeDTO0, "type");
        A.checkNotNullParameter(profileStatusDTO0, "status");
        return new OcafeProfileInfoDTO(s, s1, s2, s3, profileTypeDTO0, profileStatusDTO0, z, boolean0, boolean1, boolean2, boolean3);
    }

    public static OcafeProfileInfoDTO copy$default(OcafeProfileInfoDTO ocafeProfileInfoDTO0, String s, String s1, String s2, String s3, ProfileTypeDTO profileTypeDTO0, ProfileStatusDTO profileStatusDTO0, boolean z, Boolean boolean0, Boolean boolean1, Boolean boolean2, Boolean boolean3, int v, Object object0) {
        String s4 = (v & 1) == 0 ? s : ocafeProfileInfoDTO0.profileId;
        String s5 = (v & 2) == 0 ? s1 : ocafeProfileInfoDTO0.nickname;
        String s6 = (v & 4) == 0 ? s2 : ocafeProfileInfoDTO0.introduction;
        String s7 = (v & 8) == 0 ? s3 : ocafeProfileInfoDTO0.imageUrl;
        ProfileTypeDTO profileTypeDTO1 = (v & 16) == 0 ? profileTypeDTO0 : ocafeProfileInfoDTO0.type;
        ProfileStatusDTO profileStatusDTO1 = (v & 0x20) == 0 ? profileStatusDTO0 : ocafeProfileInfoDTO0.status;
        boolean z1 = (v & 0x40) == 0 ? z : ocafeProfileInfoDTO0.isMine;
        Boolean boolean4 = (v & 0x80) == 0 ? boolean0 : ocafeProfileInfoDTO0.existsBlockedProfiles;
        Boolean boolean5 = (v & 0x100) == 0 ? boolean1 : ocafeProfileInfoDTO0.existsCreatedTables;
        Boolean boolean6 = (v & 0x200) == 0 ? boolean2 : ocafeProfileInfoDTO0.existsJoinedTables;
        return (v & 0x400) == 0 ? ocafeProfileInfoDTO0.copy(s4, s5, s6, s7, profileTypeDTO1, profileStatusDTO1, z1, boolean4, boolean5, boolean6, boolean3) : ocafeProfileInfoDTO0.copy(s4, s5, s6, s7, profileTypeDTO1, profileStatusDTO1, z1, boolean4, boolean5, boolean6, ocafeProfileInfoDTO0.isRealName);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeProfileInfoDTO)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OcafeProfileInfoDTO)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeProfileInfoDTO)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.introduction, ((OcafeProfileInfoDTO)object0).introduction)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OcafeProfileInfoDTO)object0).imageUrl)) {
            return false;
        }
        if(this.type != ((OcafeProfileInfoDTO)object0).type) {
            return false;
        }
        if(this.status != ((OcafeProfileInfoDTO)object0).status) {
            return false;
        }
        if(this.isMine != ((OcafeProfileInfoDTO)object0).isMine) {
            return false;
        }
        if(!A.areEqual(this.existsBlockedProfiles, ((OcafeProfileInfoDTO)object0).existsBlockedProfiles)) {
            return false;
        }
        if(!A.areEqual(this.existsCreatedTables, ((OcafeProfileInfoDTO)object0).existsCreatedTables)) {
            return false;
        }
        return A.areEqual(this.existsJoinedTables, ((OcafeProfileInfoDTO)object0).existsJoinedTables) ? A.areEqual(this.isRealName, ((OcafeProfileInfoDTO)object0).isRealName) : false;
    }

    public final Boolean getExistsBlockedProfiles() {
        return this.existsBlockedProfiles;
    }

    public final Boolean getExistsCreatedTables() {
        return this.existsCreatedTables;
    }

    public final Boolean getExistsJoinedTables() {
        return this.existsJoinedTables;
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
        int v = j0.f((this.status.hashCode() + (this.type.hashCode() + j0.e(j0.e(j0.e(this.profileId.hashCode() * 0x1F, 0x1F, this.nickname), 0x1F, this.introduction), 0x1F, this.imageUrl)) * 0x1F) * 0x1F, 0x1F, this.isMine);
        int v1 = 0;
        int v2 = this.existsBlockedProfiles == null ? 0 : this.existsBlockedProfiles.hashCode();
        int v3 = this.existsCreatedTables == null ? 0 : this.existsCreatedTables.hashCode();
        int v4 = this.existsJoinedTables == null ? 0 : this.existsJoinedTables.hashCode();
        Boolean boolean0 = this.isRealName;
        if(boolean0 != null) {
            v1 = boolean0.hashCode();
        }
        return (((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    public final boolean isMine() {
        return this.isMine;
    }

    public final Boolean isRealName() {
        return this.isRealName;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OcafeProfileInfoModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.type.toModel();
        net.daum.android.cafe.v5.domain.base.a a1 = this.status.toModel();
        return new OcafeProfileInfoModel(this.profileId, this.nickname, this.introduction, this.imageUrl, ((ProfileTypeModel)a0), ((ProfileStatusModel)a1), this.isMine, this.existsBlockedProfiles, this.existsCreatedTables, this.existsJoinedTables, this.isRealName);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OcafeProfileInfoDTO(profileId=", this.profileId, ", nickname=", this.nickname, ", introduction=");
        z.z(stringBuilder0, this.introduction, ", imageUrl=", this.imageUrl, ", type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", isMine=");
        stringBuilder0.append(this.isMine);
        stringBuilder0.append(", existsBlockedProfiles=");
        stringBuilder0.append(this.existsBlockedProfiles);
        stringBuilder0.append(", existsCreatedTables=");
        stringBuilder0.append(this.existsCreatedTables);
        stringBuilder0.append(", existsJoinedTables=");
        stringBuilder0.append(this.existsJoinedTables);
        stringBuilder0.append(", isRealName=");
        stringBuilder0.append(this.isRealName);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(OcafeProfileInfoDTO ocafeProfileInfoDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, ocafeProfileInfoDTO0.profileId);
        h0.encodeStringElement(r0, 1, ocafeProfileInfoDTO0.nickname);
        h0.encodeStringElement(r0, 2, ocafeProfileInfoDTO0.introduction);
        h0.encodeStringElement(r0, 3, ocafeProfileInfoDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 4, ProfileTypeDTO.Companion, ocafeProfileInfoDTO0.type);
        h0.encodeSerializableElement(r0, 5, ProfileStatusDTO.Companion, ocafeProfileInfoDTO0.status);
        h0.encodeBooleanElement(r0, 6, ocafeProfileInfoDTO0.isMine);
        if(h0.shouldEncodeElementDefault(r0, 7) || ocafeProfileInfoDTO0.existsBlockedProfiles != null) {
            h0.encodeNullableSerializableElement(r0, 7, i.INSTANCE, ocafeProfileInfoDTO0.existsBlockedProfiles);
        }
        if(h0.shouldEncodeElementDefault(r0, 8) || ocafeProfileInfoDTO0.existsCreatedTables != null) {
            h0.encodeNullableSerializableElement(r0, 8, i.INSTANCE, ocafeProfileInfoDTO0.existsCreatedTables);
        }
        if(h0.shouldEncodeElementDefault(r0, 9) || ocafeProfileInfoDTO0.existsJoinedTables != null) {
            h0.encodeNullableSerializableElement(r0, 9, i.INSTANCE, ocafeProfileInfoDTO0.existsJoinedTables);
        }
        if(h0.shouldEncodeElementDefault(r0, 10) || ocafeProfileInfoDTO0.isRealName != null) {
            h0.encodeNullableSerializableElement(r0, 10, i.INSTANCE, ocafeProfileInfoDTO0.isRealName);
        }
    }
}

