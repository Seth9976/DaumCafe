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
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.TableRestrictedTypeModel;
import net.daum.android.cafe.v5.domain.model.TableRestrictionStatusModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B¢\u0006\u0004\b\u0006\u0010\fJ\b\u0010\u0010\u001A\u00020\u0002H\u0016J\t\u0010\u0011\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001A\u00020\u0004HÆ\u0003J\u001D\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0004HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\tHÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001J%\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u000E¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableRestrictionStatusModel;", "table", "Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;", "tableItems", "<init>", "(Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTable", "()Lnet/daum/android/cafe/v5/data/model/TableRestrictedTypeDTO;", "getTableItems", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class TableRestrictionStatusDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer tableRestrictionStatusDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = tableRestrictionStatusDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO", tableRestrictionStatusDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("table", false);
            pluginGeneratedSerialDescriptor0.addElement("tableItems", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = TableRestrictionStatusDTO.$childSerializers;
            return new b[]{arr_l[0].getValue(), arr_l[1].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final TableRestrictionStatusDTO deserialize(j j0) {
            int v;
            TableRestrictedTypeDTO tableRestrictedTypeDTO1;
            TableRestrictedTypeDTO tableRestrictedTypeDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = TableRestrictionStatusDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                tableRestrictedTypeDTO0 = (TableRestrictedTypeDTO)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                tableRestrictedTypeDTO1 = (TableRestrictedTypeDTO)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                v = 3;
            }
            else {
                int v1 = 0;
                TableRestrictedTypeDTO tableRestrictedTypeDTO2 = null;
                TableRestrictedTypeDTO tableRestrictedTypeDTO3 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            tableRestrictedTypeDTO3 = (TableRestrictedTypeDTO)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), tableRestrictedTypeDTO3);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            tableRestrictedTypeDTO2 = (TableRestrictedTypeDTO)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), tableRestrictedTypeDTO2);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                tableRestrictedTypeDTO1 = tableRestrictedTypeDTO2;
                tableRestrictedTypeDTO0 = tableRestrictedTypeDTO3;
                v = v1;
            }
            f0.endStructure(r0);
            return new TableRestrictionStatusDTO(v, tableRestrictedTypeDTO0, tableRestrictedTypeDTO1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((TableRestrictionStatusDTO)object0));
        }

        public final void serialize(J8.l l0, TableRestrictionStatusDTO tableRestrictionStatusDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(tableRestrictionStatusDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            TableRestrictionStatusDTO.write$Self$app_prodRelease(tableRestrictionStatusDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final TableRestrictedTypeDTO table;
    private final TableRestrictedTypeDTO tableItems;

    static {
        TableRestrictionStatusDTO.Companion = new Companion(null);
        d d0 = new d(2);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, d0);
        d d1 = new d(3);
        TableRestrictionStatusDTO.$childSerializers = new l[]{l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, d1)};
    }

    public TableRestrictionStatusDTO(int v, TableRestrictedTypeDTO tableRestrictedTypeDTO0, TableRestrictedTypeDTO tableRestrictedTypeDTO1, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.table = tableRestrictedTypeDTO0;
        this.tableItems = tableRestrictedTypeDTO1;
    }

    public TableRestrictionStatusDTO(TableRestrictedTypeDTO tableRestrictedTypeDTO0, TableRestrictedTypeDTO tableRestrictedTypeDTO1) {
        A.checkNotNullParameter(tableRestrictedTypeDTO0, "table");
        A.checkNotNullParameter(tableRestrictedTypeDTO1, "tableItems");
        super();
        this.table = tableRestrictedTypeDTO0;
        this.tableItems = tableRestrictedTypeDTO1;
    }

    private static final b _childSerializers$_anonymous_() {
        return TableRestrictedTypeDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return TableRestrictedTypeDTO.Companion.serializer();
    }

    public final TableRestrictedTypeDTO component1() {
        return this.table;
    }

    public final TableRestrictedTypeDTO component2() {
        return this.tableItems;
    }

    public final TableRestrictionStatusDTO copy(TableRestrictedTypeDTO tableRestrictedTypeDTO0, TableRestrictedTypeDTO tableRestrictedTypeDTO1) {
        A.checkNotNullParameter(tableRestrictedTypeDTO0, "table");
        A.checkNotNullParameter(tableRestrictedTypeDTO1, "tableItems");
        return new TableRestrictionStatusDTO(tableRestrictedTypeDTO0, tableRestrictedTypeDTO1);
    }

    public static TableRestrictionStatusDTO copy$default(TableRestrictionStatusDTO tableRestrictionStatusDTO0, TableRestrictedTypeDTO tableRestrictedTypeDTO0, TableRestrictedTypeDTO tableRestrictedTypeDTO1, int v, Object object0) {
        if((v & 1) != 0) {
            tableRestrictedTypeDTO0 = tableRestrictionStatusDTO0.table;
        }
        if((v & 2) != 0) {
            tableRestrictedTypeDTO1 = tableRestrictionStatusDTO0.tableItems;
        }
        return tableRestrictionStatusDTO0.copy(tableRestrictedTypeDTO0, tableRestrictedTypeDTO1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableRestrictionStatusDTO)) {
            return false;
        }
        return this.table == ((TableRestrictionStatusDTO)object0).table ? this.tableItems == ((TableRestrictionStatusDTO)object0).tableItems : false;
    }

    public final TableRestrictedTypeDTO getTable() {
        return this.table;
    }

    public final TableRestrictedTypeDTO getTableItems() {
        return this.tableItems;
    }

    @Override
    public int hashCode() {
        return this.tableItems.hashCode() + this.table.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public TableRestrictionStatusModel toModel() {
        return new TableRestrictionStatusModel(((TableRestrictedTypeModel)this.table.toModel()), ((TableRestrictedTypeModel)this.tableItems.toModel()));
    }

    @Override
    public String toString() {
        return "TableRestrictionStatusDTO(table=" + this.table + ", tableItems=" + this.tableItems + ")";
    }

    public static final void write$Self$app_prodRelease(TableRestrictionStatusDTO tableRestrictionStatusDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)TableRestrictionStatusDTO.$childSerializers[0].getValue()), tableRestrictionStatusDTO0.table);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)TableRestrictionStatusDTO.$childSerializers[1].getValue()), tableRestrictionStatusDTO0.tableItems);
    }
}

