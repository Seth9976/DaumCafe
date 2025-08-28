package net.daum.android.cafe.v5.data.model.request;

import I8.a;
import J8.h;
import J8.j;
import java.util.List;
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

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001F2\u00020\u0001:\u0002\u001E\u001FB\u0019\u0012\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000BJ\u0011\u0010\u000E\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001B\u0010\u000F\u001A\u00020\u00002\u0010\b\u0002\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\bHÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0019\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/GetExplorePopularTablesRequest;", "", "tableIds", "", "", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class GetExplorePopularTablesRequest {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/GetExplorePopularTablesRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/GetExplorePopularTablesRequest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer getExplorePopularTablesRequest$$serializer0 = new .serializer();
            .serializer.INSTANCE = getExplorePopularTablesRequest$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.GetExplorePopularTablesRequest", getExplorePopularTablesRequest$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("tableIds", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{a.getNullable(((b)GetExplorePopularTablesRequest.$childSerializers[0].getValue()))};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final GetExplorePopularTablesRequest deserialize(j j0) {
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = GetExplorePopularTablesRequest.$childSerializers;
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
            return new GetExplorePopularTablesRequest(v, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((GetExplorePopularTablesRequest)object0));
        }

        public final void serialize(J8.l l0, GetExplorePopularTablesRequest getExplorePopularTablesRequest0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(getExplorePopularTablesRequest0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            GetExplorePopularTablesRequest.write$Self$app_prodRelease(getExplorePopularTablesRequest0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/GetExplorePopularTablesRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/GetExplorePopularTablesRequest;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List tableIds;

    static {
        GetExplorePopularTablesRequest.Companion = new Companion(null);
        GetExplorePopularTablesRequest.$stable = 8;
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(27);
        GetExplorePopularTablesRequest.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public GetExplorePopularTablesRequest() {
        this(null, 1, null);
    }

    public GetExplorePopularTablesRequest(int v, List list0, D0 d00) {
        super();
        if((v & 1) == 0) {
            this.tableIds = null;
            return;
        }
        this.tableIds = list0;
    }

    public GetExplorePopularTablesRequest(List list0) {
        super();
        this.tableIds = list0;
    }

    public GetExplorePopularTablesRequest(List list0, int v, s s0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        this(list0);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(d0.INSTANCE);
    }

    public static b a() {
        return GetExplorePopularTablesRequest._childSerializers$_anonymous_();
    }

    public final List component1() {
        return this.tableIds;
    }

    public final GetExplorePopularTablesRequest copy(List list0) {
        return new GetExplorePopularTablesRequest(list0);
    }

    public static GetExplorePopularTablesRequest copy$default(GetExplorePopularTablesRequest getExplorePopularTablesRequest0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = getExplorePopularTablesRequest0.tableIds;
        }
        return getExplorePopularTablesRequest0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof GetExplorePopularTablesRequest ? A.areEqual(this.tableIds, ((GetExplorePopularTablesRequest)object0).tableIds) : false;
    }

    public final List getTableIds() {
        return this.tableIds;
    }

    @Override
    public int hashCode() {
        return this.tableIds == null ? 0 : this.tableIds.hashCode();
    }

    @Override
    public String toString() {
        return "GetExplorePopularTablesRequest(tableIds=" + this.tableIds + ")";
    }

    public static final void write$Self$app_prodRelease(GetExplorePopularTablesRequest getExplorePopularTablesRequest0, h h0, r r0) {
        l[] arr_l = GetExplorePopularTablesRequest.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || getExplorePopularTablesRequest0.tableIds != null) {
            h0.encodeNullableSerializableElement(r0, 0, ((kotlinx.serialization.h)arr_l[0].getValue()), getExplorePopularTablesRequest0.tableIds);
        }
    }
}

