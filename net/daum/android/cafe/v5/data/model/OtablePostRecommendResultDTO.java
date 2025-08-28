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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002#$B\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB+\b\u0010\u0012\u0006\u0010\t\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B¢\u0006\u0004\b\u0007\u0010\fJ\b\u0010\u0011\u001A\u00020\u0002H\u0016J\t\u0010\u0012\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0006HÆ\u0003J\u001D\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00062\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001A\u00020\u0004HÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001J%\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePostRecommendResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostRecommendResultModel;", "recommendCount", "", "didIRecommend", "", "<init>", "(IZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRecommendCount", "()I", "getDidIRecommend", "()Z", "toModel", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtablePostRecommendResultDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtablePostRecommendResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePostRecommendResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otablePostRecommendResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otablePostRecommendResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtablePostRecommendResultDTO", otablePostRecommendResultDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("didIRecommend", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{S.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtablePostRecommendResultDTO deserialize(j j0) {
            int v1;
            boolean z;
            int v;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                v = f0.decodeIntElement(r0, 0);
                z = f0.decodeBooleanElement(r0, 1);
                v1 = 3;
            }
            else {
                v = 0;
                boolean z1 = false;
                int v2 = 0;
                boolean z2 = true;
                while(z2) {
                    int v3 = f0.decodeElementIndex(r0);
                    switch(v3) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            v = f0.decodeIntElement(r0, 0);
                            v2 |= 1;
                            break;
                        }
                        case 1: {
                            z1 = f0.decodeBooleanElement(r0, 1);
                            v2 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v3);
                        }
                    }
                }
                z = z1;
                v1 = v2;
            }
            f0.endStructure(r0);
            return new OtablePostRecommendResultDTO(v1, v, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtablePostRecommendResultDTO)object0));
        }

        public final void serialize(l l0, OtablePostRecommendResultDTO otablePostRecommendResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otablePostRecommendResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtablePostRecommendResultDTO.write$Self$app_prodRelease(otablePostRecommendResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePostRecommendResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePostRecommendResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean didIRecommend;
    private final int recommendCount;

    static {
        OtablePostRecommendResultDTO.Companion = new Companion(null);
    }

    public OtablePostRecommendResultDTO(int v, int v1, boolean z, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.recommendCount = v1;
        this.didIRecommend = z;
    }

    public OtablePostRecommendResultDTO(int v, boolean z) {
        super();
        this.recommendCount = v;
        this.didIRecommend = z;
    }

    public final int component1() {
        return this.recommendCount;
    }

    public final boolean component2() {
        return this.didIRecommend;
    }

    public final OtablePostRecommendResultDTO copy(int v, boolean z) {
        return new OtablePostRecommendResultDTO(v, z);
    }

    public static OtablePostRecommendResultDTO copy$default(OtablePostRecommendResultDTO otablePostRecommendResultDTO0, int v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = otablePostRecommendResultDTO0.recommendCount;
        }
        if((v1 & 2) != 0) {
            z = otablePostRecommendResultDTO0.didIRecommend;
        }
        return otablePostRecommendResultDTO0.copy(v, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePostRecommendResultDTO)) {
            return false;
        }
        return this.recommendCount == ((OtablePostRecommendResultDTO)object0).recommendCount ? this.didIRecommend == ((OtablePostRecommendResultDTO)object0).didIRecommend : false;
    }

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.didIRecommend) + this.recommendCount * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtablePostRecommendResultModel toModel() {
        return new OtablePostRecommendResultModel(this.recommendCount, this.didIRecommend);
    }

    @Override
    public String toString() {
        return "OtablePostRecommendResultDTO(recommendCount=" + this.recommendCount + ", didIRecommend=" + this.didIRecommend + ")";
    }

    public static final void write$Self$app_prodRelease(OtablePostRecommendResultDTO otablePostRecommendResultDTO0, h h0, r r0) {
        h0.encodeIntElement(r0, 0, otablePostRecommendResultDTO0.recommendCount);
        h0.encodeBooleanElement(r0, 1, otablePostRecommendResultDTO0.didIRecommend);
    }
}

