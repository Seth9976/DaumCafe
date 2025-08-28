package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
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
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableRankingResultModel;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\'\u0012\u0010\b\u0002\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\b\u0010\tB;\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000EJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\u0011\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u000F\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003J+\u0010\u0015\u001A\u00020\u00002\u0010\b\u0002\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u000BHÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0019\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableExploreRankingResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingResultModel;", "popularTableIdOrders", "", "Lnet/daum/android/cafe/v5/data/model/OtableRankingInfoDTO;", "tables", "Lnet/daum/android/cafe/v5/data/model/ExploreOtableDTO;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPopularTableIdOrders", "()Ljava/util/List;", "getTables", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableExploreRankingResultDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableExploreRankingResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableExploreRankingResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableExploreRankingResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableExploreRankingResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableExploreRankingResultDTO", otableExploreRankingResultDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("popularTableIdOrders", true);
            pluginGeneratedSerialDescriptor0.addElement("tables", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtableExploreRankingResultDTO.$childSerializers;
            return new b[]{I8.a.getNullable(((b)arr_l[0].getValue())), arr_l[1].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableExploreRankingResultDTO deserialize(j j0) {
            int v;
            List list1;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableExploreRankingResultDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                list0 = (List)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                list1 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                v = 3;
            }
            else {
                int v1 = 0;
                List list2 = null;
                List list3 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            list3 = (List)f0.decodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list3);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            list2 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list2);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                list1 = list2;
                list0 = list3;
                v = v1;
            }
            f0.endStructure(r0);
            return new OtableExploreRankingResultDTO(v, list0, list1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableExploreRankingResultDTO)object0));
        }

        public final void serialize(J8.l l0, OtableExploreRankingResultDTO otableExploreRankingResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableExploreRankingResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableExploreRankingResultDTO.write$Self$app_prodRelease(otableExploreRankingResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableExploreRankingResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableExploreRankingResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List popularTableIdOrders;
    private final List tables;

    static {
        OtableExploreRankingResultDTO.Companion = new Companion(null);
        OtableExploreRankingResultDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(9);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b0);
        net.daum.android.cafe.v5.data.model.b b1 = new net.daum.android.cafe.v5.data.model.b(10);
        OtableExploreRankingResultDTO.$childSerializers = new l[]{l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, b1)};
    }

    public OtableExploreRankingResultDTO(int v, List list0, List list1, D0 d00) {
        if(2 != (v & 2)) {
            t0.throwMissingFieldException(v, 2, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.popularTableIdOrders = (v & 1) == 0 ? null : list0;
        this.tables = list1;
    }

    public OtableExploreRankingResultDTO(List list0, List list1) {
        A.checkNotNullParameter(list1, "tables");
        super();
        this.popularTableIdOrders = list0;
        this.tables = list1;
    }

    public OtableExploreRankingResultDTO(List list0, List list1, int v, s s0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        this(list0, list1);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OtableRankingInfoDTO..serializer.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$2() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.ExploreOtableDTO..serializer.INSTANCE);
    }

    public final List component1() {
        return this.popularTableIdOrders;
    }

    public final List component2() {
        return this.tables;
    }

    public final OtableExploreRankingResultDTO copy(List list0, List list1) {
        A.checkNotNullParameter(list1, "tables");
        return new OtableExploreRankingResultDTO(list0, list1);
    }

    public static OtableExploreRankingResultDTO copy$default(OtableExploreRankingResultDTO otableExploreRankingResultDTO0, List list0, List list1, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = otableExploreRankingResultDTO0.popularTableIdOrders;
        }
        if((v & 2) != 0) {
            list1 = otableExploreRankingResultDTO0.tables;
        }
        return otableExploreRankingResultDTO0.copy(list0, list1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableExploreRankingResultDTO)) {
            return false;
        }
        return A.areEqual(this.popularTableIdOrders, ((OtableExploreRankingResultDTO)object0).popularTableIdOrders) ? A.areEqual(this.tables, ((OtableExploreRankingResultDTO)object0).tables) : false;
    }

    public final List getPopularTableIdOrders() {
        return this.popularTableIdOrders;
    }

    public final List getTables() {
        return this.tables;
    }

    @Override
    public int hashCode() {
        return this.popularTableIdOrders == null ? this.tables.hashCode() : this.tables.hashCode() + this.popularTableIdOrders.hashCode() * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableRankingResultModel toModel() {
        ArrayList arrayList0;
        List list0 = this.popularTableIdOrders;
        if(list0 == null) {
            arrayList0 = null;
        }
        else {
            arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList0.add(((OtableRankingInfoDTO)object0).toModel());
            }
        }
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(this.tables, 10));
        for(Object object1: this.tables) {
            arrayList1.add(((ExploreOtableDTO)object1).toModel());
        }
        return new OtableRankingResultModel(arrayList0, arrayList1);
    }

    @Override
    public String toString() {
        return "OtableExploreRankingResultDTO(popularTableIdOrders=" + this.popularTableIdOrders + ", tables=" + this.tables + ")";
    }

    public static final void write$Self$app_prodRelease(OtableExploreRankingResultDTO otableExploreRankingResultDTO0, h h0, r r0) {
        l[] arr_l = OtableExploreRankingResultDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || otableExploreRankingResultDTO0.popularTableIdOrders != null) {
            h0.encodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.h)arr_l[0].getValue()), otableExploreRankingResultDTO0.popularTableIdOrders);
        }
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)arr_l[1].getValue()), otableExploreRankingResultDTO0.tables);
    }
}

