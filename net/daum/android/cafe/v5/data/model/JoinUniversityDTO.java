package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.CredentialCategoryConditionTypeModel;
import net.daum.android.cafe.v5.domain.model.EducationalLevelModel;
import net.daum.android.cafe.v5.domain.model.JoinUniversityModel;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002./B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n¢\u0006\u0004\b\u000B\u0010\fBA\b\u0010\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000B\u0010\u0011J\b\u0010\u001A\u001A\u00020\u0002H\u0016J\t\u0010\u001B\u001A\u00020\u0004HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0006HÆ\u0003J\t\u0010\u001D\u001A\u00020\bHÆ\u0003J\t\u0010\u001E\u001A\u00020\nHÆ\u0003J1\u0010\u001F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\nHÆ\u0001J\u0013\u0010 \u001A\u00020!2\b\u0010\"\u001A\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001A\u00020\u000EHÖ\u0001J\t\u0010%\u001A\u00020\u0006HÖ\u0001J%\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020\u00002\u0006\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020,H\u0001¢\u0006\u0002\b-R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019¨\u00060"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/JoinUniversityModel;", "identifier", "", "universityName", "", "educationalLevel", "Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "credentialCategory", "Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdentifier", "()J", "getUniversityName", "()Ljava/lang/String;", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "getCredentialCategory", "()Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;", "toModel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class JoinUniversityDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/JoinUniversityDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer joinUniversityDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = joinUniversityDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.JoinUniversityDTO", joinUniversityDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("identifier", false);
            pluginGeneratedSerialDescriptor0.addElement("universityName", false);
            pluginGeneratedSerialDescriptor0.addElement("educationalLevel", false);
            pluginGeneratedSerialDescriptor0.addElement("credentialCategory", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = JoinUniversityDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, arr_l[2].getValue(), arr_l[3].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final JoinUniversityDTO deserialize(j j0) {
            long v2;
            EducationalLevelDTO educationalLevelDTO1;
            int v1;
            String s2;
            CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = JoinUniversityDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                EducationalLevelDTO educationalLevelDTO0 = (EducationalLevelDTO)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                credentialCategoryConditionTypeDTO0 = (CredentialCategoryConditionTypeDTO)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), null);
                s2 = s1;
                v1 = 15;
                educationalLevelDTO1 = educationalLevelDTO0;
                v2 = v;
            }
            else {
                int v3 = 0;
                long v4 = 0L;
                EducationalLevelDTO educationalLevelDTO2 = null;
                CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO1 = null;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v4 = f0.decodeLongElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            educationalLevelDTO2 = (EducationalLevelDTO)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), educationalLevelDTO2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            credentialCategoryConditionTypeDTO1 = (CredentialCategoryConditionTypeDTO)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), credentialCategoryConditionTypeDTO1);
                            v3 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                s2 = s;
                educationalLevelDTO1 = educationalLevelDTO2;
                credentialCategoryConditionTypeDTO0 = credentialCategoryConditionTypeDTO1;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new JoinUniversityDTO(v1, v2, s2, educationalLevelDTO1, credentialCategoryConditionTypeDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((JoinUniversityDTO)object0));
        }

        public final void serialize(J8.l l0, JoinUniversityDTO joinUniversityDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(joinUniversityDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            JoinUniversityDTO.write$Self$app_prodRelease(joinUniversityDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final CredentialCategoryConditionTypeDTO credentialCategory;
    private final EducationalLevelDTO educationalLevel;
    private final long identifier;
    private final String universityName;

    static {
        JoinUniversityDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(0);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.a a1 = new net.daum.android.cafe.v5.data.model.a(1);
        JoinUniversityDTO.$childSerializers = new l[]{null, null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, a1)};
    }

    public JoinUniversityDTO(int v, long v1, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.identifier = v1;
        this.universityName = s;
        this.educationalLevel = educationalLevelDTO0;
        this.credentialCategory = credentialCategoryConditionTypeDTO0;
    }

    public JoinUniversityDTO(long v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevelDTO0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryConditionTypeDTO0, "credentialCategory");
        super();
        this.identifier = v;
        this.universityName = s;
        this.educationalLevel = educationalLevelDTO0;
        this.credentialCategory = credentialCategoryConditionTypeDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return EducationalLevelDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.CredentialCategoryConditionTypeDTO", CredentialCategoryConditionTypeDTO.values());
    }

    public final long component1() {
        return this.identifier;
    }

    public final String component2() {
        return this.universityName;
    }

    public final EducationalLevelDTO component3() {
        return this.educationalLevel;
    }

    public final CredentialCategoryConditionTypeDTO component4() {
        return this.credentialCategory;
    }

    public final JoinUniversityDTO copy(long v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevelDTO0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryConditionTypeDTO0, "credentialCategory");
        return new JoinUniversityDTO(v, s, educationalLevelDTO0, credentialCategoryConditionTypeDTO0);
    }

    public static JoinUniversityDTO copy$default(JoinUniversityDTO joinUniversityDTO0, long v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = joinUniversityDTO0.identifier;
        }
        if((v1 & 2) != 0) {
            s = joinUniversityDTO0.universityName;
        }
        if((v1 & 4) != 0) {
            educationalLevelDTO0 = joinUniversityDTO0.educationalLevel;
        }
        if((v1 & 8) != 0) {
            credentialCategoryConditionTypeDTO0 = joinUniversityDTO0.credentialCategory;
        }
        return joinUniversityDTO0.copy(v, s, educationalLevelDTO0, credentialCategoryConditionTypeDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinUniversityDTO)) {
            return false;
        }
        if(this.identifier != ((JoinUniversityDTO)object0).identifier) {
            return false;
        }
        if(!A.areEqual(this.universityName, ((JoinUniversityDTO)object0).universityName)) {
            return false;
        }
        return this.educationalLevel == ((JoinUniversityDTO)object0).educationalLevel ? this.credentialCategory == ((JoinUniversityDTO)object0).credentialCategory : false;
    }

    public final CredentialCategoryConditionTypeDTO getCredentialCategory() {
        return this.credentialCategory;
    }

    public final EducationalLevelDTO getEducationalLevel() {
        return this.educationalLevel;
    }

    public final long getIdentifier() {
        return this.identifier;
    }

    public final String getUniversityName() {
        return this.universityName;
    }

    @Override
    public int hashCode() {
        return this.credentialCategory.hashCode() + (this.educationalLevel.hashCode() + j0.e(Long.hashCode(this.identifier) * 0x1F, 0x1F, this.universityName)) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public JoinUniversityModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.educationalLevel.toModel();
        net.daum.android.cafe.v5.domain.base.a a1 = this.credentialCategory.toModel();
        return new JoinUniversityModel(this.identifier, this.universityName, ((EducationalLevelModel)a0), ((CredentialCategoryConditionTypeModel)a1));
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("JoinUniversityDTO(identifier=", this.identifier, ", universityName=", this.universityName);
        stringBuilder0.append(", educationalLevel=");
        stringBuilder0.append(this.educationalLevel);
        stringBuilder0.append(", credentialCategory=");
        stringBuilder0.append(this.credentialCategory);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(JoinUniversityDTO joinUniversityDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, joinUniversityDTO0.identifier);
        h0.encodeStringElement(r0, 1, joinUniversityDTO0.universityName);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)JoinUniversityDTO.$childSerializers[2].getValue()), joinUniversityDTO0.educationalLevel);
        h0.encodeSerializableElement(r0, 3, ((kotlinx.serialization.h)JoinUniversityDTO.$childSerializers[3].getValue()), joinUniversityDTO0.credentialCategory);
    }
}

