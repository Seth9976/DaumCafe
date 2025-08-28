package net.daum.android.cafe.v5.data.model.home;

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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.data.model.d;
import net.daum.android.cafe.v5.domain.model.home.HomeHotPlaceItemModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u001D\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tB3\b\u0010\u0012\u0006\u0010\n\u001A\u00020\u0004\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\rJ\b\u0010\u0012\u001A\u00020\u0002H\u0016J\t\u0010\u0013\u001A\u00020\u0004HÆ\u0003J\u000F\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J#\u0010\u0015\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0016\u001A\u00020\u00172\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u0004HÖ\u0001J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J%\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020\u00002\u0006\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020#H\u0001¢\u0006\u0002\b$R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceContentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceItemModel;", "hour", "", "hotPlaces", "", "Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceDTO;", "<init>", "(ILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getHour", "()I", "getHotPlaces", "()Ljava/util/List;", "toModel", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeHotPlaceContentDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeHotPlaceContentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceContentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeHotPlaceContentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeHotPlaceContentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeHotPlaceContentDTO", homeHotPlaceContentDTO$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("hour", false);
            pluginGeneratedSerialDescriptor0.addElement("hotPlaces", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = HomeHotPlaceContentDTO.$childSerializers;
            return new b[]{S.INSTANCE, arr_l[1].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeHotPlaceContentDTO deserialize(j j0) {
            int v1;
            List list0;
            int v;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = HomeHotPlaceContentDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                v = f0.decodeIntElement(r0, 0);
                list0 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                v1 = 3;
            }
            else {
                int v2 = 0;
                int v3 = 0;
                List list1 = null;
                boolean z = true;
                while(z) {
                    int v4 = f0.decodeElementIndex(r0);
                    switch(v4) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v2 = f0.decodeIntElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            list1 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list1);
                            v3 |= 2;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v4);
                        }
                    }
                }
                list0 = list1;
                v = v2;
                v1 = v3;
            }
            f0.endStructure(r0);
            return new HomeHotPlaceContentDTO(v1, v, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((HomeHotPlaceContentDTO)object0));
        }

        public final void serialize(J8.l l0, HomeHotPlaceContentDTO homeHotPlaceContentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeHotPlaceContentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeHotPlaceContentDTO.write$Self$app_prodRelease(homeHotPlaceContentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceContentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeHotPlaceContentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List hotPlaces;
    private final int hour;

    static {
        HomeHotPlaceContentDTO.Companion = new Companion(null);
        HomeHotPlaceContentDTO.$stable = 8;
        d d0 = new d(24);
        HomeHotPlaceContentDTO.$childSerializers = new l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, d0)};
    }

    public HomeHotPlaceContentDTO(int v, int v1, List list0, D0 d00) {
        if(3 != (v & 3)) {
            t0.throwMissingFieldException(v, 3, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.hour = v1;
        this.hotPlaces = list0;
    }

    public HomeHotPlaceContentDTO(int v, List list0) {
        A.checkNotNullParameter(list0, "hotPlaces");
        super();
        this.hour = v;
        this.hotPlaces = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.home.HomeHotPlaceDTO..serializer.INSTANCE);
    }

    public static b a() {
        return HomeHotPlaceContentDTO._childSerializers$_anonymous_();
    }

    public final int component1() {
        return this.hour;
    }

    public final List component2() {
        return this.hotPlaces;
    }

    public final HomeHotPlaceContentDTO copy(int v, List list0) {
        A.checkNotNullParameter(list0, "hotPlaces");
        return new HomeHotPlaceContentDTO(v, list0);
    }

    public static HomeHotPlaceContentDTO copy$default(HomeHotPlaceContentDTO homeHotPlaceContentDTO0, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = homeHotPlaceContentDTO0.hour;
        }
        if((v1 & 2) != 0) {
            list0 = homeHotPlaceContentDTO0.hotPlaces;
        }
        return homeHotPlaceContentDTO0.copy(v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeHotPlaceContentDTO)) {
            return false;
        }
        return this.hour == ((HomeHotPlaceContentDTO)object0).hour ? A.areEqual(this.hotPlaces, ((HomeHotPlaceContentDTO)object0).hotPlaces) : false;
    }

    public final List getHotPlaces() {
        return this.hotPlaces;
    }

    public final int getHour() {
        return this.hour;
    }

    @Override
    public int hashCode() {
        return this.hotPlaces.hashCode() + this.hour * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeHotPlaceItemModel toModel() {
        int v = this.hour;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.hotPlaces, 10));
        for(Object object0: this.hotPlaces) {
            arrayList0.add(((HomeHotPlaceDTO)object0).toModel());
        }
        return new HomeHotPlaceItemModel(arrayList0, v);
    }

    @Override
    public String toString() {
        return "HomeHotPlaceContentDTO(hour=" + this.hour + ", hotPlaces=" + this.hotPlaces + ")";
    }

    public static final void write$Self$app_prodRelease(HomeHotPlaceContentDTO homeHotPlaceContentDTO0, h h0, r r0) {
        h0.encodeIntElement(r0, 0, homeHotPlaceContentDTO0.hour);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)HomeHotPlaceContentDTO.$childSerializers[1].getValue()), homeHotPlaceContentDTO0.hotPlaces);
    }
}

