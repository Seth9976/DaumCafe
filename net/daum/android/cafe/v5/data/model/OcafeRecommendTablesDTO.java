package net.daum.android.cafe.v5.data.model;

import I8.a;
import J8.h;
import J8.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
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
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel.RecommendTablesItemModel;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000BJ\b\u0010\u000E\u001A\u00020\u000FH\u0016J%\u0010\u0010\u001A\u00020\u00112\u0006\u0010\u0012\u001A\u00020\u00002\u0006\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00020\u0016H\u0001¢\u0006\u0002\b\u0017R\u0019\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "recommendTables", "", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTableDTO;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRecommendTables", "()Ljava/util/List;", "toModel", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemModel$RecommendTablesItemModel;", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeRecommendTablesDTO extends OcafeMainHomeItemDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeRecommendTablesDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeRecommendTablesDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeRecommendTablesDTO", ocafeRecommendTablesDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("recommendTables", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{a.getNullable(((b)OcafeRecommendTablesDTO.$childSerializers[0].getValue()))};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeRecommendTablesDTO deserialize(j j0) {
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeRecommendTablesDTO.$childSerializers;
            int v = 1;
            if(f0.decodeSequentially()) {
                list0 = (List)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
            }
            else {
                int v1 = 0;
                List list1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            list1 = (List)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list1);
                            v1 = 1;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                list0 = list1;
                v = v1;
            }
            f0.endStructure(r0);
            return new OcafeRecommendTablesDTO(v, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeRecommendTablesDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeRecommendTablesDTO ocafeRecommendTablesDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeRecommendTablesDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeRecommendTablesDTO.write$Self$app_prodRelease(ocafeRecommendTablesDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablesDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List recommendTables;

    static {
        OcafeRecommendTablesDTO.Companion = new Companion(null);
        OcafeRecommendTablesDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(19);
        OcafeRecommendTablesDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public OcafeRecommendTablesDTO() {
        this(null, 1, null);
    }

    public OcafeRecommendTablesDTO(int v, List list0, D0 d00) {
        super(null);
        if((v & 1) == 0) {
            this.recommendTables = null;
            return;
        }
        this.recommendTables = list0;
    }

    public OcafeRecommendTablesDTO(List list0) {
        super(null);
        this.recommendTables = list0;
    }

    public OcafeRecommendTablesDTO(List list0, int v, s s0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        this(list0);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OcafeRecommendTableDTO..serializer.INSTANCE);
    }

    public final List getRecommendTables() {
        return this.recommendTables;
    }

    @Override  // net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public RecommendTablesItemModel toModel() {
        List list0 = this.recommendTables;
        if(list0 != null) {
            List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                list1.add(((OcafeRecommendTableDTO)object0).toModel());
            }
            return new RecommendTablesItemModel(list1);
        }
        return new RecommendTablesItemModel(h0.emptyList());
    }

    public static final void write$Self$app_prodRelease(OcafeRecommendTablesDTO ocafeRecommendTablesDTO0, h h0, r r0) {
        l[] arr_l = OcafeRecommendTablesDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || ocafeRecommendTablesDTO0.recommendTables != null) {
            h0.encodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.h)arr_l[0].getValue()), ocafeRecommendTablesDTO0.recommendTables);
        }
    }
}

