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
import net.daum.android.cafe.v5.domain.model.OtableRecommendNameModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001F B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nB7\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\t\u0010\u000FJ\b\u0010\u0016\u001A\u00020\u0002H\u0016J%\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u00002\u0006\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u001DH\u0001¢\u0006\u0002\b\u001ER\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableRecommendNameDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableRecommendNameModel;", "tableId", "", "name", "", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "<init>", "(JLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableRecommendNameDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableRecommendNameDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableRecommendNameDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableRecommendNameDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableRecommendNameDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableRecommendNameDTO", otableRecommendNameDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{d0.INSTANCE, I0.INSTANCE, TableTypeDTO.Companion};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableRecommendNameDTO deserialize(j j0) {
            long v2;
            int v1;
            TableTypeDTO tableTypeDTO0;
            String s1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                s1 = f0.decodeStringElement(r0, 1);
                tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 2, TableTypeDTO.Companion, null);
                v1 = 7;
                v2 = v;
            }
            else {
                int v3 = 0;
                long v4 = 0L;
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
                            tableTypeDTO1 = (TableTypeDTO)f0.decodeSerializableElement(r0, 2, TableTypeDTO.Companion, tableTypeDTO1);
                            v3 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                s1 = s;
                tableTypeDTO0 = tableTypeDTO1;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new OtableRecommendNameDTO(v1, v2, s1, tableTypeDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableRecommendNameDTO)object0));
        }

        public final void serialize(l l0, OtableRecommendNameDTO otableRecommendNameDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableRecommendNameDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableRecommendNameDTO.write$Self$app_prodRelease(otableRecommendNameDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableRecommendNameDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableRecommendNameDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String name;
    private final long tableId;
    private final TableTypeDTO tableType;

    static {
        OtableRecommendNameDTO.Companion = new Companion(null);
    }

    public OtableRecommendNameDTO(int v, long v1, String s, TableTypeDTO tableTypeDTO0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.name = s;
        this.tableType = tableTypeDTO0;
    }

    public OtableRecommendNameDTO(long v, String s, TableTypeDTO tableTypeDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        super();
        this.tableId = v;
        this.name = s;
        this.tableType = tableTypeDTO0;
    }

    public final String getName() {
        return this.name;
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

    public OtableRecommendNameModel toModel() {
        TableTypeModel tableTypeModel0 = (TableTypeModel)this.tableType.toModel();
        return new OtableRecommendNameModel(this.tableId, this.name, tableTypeModel0);
    }

    public static final void write$Self$app_prodRelease(OtableRecommendNameDTO otableRecommendNameDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, otableRecommendNameDTO0.tableId);
        h0.encodeStringElement(r0, 1, otableRecommendNameDTO0.name);
        h0.encodeSerializableElement(r0, 2, TableTypeDTO.Companion, otableRecommendNameDTO0.tableType);
    }
}

