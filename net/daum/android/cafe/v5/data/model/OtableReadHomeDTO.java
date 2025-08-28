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
import net.daum.android.cafe.v5.domain.model.OtableHomeModel;
import net.daum.android.cafe.v5.domain.model.OtableReadHomeModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000212B5\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\u0004\b\f\u0010\rBM\b\u0010\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\u0004\b\f\u0010\u0012J\b\u0010\u001C\u001A\u00020\u0002H\u0016J\t\u0010\u001D\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0006H\u00C6\u0003J\u000B\u0010 \u001A\u0004\u0018\u00010\tH\u00C6\u0003J\u000B\u0010!\u001A\u0004\u0018\u00010\u000BH\u00C6\u0003J?\u0010\"\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000BH\u00C6\u0001J\u0013\u0010#\u001A\u00020$2\b\u0010%\u001A\u0004\u0018\u00010&H\u00D6\u0003J\t\u0010\'\u001A\u00020\u000FH\u00D6\u0001J\t\u0010(\u001A\u00020\u0006H\u00D6\u0001J%\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\u00002\u0006\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020/H\u0001\u00A2\u0006\u0002\b0R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0013\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001B\u00A8\u00063"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableReadHomeDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableReadHomeModel;", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "tableName", "", "tableDescription", "tableHome", "Lnet/daum/android/cafe/v5/data/model/OtableHomeDTO;", "tableEntranceCondition", "Lnet/daum/android/cafe/v5/data/model/TableEntranceConditionDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/OtableHomeDTO;Lnet/daum/android/cafe/v5/data/model/TableEntranceConditionDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/OtableHomeDTO;Lnet/daum/android/cafe/v5/data/model/TableEntranceConditionDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getTableName", "()Ljava/lang/String;", "getTableDescription", "getTableHome", "()Lnet/daum/android/cafe/v5/data/model/OtableHomeDTO;", "getTableEntranceCondition", "()Lnet/daum/android/cafe/v5/data/model/TableEntranceConditionDTO;", "toModel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableReadHomeDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableReadHomeDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableReadHomeDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableReadHomeDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableReadHomeDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableReadHomeDTO", otableReadHomeDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("tableName", false);
            pluginGeneratedSerialDescriptor0.addElement("tableDescription", true);
            pluginGeneratedSerialDescriptor0.addElement("tableHome", false);
            pluginGeneratedSerialDescriptor0.addElement("tableEntranceCondition", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(net.daum.android.cafe.v5.data.model.OtableHomeDTO..serializer.INSTANCE);
            b b1 = I8.a.getNullable(net.daum.android.cafe.v5.data.model.TableEntranceConditionDTO..serializer.INSTANCE);
            return new b[]{TableTypeDTO.Companion, I0.INSTANCE, I0.INSTANCE, b0, b1};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableReadHomeDTO deserialize(j j0) {
            int v;
            String s3;
            String s2;
            TableEntranceConditionDTO tableEntranceConditionDTO0;
            OtableHomeDTO otableHomeDTO0;
            TableTypeDTO tableTypeDTO2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            TableTypeDTO tableTypeDTO0 = null;
            if(f0.decodeSequentially()) {
                TableTypeDTO tableTypeDTO1 = (TableTypeDTO)f0.decodeSerializableElement(r0, 0, TableTypeDTO.Companion, null);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                tableTypeDTO2 = tableTypeDTO1;
                otableHomeDTO0 = (OtableHomeDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.OtableHomeDTO..serializer.INSTANCE, null);
                tableEntranceConditionDTO0 = (TableEntranceConditionDTO)f0.decodeNullableSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.TableEntranceConditionDTO..serializer.INSTANCE, null);
                s2 = s1;
                s3 = s;
                v = 0x1F;
            }
            else {
                int v1 = 0;
                String s4 = null;
                String s5 = null;
                OtableHomeDTO otableHomeDTO1 = null;
                TableEntranceConditionDTO tableEntranceConditionDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 0, TableTypeDTO.Companion, tableTypeDTO0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s4 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s5 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            otableHomeDTO1 = (OtableHomeDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.OtableHomeDTO..serializer.INSTANCE, otableHomeDTO1);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            tableEntranceConditionDTO1 = (TableEntranceConditionDTO)f0.decodeNullableSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.TableEntranceConditionDTO..serializer.INSTANCE, tableEntranceConditionDTO1);
                            v1 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                tableTypeDTO2 = tableTypeDTO0;
                s3 = s4;
                s2 = s5;
                otableHomeDTO0 = otableHomeDTO1;
                tableEntranceConditionDTO0 = tableEntranceConditionDTO1;
            }
            f0.endStructure(r0);
            return new OtableReadHomeDTO(v, tableTypeDTO2, s3, s2, otableHomeDTO0, tableEntranceConditionDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableReadHomeDTO)object0));
        }

        public final void serialize(l l0, OtableReadHomeDTO otableReadHomeDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableReadHomeDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableReadHomeDTO.write$Self$app_prodRelease(otableReadHomeDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableReadHomeDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableReadHomeDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String tableDescription;
    private final TableEntranceConditionDTO tableEntranceCondition;
    private final OtableHomeDTO tableHome;
    private final String tableName;
    private final TableTypeDTO tableType;

    static {
        OtableReadHomeDTO.Companion = new Companion(null);
    }

    public OtableReadHomeDTO(int v, TableTypeDTO tableTypeDTO0, String s, String s1, OtableHomeDTO otableHomeDTO0, TableEntranceConditionDTO tableEntranceConditionDTO0, D0 d00) {
        if(27 != (v & 27)) {
            t0.throwMissingFieldException(v, 27, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableType = tableTypeDTO0;
        this.tableName = s;
        this.tableDescription = (v & 4) == 0 ? "" : s1;
        this.tableHome = otableHomeDTO0;
        this.tableEntranceCondition = tableEntranceConditionDTO0;
    }

    public OtableReadHomeDTO(TableTypeDTO tableTypeDTO0, String s, String s1, OtableHomeDTO otableHomeDTO0, TableEntranceConditionDTO tableEntranceConditionDTO0) {
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        super();
        this.tableType = tableTypeDTO0;
        this.tableName = s;
        this.tableDescription = s1;
        this.tableHome = otableHomeDTO0;
        this.tableEntranceCondition = tableEntranceConditionDTO0;
    }

    public OtableReadHomeDTO(TableTypeDTO tableTypeDTO0, String s, String s1, OtableHomeDTO otableHomeDTO0, TableEntranceConditionDTO tableEntranceConditionDTO0, int v, s s2) {
        if((v & 4) != 0) {
            s1 = "";
        }
        this(tableTypeDTO0, s, s1, otableHomeDTO0, tableEntranceConditionDTO0);
    }

    public final TableTypeDTO component1() {
        return this.tableType;
    }

    public final String component2() {
        return this.tableName;
    }

    public final String component3() {
        return this.tableDescription;
    }

    public final OtableHomeDTO component4() {
        return this.tableHome;
    }

    public final TableEntranceConditionDTO component5() {
        return this.tableEntranceCondition;
    }

    public final OtableReadHomeDTO copy(TableTypeDTO tableTypeDTO0, String s, String s1, OtableHomeDTO otableHomeDTO0, TableEntranceConditionDTO tableEntranceConditionDTO0) {
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableDescription");
        return new OtableReadHomeDTO(tableTypeDTO0, s, s1, otableHomeDTO0, tableEntranceConditionDTO0);
    }

    public static OtableReadHomeDTO copy$default(OtableReadHomeDTO otableReadHomeDTO0, TableTypeDTO tableTypeDTO0, String s, String s1, OtableHomeDTO otableHomeDTO0, TableEntranceConditionDTO tableEntranceConditionDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            tableTypeDTO0 = otableReadHomeDTO0.tableType;
        }
        if((v & 2) != 0) {
            s = otableReadHomeDTO0.tableName;
        }
        if((v & 4) != 0) {
            s1 = otableReadHomeDTO0.tableDescription;
        }
        if((v & 8) != 0) {
            otableHomeDTO0 = otableReadHomeDTO0.tableHome;
        }
        if((v & 16) != 0) {
            tableEntranceConditionDTO0 = otableReadHomeDTO0.tableEntranceCondition;
        }
        return otableReadHomeDTO0.copy(tableTypeDTO0, s, s1, otableHomeDTO0, tableEntranceConditionDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableReadHomeDTO)) {
            return false;
        }
        if(this.tableType != ((OtableReadHomeDTO)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((OtableReadHomeDTO)object0).tableName)) {
            return false;
        }
        if(!A.areEqual(this.tableDescription, ((OtableReadHomeDTO)object0).tableDescription)) {
            return false;
        }
        return A.areEqual(this.tableHome, ((OtableReadHomeDTO)object0).tableHome) ? A.areEqual(this.tableEntranceCondition, ((OtableReadHomeDTO)object0).tableEntranceCondition) : false;
    }

    public final String getTableDescription() {
        return this.tableDescription;
    }

    public final TableEntranceConditionDTO getTableEntranceCondition() {
        return this.tableEntranceCondition;
    }

    public final OtableHomeDTO getTableHome() {
        return this.tableHome;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final TableTypeDTO getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(this.tableType.hashCode() * 0x1F, 0x1F, this.tableName), 0x1F, this.tableDescription);
        int v1 = 0;
        int v2 = this.tableHome == null ? 0 : this.tableHome.hashCode();
        TableEntranceConditionDTO tableEntranceConditionDTO0 = this.tableEntranceCondition;
        if(tableEntranceConditionDTO0 != null) {
            v1 = tableEntranceConditionDTO0.hashCode();
        }
        return (v + v2) * 0x1F + v1;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableReadHomeModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        OtableHomeModel otableHomeModel0 = this.tableHome == null ? null : this.tableHome.toModel();
        return this.tableEntranceCondition == null ? new OtableReadHomeModel(((TableTypeModel)a0), this.tableName, this.tableDescription, otableHomeModel0, null) : new OtableReadHomeModel(((TableTypeModel)a0), this.tableName, this.tableDescription, otableHomeModel0, this.tableEntranceCondition.toModel());
    }

    @Override
    public String toString() {
        return "OtableReadHomeDTO(tableType=" + this.tableType + ", tableName=" + this.tableName + ", tableDescription=" + this.tableDescription + ", tableHome=" + this.tableHome + ", tableEntranceCondition=" + this.tableEntranceCondition + ")";
    }

    public static final void write$Self$app_prodRelease(OtableReadHomeDTO otableReadHomeDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, TableTypeDTO.Companion, otableReadHomeDTO0.tableType);
        h0.encodeStringElement(r0, 1, otableReadHomeDTO0.tableName);
        if(h0.shouldEncodeElementDefault(r0, 2) || !A.areEqual(otableReadHomeDTO0.tableDescription, "")) {
            h0.encodeStringElement(r0, 2, otableReadHomeDTO0.tableDescription);
        }
        h0.encodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.OtableHomeDTO..serializer.INSTANCE, otableReadHomeDTO0.tableHome);
        h0.encodeNullableSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.TableEntranceConditionDTO..serializer.INSTANCE, otableReadHomeDTO0.tableEntranceCondition);
    }
}

