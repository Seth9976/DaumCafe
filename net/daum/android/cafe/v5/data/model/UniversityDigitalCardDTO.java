package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.o;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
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
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.CredentialCategoryTypeModel;
import net.daum.android.cafe.v5.domain.model.EducationalLevelModel;
import net.daum.android.cafe.v5.domain.model.UniversityDigitalCardModel;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001A\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002<=BG\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\f\u0012\u0006\u0010\u000E\u001A\u00020\u0006\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012Bg\b\u0010\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\u0004\b\u0011\u0010\u0017J\b\u0010%\u001A\u00020\u0002H\u0016J\t\u0010&\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\'\u001A\u00020\u0006H\u00C6\u0003J\t\u0010(\u001A\u00020\bH\u00C6\u0003J\t\u0010)\u001A\u00020\nH\u00C6\u0003J\t\u0010*\u001A\u00020\fH\u00C6\u0003J\t\u0010+\u001A\u00020\fH\u00C6\u0003J\t\u0010,\u001A\u00020\u0006H\u00C6\u0003J\t\u0010-\u001A\u00020\u0010H\u00C6\u0003JY\u0010.\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\f2\b\b\u0002\u0010\u000E\u001A\u00020\u00062\b\b\u0002\u0010\u000F\u001A\u00020\u0010H\u00C6\u0001J\u0013\u0010/\u001A\u00020\u00102\b\u00100\u001A\u0004\u0018\u000101H\u00D6\u0003J\t\u00102\u001A\u00020\u0014H\u00D6\u0001J\t\u00103\u001A\u00020\u0006H\u00D6\u0001J%\u00104\u001A\u0002052\u0006\u00106\u001A\u00020\u00002\u0006\u00107\u001A\u0002082\u0006\u00109\u001A\u00020:H\u0001\u00A2\u0006\u0002\b;R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\r\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010!R\u0011\u0010\u000E\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001BR\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010$\u00A8\u0006>"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UniversityDigitalCardDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/UniversityDigitalCardModel;", "identifier", "", "universityName", "", "educationalLevel", "Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "credentialCategoryType", "Lnet/daum/android/cafe/v5/data/model/CredentialCategoryTypeDTO;", "validFrom", "Ljava/time/OffsetDateTime;", "validUntil", "logoImageUrl", "isValid", "", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;Lnet/daum/android/cafe/v5/data/model/CredentialCategoryTypeDTO;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/lang/String;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;Lnet/daum/android/cafe/v5/data/model/CredentialCategoryTypeDTO;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdentifier", "()J", "getUniversityName", "()Ljava/lang/String;", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "getCredentialCategoryType", "()Lnet/daum/android/cafe/v5/data/model/CredentialCategoryTypeDTO;", "getValidFrom", "()Ljava/time/OffsetDateTime;", "getValidUntil", "getLogoImageUrl", "()Z", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class UniversityDigitalCardDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/UniversityDigitalCardDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/UniversityDigitalCardDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer universityDigitalCardDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = universityDigitalCardDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.UniversityDigitalCardDTO", universityDigitalCardDTO$$serializer0, 8);
            pluginGeneratedSerialDescriptor0.addElement("identifier", false);
            pluginGeneratedSerialDescriptor0.addElement("universityName", false);
            pluginGeneratedSerialDescriptor0.addElement("educationalLevel", false);
            pluginGeneratedSerialDescriptor0.addElement("credentialCategoryType", false);
            pluginGeneratedSerialDescriptor0.addElement("validFrom", false);
            pluginGeneratedSerialDescriptor0.addElement("validUntil", false);
            pluginGeneratedSerialDescriptor0.addElement("logoImageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("isValid", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = UniversityDigitalCardDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, arr_l[2].getValue(), arr_l[3].getValue(), arr_l[4].getValue(), arr_l[5].getValue(), I0.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final UniversityDigitalCardDTO deserialize(j j0) {
            long v2;
            EducationalLevelDTO educationalLevelDTO1;
            OffsetDateTime offsetDateTime3;
            CredentialCategoryTypeDTO credentialCategoryTypeDTO1;
            int v1;
            String s3;
            boolean z;
            String s2;
            OffsetDateTime offsetDateTime2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = UniversityDigitalCardDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                EducationalLevelDTO educationalLevelDTO0 = (EducationalLevelDTO)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                CredentialCategoryTypeDTO credentialCategoryTypeDTO0 = (CredentialCategoryTypeDTO)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), null);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), null);
                OffsetDateTime offsetDateTime1 = (OffsetDateTime)f0.decodeSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), null);
                String s1 = f0.decodeStringElement(r0, 6);
                offsetDateTime2 = offsetDateTime1;
                s2 = s;
                z = f0.decodeBooleanElement(r0, 7);
                s3 = s1;
                v1 = 0xFF;
                credentialCategoryTypeDTO1 = credentialCategoryTypeDTO0;
                offsetDateTime3 = offsetDateTime0;
                educationalLevelDTO1 = educationalLevelDTO0;
                v2 = v;
            }
            else {
                boolean z1 = false;
                OffsetDateTime offsetDateTime4 = null;
                CredentialCategoryTypeDTO credentialCategoryTypeDTO2 = null;
                String s4 = null;
                long v3 = 0L;
                String s5 = null;
                EducationalLevelDTO educationalLevelDTO2 = null;
                OffsetDateTime offsetDateTime5 = null;
                int v4 = 0;
                boolean z2 = true;
                while(z2) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            v3 = f0.decodeLongElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            s5 = f0.decodeStringElement(r0, 1);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            educationalLevelDTO2 = (EducationalLevelDTO)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), educationalLevelDTO2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            credentialCategoryTypeDTO2 = (CredentialCategoryTypeDTO)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), credentialCategoryTypeDTO2);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            offsetDateTime5 = (OffsetDateTime)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), offsetDateTime5);
                            v4 |= 16;
                            break;
                        }
                        case 5: {
                            offsetDateTime4 = (OffsetDateTime)f0.decodeSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), offsetDateTime4);
                            v4 |= 0x20;
                            break;
                        }
                        case 6: {
                            s4 = f0.decodeStringElement(r0, 6);
                            v4 |= 0x40;
                            break;
                        }
                        case 7: {
                            z1 = f0.decodeBooleanElement(r0, 7);
                            v4 |= 0x80;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                z = z1;
                offsetDateTime2 = offsetDateTime4;
                offsetDateTime3 = offsetDateTime5;
                v1 = v4;
                s2 = s5;
                educationalLevelDTO1 = educationalLevelDTO2;
                credentialCategoryTypeDTO1 = credentialCategoryTypeDTO2;
                s3 = s4;
                v2 = v3;
            }
            f0.endStructure(r0);
            return new UniversityDigitalCardDTO(v1, v2, s2, educationalLevelDTO1, credentialCategoryTypeDTO1, offsetDateTime3, offsetDateTime2, s3, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((UniversityDigitalCardDTO)object0));
        }

        public final void serialize(J8.l l0, UniversityDigitalCardDTO universityDigitalCardDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(universityDigitalCardDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            UniversityDigitalCardDTO.write$Self$app_prodRelease(universityDigitalCardDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UniversityDigitalCardDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/UniversityDigitalCardDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final CredentialCategoryTypeDTO credentialCategoryType;
    private final EducationalLevelDTO educationalLevel;
    private final long identifier;
    private final boolean isValid;
    private final String logoImageUrl;
    private final String universityName;
    private final OffsetDateTime validFrom;
    private final OffsetDateTime validUntil;

    static {
        UniversityDigitalCardDTO.Companion = new Companion(null);
        UniversityDigitalCardDTO.$stable = 8;
        d d0 = new d(4);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, d0);
        d d1 = new d(5);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, d1);
        d d2 = new d(6);
        l l2 = n.lazy(LazyThreadSafetyMode.PUBLICATION, d2);
        d d3 = new d(7);
        UniversityDigitalCardDTO.$childSerializers = new l[]{null, null, l0, l1, l2, n.lazy(LazyThreadSafetyMode.PUBLICATION, d3), null, null};
    }

    public UniversityDigitalCardDTO(int v, long v1, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryTypeDTO credentialCategoryTypeDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z, D0 d00) {
        if(0xFF != (v & 0xFF)) {
            t0.throwMissingFieldException(v, 0xFF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.identifier = v1;
        this.universityName = s;
        this.educationalLevel = educationalLevelDTO0;
        this.credentialCategoryType = credentialCategoryTypeDTO0;
        this.validFrom = offsetDateTime0;
        this.validUntil = offsetDateTime1;
        this.logoImageUrl = s1;
        this.isValid = z;
    }

    public UniversityDigitalCardDTO(long v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryTypeDTO credentialCategoryTypeDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevelDTO0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryTypeDTO0, "credentialCategoryType");
        A.checkNotNullParameter(offsetDateTime0, "validFrom");
        A.checkNotNullParameter(offsetDateTime1, "validUntil");
        A.checkNotNullParameter(s1, "logoImageUrl");
        super();
        this.identifier = v;
        this.universityName = s;
        this.educationalLevel = educationalLevelDTO0;
        this.credentialCategoryType = credentialCategoryTypeDTO0;
        this.validFrom = offsetDateTime0;
        this.validUntil = offsetDateTime1;
        this.logoImageUrl = s1;
        this.isValid = z;
    }

    private static final b _childSerializers$_anonymous_() {
        return EducationalLevelDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return CredentialCategoryTypeDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$1() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$2() {
        return new o();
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

    public final CredentialCategoryTypeDTO component4() {
        return this.credentialCategoryType;
    }

    public final OffsetDateTime component5() {
        return this.validFrom;
    }

    public final OffsetDateTime component6() {
        return this.validUntil;
    }

    public final String component7() {
        return this.logoImageUrl;
    }

    public final boolean component8() {
        return this.isValid;
    }

    public final UniversityDigitalCardDTO copy(long v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryTypeDTO credentialCategoryTypeDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z) {
        A.checkNotNullParameter(s, "universityName");
        A.checkNotNullParameter(educationalLevelDTO0, "educationalLevel");
        A.checkNotNullParameter(credentialCategoryTypeDTO0, "credentialCategoryType");
        A.checkNotNullParameter(offsetDateTime0, "validFrom");
        A.checkNotNullParameter(offsetDateTime1, "validUntil");
        A.checkNotNullParameter(s1, "logoImageUrl");
        return new UniversityDigitalCardDTO(v, s, educationalLevelDTO0, credentialCategoryTypeDTO0, offsetDateTime0, offsetDateTime1, s1, z);
    }

    public static UniversityDigitalCardDTO copy$default(UniversityDigitalCardDTO universityDigitalCardDTO0, long v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryTypeDTO credentialCategoryTypeDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, String s1, boolean z, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : universityDigitalCardDTO0.identifier;
        String s2 = (v1 & 2) == 0 ? s : universityDigitalCardDTO0.universityName;
        EducationalLevelDTO educationalLevelDTO1 = (v1 & 4) == 0 ? educationalLevelDTO0 : universityDigitalCardDTO0.educationalLevel;
        CredentialCategoryTypeDTO credentialCategoryTypeDTO1 = (v1 & 8) == 0 ? credentialCategoryTypeDTO0 : universityDigitalCardDTO0.credentialCategoryType;
        OffsetDateTime offsetDateTime2 = (v1 & 16) == 0 ? offsetDateTime0 : universityDigitalCardDTO0.validFrom;
        OffsetDateTime offsetDateTime3 = (v1 & 0x20) == 0 ? offsetDateTime1 : universityDigitalCardDTO0.validUntil;
        String s3 = (v1 & 0x40) == 0 ? s1 : universityDigitalCardDTO0.logoImageUrl;
        return (v1 & 0x80) == 0 ? universityDigitalCardDTO0.copy(v2, s2, educationalLevelDTO1, credentialCategoryTypeDTO1, offsetDateTime2, offsetDateTime3, s3, z) : universityDigitalCardDTO0.copy(v2, s2, educationalLevelDTO1, credentialCategoryTypeDTO1, offsetDateTime2, offsetDateTime3, s3, universityDigitalCardDTO0.isValid);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UniversityDigitalCardDTO)) {
            return false;
        }
        if(this.identifier != ((UniversityDigitalCardDTO)object0).identifier) {
            return false;
        }
        if(!A.areEqual(this.universityName, ((UniversityDigitalCardDTO)object0).universityName)) {
            return false;
        }
        if(this.educationalLevel != ((UniversityDigitalCardDTO)object0).educationalLevel) {
            return false;
        }
        if(this.credentialCategoryType != ((UniversityDigitalCardDTO)object0).credentialCategoryType) {
            return false;
        }
        if(!A.areEqual(this.validFrom, ((UniversityDigitalCardDTO)object0).validFrom)) {
            return false;
        }
        if(!A.areEqual(this.validUntil, ((UniversityDigitalCardDTO)object0).validUntil)) {
            return false;
        }
        return A.areEqual(this.logoImageUrl, ((UniversityDigitalCardDTO)object0).logoImageUrl) ? this.isValid == ((UniversityDigitalCardDTO)object0).isValid : false;
    }

    public final CredentialCategoryTypeDTO getCredentialCategoryType() {
        return this.credentialCategoryType;
    }

    public final EducationalLevelDTO getEducationalLevel() {
        return this.educationalLevel;
    }

    public final long getIdentifier() {
        return this.identifier;
    }

    public final String getLogoImageUrl() {
        return this.logoImageUrl;
    }

    public final String getUniversityName() {
        return this.universityName;
    }

    public final OffsetDateTime getValidFrom() {
        return this.validFrom;
    }

    public final OffsetDateTime getValidUntil() {
        return this.validUntil;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isValid) + j0.e(z.c(this.validUntil, z.c(this.validFrom, (this.credentialCategoryType.hashCode() + (this.educationalLevel.hashCode() + j0.e(Long.hashCode(this.identifier) * 0x1F, 0x1F, this.universityName)) * 0x1F) * 0x1F, 0x1F), 0x1F), 0x1F, this.logoImageUrl);
    }

    public final boolean isValid() {
        return this.isValid;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public UniversityDigitalCardModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.educationalLevel.toModel();
        net.daum.android.cafe.v5.domain.base.a a1 = this.credentialCategoryType.toModel();
        return new UniversityDigitalCardModel(this.identifier, this.universityName, ((EducationalLevelModel)a0), ((CredentialCategoryTypeModel)a1), this.validFrom, this.validUntil, this.logoImageUrl, this.isValid);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("UniversityDigitalCardDTO(identifier=", this.identifier, ", universityName=", this.universityName);
        stringBuilder0.append(", educationalLevel=");
        stringBuilder0.append(this.educationalLevel);
        stringBuilder0.append(", credentialCategoryType=");
        stringBuilder0.append(this.credentialCategoryType);
        stringBuilder0.append(", validFrom=");
        stringBuilder0.append(this.validFrom);
        stringBuilder0.append(", validUntil=");
        stringBuilder0.append(this.validUntil);
        stringBuilder0.append(", logoImageUrl=");
        stringBuilder0.append(this.logoImageUrl);
        stringBuilder0.append(", isValid=");
        stringBuilder0.append(this.isValid);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(UniversityDigitalCardDTO universityDigitalCardDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, universityDigitalCardDTO0.identifier);
        h0.encodeStringElement(r0, 1, universityDigitalCardDTO0.universityName);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)UniversityDigitalCardDTO.$childSerializers[2].getValue()), universityDigitalCardDTO0.educationalLevel);
        h0.encodeSerializableElement(r0, 3, ((kotlinx.serialization.h)UniversityDigitalCardDTO.$childSerializers[3].getValue()), universityDigitalCardDTO0.credentialCategoryType);
        h0.encodeSerializableElement(r0, 4, ((kotlinx.serialization.h)UniversityDigitalCardDTO.$childSerializers[4].getValue()), universityDigitalCardDTO0.validFrom);
        h0.encodeSerializableElement(r0, 5, ((kotlinx.serialization.h)UniversityDigitalCardDTO.$childSerializers[5].getValue()), universityDigitalCardDTO0.validUntil);
        h0.encodeStringElement(r0, 6, universityDigitalCardDTO0.logoImageUrl);
        h0.encodeBooleanElement(r0, 7, universityDigitalCardDTO0.isValid);
    }
}

