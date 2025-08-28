package net.daum.android.cafe.v5.data.model.request;

import J8.h;
import J8.j;
import Tb.k;
import java.time.LocalDate;
import java.util.List;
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
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002#$B\u001D\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u000E\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0015\u001A\u00020\u00162\b\u0010\u0017\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001A\u00020\nHÖ\u0001J\t\u0010\u0019\u001A\u00020\u001AHÖ\u0001J%\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u00002\u0006\u0010\u001E\u001A\u00020\u001F2\u0006\u0010 \u001A\u00020!H\u0001¢\u0006\u0002\b\"R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDTO;", "", "date", "Ljava/time/LocalDate;", "data", "", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDataDTO;", "<init>", "(Ljava/time/LocalDate;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/time/LocalDate;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getDate", "()Ljava/time/LocalDate;", "getData", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class CafeRescoreFactorDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer cafeRescoreFactorDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = cafeRescoreFactorDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.CafeRescoreFactorDTO", cafeRescoreFactorDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("date", false);
            pluginGeneratedSerialDescriptor0.addElement("data", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = CafeRescoreFactorDTO.$childSerializers;
            return new b[]{arr_l[0].getValue(), arr_l[1].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final CafeRescoreFactorDTO deserialize(j j0) {
            int v;
            List list0;
            LocalDate localDate0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = CafeRescoreFactorDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                localDate0 = (LocalDate)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), null);
                list0 = (List)f0.decodeSerializableElement(r0, 1, ((a)arr_l[1].getValue()), null);
                v = 3;
            }
            else {
                int v1 = 0;
                List list1 = null;
                LocalDate localDate1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            localDate1 = (LocalDate)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), localDate1);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            list1 = (List)f0.decodeSerializableElement(r0, 1, ((a)arr_l[1].getValue()), list1);
                            v1 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                list0 = list1;
                localDate0 = localDate1;
                v = v1;
            }
            f0.endStructure(r0);
            return new CafeRescoreFactorDTO(v, localDate0, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((CafeRescoreFactorDTO)object0));
        }

        public final void serialize(J8.l l0, CafeRescoreFactorDTO cafeRescoreFactorDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(cafeRescoreFactorDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            CafeRescoreFactorDTO.write$Self$app_prodRelease(cafeRescoreFactorDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List data;
    private final LocalDate date;

    static {
        CafeRescoreFactorDTO.Companion = new Companion(null);
        CafeRescoreFactorDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(17);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.home.a a1 = new net.daum.android.cafe.v5.data.model.home.a(18);
        CafeRescoreFactorDTO.$childSerializers = new l[]{l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, a1)};
    }

    public CafeRescoreFactorDTO(int v, LocalDate localDate0, List list0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.date = localDate0;
        this.data = list0;
    }

    public CafeRescoreFactorDTO(LocalDate localDate0, List list0) {
        A.checkNotNullParameter(localDate0, "date");
        A.checkNotNullParameter(list0, "data");
        super();
        this.date = localDate0;
        this.data = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new k();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.request.CafeRescoreFactorDataDTO..serializer.INSTANCE);
    }

    public static b a() {
        return CafeRescoreFactorDTO._childSerializers$_anonymous_();
    }

    public static b b() {
        return CafeRescoreFactorDTO._childSerializers$_anonymous_$0();
    }

    public final LocalDate component1() {
        return this.date;
    }

    public final List component2() {
        return this.data;
    }

    public final CafeRescoreFactorDTO copy(LocalDate localDate0, List list0) {
        A.checkNotNullParameter(localDate0, "date");
        A.checkNotNullParameter(list0, "data");
        return new CafeRescoreFactorDTO(localDate0, list0);
    }

    public static CafeRescoreFactorDTO copy$default(CafeRescoreFactorDTO cafeRescoreFactorDTO0, LocalDate localDate0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            localDate0 = cafeRescoreFactorDTO0.date;
        }
        if((v & 2) != 0) {
            list0 = cafeRescoreFactorDTO0.data;
        }
        return cafeRescoreFactorDTO0.copy(localDate0, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CafeRescoreFactorDTO)) {
            return false;
        }
        return A.areEqual(this.date, ((CafeRescoreFactorDTO)object0).date) ? A.areEqual(this.data, ((CafeRescoreFactorDTO)object0).data) : false;
    }

    public final List getData() {
        return this.data;
    }

    public final LocalDate getDate() {
        return this.date;
    }

    @Override
    public int hashCode() {
        return this.data.hashCode() + this.date.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "CafeRescoreFactorDTO(date=" + this.date + ", data=" + this.data + ")";
    }

    public static final void write$Self$app_prodRelease(CafeRescoreFactorDTO cafeRescoreFactorDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)CafeRescoreFactorDTO.$childSerializers[0].getValue()), cafeRescoreFactorDTO0.date);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)CafeRescoreFactorDTO.$childSerializers[1].getValue()), cafeRescoreFactorDTO0.data);
    }
}

