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
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.UserTableSettingsModel;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002,-B=\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001A\u00020\u0004\u00A2\u0006\u0004\b\n\u0010\u000BBG\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001A\u00020\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0017\u001A\u00020\u0002H\u0016J\t\u0010\u0018\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u0019\u001A\u00020\u0004H\u00C6\u0003J\u0010\u0010\u001A\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0013J\u000B\u0010\u001B\u001A\u0004\u0018\u00010\bH\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003JD\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001A\u00020\u0004H\u00C6\u0001\u00A2\u0006\u0002\u0010\u001EJ\u0013\u0010\u001F\u001A\u00020\u00042\b\u0010 \u001A\u0004\u0018\u00010!H\u00D6\u0003J\t\u0010\"\u001A\u00020\rH\u00D6\u0001J\t\u0010#\u001A\u00020\bH\u00D6\u0001J%\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\u00002\u0006\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020*H\u0001\u00A2\u0006\u0002\b+R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0003\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\n\n\u0002\u0010\u0014\u001A\u0004\b\u0006\u0010\u0013R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\t\u0010\u0011\u00A8\u0006."}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/UserTableSettingsModel;", "isFavorite", "", "newPostAlimOn", "isCreator", "joinedProfileId", "", "isSuspended", "<init>", "(ZZLjava/lang/Boolean;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZZLjava/lang/Boolean;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "()Z", "getNewPostAlimOn", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJoinedProfileId", "()Ljava/lang/String;", "toModel", "component1", "component2", "component3", "component4", "component5", "copy", "(ZZLjava/lang/Boolean;Ljava/lang/String;Z)Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class UserTableSettingsDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/UserTableSettingsDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer userTableSettingsDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = userTableSettingsDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.UserTableSettingsDTO", userTableSettingsDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("isFavorite", true);
            pluginGeneratedSerialDescriptor0.addElement("newPostAlimOn", true);
            pluginGeneratedSerialDescriptor0.addElement("isCreator", true);
            pluginGeneratedSerialDescriptor0.addElement("joinedProfileId", true);
            pluginGeneratedSerialDescriptor0.addElement("isSuspended", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(i.INSTANCE);
            b b1 = I8.a.getNullable(I0.INSTANCE);
            return new b[]{i.INSTANCE, i.INSTANCE, b0, b1, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final UserTableSettingsDTO deserialize(j j0) {
            int v;
            boolean z4;
            Boolean boolean1;
            boolean z3;
            String s;
            boolean z2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                boolean z = f0.decodeBooleanElement(r0, 0);
                boolean z1 = f0.decodeBooleanElement(r0, 1);
                Boolean boolean0 = (Boolean)f0.decodeNullableSerializableElement(r0, 2, i.INSTANCE, null);
                z2 = z;
                s = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, null);
                z3 = f0.decodeBooleanElement(r0, 4);
                boolean1 = boolean0;
                z4 = z1;
                v = 0x1F;
            }
            else {
                boolean z5 = false;
                boolean z6 = false;
                int v1 = 0;
                Boolean boolean2 = null;
                String s1 = null;
                boolean z7 = false;
                boolean z8 = true;
                while(z8) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z8 = false;
                            break;
                        }
                        case 0: {
                            z5 = f0.decodeBooleanElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            z6 = f0.decodeBooleanElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            boolean2 = (Boolean)f0.decodeNullableSerializableElement(r0, 2, i.INSTANCE, boolean2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            s1 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, s1);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            z7 = f0.decodeBooleanElement(r0, 4);
                            v1 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z2 = z5;
                z3 = z7;
                z4 = z6;
                v = v1;
                boolean1 = boolean2;
                s = s1;
            }
            f0.endStructure(r0);
            return new UserTableSettingsDTO(v, z2, z4, boolean1, s, z3, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((UserTableSettingsDTO)object0));
        }

        public final void serialize(l l0, UserTableSettingsDTO userTableSettingsDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(userTableSettingsDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            UserTableSettingsDTO.write$Self$app_prodRelease(userTableSettingsDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/UserTableSettingsDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final Boolean isCreator;
    private final boolean isFavorite;
    private final boolean isSuspended;
    private final String joinedProfileId;
    private final boolean newPostAlimOn;

    static {
        UserTableSettingsDTO.Companion = new Companion(null);
    }

    public UserTableSettingsDTO() {
        this(false, false, null, null, false, 0x1F, null);
    }

    public UserTableSettingsDTO(int v, boolean z, boolean z1, Boolean boolean0, String s, boolean z2, D0 d00) {
        super();
        this.isFavorite = (v & 1) == 0 ? false : z;
        this.newPostAlimOn = (v & 2) == 0 ? false : z1;
        this.isCreator = (v & 4) == 0 ? null : boolean0;
        this.joinedProfileId = (v & 8) == 0 ? null : s;
        if((v & 16) == 0) {
            this.isSuspended = false;
            return;
        }
        this.isSuspended = z2;
    }

    public UserTableSettingsDTO(boolean z, boolean z1, Boolean boolean0, String s, boolean z2) {
        super();
        this.isFavorite = z;
        this.newPostAlimOn = z1;
        this.isCreator = boolean0;
        this.joinedProfileId = s;
        this.isSuspended = z2;
    }

    public UserTableSettingsDTO(boolean z, boolean z1, Boolean boolean0, String s, boolean z2, int v, s s1) {
        this(((v & 1) == 0 ? z : false), ((v & 2) == 0 ? z1 : false), ((v & 4) == 0 ? boolean0 : null), ((v & 8) == 0 ? s : null), ((v & 16) == 0 ? z2 : false));
    }

    public final boolean component1() {
        return this.isFavorite;
    }

    public final boolean component2() {
        return this.newPostAlimOn;
    }

    public final Boolean component3() {
        return this.isCreator;
    }

    public final String component4() {
        return this.joinedProfileId;
    }

    public final boolean component5() {
        return this.isSuspended;
    }

    public final UserTableSettingsDTO copy(boolean z, boolean z1, Boolean boolean0, String s, boolean z2) {
        return new UserTableSettingsDTO(z, z1, boolean0, s, z2);
    }

    public static UserTableSettingsDTO copy$default(UserTableSettingsDTO userTableSettingsDTO0, boolean z, boolean z1, Boolean boolean0, String s, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            z = userTableSettingsDTO0.isFavorite;
        }
        if((v & 2) != 0) {
            z1 = userTableSettingsDTO0.newPostAlimOn;
        }
        if((v & 4) != 0) {
            boolean0 = userTableSettingsDTO0.isCreator;
        }
        if((v & 8) != 0) {
            s = userTableSettingsDTO0.joinedProfileId;
        }
        if((v & 16) != 0) {
            z2 = userTableSettingsDTO0.isSuspended;
        }
        return userTableSettingsDTO0.copy(z, z1, boolean0, s, z2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserTableSettingsDTO)) {
            return false;
        }
        if(this.isFavorite != ((UserTableSettingsDTO)object0).isFavorite) {
            return false;
        }
        if(this.newPostAlimOn != ((UserTableSettingsDTO)object0).newPostAlimOn) {
            return false;
        }
        if(!A.areEqual(this.isCreator, ((UserTableSettingsDTO)object0).isCreator)) {
            return false;
        }
        return A.areEqual(this.joinedProfileId, ((UserTableSettingsDTO)object0).joinedProfileId) ? this.isSuspended == ((UserTableSettingsDTO)object0).isSuspended : false;
    }

    public final String getJoinedProfileId() {
        return this.joinedProfileId;
    }

    public final boolean getNewPostAlimOn() {
        return this.newPostAlimOn;
    }

    @Override
    public int hashCode() {
        int v = j0.f(Boolean.hashCode(this.isFavorite) * 0x1F, 0x1F, this.newPostAlimOn);
        int v1 = 0;
        int v2 = this.isCreator == null ? 0 : this.isCreator.hashCode();
        String s = this.joinedProfileId;
        if(s != null) {
            v1 = s.hashCode();
        }
        return Boolean.hashCode(this.isSuspended) + ((v + v2) * 0x1F + v1) * 0x1F;
    }

    public final Boolean isCreator() {
        return this.isCreator;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isSuspended() {
        return this.isSuspended;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public UserTableSettingsModel toModel() {
        return new UserTableSettingsModel(this.isFavorite, this.newPostAlimOn, this.isCreator, this.joinedProfileId, this.isSuspended);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("UserTableSettingsDTO(isFavorite=");
        stringBuilder0.append(this.isFavorite);
        stringBuilder0.append(", newPostAlimOn=");
        stringBuilder0.append(this.newPostAlimOn);
        stringBuilder0.append(", isCreator=");
        stringBuilder0.append(this.isCreator);
        stringBuilder0.append(", joinedProfileId=");
        stringBuilder0.append(this.joinedProfileId);
        stringBuilder0.append(", isSuspended=");
        return z.l(stringBuilder0, this.isSuspended, ")");
    }

    public static final void write$Self$app_prodRelease(UserTableSettingsDTO userTableSettingsDTO0, h h0, r r0) {
        if(h0.shouldEncodeElementDefault(r0, 0) || userTableSettingsDTO0.isFavorite) {
            h0.encodeBooleanElement(r0, 0, userTableSettingsDTO0.isFavorite);
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || userTableSettingsDTO0.newPostAlimOn) {
            h0.encodeBooleanElement(r0, 1, userTableSettingsDTO0.newPostAlimOn);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || userTableSettingsDTO0.isCreator != null) {
            h0.encodeNullableSerializableElement(r0, 2, i.INSTANCE, userTableSettingsDTO0.isCreator);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || userTableSettingsDTO0.joinedProfileId != null) {
            h0.encodeNullableSerializableElement(r0, 3, I0.INSTANCE, userTableSettingsDTO0.joinedProfileId);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || userTableSettingsDTO0.isSuspended) {
            h0.encodeBooleanElement(r0, 4, userTableSettingsDTO0.isSuspended);
        }
    }
}

