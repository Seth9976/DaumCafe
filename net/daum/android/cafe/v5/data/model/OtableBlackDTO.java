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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableBlackModel;
import net.daum.android.cafe.v5.domain.model.OtableBlackTypeModel;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB-\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\u001D\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\nHÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableBlackDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableBlackModel;", "tableId", "", "type", "Lnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;", "<init>", "(JLnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getType", "()Lnet/daum/android/cafe/v5/data/model/OtableBlackTypeDTO;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableBlackDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableBlackDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableBlackDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableBlackDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableBlackDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableBlackDTO", otableBlackDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtableBlackDTO.$childSerializers;
            return new b[]{d0.INSTANCE, arr_l[1].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableBlackDTO deserialize(j j0) {
            int v1;
            OtableBlackTypeDTO otableBlackTypeDTO1;
            long v;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableBlackDTO.$childSerializers;
            OtableBlackTypeDTO otableBlackTypeDTO0 = null;
            if(f0.decodeSequentially()) {
                v = f0.decodeLongElement(r0, 0);
                otableBlackTypeDTO1 = (OtableBlackTypeDTO)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                v1 = 3;
            }
            else {
                v = 0L;
                int v2 = 0;
                boolean z = true;
                while(z) {
                    int v3 = f0.decodeElementIndex(r0);
                    switch(v3) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v = f0.decodeLongElement(r0, 0);
                            v2 |= 1;
                            break;
                        }
                        case 1: {
                            otableBlackTypeDTO0 = (OtableBlackTypeDTO)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), otableBlackTypeDTO0);
                            v2 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v3);
                        }
                    }
                }
                v1 = v2;
                otableBlackTypeDTO1 = otableBlackTypeDTO0;
            }
            f0.endStructure(r0);
            return new OtableBlackDTO(v1, v, otableBlackTypeDTO1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableBlackDTO)object0));
        }

        public final void serialize(J8.l l0, OtableBlackDTO otableBlackDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableBlackDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableBlackDTO.write$Self$app_prodRelease(otableBlackDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableBlackDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableBlackDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final long tableId;
    private final OtableBlackTypeDTO type;

    static {
        OtableBlackDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(2);
        OtableBlackDTO.$childSerializers = new l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, b0)};
    }

    public OtableBlackDTO(int v, long v1, OtableBlackTypeDTO otableBlackTypeDTO0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.type = otableBlackTypeDTO0;
    }

    public OtableBlackDTO(long v, OtableBlackTypeDTO otableBlackTypeDTO0) {
        A.checkNotNullParameter(otableBlackTypeDTO0, "type");
        super();
        this.tableId = v;
        this.type = otableBlackTypeDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return OtableBlackTypeDTO.Companion.serializer();
    }

    public final long component1() {
        return this.tableId;
    }

    public final OtableBlackTypeDTO component2() {
        return this.type;
    }

    public final OtableBlackDTO copy(long v, OtableBlackTypeDTO otableBlackTypeDTO0) {
        A.checkNotNullParameter(otableBlackTypeDTO0, "type");
        return new OtableBlackDTO(v, otableBlackTypeDTO0);
    }

    public static OtableBlackDTO copy$default(OtableBlackDTO otableBlackDTO0, long v, OtableBlackTypeDTO otableBlackTypeDTO0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otableBlackDTO0.tableId;
        }
        if((v1 & 2) != 0) {
            otableBlackTypeDTO0 = otableBlackDTO0.type;
        }
        return otableBlackDTO0.copy(v, otableBlackTypeDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableBlackDTO)) {
            return false;
        }
        return this.tableId == ((OtableBlackDTO)object0).tableId ? this.type == ((OtableBlackDTO)object0).type : false;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final OtableBlackTypeDTO getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode() + Long.hashCode(this.tableId) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableBlackModel toModel() {
        OtableBlackTypeModel otableBlackTypeModel0 = (OtableBlackTypeModel)this.type.toModel();
        return new OtableBlackModel(this.tableId, otableBlackTypeModel0);
    }

    @Override
    public String toString() {
        return "OtableBlackDTO(tableId=" + this.tableId + ", type=" + this.type + ")";
    }

    public static final void write$Self$app_prodRelease(OtableBlackDTO otableBlackDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, otableBlackDTO0.tableId);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)OtableBlackDTO.$childSerializers[1].getValue()), otableBlackDTO0.type);
    }
}

