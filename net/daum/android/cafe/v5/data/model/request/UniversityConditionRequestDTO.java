package net.daum.android.cafe.v5.data.model.request;

import J8.h;
import J8.j;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.model.request.UniversityConditionRequestModel;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \'2\u00020\u0001:\u0002\'(B\u001F\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tB7\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\t\u0010\u0015\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0007HÆ\u0003J\'\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001C\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J%\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u00002\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO;", "", "identifier", "", "educationalLevel", "Lnet/daum/android/cafe/v5/data/model/request/EducationalLevelRequestDTO;", "credentialCategory", "Lnet/daum/android/cafe/v5/data/model/request/CredentialCategoryRequestDTO;", "<init>", "(JLnet/daum/android/cafe/v5/data/model/request/EducationalLevelRequestDTO;Lnet/daum/android/cafe/v5/data/model/request/CredentialCategoryRequestDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLnet/daum/android/cafe/v5/data/model/request/EducationalLevelRequestDTO;Lnet/daum/android/cafe/v5/data/model/request/CredentialCategoryRequestDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdentifier", "()J", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/data/model/request/EducationalLevelRequestDTO;", "getCredentialCategory", "()Lnet/daum/android/cafe/v5/data/model/request/CredentialCategoryRequestDTO;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class UniversityConditionRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer universityConditionRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = universityConditionRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.UniversityConditionRequestDTO", universityConditionRequestDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("identifier", false);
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
            l[] arr_l = UniversityConditionRequestDTO.$childSerializers;
            return new b[]{d0.INSTANCE, arr_l[1].getValue(), arr_l[2].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final UniversityConditionRequestDTO deserialize(j j0) {
            long v2;
            int v1;
            EducationalLevelRequestDTO educationalLevelRequestDTO2;
            CredentialCategoryRequestDTO credentialCategoryRequestDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = UniversityConditionRequestDTO.$childSerializers;
            EducationalLevelRequestDTO educationalLevelRequestDTO0 = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                EducationalLevelRequestDTO educationalLevelRequestDTO1 = (EducationalLevelRequestDTO)f0.decodeSerializableElement(r0, 1, ((a)arr_l[1].getValue()), null);
                credentialCategoryRequestDTO0 = (CredentialCategoryRequestDTO)f0.decodeSerializableElement(r0, 2, ((a)arr_l[2].getValue()), null);
                educationalLevelRequestDTO2 = educationalLevelRequestDTO1;
                v1 = 7;
                v2 = v;
            }
            else {
                int v3 = 0;
                long v4 = 0L;
                CredentialCategoryRequestDTO credentialCategoryRequestDTO1 = null;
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
                            educationalLevelRequestDTO0 = (EducationalLevelRequestDTO)f0.decodeSerializableElement(r0, 1, ((a)arr_l[1].getValue()), educationalLevelRequestDTO0);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            credentialCategoryRequestDTO1 = (CredentialCategoryRequestDTO)f0.decodeSerializableElement(r0, 2, ((a)arr_l[2].getValue()), credentialCategoryRequestDTO1);
                            v3 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                educationalLevelRequestDTO2 = educationalLevelRequestDTO0;
                credentialCategoryRequestDTO0 = credentialCategoryRequestDTO1;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new UniversityConditionRequestDTO(v1, v2, educationalLevelRequestDTO2, credentialCategoryRequestDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((UniversityConditionRequestDTO)object0));
        }

        public final void serialize(J8.l l0, UniversityConditionRequestDTO universityConditionRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(universityConditionRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            UniversityConditionRequestDTO.write$Self$app_prodRelease(universityConditionRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/UniversityConditionRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(net.daum.android.cafe.v5.domain.base.b b0) {
            return this.from(((UniversityConditionRequestModel)b0));
        }

        public UniversityConditionRequestDTO from(UniversityConditionRequestModel universityConditionRequestModel0) {
            A.checkNotNullParameter(universityConditionRequestModel0, "requestModel");
            return new UniversityConditionRequestDTO(universityConditionRequestModel0.getIdentifier(), EducationalLevelRequestDTO.Companion.from(universityConditionRequestModel0.getEducationalLevel()), CredentialCategoryRequestDTO.Companion.from(universityConditionRequestModel0.getCredentialCategory()));
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final CredentialCategoryRequestDTO credentialCategory;
    private final EducationalLevelRequestDTO educationalLevel;
    private final long identifier;

    static {
        UniversityConditionRequestDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.request.a a0 = new net.daum.android.cafe.v5.data.model.request.a(10);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.request.a a1 = new net.daum.android.cafe.v5.data.model.request.a(11);
        UniversityConditionRequestDTO.$childSerializers = new l[]{null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, a1)};
    }

    public UniversityConditionRequestDTO(int v, long v1, EducationalLevelRequestDTO educationalLevelRequestDTO0, CredentialCategoryRequestDTO credentialCategoryRequestDTO0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.identifier = v1;
        this.educationalLevel = educationalLevelRequestDTO0;
        this.credentialCategory = credentialCategoryRequestDTO0;
    }

    public UniversityConditionRequestDTO(long v, EducationalLevelRequestDTO educationalLevelRequestDTO0, CredentialCategoryRequestDTO credentialCategoryRequestDTO0) {
        A.checkNotNullParameter(educationalLevelRequestDTO0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryRequestDTO0, "credentialCategory");
        super();
        this.identifier = v;
        this.educationalLevel = educationalLevelRequestDTO0;
        this.credentialCategory = credentialCategoryRequestDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return EducationalLevelRequestDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return CredentialCategoryRequestDTO.Companion.serializer();
    }

    public final long component1() {
        return this.identifier;
    }

    public final EducationalLevelRequestDTO component2() {
        return this.educationalLevel;
    }

    public final CredentialCategoryRequestDTO component3() {
        return this.credentialCategory;
    }

    public final UniversityConditionRequestDTO copy(long v, EducationalLevelRequestDTO educationalLevelRequestDTO0, CredentialCategoryRequestDTO credentialCategoryRequestDTO0) {
        A.checkNotNullParameter(educationalLevelRequestDTO0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryRequestDTO0, "credentialCategory");
        return new UniversityConditionRequestDTO(v, educationalLevelRequestDTO0, credentialCategoryRequestDTO0);
    }

    public static UniversityConditionRequestDTO copy$default(UniversityConditionRequestDTO universityConditionRequestDTO0, long v, EducationalLevelRequestDTO educationalLevelRequestDTO0, CredentialCategoryRequestDTO credentialCategoryRequestDTO0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = universityConditionRequestDTO0.identifier;
        }
        if((v1 & 2) != 0) {
            educationalLevelRequestDTO0 = universityConditionRequestDTO0.educationalLevel;
        }
        if((v1 & 4) != 0) {
            credentialCategoryRequestDTO0 = universityConditionRequestDTO0.credentialCategory;
        }
        return universityConditionRequestDTO0.copy(v, educationalLevelRequestDTO0, credentialCategoryRequestDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UniversityConditionRequestDTO)) {
            return false;
        }
        if(this.identifier != ((UniversityConditionRequestDTO)object0).identifier) {
            return false;
        }
        return this.educationalLevel == ((UniversityConditionRequestDTO)object0).educationalLevel ? this.credentialCategory == ((UniversityConditionRequestDTO)object0).credentialCategory : false;
    }

    public final CredentialCategoryRequestDTO getCredentialCategory() {
        return this.credentialCategory;
    }

    public final EducationalLevelRequestDTO getEducationalLevel() {
        return this.educationalLevel;
    }

    public final long getIdentifier() {
        return this.identifier;
    }

    @Override
    public int hashCode() {
        return this.credentialCategory.hashCode() + (this.educationalLevel.hashCode() + Long.hashCode(this.identifier) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "UniversityConditionRequestDTO(identifier=" + this.identifier + ", educationalLevel=" + this.educationalLevel + ", credentialCategory=" + this.credentialCategory + ")";
    }

    public static final void write$Self$app_prodRelease(UniversityConditionRequestDTO universityConditionRequestDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, universityConditionRequestDTO0.identifier);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)UniversityConditionRequestDTO.$childSerializers[1].getValue()), universityConditionRequestDTO0.educationalLevel);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)UniversityConditionRequestDTO.$childSerializers[2].getValue()), universityConditionRequestDTO0.credentialCategory);
    }
}

