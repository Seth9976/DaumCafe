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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.TableEntranceConditionModel;
import net.daum.android.cafe.v5.domain.model.TableJoinConditionOfUserModel;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002+,B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\n\u0010\u000BB=\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F¢\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0017\u001A\u00020\u0002H\u0016J\t\u0010\u0018\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0006HÆ\u0003J\t\u0010\u001A\u001A\u00020\bHÆ\u0003J\t\u0010\u001B\u001A\u00020\bHÆ\u0003J1\u0010\u001C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\bHÆ\u0001J\u0013\u0010\u001D\u001A\u00020\b2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FHÖ\u0003J\t\u0010 \u001A\u00020\rHÖ\u0001J\t\u0010!\u001A\u00020\"HÖ\u0001J%\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020\u00002\u0006\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020)H\u0001¢\u0006\u0002\b*R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\u0016¨\u0006-"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableEntranceConditionDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableEntranceConditionModel;", "tableId", "", "tableJoinConditionOfUser", "Lnet/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO;", "canEnter", "", "isJoinedTable", "<init>", "(JLnet/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLnet/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getTableJoinConditionOfUser", "()Lnet/daum/android/cafe/v5/data/model/TableJoinConditionOfUserDTO;", "getCanEnter", "()Z", "toModel", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class TableEntranceConditionDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/TableEntranceConditionDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableEntranceConditionDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer tableEntranceConditionDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = tableEntranceConditionDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.TableEntranceConditionDTO", tableEntranceConditionDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableJoinConditionOfUser", false);
            pluginGeneratedSerialDescriptor0.addElement("canEnter", false);
            pluginGeneratedSerialDescriptor0.addElement("isJoinedTable", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{d0.INSTANCE, net.daum.android.cafe.v5.data.model.TableJoinConditionOfUserDTO..serializer.INSTANCE, i.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final TableEntranceConditionDTO deserialize(j j0) {
            long v2;
            int v1;
            boolean z2;
            boolean z1;
            TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO0 = (TableJoinConditionOfUserDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableJoinConditionOfUserDTO..serializer.INSTANCE, null);
                boolean z = f0.decodeBooleanElement(r0, 2);
                tableJoinConditionOfUserDTO1 = tableJoinConditionOfUserDTO0;
                z1 = f0.decodeBooleanElement(r0, 3);
                z2 = z;
                v1 = 15;
                v2 = v;
            }
            else {
                boolean z3 = false;
                long v3 = 0L;
                int v4 = 0;
                TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO2 = null;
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
                            v3 = f0.decodeLongElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            tableJoinConditionOfUserDTO2 = (TableJoinConditionOfUserDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableJoinConditionOfUserDTO..serializer.INSTANCE, tableJoinConditionOfUserDTO2);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            z4 = f0.decodeBooleanElement(r0, 2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            z3 = f0.decodeBooleanElement(r0, 3);
                            v4 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                z1 = z3;
                z2 = z4;
                v1 = v4;
                tableJoinConditionOfUserDTO1 = tableJoinConditionOfUserDTO2;
                v2 = v3;
            }
            f0.endStructure(r0);
            return new TableEntranceConditionDTO(v1, v2, tableJoinConditionOfUserDTO1, z2, z1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((TableEntranceConditionDTO)object0));
        }

        public final void serialize(l l0, TableEntranceConditionDTO tableEntranceConditionDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(tableEntranceConditionDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            TableEntranceConditionDTO.write$Self$app_prodRelease(tableEntranceConditionDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableEntranceConditionDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableEntranceConditionDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean canEnter;
    private final boolean isJoinedTable;
    private final long tableId;
    private final TableJoinConditionOfUserDTO tableJoinConditionOfUser;

    static {
        TableEntranceConditionDTO.Companion = new Companion(null);
    }

    public TableEntranceConditionDTO(int v, long v1, TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO0, boolean z, boolean z1, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.tableJoinConditionOfUser = tableJoinConditionOfUserDTO0;
        this.canEnter = z;
        this.isJoinedTable = z1;
    }

    public TableEntranceConditionDTO(long v, TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO0, boolean z, boolean z1) {
        A.checkNotNullParameter(tableJoinConditionOfUserDTO0, "tableJoinConditionOfUser");
        super();
        this.tableId = v;
        this.tableJoinConditionOfUser = tableJoinConditionOfUserDTO0;
        this.canEnter = z;
        this.isJoinedTable = z1;
    }

    public final long component1() {
        return this.tableId;
    }

    public final TableJoinConditionOfUserDTO component2() {
        return this.tableJoinConditionOfUser;
    }

    public final boolean component3() {
        return this.canEnter;
    }

    public final boolean component4() {
        return this.isJoinedTable;
    }

    public final TableEntranceConditionDTO copy(long v, TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO0, boolean z, boolean z1) {
        A.checkNotNullParameter(tableJoinConditionOfUserDTO0, "tableJoinConditionOfUser");
        return new TableEntranceConditionDTO(v, tableJoinConditionOfUserDTO0, z, z1);
    }

    public static TableEntranceConditionDTO copy$default(TableEntranceConditionDTO tableEntranceConditionDTO0, long v, TableJoinConditionOfUserDTO tableJoinConditionOfUserDTO0, boolean z, boolean z1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = tableEntranceConditionDTO0.tableId;
        }
        if((v1 & 2) != 0) {
            tableJoinConditionOfUserDTO0 = tableEntranceConditionDTO0.tableJoinConditionOfUser;
        }
        if((v1 & 4) != 0) {
            z = tableEntranceConditionDTO0.canEnter;
        }
        if((v1 & 8) != 0) {
            z1 = tableEntranceConditionDTO0.isJoinedTable;
        }
        return tableEntranceConditionDTO0.copy(v, tableJoinConditionOfUserDTO0, z, z1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableEntranceConditionDTO)) {
            return false;
        }
        if(this.tableId != ((TableEntranceConditionDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.tableJoinConditionOfUser, ((TableEntranceConditionDTO)object0).tableJoinConditionOfUser)) {
            return false;
        }
        return this.canEnter == ((TableEntranceConditionDTO)object0).canEnter ? this.isJoinedTable == ((TableEntranceConditionDTO)object0).isJoinedTable : false;
    }

    public final boolean getCanEnter() {
        return this.canEnter;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableJoinConditionOfUserDTO getTableJoinConditionOfUser() {
        return this.tableJoinConditionOfUser;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isJoinedTable) + j0.f((this.tableJoinConditionOfUser.hashCode() + Long.hashCode(this.tableId) * 0x1F) * 0x1F, 0x1F, this.canEnter);
    }

    public final boolean isJoinedTable() {
        return this.isJoinedTable;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public TableEntranceConditionModel toModel() {
        TableJoinConditionOfUserModel tableJoinConditionOfUserModel0 = this.tableJoinConditionOfUser.toModel();
        return new TableEntranceConditionModel(this.tableId, tableJoinConditionOfUserModel0, this.canEnter, this.isJoinedTable);
    }

    @Override
    public String toString() {
        return "TableEntranceConditionDTO(tableId=" + this.tableId + ", tableJoinConditionOfUser=" + this.tableJoinConditionOfUser + ", canEnter=" + this.canEnter + ", isJoinedTable=" + this.isJoinedTable + ")";
    }

    public static final void write$Self$app_prodRelease(TableEntranceConditionDTO tableEntranceConditionDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, tableEntranceConditionDTO0.tableId);
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.TableJoinConditionOfUserDTO..serializer.INSTANCE, tableEntranceConditionDTO0.tableJoinConditionOfUser);
        h0.encodeBooleanElement(r0, 2, tableEntranceConditionDTO0.canEnter);
        h0.encodeBooleanElement(r0, 3, tableEntranceConditionDTO0.isJoinedTable);
    }
}

