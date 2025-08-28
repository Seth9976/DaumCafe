package net.daum.android.cafe.v5.data.model.request;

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
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.C;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.model.request.OtableBlackRequestModel;
import net.daum.android.cafe.v5.presentation.model.OtableBlackType;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001D2\u00020\u0001:\u0002\u001D\u001EB\u000F\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\nJ\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u0013\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u0003HÆ\u0001J\u0013\u0010\u000F\u001A\u00020\u00102\b\u0010\u0011\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001A\u00020\u0007HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J%\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00002\u0006\u0010\u0018\u001A\u00020\u00192\u0006\u0010\u001A\u001A\u00020\u001BH\u0001¢\u0006\u0002\b\u001CR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u001F"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/OtableBlackRequestDTO;", "", "type", "Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/presentation/model/OtableBlackType;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Lnet/daum/android/cafe/v5/presentation/model/OtableBlackType;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableBlackRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/OtableBlackRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/OtableBlackRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableBlackRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableBlackRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.OtableBlackRequestDTO", otableBlackRequestDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{OtableBlackRequestDTO.$childSerializers[0].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableBlackRequestDTO deserialize(j j0) {
            OtableBlackType otableBlackType0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableBlackRequestDTO.$childSerializers;
            int v = 1;
            if(f0.decodeSequentially()) {
                otableBlackType0 = (OtableBlackType)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), null);
            }
            else {
                int v1 = 0;
                OtableBlackType otableBlackType1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            otableBlackType1 = (OtableBlackType)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), otableBlackType1);
                            v1 = 1;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                otableBlackType0 = otableBlackType1;
                v = v1;
            }
            f0.endStructure(r0);
            return new OtableBlackRequestDTO(v, otableBlackType0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableBlackRequestDTO)object0));
        }

        public final void serialize(J8.l l0, OtableBlackRequestDTO otableBlackRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableBlackRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableBlackRequestDTO.write$Self$app_prodRelease(otableBlackRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/OtableBlackRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/OtableBlackRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/OtableBlackRequestDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(net.daum.android.cafe.v5.domain.base.b b0) {
            return this.from(((OtableBlackRequestModel)b0));
        }

        public OtableBlackRequestDTO from(OtableBlackRequestModel otableBlackRequestModel0) {
            A.checkNotNullParameter(otableBlackRequestModel0, "requestModel");
            return new OtableBlackRequestDTO(otableBlackRequestModel0.getType());
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final OtableBlackType type;

    static {
        OtableBlackRequestDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(29);
        OtableBlackRequestDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public OtableBlackRequestDTO(int v, OtableBlackType otableBlackType0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.type = otableBlackType0;
    }

    public OtableBlackRequestDTO(OtableBlackType otableBlackType0) {
        A.checkNotNullParameter(otableBlackType0, "type");
        super();
        this.type = otableBlackType0;
    }

    private static final b _childSerializers$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.presentation.model.OtableBlackType", OtableBlackType.values());
    }

    public static b a() {
        return OtableBlackRequestDTO._childSerializers$_anonymous_();
    }

    public final OtableBlackType component1() {
        return this.type;
    }

    public final OtableBlackRequestDTO copy(OtableBlackType otableBlackType0) {
        A.checkNotNullParameter(otableBlackType0, "type");
        return new OtableBlackRequestDTO(otableBlackType0);
    }

    public static OtableBlackRequestDTO copy$default(OtableBlackRequestDTO otableBlackRequestDTO0, OtableBlackType otableBlackType0, int v, Object object0) {
        if((v & 1) != 0) {
            otableBlackType0 = otableBlackRequestDTO0.type;
        }
        return otableBlackRequestDTO0.copy(otableBlackType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof OtableBlackRequestDTO ? this.type == ((OtableBlackRequestDTO)object0).type : false;
    }

    public final OtableBlackType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        return this.type.hashCode();
    }

    @Override
    public String toString() {
        return "OtableBlackRequestDTO(type=" + this.type + ")";
    }

    public static final void write$Self$app_prodRelease(OtableBlackRequestDTO otableBlackRequestDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)OtableBlackRequestDTO.$childSerializers[0].getValue()), otableBlackRequestDTO0.type);
    }
}

