package net.daum.android.cafe.v5.data.model;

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
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.GenderConditionModel;
import net.daum.android.cafe.v5.domain.model.JoinConditionModel;
import net.daum.android.cafe.v5.domain.model.JoinUniversityModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002./B/\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\u0004\b\n\u0010\u000BBC\b\u0010\u0012\u0006\u0010\f\u001A\u00020\u0006\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\u0004\b\n\u0010\u000FJ\b\u0010\u0018\u001A\u00020\u0002H\u0016J\u000B\u0010\u0019\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003J\u0010\u0010\u001A\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0013J\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0013J\u000B\u0010\u001C\u001A\u0004\u0018\u00010\tH\u00C6\u0003J>\u0010\u001D\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\tH\u00C6\u0001\u00A2\u0006\u0002\u0010\u001EJ\u0013\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"H\u00D6\u0003J\t\u0010#\u001A\u00020\u0006H\u00D6\u0001J\t\u0010$\u001A\u00020%H\u00D6\u0001J%\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020\u00002\u0006\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020,H\u0001\u00A2\u0006\u0002\b-R\u0013\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\n\n\u0002\u0010\u0014\u001A\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\n\n\u0002\u0010\u0014\u001A\u0004\b\u0015\u0010\u0013R\u0013\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017\u00A8\u00060"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/JoinConditionModel;", "gender", "Lnet/daum/android/cafe/v5/data/model/GenderConditionDTO;", "fromBirthYear", "", "toBirthYear", "joinUniversity", "Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/GenderConditionDTO;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/GenderConditionDTO;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGender", "()Lnet/daum/android/cafe/v5/data/model/GenderConditionDTO;", "getFromBirthYear", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getToBirthYear", "getJoinUniversity", "()Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO;", "toModel", "component1", "component2", "component3", "component4", "copy", "(Lnet/daum/android/cafe/v5/data/model/GenderConditionDTO;Ljava/lang/Integer;Ljava/lang/Integer;Lnet/daum/android/cafe/v5/data/model/JoinUniversityDTO;)Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO;", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class JoinConditionDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/JoinConditionDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer joinConditionDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = joinConditionDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.JoinConditionDTO", joinConditionDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("gender", false);
            pluginGeneratedSerialDescriptor0.addElement("fromBirthYear", false);
            pluginGeneratedSerialDescriptor0.addElement("toBirthYear", false);
            pluginGeneratedSerialDescriptor0.addElement("joinUniversity", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I8.a.getNullable(((b)JoinConditionDTO.$childSerializers[0].getValue())), I8.a.getNullable(S.INSTANCE), I8.a.getNullable(S.INSTANCE), I8.a.getNullable(net.daum.android.cafe.v5.data.model.JoinUniversityDTO..serializer.INSTANCE)};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final JoinConditionDTO deserialize(j j0) {
            Integer integer2;
            int v;
            JoinUniversityDTO joinUniversityDTO0;
            Integer integer1;
            GenderConditionDTO genderConditionDTO2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = JoinConditionDTO.$childSerializers;
            GenderConditionDTO genderConditionDTO0 = null;
            if(f0.decodeSequentially()) {
                GenderConditionDTO genderConditionDTO1 = (GenderConditionDTO)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                Integer integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 1, S.INSTANCE, null);
                genderConditionDTO2 = genderConditionDTO1;
                integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 2, S.INSTANCE, null);
                joinUniversityDTO0 = (JoinUniversityDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.JoinUniversityDTO..serializer.INSTANCE, null);
                v = 15;
                integer2 = integer0;
            }
            else {
                int v1 = 0;
                Integer integer3 = null;
                Integer integer4 = null;
                JoinUniversityDTO joinUniversityDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            genderConditionDTO0 = (GenderConditionDTO)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), genderConditionDTO0);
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
                            joinUniversityDTO1 = (JoinUniversityDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.JoinUniversityDTO..serializer.INSTANCE, joinUniversityDTO1);
                            v1 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                genderConditionDTO2 = genderConditionDTO0;
                integer2 = integer3;
                integer1 = integer4;
                joinUniversityDTO0 = joinUniversityDTO1;
            }
            f0.endStructure(r0);
            return new JoinConditionDTO(v, genderConditionDTO2, integer2, integer1, joinUniversityDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((JoinConditionDTO)object0));
        }

        public final void serialize(J8.l l0, JoinConditionDTO joinConditionDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(joinConditionDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            JoinConditionDTO.write$Self$app_prodRelease(joinConditionDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final Integer fromBirthYear;
    private final GenderConditionDTO gender;
    private final JoinUniversityDTO joinUniversity;
    private final Integer toBirthYear;

    static {
        JoinConditionDTO.Companion = new Companion(null);
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(29);
        JoinConditionDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, g0), null, null, null};
    }

    public JoinConditionDTO(int v, GenderConditionDTO genderConditionDTO0, Integer integer0, Integer integer1, JoinUniversityDTO joinUniversityDTO0, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.gender = genderConditionDTO0;
        this.fromBirthYear = integer0;
        this.toBirthYear = integer1;
        this.joinUniversity = joinUniversityDTO0;
    }

    public JoinConditionDTO(GenderConditionDTO genderConditionDTO0, Integer integer0, Integer integer1, JoinUniversityDTO joinUniversityDTO0) {
        super();
        this.gender = genderConditionDTO0;
        this.fromBirthYear = integer0;
        this.toBirthYear = integer1;
        this.joinUniversity = joinUniversityDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return GenderConditionDTO.Companion.serializer();
    }

    public static b a() {
        return JoinConditionDTO._childSerializers$_anonymous_();
    }

    public final GenderConditionDTO component1() {
        return this.gender;
    }

    public final Integer component2() {
        return this.fromBirthYear;
    }

    public final Integer component3() {
        return this.toBirthYear;
    }

    public final JoinUniversityDTO component4() {
        return this.joinUniversity;
    }

    public final JoinConditionDTO copy(GenderConditionDTO genderConditionDTO0, Integer integer0, Integer integer1, JoinUniversityDTO joinUniversityDTO0) {
        return new JoinConditionDTO(genderConditionDTO0, integer0, integer1, joinUniversityDTO0);
    }

    public static JoinConditionDTO copy$default(JoinConditionDTO joinConditionDTO0, GenderConditionDTO genderConditionDTO0, Integer integer0, Integer integer1, JoinUniversityDTO joinUniversityDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            genderConditionDTO0 = joinConditionDTO0.gender;
        }
        if((v & 2) != 0) {
            integer0 = joinConditionDTO0.fromBirthYear;
        }
        if((v & 4) != 0) {
            integer1 = joinConditionDTO0.toBirthYear;
        }
        if((v & 8) != 0) {
            joinUniversityDTO0 = joinConditionDTO0.joinUniversity;
        }
        return joinConditionDTO0.copy(genderConditionDTO0, integer0, integer1, joinUniversityDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinConditionDTO)) {
            return false;
        }
        if(this.gender != ((JoinConditionDTO)object0).gender) {
            return false;
        }
        if(!A.areEqual(this.fromBirthYear, ((JoinConditionDTO)object0).fromBirthYear)) {
            return false;
        }
        return A.areEqual(this.toBirthYear, ((JoinConditionDTO)object0).toBirthYear) ? A.areEqual(this.joinUniversity, ((JoinConditionDTO)object0).joinUniversity) : false;
    }

    public final Integer getFromBirthYear() {
        return this.fromBirthYear;
    }

    public final GenderConditionDTO getGender() {
        return this.gender;
    }

    public final JoinUniversityDTO getJoinUniversity() {
        return this.joinUniversity;
    }

    public final Integer getToBirthYear() {
        return this.toBirthYear;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.gender == null ? 0 : this.gender.hashCode();
        int v2 = this.fromBirthYear == null ? 0 : this.fromBirthYear.hashCode();
        int v3 = this.toBirthYear == null ? 0 : this.toBirthYear.hashCode();
        JoinUniversityDTO joinUniversityDTO0 = this.joinUniversity;
        if(joinUniversityDTO0 != null) {
            v = joinUniversityDTO0.hashCode();
        }
        return ((v1 * 0x1F + v2) * 0x1F + v3) * 0x1F + v;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public JoinConditionModel toModel() {
        JoinUniversityModel joinUniversityModel0 = null;
        GenderConditionModel genderConditionModel0 = this.gender == null ? null : ((GenderConditionModel)this.gender.toModel());
        Integer integer0 = this.fromBirthYear;
        Integer integer1 = this.toBirthYear;
        JoinUniversityDTO joinUniversityDTO0 = this.joinUniversity;
        if(joinUniversityDTO0 != null) {
            joinUniversityModel0 = joinUniversityDTO0.toModel();
        }
        return new JoinConditionModel(genderConditionModel0, integer0, integer1, joinUniversityModel0);
    }

    @Override
    public String toString() {
        return "JoinConditionDTO(gender=" + this.gender + ", fromBirthYear=" + this.fromBirthYear + ", toBirthYear=" + this.toBirthYear + ", joinUniversity=" + this.joinUniversity + ")";
    }

    public static final void write$Self$app_prodRelease(JoinConditionDTO joinConditionDTO0, h h0, r r0) {
        h0.encodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.h)JoinConditionDTO.$childSerializers[0].getValue()), joinConditionDTO0.gender);
        h0.encodeNullableSerializableElement(r0, 1, S.INSTANCE, joinConditionDTO0.fromBirthYear);
        h0.encodeNullableSerializableElement(r0, 2, S.INSTANCE, joinConditionDTO0.toBirthYear);
        h0.encodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.JoinUniversityDTO..serializer.INSTANCE, joinConditionDTO0.joinUniversity);
    }
}

