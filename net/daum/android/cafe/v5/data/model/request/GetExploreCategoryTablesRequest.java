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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B!\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u000E\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B¢\u0006\u0004\b\u0007\u0010\fJ\t\u0010\u0011\u001A\u00020\u0003HÆ\u0003J\u0011\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\u0010\b\u0002\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001A\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001A\u00020\u0019HÖ\u0001J%\u0010\u001A\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u00002\u0006\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\u001F\u001A\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0019\u0010\u0004\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/GetExploreCategoryTablesRequest;", "", "categoryId", "", "tableIds", "", "", "<init>", "(ILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCategoryId", "()I", "getTableIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class GetExploreCategoryTablesRequest {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/GetExploreCategoryTablesRequest.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/GetExploreCategoryTablesRequest;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer getExploreCategoryTablesRequest$$serializer0 = new .serializer();
            .serializer.INSTANCE = getExploreCategoryTablesRequest$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.GetExploreCategoryTablesRequest", getExploreCategoryTablesRequest$$serializer0, 2);
            pluginGeneratedSerialDescriptor0.addElement("categoryId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableIds", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = a.getNullable(((b)GetExploreCategoryTablesRequest.$childSerializers[1].getValue()));
            return new b[]{S.INSTANCE, b0};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final GetExploreCategoryTablesRequest deserialize(j j0) {
            int v1;
            List list0;
            int v;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = GetExploreCategoryTablesRequest.$childSerializers;
            if(f0.decodeSequentially()) {
                v = f0.decodeIntElement(r0, 0);
                list0 = (List)f0.decodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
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
                            list1 = (List)f0.decodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list1);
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
            return new GetExploreCategoryTablesRequest(v1, v, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((GetExploreCategoryTablesRequest)object0));
        }

        public final void serialize(J8.l l0, GetExploreCategoryTablesRequest getExploreCategoryTablesRequest0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(getExploreCategoryTablesRequest0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            GetExploreCategoryTablesRequest.write$Self$app_prodRelease(getExploreCategoryTablesRequest0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/GetExploreCategoryTablesRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/GetExploreCategoryTablesRequest;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final int categoryId;
    private final List tableIds;

    static {
        GetExploreCategoryTablesRequest.Companion = new Companion(null);
        GetExploreCategoryTablesRequest.$stable = 8;
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(26);
        GetExploreCategoryTablesRequest.$childSerializers = new l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public GetExploreCategoryTablesRequest(int v, int v1, List list0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.categoryId = v1;
        if((v & 2) == 0) {
            this.tableIds = null;
            return;
        }
        this.tableIds = list0;
    }

    public GetExploreCategoryTablesRequest(int v, List list0) {
        super();
        this.categoryId = v;
        this.tableIds = list0;
    }

    public GetExploreCategoryTablesRequest(int v, List list0, int v1, s s0) {
        if((v1 & 2) != 0) {
            list0 = null;
        }
        this(v, list0);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(d0.INSTANCE);
    }

    public static b a() {
        return GetExploreCategoryTablesRequest._childSerializers$_anonymous_();
    }

    public final int component1() {
        return this.categoryId;
    }

    public final List component2() {
        return this.tableIds;
    }

    public final GetExploreCategoryTablesRequest copy(int v, List list0) {
        return new GetExploreCategoryTablesRequest(v, list0);
    }

    public static GetExploreCategoryTablesRequest copy$default(GetExploreCategoryTablesRequest getExploreCategoryTablesRequest0, int v, List list0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = getExploreCategoryTablesRequest0.categoryId;
        }
        if((v1 & 2) != 0) {
            list0 = getExploreCategoryTablesRequest0.tableIds;
        }
        return getExploreCategoryTablesRequest0.copy(v, list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof GetExploreCategoryTablesRequest)) {
            return false;
        }
        return this.categoryId == ((GetExploreCategoryTablesRequest)object0).categoryId ? A.areEqual(this.tableIds, ((GetExploreCategoryTablesRequest)object0).tableIds) : false;
    }

    public final int getCategoryId() {
        return this.categoryId;
    }

    public final List getTableIds() {
        return this.tableIds;
    }

    @Override
    public int hashCode() {
        return this.tableIds == null ? this.categoryId * 0x1F : this.categoryId * 0x1F + this.tableIds.hashCode();
    }

    @Override
    public String toString() {
        return "GetExploreCategoryTablesRequest(categoryId=" + this.categoryId + ", tableIds=" + this.tableIds + ")";
    }

    public static final void write$Self$app_prodRelease(GetExploreCategoryTablesRequest getExploreCategoryTablesRequest0, h h0, r r0) {
        l[] arr_l = GetExploreCategoryTablesRequest.$childSerializers;
        h0.encodeIntElement(r0, 0, getExploreCategoryTablesRequest0.categoryId);
        if(h0.shouldEncodeElementDefault(r0, 1) || getExploreCategoryTablesRequest0.tableIds != null) {
            h0.encodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.h)arr_l[1].getValue()), getExploreCategoryTablesRequest0.tableIds);
        }
    }
}

