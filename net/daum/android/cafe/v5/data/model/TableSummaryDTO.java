package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.TableRestrictionStatusModel;
import net.daum.android.cafe.v5.domain.model.TableSummaryModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000245B;\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000B\u001A\u00020\f\u00A2\u0006\u0004\b\r\u0010\u000EBU\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\u0004\b\r\u0010\u0013J\b\u0010\u001E\u001A\u00020\u0002H\u0016J\t\u0010\u001F\u001A\u00020\u0004H\u00C6\u0003J\t\u0010 \u001A\u00020\u0006H\u00C6\u0003J\t\u0010!\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\"\u001A\u00020\tH\u00C6\u0003J\u000B\u0010#\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\t\u0010$\u001A\u00020\fH\u00C6\u0003JG\u0010%\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\t2\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000B\u001A\u00020\fH\u00C6\u0001J\u0013\u0010&\u001A\u00020\'2\b\u0010(\u001A\u0004\u0018\u00010)H\u00D6\u0003J\t\u0010*\u001A\u00020\u0010H\u00D6\u0001J\t\u0010+\u001A\u00020\u0006H\u00D6\u0001J%\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020\u00002\u0006\u0010/\u001A\u0002002\u0006\u00101\u001A\u000202H\u0001\u00A2\u0006\u0002\b3R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0013\u0010\n\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0017R\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001D\u00A8\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/TableSummaryModel;", "tableId", "", "name", "", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "noticePostId", "restrictionStatus", "Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getNoticePostId", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class TableSummaryDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/TableSummaryDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer tableSummaryDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = tableSummaryDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.TableSummaryDTO", tableSummaryDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("noticePostId", true);
            pluginGeneratedSerialDescriptor0.addElement("restrictionStatus", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(I0.INSTANCE);
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, TableTypeDTO.Companion, b0, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final TableSummaryDTO deserialize(j j0) {
            long v2;
            int v1;
            String s6;
            String s5;
            TableTypeDTO tableTypeDTO1;
            TableRestrictionStatusDTO tableRestrictionStatusDTO0;
            String s4;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                TableTypeDTO tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 3, TableTypeDTO.Companion, null);
                String s3 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, null);
                s4 = s1;
                tableRestrictionStatusDTO0 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 5, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, null);
                tableTypeDTO1 = tableTypeDTO0;
                s5 = s3;
                s6 = s2;
                v1 = 0x3F;
                v2 = v;
            }
            else {
                int v3 = 0;
                String s7 = null;
                TableRestrictionStatusDTO tableRestrictionStatusDTO1 = null;
                long v4 = 0L;
                String s8 = null;
                TableTypeDTO tableTypeDTO2 = null;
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
                            s8 = f0.decodeStringElement(r0, 2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            tableTypeDTO2 = (TableTypeDTO)f0.decodeSerializableElement(r0, 3, TableTypeDTO.Companion, tableTypeDTO2);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            s7 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, s7);
                            v3 |= 16;
                            break;
                        }
                        case 5: {
                            tableRestrictionStatusDTO1 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 5, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, tableRestrictionStatusDTO1);
                            v3 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                s4 = s;
                s6 = s8;
                tableTypeDTO1 = tableTypeDTO2;
                s5 = s7;
                tableRestrictionStatusDTO0 = tableRestrictionStatusDTO1;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new TableSummaryDTO(v1, v2, s4, s6, tableTypeDTO1, s5, tableRestrictionStatusDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((TableSummaryDTO)object0));
        }

        public final void serialize(l l0, TableSummaryDTO tableSummaryDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(tableSummaryDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            TableSummaryDTO.write$Self$app_prodRelease(tableSummaryDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String imageUrl;
    private final String name;
    private final String noticePostId;
    private final TableRestrictionStatusDTO restrictionStatus;
    private final long tableId;
    private final TableTypeDTO tableType;

    static {
        TableSummaryDTO.Companion = new Companion(null);
    }

    public TableSummaryDTO(int v, long v1, String s, String s1, TableTypeDTO tableTypeDTO0, String s2, TableRestrictionStatusDTO tableRestrictionStatusDTO0, D0 d00) {
        if(0x2F != (v & 0x2F)) {
            t0.throwMissingFieldException(v, 0x2F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.name = s;
        this.imageUrl = s1;
        this.tableType = tableTypeDTO0;
        this.noticePostId = (v & 16) == 0 ? null : s2;
        this.restrictionStatus = tableRestrictionStatusDTO0;
    }

    public TableSummaryDTO(long v, String s, String s1, TableTypeDTO tableTypeDTO0, String s2, TableRestrictionStatusDTO tableRestrictionStatusDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.imageUrl = s1;
        this.tableType = tableTypeDTO0;
        this.noticePostId = s2;
        this.restrictionStatus = tableRestrictionStatusDTO0;
    }

    public TableSummaryDTO(long v, String s, String s1, TableTypeDTO tableTypeDTO0, String s2, TableRestrictionStatusDTO tableRestrictionStatusDTO0, int v1, s s3) {
        this(v, s, s1, tableTypeDTO0, ((v1 & 16) == 0 ? s2 : null), tableRestrictionStatusDTO0);
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final TableTypeDTO component4() {
        return this.tableType;
    }

    public final String component5() {
        return this.noticePostId;
    }

    public final TableRestrictionStatusDTO component6() {
        return this.restrictionStatus;
    }

    public final TableSummaryDTO copy(long v, String s, String s1, TableTypeDTO tableTypeDTO0, String s2, TableRestrictionStatusDTO tableRestrictionStatusDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        return new TableSummaryDTO(v, s, s1, tableTypeDTO0, s2, tableRestrictionStatusDTO0);
    }

    public static TableSummaryDTO copy$default(TableSummaryDTO tableSummaryDTO0, long v, String s, String s1, TableTypeDTO tableTypeDTO0, String s2, TableRestrictionStatusDTO tableRestrictionStatusDTO0, int v1, Object object0) {
        long v2 = (v1 & 1) == 0 ? v : tableSummaryDTO0.tableId;
        String s3 = (v1 & 2) == 0 ? s : tableSummaryDTO0.name;
        String s4 = (v1 & 4) == 0 ? s1 : tableSummaryDTO0.imageUrl;
        TableTypeDTO tableTypeDTO1 = (v1 & 8) == 0 ? tableTypeDTO0 : tableSummaryDTO0.tableType;
        String s5 = (v1 & 16) == 0 ? s2 : tableSummaryDTO0.noticePostId;
        return (v1 & 0x20) == 0 ? tableSummaryDTO0.copy(v2, s3, s4, tableTypeDTO1, s5, tableRestrictionStatusDTO0) : tableSummaryDTO0.copy(v2, s3, s4, tableTypeDTO1, s5, tableSummaryDTO0.restrictionStatus);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof TableSummaryDTO)) {
            return false;
        }
        if(this.tableId != ((TableSummaryDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((TableSummaryDTO)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((TableSummaryDTO)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((TableSummaryDTO)object0).tableType) {
            return false;
        }
        return A.areEqual(this.noticePostId, ((TableSummaryDTO)object0).noticePostId) ? A.areEqual(this.restrictionStatus, ((TableSummaryDTO)object0).restrictionStatus) : false;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNoticePostId() {
        return this.noticePostId;
    }

    public final TableRestrictionStatusDTO getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeDTO getTableType() {
        return this.tableType;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.imageUrl);
        int v1 = this.tableType.hashCode();
        return this.noticePostId == null ? this.restrictionStatus.hashCode() + (v1 + v) * 961 : this.restrictionStatus.hashCode() + ((v1 + v) * 0x1F + this.noticePostId.hashCode()) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public TableSummaryModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        TableRestrictionStatusModel tableRestrictionStatusModel0 = this.restrictionStatus.toModel();
        return new TableSummaryModel(this.tableId, this.name, this.imageUrl, ((TableTypeModel)a0), this.noticePostId, tableRestrictionStatusModel0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("TableSummaryDTO(tableId=", this.tableId, ", name=", this.name);
        stringBuilder0.append(", imageUrl=");
        stringBuilder0.append(this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", noticePostId=");
        stringBuilder0.append(this.noticePostId);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(TableSummaryDTO tableSummaryDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, tableSummaryDTO0.tableId);
        h0.encodeStringElement(r0, 1, tableSummaryDTO0.name);
        h0.encodeStringElement(r0, 2, tableSummaryDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 3, TableTypeDTO.Companion, tableSummaryDTO0.tableType);
        if(h0.shouldEncodeElementDefault(r0, 4) || tableSummaryDTO0.noticePostId != null) {
            h0.encodeNullableSerializableElement(r0, 4, I0.INSTANCE, tableSummaryDTO0.noticePostId);
        }
        h0.encodeSerializableElement(r0, 5, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, tableSummaryDTO0.restrictionStatus);
    }
}

