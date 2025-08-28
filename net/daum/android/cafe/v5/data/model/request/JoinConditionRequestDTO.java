package net.daum.android.cafe.v5.data.model.request;

import I8.a;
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
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.model.request.GenderConditionRequestModel;
import net.daum.android.cafe.v5.domain.model.request.JoinConditionRequestModel;
import net.daum.android.cafe.v5.domain.model.request.UniversityConditionRequestModel;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002+,B7\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b\u00A2\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\u0005\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u00A2\u0006\u0004\b\t\u0010\u000EJ\u000B\u0010\u0017\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u0010\u0010\u0018\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0012J\u0010\u0010\u0019\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0012J\u000B\u0010\u001A\u001A\u0004\u0018\u00010\bH\u00C6\u0003J>\u0010\u001B\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bH\u00C6\u0001\u00A2\u0006\u0002\u0010\u001CJ\u0013\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010 \u001A\u00020\u0005H\u00D6\u0001J\t\u0010!\u001A\u00020\"H\u00D6\u0001J%\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020\u00002\u0006\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020)H\u0001\u00A2\u0006\u0002\b*R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0015\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\n\n\u0002\u0010\u0013\u001A\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0006\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\n\n\u0002\u0010\u0013\u001A\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016\u00A8\u0006-"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO;", "", "gender", "Lnet/daum/android/cafe/v5/data/model/request/GenderConditionRequestDTO;", "fromBirthYear", "", "toBirthYear", "university", "Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/request/GenderConditionRequestDTO;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/request/GenderConditionRequestDTO;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGender", "()Lnet/daum/android/cafe/v5/data/model/request/GenderConditionRequestDTO;", "getFromBirthYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getToBirthYear", "getUniversity", "()Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO;", "component1", "component2", "component3", "component4", "copy", "(Lnet/daum/android/cafe/v5/data/model/request/GenderConditionRequestDTO;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/data/model/request/UniversityConditionRequestDTO;)Lnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class JoinConditionRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer joinConditionRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = joinConditionRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.JoinConditionRequestDTO", joinConditionRequestDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("gender", true);
            pluginGeneratedSerialDescriptor0.addElement("fromBirthYear", true);
            pluginGeneratedSerialDescriptor0.addElement("toBirthYear", true);
            pluginGeneratedSerialDescriptor0.addElement("university", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{a.getNullable(((b)JoinConditionRequestDTO.$childSerializers[0].getValue())), a.getNullable(S.INSTANCE), a.getNullable(S.INSTANCE), a.getNullable(net.daum.android.cafe.v5.data.model.request.UniversityConditionRequestDTO..serializer.INSTANCE)};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final JoinConditionRequestDTO deserialize(j j0) {
            Integer integer2;
            int v;
            UniversityConditionRequestDTO universityConditionRequestDTO0;
            Integer integer1;
            GenderConditionRequestDTO genderConditionRequestDTO2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = JoinConditionRequestDTO.$childSerializers;
            GenderConditionRequestDTO genderConditionRequestDTO0 = null;
            if(f0.decodeSequentially()) {
                GenderConditionRequestDTO genderConditionRequestDTO1 = (GenderConditionRequestDTO)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                Integer integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, null);
                genderConditionRequestDTO2 = genderConditionRequestDTO1;
                integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 2, S.INSTANCE, null);
                universityConditionRequestDTO0 = (UniversityConditionRequestDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.request.UniversityConditionRequestDTO..serializer.INSTANCE, null);
                v = 15;
                integer2 = integer0;
            }
            else {
                int v1 = 0;
                Integer integer3 = null;
                Integer integer4 = null;
                UniversityConditionRequestDTO universityConditionRequestDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            genderConditionRequestDTO0 = (GenderConditionRequestDTO)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), genderConditionRequestDTO0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            integer3 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, integer3);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            integer4 = (Integer)f0.decodeNullableSerializableElement(r0, 2, S.INSTANCE, integer4);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            universityConditionRequestDTO1 = (UniversityConditionRequestDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.request.UniversityConditionRequestDTO..serializer.INSTANCE, universityConditionRequestDTO1);
                            v1 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                genderConditionRequestDTO2 = genderConditionRequestDTO0;
                integer2 = integer3;
                integer1 = integer4;
                universityConditionRequestDTO0 = universityConditionRequestDTO1;
            }
            f0.endStructure(r0);
            return new JoinConditionRequestDTO(v, genderConditionRequestDTO2, integer2, integer1, universityConditionRequestDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((JoinConditionRequestDTO)object0));
        }

        public final void serialize(J8.l l0, JoinConditionRequestDTO joinConditionRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(joinConditionRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            JoinConditionRequestDTO.write$Self$app_prodRelease(joinConditionRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/JoinConditionRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/JoinConditionRequestDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(net.daum.android.cafe.v5.domain.base.b b0) {
            return this.from(((JoinConditionRequestModel)b0));
        }

        public JoinConditionRequestDTO from(JoinConditionRequestModel joinConditionRequestModel0) {
            A.checkNotNullParameter(joinConditionRequestModel0, "requestModel");
            GenderConditionRequestModel genderConditionRequestModel0 = joinConditionRequestModel0.getGender();
            UniversityConditionRequestDTO universityConditionRequestDTO0 = null;
            GenderConditionRequestDTO genderConditionRequestDTO0 = genderConditionRequestModel0 == null ? null : GenderConditionRequestDTO.Companion.from(genderConditionRequestModel0);
            Integer integer0 = joinConditionRequestModel0.getFromBirthYear();
            Integer integer1 = joinConditionRequestModel0.getToBirthYear();
            UniversityConditionRequestModel universityConditionRequestModel0 = joinConditionRequestModel0.getUniversity();
            if(universityConditionRequestModel0 != null) {
                universityConditionRequestDTO0 = UniversityConditionRequestDTO.Companion.from(universityConditionRequestModel0);
            }
            return new JoinConditionRequestDTO(genderConditionRequestDTO0, integer0, integer1, universityConditionRequestDTO0);
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final Integer fromBirthYear;
    private final GenderConditionRequestDTO gender;
    private final Integer toBirthYear;
    private final UniversityConditionRequestDTO university;

    static {
        JoinConditionRequestDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(28);
        JoinConditionRequestDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null, null, null};
    }

    public JoinConditionRequestDTO() {
        this(null, null, null, null, 15, null);
    }

    public JoinConditionRequestDTO(int v, GenderConditionRequestDTO genderConditionRequestDTO0, Integer integer0, Integer integer1, UniversityConditionRequestDTO universityConditionRequestDTO0, D0 d00) {
        super();
        this.gender = (v & 1) == 0 ? null : genderConditionRequestDTO0;
        this.fromBirthYear = (v & 2) == 0 ? null : integer0;
        this.toBirthYear = (v & 4) == 0 ? null : integer1;
        if((v & 8) == 0) {
            this.university = null;
            return;
        }
        this.university = universityConditionRequestDTO0;
    }

    public JoinConditionRequestDTO(GenderConditionRequestDTO genderConditionRequestDTO0, Integer integer0, Integer integer1, UniversityConditionRequestDTO universityConditionRequestDTO0) {
        super();
        this.gender = genderConditionRequestDTO0;
        this.fromBirthYear = integer0;
        this.toBirthYear = integer1;
        this.university = universityConditionRequestDTO0;
    }

    public JoinConditionRequestDTO(GenderConditionRequestDTO genderConditionRequestDTO0, Integer integer0, Integer integer1, UniversityConditionRequestDTO universityConditionRequestDTO0, int v, s s0) {
        if((v & 1) != 0) {
            genderConditionRequestDTO0 = null;
        }
        if((v & 2) != 0) {
            integer0 = null;
        }
        if((v & 4) != 0) {
            integer1 = null;
        }
        if((v & 8) != 0) {
            universityConditionRequestDTO0 = null;
        }
        this(genderConditionRequestDTO0, integer0, integer1, universityConditionRequestDTO0);
    }

    private static final b _childSerializers$_anonymous_() {
        return GenderConditionRequestDTO.Companion.serializer();
    }

    public static b a() {
        return JoinConditionRequestDTO._childSerializers$_anonymous_();
    }

    public final GenderConditionRequestDTO component1() {
        return this.gender;
    }

    public final Integer component2() {
        return this.fromBirthYear;
    }

    public final Integer component3() {
        return this.toBirthYear;
    }

    public final UniversityConditionRequestDTO component4() {
        return this.university;
    }

    public final JoinConditionRequestDTO copy(GenderConditionRequestDTO genderConditionRequestDTO0, Integer integer0, Integer integer1, UniversityConditionRequestDTO universityConditionRequestDTO0) {
        return new JoinConditionRequestDTO(genderConditionRequestDTO0, integer0, integer1, universityConditionRequestDTO0);
    }

    public static JoinConditionRequestDTO copy$default(JoinConditionRequestDTO joinConditionRequestDTO0, GenderConditionRequestDTO genderConditionRequestDTO0, Integer integer0, Integer integer1, UniversityConditionRequestDTO universityConditionRequestDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            genderConditionRequestDTO0 = joinConditionRequestDTO0.gender;
        }
        if((v & 2) != 0) {
            integer0 = joinConditionRequestDTO0.fromBirthYear;
        }
        if((v & 4) != 0) {
            integer1 = joinConditionRequestDTO0.toBirthYear;
        }
        if((v & 8) != 0) {
            universityConditionRequestDTO0 = joinConditionRequestDTO0.university;
        }
        return joinConditionRequestDTO0.copy(genderConditionRequestDTO0, integer0, integer1, universityConditionRequestDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinConditionRequestDTO)) {
            return false;
        }
        if(this.gender != ((JoinConditionRequestDTO)object0).gender) {
            return false;
        }
        if(!A.areEqual(this.fromBirthYear, ((JoinConditionRequestDTO)object0).fromBirthYear)) {
            return false;
        }
        return A.areEqual(this.toBirthYear, ((JoinConditionRequestDTO)object0).toBirthYear) ? A.areEqual(this.university, ((JoinConditionRequestDTO)object0).university) : false;
    }

    public final Integer getFromBirthYear() {
        return this.fromBirthYear;
    }

    public final GenderConditionRequestDTO getGender() {
        return this.gender;
    }

    public final Integer getToBirthYear() {
        return this.toBirthYear;
    }

    public final UniversityConditionRequestDTO getUniversity() {
        return this.university;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.gender == null ? 0 : this.gender.hashCode();
        int v2 = this.fromBirthYear == null ? 0 : this.fromBirthYear.hashCode();
        int v3 = this.toBirthYear == null ? 0 : this.toBirthYear.hashCode();
        UniversityConditionRequestDTO universityConditionRequestDTO0 = this.university;
        if(universityConditionRequestDTO0 != null) {
            v = universityConditionRequestDTO0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override
    public String toString() {
        return "JoinConditionRequestDTO(gender=" + this.gender + ", fromBirthYear=" + this.fromBirthYear + ", toBirthYear=" + this.toBirthYear + ", university=" + this.university + ")";
    }

    public static final void write$Self$app_prodRelease(JoinConditionRequestDTO joinConditionRequestDTO0, h h0, r r0) {
        l[] arr_l = JoinConditionRequestDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || joinConditionRequestDTO0.gender != null) {
            h0.encodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.h)arr_l[0].getValue()), joinConditionRequestDTO0.gender);
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || joinConditionRequestDTO0.fromBirthYear != null) {
            h0.encodeNullableSerializableElement(r0, 1, S.INSTANCE, joinConditionRequestDTO0.fromBirthYear);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || joinConditionRequestDTO0.toBirthYear != null) {
            h0.encodeNullableSerializableElement(r0, 2, S.INSTANCE, joinConditionRequestDTO0.toBirthYear);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || joinConditionRequestDTO0.university != null) {
            h0.encodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.request.UniversityConditionRequestDTO..serializer.INSTANCE, joinConditionRequestDTO0.university);
        }
    }
}

