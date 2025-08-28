package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.TableJoinBirthConditionOfUserModel;
import net.daum.android.cafe.v5.domain.model.TableJoinConditionOfUserModel;
import net.daum.android.cafe.v5.domain.model.TableJoinGenderConditionOfUserModel;
import net.daum.android.cafe.v5.domain.model.TableJoinUniversityConditionOfUserModel;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002*+B+\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nB9\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\t\u0010\u000FJ\b\u0010\u0016\u001A\u00020\u0002H\u0016J\u000B\u0010\u0017\u001A\u0004\u0018\u00010\u0004HÆ\u0003J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\u0006HÆ\u0003J\u000B\u0010\u0019\u001A\u0004\u0018\u00010\bHÆ\u0003J-\u0010\u001A\u001A\u00020\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\fHÖ\u0001J\t\u0010 \u001A\u00020!HÖ\u0001J%\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020\u00002\u0006\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020(H\u0001¢\u0006\u0002\b)R\u0013\u0010\u0003\u001A\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableJoinConditionOfUserModel;", "genderCondition", "Lnet/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO;", "birthYearCondition", "Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO;", "universityCondition", "Lnet/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO;Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO;Lnet/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO;Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO;Lnet/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getGenderCondition", "()Lnet/daum/android/cafe/v5/data/model/TableJoinGenderConditionOfUserDTO;", "getBirthYearCondition", "()Lnet/daum/android/cafe/v5/data/model/TableJoinBirthConditionOfUserDTO;", "getUniversityCondition", "()Lnet/daum/android/cafe/v5/data/model/TableJoinUniversityConditionOfUserDTO;", "toModel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class TableJoinConditionOfUserDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer tableJoinConditionOfUserDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = tableJoinConditionOfUserDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.TableJoinConditionOfUserDTO", tableJoinConditionOfUserDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("genderCondition", true);
            pluginGeneratedSerialDescriptor0.addElement("birthYearCondition", true);
            pluginGeneratedSerialDescriptor0.addElement("universityCondition", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I8.a.getNullable(net.daum.android.cafe.v5.data.model.TableJoinGenderConditionOfUserDTO..serializer.INSTANCE), I8.a.getNullable(net.daum.android.cafe.v5.data.model.TableJoinBirthConditionOfUserDTO..serializer.INSTANCE), I8.a.getNullable(net.daum.android.cafe.v5.data.model.TableJoinUniversityConditionOfUserDTO..serializer.INSTANCE)};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final TableJoinConditionOfUserDTO deserialize(j j0) {
            int v;
            TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO1;
            TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0;
            TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0 = null;
            if(f0.decodeSequentially()) {
                TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO1 = (TableJoinGenderConditionOfUserDTO)f0.decodeNullableSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.TableJoinGenderConditionOfUserDTO..serializer.INSTANCE, null);
                TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0 = (TableJoinBirthConditionOfUserDTO)f0.decodeNullableSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableJoinBirthConditionOfUserDTO..serializer.INSTANCE, null);
                tableJoinGenderConditionOfUserDTO2 = tableJoinGenderConditionOfUserDTO1;
                tableJoinUniversityConditionOfUserDTO0 = (TableJoinUniversityConditionOfUserDTO)f0.decodeNullableSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.TableJoinUniversityConditionOfUserDTO..serializer.INSTANCE, null);
                tableJoinBirthConditionOfUserDTO1 = tableJoinBirthConditionOfUserDTO0;
                v = 7;
            }
            else {
                int v1 = 0;
                TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO2 = null;
                TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            tableJoinGenderConditionOfUserDTO0 = (TableJoinGenderConditionOfUserDTO)f0.decodeNullableSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.TableJoinGenderConditionOfUserDTO..serializer.INSTANCE, tableJoinGenderConditionOfUserDTO0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            tableJoinBirthConditionOfUserDTO2 = (TableJoinBirthConditionOfUserDTO)f0.decodeNullableSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableJoinBirthConditionOfUserDTO..serializer.INSTANCE, tableJoinBirthConditionOfUserDTO2);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            tableJoinUniversityConditionOfUserDTO1 = (TableJoinUniversityConditionOfUserDTO)f0.decodeNullableSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.TableJoinUniversityConditionOfUserDTO..serializer.INSTANCE, tableJoinUniversityConditionOfUserDTO1);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                tableJoinGenderConditionOfUserDTO2 = tableJoinGenderConditionOfUserDTO0;
                tableJoinBirthConditionOfUserDTO1 = tableJoinBirthConditionOfUserDTO2;
                tableJoinUniversityConditionOfUserDTO0 = tableJoinUniversityConditionOfUserDTO1;
            }
            f0.endStructure(r0);
            return new TableJoinConditionOfUserDTO(v, tableJoinGenderConditionOfUserDTO2, tableJoinBirthConditionOfUserDTO1, tableJoinUniversityConditionOfUserDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((TableJoinConditionOfUserDTO)object0));
        }

        public final void serialize(l l0, TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(tableJoinConditionOfUserDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            TableJoinConditionOfUserDTO.write$Self$app_prodRelease(tableJoinConditionOfUserDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final TableJoinBirthConditionOfUserDTO birthYearCondition;
    private final TableJoinGenderConditionOfUserDTO genderCondition;
    private final TableJoinUniversityConditionOfUserDTO universityCondition;

    static {
        TableJoinConditionOfUserDTO.Companion = new Companion(null);
    }

    public TableJoinConditionOfUserDTO() {
        this(null, null, null, 7, null);
    }

    public TableJoinConditionOfUserDTO(int v, TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0, TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0, TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0, D0 d00) {
        super();
        this.genderCondition = (v & 1) == 0 ? null : tableJoinGenderConditionOfUserDTO0;
        this.birthYearCondition = (v & 2) == 0 ? null : tableJoinBirthConditionOfUserDTO0;
        if((v & 4) == 0) {
            this.universityCondition = null;
            return;
        }
        this.universityCondition = tableJoinUniversityConditionOfUserDTO0;
    }

    public TableJoinConditionOfUserDTO(TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0, TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0, TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0) {
        super();
        this.genderCondition = tableJoinGenderConditionOfUserDTO0;
        this.birthYearCondition = tableJoinBirthConditionOfUserDTO0;
        this.universityCondition = tableJoinUniversityConditionOfUserDTO0;
    }

    public TableJoinConditionOfUserDTO(TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0, TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0, TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0, int v, s s0) {
        if((v & 1) != 0) {
            tableJoinGenderConditionOfUserDTO0 = null;
        }
        if((v & 2) != 0) {
            tableJoinBirthConditionOfUserDTO0 = null;
        }
        if((v & 4) != 0) {
            tableJoinUniversityConditionOfUserDTO0 = null;
        }
        this(tableJoinGenderConditionOfUserDTO0, tableJoinBirthConditionOfUserDTO0, tableJoinUniversityConditionOfUserDTO0);
    }

    public final TableJoinGenderConditionOfUserDTO component1() {
        return this.genderCondition;
    }

    public final TableJoinBirthConditionOfUserDTO component2() {
        return this.birthYearCondition;
    }

    public final TableJoinUniversityConditionOfUserDTO component3() {
        return this.universityCondition;
    }

    public final TableJoinConditionOfUserDTO copy(TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0, TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0, TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0) {
        return new TableJoinConditionOfUserDTO(tableJoinGenderConditionOfUserDTO0, tableJoinBirthConditionOfUserDTO0, tableJoinUniversityConditionOfUserDTO0);
    }

    public static TableJoinConditionOfUserDTO copy$default(TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO0, TableJoinGenderConditionOfUserDTO tableJoinGenderConditionOfUserDTO0, TableJoinBirthConditionOfUserDTO tableJoinBirthConditionOfUserDTO0, TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            tableJoinGenderConditionOfUserDTO0 = tableJoinConditionOfUserDTO0.genderCondition;
        }
        if((v & 2) != 0) {
            tableJoinBirthConditionOfUserDTO0 = tableJoinConditionOfUserDTO0.birthYearCondition;
        }
        if((v & 4) != 0) {
            tableJoinUniversityConditionOfUserDTO0 = tableJoinConditionOfUserDTO0.universityCondition;
        }
        return tableJoinConditionOfUserDTO0.copy(tableJoinGenderConditionOfUserDTO0, tableJoinBirthConditionOfUserDTO0, tableJoinUniversityConditionOfUserDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableJoinConditionOfUserDTO)) {
            return false;
        }
        if(!A.areEqual(this.genderCondition, ((TableJoinConditionOfUserDTO)object0).genderCondition)) {
            return false;
        }
        return A.areEqual(this.birthYearCondition, ((TableJoinConditionOfUserDTO)object0).birthYearCondition) ? A.areEqual(this.universityCondition, ((TableJoinConditionOfUserDTO)object0).universityCondition) : false;
    }

    public final TableJoinBirthConditionOfUserDTO getBirthYearCondition() {
        return this.birthYearCondition;
    }

    public final TableJoinGenderConditionOfUserDTO getGenderCondition() {
        return this.genderCondition;
    }

    public final TableJoinUniversityConditionOfUserDTO getUniversityCondition() {
        return this.universityCondition;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.genderCondition == null ? 0 : this.genderCondition.hashCode();
        int v2 = this.birthYearCondition == null ? 0 : this.birthYearCondition.hashCode();
        TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0 = this.universityCondition;
        if(tableJoinUniversityConditionOfUserDTO0 != null) {
            v = tableJoinUniversityConditionOfUserDTO0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public TableJoinConditionOfUserModel toModel() {
        TableJoinUniversityConditionOfUserModel tableJoinUniversityConditionOfUserModel0 = null;
        TableJoinGenderConditionOfUserModel tableJoinGenderConditionOfUserModel0 = this.genderCondition == null ? null : this.genderCondition.toModel();
        TableJoinBirthConditionOfUserModel tableJoinBirthConditionOfUserModel0 = this.birthYearCondition == null ? null : this.birthYearCondition.toModel();
        TableJoinUniversityConditionOfUserDTO tableJoinUniversityConditionOfUserDTO0 = this.universityCondition;
        if(tableJoinUniversityConditionOfUserDTO0 != null) {
            tableJoinUniversityConditionOfUserModel0 = tableJoinUniversityConditionOfUserDTO0.toModel();
        }
        return new TableJoinConditionOfUserModel(tableJoinGenderConditionOfUserModel0, tableJoinBirthConditionOfUserModel0, tableJoinUniversityConditionOfUserModel0);
    }

    @Override
    public String toString() {
        return "TableJoinConditionOfUserDTO(genderCondition=" + this.genderCondition + ", birthYearCondition=" + this.birthYearCondition + ", universityCondition=" + this.universityCondition + ")";
    }

    public static final void write$Self$app_prodRelease(TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO0, h h0, r r0) {
        if(h0.shouldEncodeElementDefault(r0, 0) || tableJoinConditionOfUserDTO0.genderCondition != null) {
            h0.encodeNullableSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.TableJoinGenderConditionOfUserDTO..serializer.INSTANCE, tableJoinConditionOfUserDTO0.genderCondition);
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || tableJoinConditionOfUserDTO0.birthYearCondition != null) {
            h0.encodeNullableSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableJoinBirthConditionOfUserDTO..serializer.INSTANCE, tableJoinConditionOfUserDTO0.birthYearCondition);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || tableJoinConditionOfUserDTO0.universityCondition != null) {
            h0.encodeNullableSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.TableJoinUniversityConditionOfUserDTO..serializer.INSTANCE, tableJoinConditionOfUserDTO0.universityCondition);
        }
    }
}

