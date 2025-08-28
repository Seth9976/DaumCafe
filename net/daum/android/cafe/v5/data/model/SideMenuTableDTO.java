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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.SideMenuTableModel;
import net.daum.android.cafe.v5.domain.model.TableRestrictionStatusModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B/\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rBK\b\u0010\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\b\u0010\u001C\u001A\u00020\u0002H\u0016J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001B¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SideMenuTableDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SideMenuTableModel;", "tableId", "", "name", "", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "restrictionStatus", "Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class SideMenuTableDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/SideMenuTableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/SideMenuTableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer sideMenuTableDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = sideMenuTableDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.SideMenuTableDTO", sideMenuTableDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("restrictionStatus", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, TableTypeDTO.Companion, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final SideMenuTableDTO deserialize(j j0) {
            long v2;
            int v1;
            String s4;
            TableRestrictionStatusDTO tableRestrictionStatusDTO0;
            TableTypeDTO tableTypeDTO0;
            String s3;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                s3 = s1;
                tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 3, TableTypeDTO.Companion, null);
                tableRestrictionStatusDTO0 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, null);
                s4 = s2;
                v1 = 0x1F;
                v2 = v;
            }
            else {
                int v3 = 0;
                TableRestrictionStatusDTO tableRestrictionStatusDTO1 = null;
                long v4 = 0L;
                String s5 = null;
                TableTypeDTO tableTypeDTO1 = null;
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
                            s5 = f0.decodeStringElement(r0, 2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            tableTypeDTO1 = (TableTypeDTO)f0.decodeSerializableElement(r0, 3, TableTypeDTO.Companion, tableTypeDTO1);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            tableRestrictionStatusDTO1 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, tableRestrictionStatusDTO1);
                            v3 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                s3 = s;
                s4 = s5;
                tableTypeDTO0 = tableTypeDTO1;
                tableRestrictionStatusDTO0 = tableRestrictionStatusDTO1;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new SideMenuTableDTO(v1, v2, s3, s4, tableTypeDTO0, tableRestrictionStatusDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((SideMenuTableDTO)object0));
        }

        public final void serialize(l l0, SideMenuTableDTO sideMenuTableDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(sideMenuTableDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            SideMenuTableDTO.write$Self$app_prodRelease(sideMenuTableDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SideMenuTableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/SideMenuTableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final TableRestrictionStatusDTO restrictionStatus;
    private final long tableId;
    private final TableTypeDTO tableType;

    static {
        SideMenuTableDTO.Companion = new Companion(null);
    }

    public SideMenuTableDTO(int v, long v1, String s, String s1, TableTypeDTO tableTypeDTO0, TableRestrictionStatusDTO tableRestrictionStatusDTO0, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.name = s;
        this.imageUrl = s1;
        this.tableType = tableTypeDTO0;
        this.restrictionStatus = tableRestrictionStatusDTO0;
    }

    public SideMenuTableDTO(long v, String s, String s1, TableTypeDTO tableTypeDTO0, TableRestrictionStatusDTO tableRestrictionStatusDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.imageUrl = s1;
        this.tableType = tableTypeDTO0;
        this.restrictionStatus = tableRestrictionStatusDTO0;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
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

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public SideMenuTableModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        TableRestrictionStatusModel tableRestrictionStatusModel0 = this.restrictionStatus.toModel();
        return new SideMenuTableModel(this.tableId, this.name, this.imageUrl, ((TableTypeModel)a0), tableRestrictionStatusModel0);
    }

    public static final void write$Self$app_prodRelease(SideMenuTableDTO sideMenuTableDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, sideMenuTableDTO0.tableId);
        h0.encodeStringElement(r0, 1, sideMenuTableDTO0.name);
        h0.encodeStringElement(r0, 2, sideMenuTableDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 3, TableTypeDTO.Companion, sideMenuTableDTO0.tableType);
        h0.encodeSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, sideMenuTableDTO0.restrictionStatus);
    }
}

