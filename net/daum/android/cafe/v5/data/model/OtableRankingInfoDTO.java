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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtableRankingInfoModel;
import net.daum.android.cafe.v5.domain.model.RankingChangedModel;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002*+B\'\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BB;\b\u0010\u0012\u0006\u0010\f\u001A\u00020\u0006\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\n\u0010\u000FJ\b\u0010\u0016\u001A\u00020\u0002H\u0016J\t\u0010\u0017\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0006HÆ\u0003J\t\u0010\u001A\u001A\u00020\tHÆ\u0003J1\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\tHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\t2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\u0006HÖ\u0001J\t\u0010 \u001A\u00020!HÖ\u0001J%\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020\u00002\u0006\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0015¨\u0006,"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableRankingInfoDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableRankingInfoModel;", "tableId", "", "rank", "", "previousRank", "isHot", "", "<init>", "(JIIZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJIIZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getRank", "()I", "getPreviousRank", "()Z", "toModel", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableRankingInfoDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableRankingInfoDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableRankingInfoDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableRankingInfoDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableRankingInfoDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableRankingInfoDTO", otableRankingInfoDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("rank", false);
            pluginGeneratedSerialDescriptor0.addElement("previousRank", false);
            pluginGeneratedSerialDescriptor0.addElement("isHot", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{d0.INSTANCE, S.INSTANCE, S.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableRankingInfoDTO deserialize(j j0) {
            long v6;
            int v5;
            int v4;
            boolean z;
            int v3;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                int v1 = f0.decodeIntElement(r0, 1);
                int v2 = f0.decodeIntElement(r0, 2);
                v3 = v1;
                z = f0.decodeBooleanElement(r0, 3);
                v4 = v2;
                v5 = 15;
                v6 = v;
            }
            else {
                int v7 = 0;
                int v8 = 0;
                long v9 = 0L;
                boolean z1 = false;
                int v10 = 0;
                boolean z2 = true;
                while(z2) {
                    int v11 = f0.decodeElementIndex(r0);
                    switch(v11) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            v9 = f0.decodeLongElement(r0, 0);
                            v8 |= 1;
                            break;
                        }
                        case 1: {
                            v7 = f0.decodeIntElement(r0, 1);
                            v8 |= 2;
                            break;
                        }
                        case 2: {
                            v10 = f0.decodeIntElement(r0, 2);
                            v8 |= 4;
                            break;
                        }
                        case 3: {
                            z1 = f0.decodeBooleanElement(r0, 3);
                            v8 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v11);
                        }
                    }
                }
                v3 = v7;
                z = z1;
                v4 = v10;
                v5 = v8;
                v6 = v9;
            }
            f0.endStructure(r0);
            return new OtableRankingInfoDTO(v5, v6, v3, v4, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableRankingInfoDTO)object0));
        }

        public final void serialize(l l0, OtableRankingInfoDTO otableRankingInfoDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableRankingInfoDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableRankingInfoDTO.write$Self$app_prodRelease(otableRankingInfoDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableRankingInfoDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableRankingInfoDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean isHot;
    private final int previousRank;
    private final int rank;
    private final long tableId;

    static {
        OtableRankingInfoDTO.Companion = new Companion(null);
    }

    public OtableRankingInfoDTO(int v, long v1, int v2, int v3, boolean z, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.rank = v2;
        this.previousRank = v3;
        this.isHot = z;
    }

    public OtableRankingInfoDTO(long v, int v1, int v2, boolean z) {
        super();
        this.tableId = v;
        this.rank = v1;
        this.previousRank = v2;
        this.isHot = z;
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component2() {
        return this.rank;
    }

    public final int component3() {
        return this.previousRank;
    }

    public final boolean component4() {
        return this.isHot;
    }

    public final OtableRankingInfoDTO copy(long v, int v1, int v2, boolean z) {
        return new OtableRankingInfoDTO(v, v1, v2, z);
    }

    public static OtableRankingInfoDTO copy$default(OtableRankingInfoDTO otableRankingInfoDTO0, long v, int v1, int v2, boolean z, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = otableRankingInfoDTO0.tableId;
        }
        if((v3 & 2) != 0) {
            v1 = otableRankingInfoDTO0.rank;
        }
        if((v3 & 4) != 0) {
            v2 = otableRankingInfoDTO0.previousRank;
        }
        if((v3 & 8) != 0) {
            z = otableRankingInfoDTO0.isHot;
        }
        return otableRankingInfoDTO0.copy(v, v1, v2, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableRankingInfoDTO)) {
            return false;
        }
        if(this.tableId != ((OtableRankingInfoDTO)object0).tableId) {
            return false;
        }
        if(this.rank != ((OtableRankingInfoDTO)object0).rank) {
            return false;
        }
        return this.previousRank == ((OtableRankingInfoDTO)object0).previousRank ? this.isHot == ((OtableRankingInfoDTO)object0).isHot : false;
    }

    public final int getPreviousRank() {
        return this.previousRank;
    }

    public final int getRank() {
        return this.rank;
    }

    public final long getTableId() {
        return this.tableId;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isHot) + j0.c(this.previousRank, j0.c(this.rank, Long.hashCode(this.tableId) * 0x1F, 0x1F), 0x1F);
    }

    public final boolean isHot() {
        return this.isHot;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableRankingInfoModel toModel() {
        RankingChangedModel rankingChangedModel0 = RankingChangedModel.Companion.get(this.previousRank, this.rank);
        return new OtableRankingInfoModel(this.tableId, this.isHot, this.rank, rankingChangedModel0);
    }

    @Override
    public String toString() {
        return "OtableRankingInfoDTO(tableId=" + this.tableId + ", rank=" + this.rank + ", previousRank=" + this.previousRank + ", isHot=" + this.isHot + ")";
    }

    public static final void write$Self$app_prodRelease(OtableRankingInfoDTO otableRankingInfoDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, otableRankingInfoDTO0.tableId);
        h0.encodeIntElement(r0, 1, otableRankingInfoDTO0.rank);
        h0.encodeIntElement(r0, 2, otableRankingInfoDTO0.previousRank);
        h0.encodeBooleanElement(r0, 3, otableRankingInfoDTO0.isHot);
    }
}

