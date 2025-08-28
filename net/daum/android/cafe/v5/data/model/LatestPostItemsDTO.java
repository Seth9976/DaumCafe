package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.LatestPostItemModel;
import net.daum.android.cafe.v5.domain.model.LatestPostItemsModel;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*B%\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000BB=\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u000E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F¢\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0017\u001A\u00020\u0002H\u0016J\t\u0010\u0018\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0006HÆ\u0003J\u000F\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J-\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u00042\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\rHÖ\u0001J\t\u0010 \u001A\u00020\u0006HÖ\u0001J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LatestPostItemsDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/LatestPostItemsModel;", "hasMore", "", "lastToken", "", "items", "", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemDTO;", "<init>", "(ZLjava/lang/String;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getHasMore", "()Z", "getLastToken", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "toModel", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class LatestPostItemsDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/LatestPostItemsDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemsDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer latestPostItemsDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = latestPostItemsDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.LatestPostItemsDTO", latestPostItemsDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("hasMore", false);
            pluginGeneratedSerialDescriptor0.addElement("lastToken", false);
            pluginGeneratedSerialDescriptor0.addElement("items", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = LatestPostItemsDTO.$childSerializers;
            return new b[]{i.INSTANCE, I0.INSTANCE, arr_l[2].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final LatestPostItemsDTO deserialize(j j0) {
            String s1;
            int v;
            boolean z1;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = LatestPostItemsDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                boolean z = f0.decodeBooleanElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                list0 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                z1 = z;
                v = 7;
                s1 = s;
            }
            else {
                boolean z2 = false;
                String s2 = null;
                List list1 = null;
                int v1 = 0;
                boolean z3 = true;
                while(z3) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            z2 = f0.decodeBooleanElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s2 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            list1 = (List)f0.decodeSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), list1);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z1 = z2;
                v = v1;
                s1 = s2;
                list0 = list1;
            }
            f0.endStructure(r0);
            return new LatestPostItemsDTO(v, z1, s1, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((LatestPostItemsDTO)object0));
        }

        public final void serialize(J8.l l0, LatestPostItemsDTO latestPostItemsDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(latestPostItemsDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            LatestPostItemsDTO.write$Self$app_prodRelease(latestPostItemsDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/LatestPostItemsDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/LatestPostItemsDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean hasMore;
    private final List items;
    private final String lastToken;

    static {
        LatestPostItemsDTO.Companion = new Companion(null);
        LatestPostItemsDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(8);
        LatestPostItemsDTO.$childSerializers = new l[]{null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public LatestPostItemsDTO(int v, boolean z, String s, List list0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.hasMore = z;
        this.lastToken = s;
        this.items = list0;
    }

    public LatestPostItemsDTO(boolean z, String s, List list0) {
        A.checkNotNullParameter(s, "lastToken");
        A.checkNotNullParameter(list0, "items");
        super();
        this.hasMore = z;
        this.lastToken = s;
        this.items = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(new Tb.j());
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final String component2() {
        return this.lastToken;
    }

    public final List component3() {
        return this.items;
    }

    public final LatestPostItemsDTO copy(boolean z, String s, List list0) {
        A.checkNotNullParameter(s, "lastToken");
        A.checkNotNullParameter(list0, "items");
        return new LatestPostItemsDTO(z, s, list0);
    }

    public static LatestPostItemsDTO copy$default(LatestPostItemsDTO latestPostItemsDTO0, boolean z, String s, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            z = latestPostItemsDTO0.hasMore;
        }
        if((v & 2) != 0) {
            s = latestPostItemsDTO0.lastToken;
        }
        if((v & 4) != 0) {
            list0 = latestPostItemsDTO0.items;
        }
        return latestPostItemsDTO0.copy(z, s, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof LatestPostItemsDTO)) {
            return false;
        }
        if(this.hasMore != ((LatestPostItemsDTO)object0).hasMore) {
            return false;
        }
        return A.areEqual(this.lastToken, ((LatestPostItemsDTO)object0).lastToken) ? A.areEqual(this.items, ((LatestPostItemsDTO)object0).items) : false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getLastToken() {
        return this.lastToken;
    }

    @Override
    public int hashCode() {
        return this.items.hashCode() + j0.e(Boolean.hashCode(this.hasMore) * 0x1F, 0x1F, this.lastToken);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public LatestPostItemsModel toModel() {
        boolean z = this.hasMore;
        String s = this.lastToken;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.items, 10));
        for(Object object0: this.items) {
            arrayList0.add(((LatestPostItemModel)((LatestPostItemDTO)object0).toModel()));
        }
        return new LatestPostItemsModel(z, s, arrayList0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("LatestPostItemsDTO(hasMore=");
        stringBuilder0.append(this.hasMore);
        stringBuilder0.append(", lastToken=");
        stringBuilder0.append(this.lastToken);
        stringBuilder0.append(", items=");
        return d.d(stringBuilder0, this.items, ")");
    }

    public static final void write$Self$app_prodRelease(LatestPostItemsDTO latestPostItemsDTO0, h h0, r r0) {
        h0.encodeBooleanElement(r0, 0, latestPostItemsDTO0.hasMore);
        h0.encodeStringElement(r0, 1, latestPostItemsDTO0.lastToken);
        h0.encodeSerializableElement(r0, 2, ((kotlinx.serialization.h)LatestPostItemsDTO.$childSerializers[2].getValue()), latestPostItemsDTO0.items);
    }
}

