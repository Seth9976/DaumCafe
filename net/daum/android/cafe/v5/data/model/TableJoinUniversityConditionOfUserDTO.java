package net.daum.android.cafe.v5.data.model;

import B.e;
import J8.h;
import J8.j;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.CredentialCategoryConditionTypeModel;
import net.daum.android.cafe.v5.domain.model.EducationalLevelModel;
import net.daum.android.cafe.v5.domain.model.TableJoinUniversityConditionOfUserModel;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000223BA\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\f\u00A2\u0006\u0004\b\u000E\u0010\u000FBQ\b\u0010\u0012\u0006\u0010\u0010\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\f\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\u0004\b\u000E\u0010\u0013J\b\u0010\u001D\u001A\u00020\u0002H\u0016J\t\u0010\u001E\u001A\u00020\u0004H\u00C6\u0003J\u000B\u0010\u001F\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\u000B\u0010 \u001A\u0004\u0018\u00010\bH\u00C6\u0003J\u000B\u0010!\u001A\u0004\u0018\u00010\nH\u00C6\u0003J\t\u0010\"\u001A\u00020\fH\u00C6\u0003J\t\u0010#\u001A\u00020\fH\u00C6\u0003JK\u0010$\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\fH\u00C6\u0001J\u0013\u0010%\u001A\u00020\f2\b\u0010&\u001A\u0004\u0018\u00010\'H\u00D6\u0003J\t\u0010(\u001A\u00020\u0004H\u00D6\u0001J\t\u0010)\u001A\u00020\u0006H\u00D6\u0001J%\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020\u00002\u0006\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u000200H\u0001\u00A2\u0006\u0002\b1R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001A\u0004\u0018\u00010\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\u001CR\u0011\u0010\r\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u001C\u00A8\u00064"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableJoinUniversityConditionOfUserModel;", "identifier", "", "universityName", "", "educationalLevel", "Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "credentialCategory", "Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;", "isMatched", "", "isCertified", "<init>", "(ILjava/lang/String;Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;ZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getIdentifier", "()I", "getUniversityName", "()Ljava/lang/String;", "getEducationalLevel", "()Lnet/daum/android/cafe/v5/data/model/EducationalLevelDTO;", "getCredentialCategory", "()Lnet/daum/android/cafe/v5/data/model/CredentialCategoryConditionTypeDTO;", "()Z", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class TableJoinUniversityConditionOfUserDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer tableJoinUniversityConditionOfUserDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = tableJoinUniversityConditionOfUserDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.TableJoinUniversityConditionOfUserDTO", tableJoinUniversityConditionOfUserDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("identifier", false);
            pluginGeneratedSerialDescriptor0.addElement("universityName", false);
            pluginGeneratedSerialDescriptor0.addElement("educationalLevel", true);
            pluginGeneratedSerialDescriptor0.addElement("credentialCategory", true);
            pluginGeneratedSerialDescriptor0.addElement("isMatched", false);
            pluginGeneratedSerialDescriptor0.addElement("isCertified", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = TableJoinUniversityConditionOfUserDTO.$childSerializers;
            b b0 = I8.a.getNullable(I0.INSTANCE);
            b b1 = I8.a.getNullable(((b)arr_l[2].getValue()));
            b b2 = I8.a.getNullable(((b)arr_l[3].getValue()));
            return new b[]{S.INSTANCE, b0, b1, b2, i.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final TableJoinUniversityConditionOfUserDTO deserialize(j j0) {
            String s1;
            EducationalLevelDTO educationalLevelDTO1;
            int v2;
            boolean z2;
            boolean z1;
            int v1;
            CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = TableJoinUniversityConditionOfUserDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                String s = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, null);
                EducationalLevelDTO educationalLevelDTO0 = (EducationalLevelDTO)f0.decodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0 = (CredentialCategoryConditionTypeDTO)f0.decodeNullableSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 4);
                credentialCategoryConditionTypeDTO1 = credentialCategoryConditionTypeDTO0;
                v1 = v;
                z1 = f0.decodeBooleanElement(r0, 5);
                z2 = z;
                v2 = 0x3F;
                educationalLevelDTO1 = educationalLevelDTO0;
                s1 = s;
            }
            else {
                int v3 = 0;
                boolean z3 = false;
                int v4 = 0;
                String s2 = null;
                EducationalLevelDTO educationalLevelDTO2 = null;
                CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO2 = null;
                boolean z4 = false;
                boolean z5 = true;
                while(z5) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z5 = false;
                            break;
                        }
                        case 0: {
                            v3 = f0.decodeIntElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            s2 = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, s2);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            educationalLevelDTO2 = (EducationalLevelDTO)f0.decodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), educationalLevelDTO2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            credentialCategoryConditionTypeDTO2 = (CredentialCategoryConditionTypeDTO)f0.decodeNullableSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), credentialCategoryConditionTypeDTO2);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            z3 = f0.decodeBooleanElement(r0, 4);
                            v4 |= 16;
                            break;
                        }
                        case 5: {
                            z4 = f0.decodeBooleanElement(r0, 5);
                            v4 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                z1 = z4;
                z2 = z3;
                v2 = v4;
                s1 = s2;
                educationalLevelDTO1 = educationalLevelDTO2;
                credentialCategoryConditionTypeDTO1 = credentialCategoryConditionTypeDTO2;
            }
            f0.endStructure(r0);
            return new TableJoinUniversityConditionOfUserDTO(v2, v1, s1, educationalLevelDTO1, credentialCategoryConditionTypeDTO1, z2, z1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((TableJoinUniversityConditionOfUserDTO)object0));
        }

        public final void serialize(J8.l l0, TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(tableJoinUniversityConditionOfUserDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            TableJoinUniversityConditionOfUserDTO.write$Self$app_prodRelease(tableJoinUniversityConditionOfUserDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final int identifier;
    private final boolean isCertified;
    private final boolean isMatched;
    private final String universityName;

    static {
        TableJoinUniversityConditionOfUserDTO.Companion = new Companion(null);
        c c0 = new c(29);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c0);
        d d0 = new d(0);
        TableJoinUniversityConditionOfUserDTO.$childSerializers = new l[]{null, null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, d0), null, null};
    }

    public TableJoinUniversityConditionOfUserDTO(int v, int v1, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0, boolean z, boolean z1, D0 d00) {
        if(51 != (v & 51)) {
            t0.throwMissingFieldException(v, 51, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.identifier = v1;
        this.universityName = s;
        this.educationalLevel = (v & 4) == 0 ? null : educationalLevelDTO0;
        this.credentialCategory = (v & 8) == 0 ? null : credentialCategoryConditionTypeDTO0;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public TableJoinUniversityConditionOfUserDTO(int v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0, boolean z, boolean z1) {
        super();
        this.identifier = v;
        this.universityName = s;
        this.educationalLevel = educationalLevelDTO0;
        this.credentialCategory = credentialCategoryConditionTypeDTO0;
        this.isMatched = z;
        this.isCertified = z1;
    }

    public TableJoinUniversityConditionOfUserDTO(int v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0, boolean z, boolean z1, int v1, s s1) {
        this(v, s, ((v1 & 4) == 0 ? educationalLevelDTO0 : null), ((v1 & 8) == 0 ? credentialCategoryConditionTypeDTO0 : null), z, z1);
    }

    private static final b _childSerializers$_anonymous_() {
        return EducationalLevelDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.data.model.CredentialCategoryConditionTypeDTO", CredentialCategoryConditionTypeDTO.values());
    }

    public final int component1() {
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

    public final boolean component5() {
        return this.isMatched;
    }

    public final boolean component6() {
        return this.isCertified;
    }

    public final TableJoinUniversityConditionOfUserDTO copy(int v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0, boolean z, boolean z1) {
        return new TableJoinUniversityConditionOfUserDTO(v, s, educationalLevelDTO0, credentialCategoryConditionTypeDTO0, z, z1);
    }

    public static TableJoinUniversityConditionOfUserDTO copy$default(TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0, int v, String s, EducationalLevelDTO educationalLevelDTO0, CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = tableJoinUniversityConditionOfUserDTO0.identifier;
        }
        if((v1 & 2) != 0) {
            s = tableJoinUniversityConditionOfUserDTO0.universityName;
        }
        if((v1 & 4) != 0) {
            educationalLevelDTO0 = tableJoinUniversityConditionOfUserDTO0.educationalLevel;
        }
        if((v1 & 8) != 0) {
            credentialCategoryConditionTypeDTO0 = tableJoinUniversityConditionOfUserDTO0.credentialCategory;
        }
        if((v1 & 16) != 0) {
            z = tableJoinUniversityConditionOfUserDTO0.isMatched;
        }
        if((v1 & 0x20) != 0) {
            z1 = tableJoinUniversityConditionOfUserDTO0.isCertified;
        }
        return tableJoinUniversityConditionOfUserDTO0.copy(v, s, educationalLevelDTO0, credentialCategoryConditionTypeDTO0, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableJoinUniversityConditionOfUserDTO)) {
            return false;
        }
        if(this.identifier != ((TableJoinUniversityConditionOfUserDTO)object0).identifier) {
            return false;
        }
        if(!A.areEqual(this.universityName, ((TableJoinUniversityConditionOfUserDTO)object0).universityName)) {
            return false;
        }
        if(this.educationalLevel != ((TableJoinUniversityConditionOfUserDTO)object0).educationalLevel) {
            return false;
        }
        if(this.credentialCategory != ((TableJoinUniversityConditionOfUserDTO)object0).credentialCategory) {
            return false;
        }
        return this.isMatched == ((TableJoinUniversityConditionOfUserDTO)object0).isMatched ? this.isCertified == ((TableJoinUniversityConditionOfUserDTO)object0).isCertified : false;
    }

    public final CredentialCategoryConditionTypeDTO getCredentialCategory() {
        return this.credentialCategory;
    }

    public final EducationalLevelDTO getEducationalLevel() {
        return this.educationalLevel;
    }

    public final int getIdentifier() {
        return this.identifier;
    }

    public final String getUniversityName() {
        return this.universityName;
    }

    @Override
    public int hashCode() {
        int v = this.identifier;
        int v1 = 0;
        int v2 = this.universityName == null ? 0 : this.universityName.hashCode();
        int v3 = this.educationalLevel == null ? 0 : this.educationalLevel.hashCode();
        CredentialCategoryConditionTypeDTO credentialCategoryConditionTypeDTO0 = this.credentialCategory;
        if(credentialCategoryConditionTypeDTO0 != null) {
            v1 = credentialCategoryConditionTypeDTO0.hashCode();
        }
        return Boolean.hashCode(this.isCertified) + j0.f((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v1) * 0x1F, 0x1F, this.isMatched);
    }

    public final boolean isCertified() {
        return this.isCertified;
    }

    public final boolean isMatched() {
        return this.isMatched;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public TableJoinUniversityConditionOfUserModel toModel() {
        EducationalLevelModel educationalLevelModel0 = this.educationalLevel == null ? null : ((EducationalLevelModel)this.educationalLevel.toModel());
        return this.credentialCategory == null ? new TableJoinUniversityConditionOfUserModel(this.identifier, this.universityName, educationalLevelModel0, null, this.isMatched, this.isCertified) : new TableJoinUniversityConditionOfUserModel(this.identifier, this.universityName, educationalLevelModel0, ((CredentialCategoryConditionTypeModel)this.credentialCategory.toModel()), this.isMatched, this.isCertified);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = e.w("TableJoinUniversityConditionOfUserDTO(identifier=", this.identifier, ", universityName=", this.universityName, ", educationalLevel=");
        stringBuilder0.append(this.educationalLevel);
        stringBuilder0.append(", credentialCategory=");
        stringBuilder0.append(this.credentialCategory);
        stringBuilder0.append(", isMatched=");
        stringBuilder0.append(this.isMatched);
        stringBuilder0.append(", isCertified=");
        stringBuilder0.append(this.isCertified);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0, h h0, r r0) {
        l[] arr_l = TableJoinUniversityConditionOfUserDTO.$childSerializers;
        h0.encodeIntElement(r0, 0, tableJoinUniversityConditionOfUserDTO0.identifier);
        h0.encodeNullableSerializableElement(r0, 1, I0.INSTANCE, tableJoinUniversityConditionOfUserDTO0.universityName);
        if(h0.shouldEncodeElementDefault(r0, 2) || tableJoinUniversityConditionOfUserDTO0.educationalLevel != null) {
            h0.encodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.h)arr_l[2].getValue()), tableJoinUniversityConditionOfUserDTO0.educationalLevel);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || tableJoinUniversityConditionOfUserDTO0.credentialCategory != null) {
            h0.encodeNullableSerializableElement(r0, 3, ((kotlinx.serialization.h)arr_l[3].getValue()), tableJoinUniversityConditionOfUserDTO0.credentialCategory);
        }
        h0.encodeBooleanElement(r0, 4, tableJoinUniversityConditionOfUserDTO0.isMatched);
        h0.encodeBooleanElement(r0, 5, tableJoinUniversityConditionOfUserDTO0.isCertified);
    }
}

