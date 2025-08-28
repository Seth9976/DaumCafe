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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.SearchPostResultModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000212B=\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\r\u00A2\u0006\u0004\b\u000E\u0010\u000FBU\b\u0010\u0012\u0006\u0010\u0010\u001A\u00020\n\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\u0004\b\u000E\u0010\u0013J\b\u0010\u001C\u001A\u00020\u0002H\u0016J\u000F\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0007H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0007H\u00C6\u0003J\t\u0010 \u001A\u00020\nH\u00C6\u0003J\t\u0010!\u001A\u00020\nH\u00C6\u0003J\t\u0010\"\u001A\u00020\rH\u00C6\u0003JK\u0010#\u001A\u00020\u00002\u000E\b\u0002\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\u00072\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\f\u001A\u00020\rH\u00C6\u0001J\u0013\u0010$\u001A\u00020\u00072\b\u0010%\u001A\u0004\u0018\u00010&H\u00D6\u0003J\t\u0010\'\u001A\u00020\nH\u00D6\u0001J\t\u0010(\u001A\u00020\rH\u00D6\u0001J%\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\u00002\u0006\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020/H\u0001\u00A2\u0006\u0002\b0R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0016R\u0011\u0010\b\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0016R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0018R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001B\u00A8\u00063"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchPostResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchPostResultModel;", "list", "", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedPostDTO$TablePost;", "isMore", "", "isLastPage", "pageableCount", "", "totalCount", "searchCtx", "", "<init>", "(Ljava/util/List;ZZIILjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;ZZIILjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getList", "()Ljava/util/List;", "()Z", "getPageableCount", "()I", "getTotalCount", "getSearchCtx", "()Ljava/lang/String;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeSearchPostResultDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeSearchPostResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchPostResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeSearchPostResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeSearchPostResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeSearchPostResultDTO", ocafeSearchPostResultDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("list", false);
            pluginGeneratedSerialDescriptor0.addElement("isMore", false);
            pluginGeneratedSerialDescriptor0.addElement("isLastPage", false);
            pluginGeneratedSerialDescriptor0.addElement("pageableCount", false);
            pluginGeneratedSerialDescriptor0.addElement("totalCount", false);
            pluginGeneratedSerialDescriptor0.addElement("searchCtx", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{OcafeSearchPostResultDTO.$childSerializers[0].getValue(), i.INSTANCE, i.INSTANCE, S.INSTANCE, S.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeSearchPostResultDTO deserialize(j j0) {
            int v4;
            boolean z3;
            int v3;
            int v2;
            String s;
            boolean z2;
            List list1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeSearchPostResultDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                List list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 1);
                boolean z1 = f0.decodeBooleanElement(r0, 2);
                int v = f0.decodeIntElement(r0, 3);
                int v1 = f0.decodeIntElement(r0, 4);
                list1 = list0;
                z2 = z;
                s = f0.decodeStringElement(r0, 5);
                v2 = v;
                v3 = v1;
                z3 = z1;
                v4 = 0x3F;
            }
            else {
                boolean z4 = false;
                int v5 = 0;
                boolean z5 = false;
                int v6 = 0;
                List list2 = null;
                String s1 = null;
                int v7 = 0;
                boolean z6 = true;
                while(z6) {
                    int v8 = f0.decodeElementIndex(r0);
                    switch(v8) {
                        case -1: {
                            z6 = false;
                            break;
                        }
                        case 0: {
                            list2 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list2);
                            v6 |= 1;
                            break;
                        }
                        case 1: {
                            z4 = f0.decodeBooleanElement(r0, 1);
                            v6 |= 2;
                            break;
                        }
                        case 2: {
                            z5 = f0.decodeBooleanElement(r0, 2);
                            v6 |= 4;
                            break;
                        }
                        case 3: {
                            v7 = f0.decodeIntElement(r0, 3);
                            v6 |= 8;
                            break;
                        }
                        case 4: {
                            v5 = f0.decodeIntElement(r0, 4);
                            v6 |= 16;
                            break;
                        }
                        case 5: {
                            s1 = f0.decodeStringElement(r0, 5);
                            v6 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v8);
                        }
                    }
                }
                z2 = z4;
                v2 = v7;
                v3 = v5;
                z3 = z5;
                v4 = v6;
                list1 = list2;
                s = s1;
            }
            f0.endStructure(r0);
            return new OcafeSearchPostResultDTO(v4, list1, z2, z3, v2, v3, s, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeSearchPostResultDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeSearchPostResultDTO ocafeSearchPostResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeSearchPostResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeSearchPostResultDTO.write$Self$app_prodRelease(ocafeSearchPostResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchPostResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchPostResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean isLastPage;
    private final boolean isMore;
    private final List list;
    private final int pageableCount;
    private final String searchCtx;
    private final int totalCount;

    static {
        OcafeSearchPostResultDTO.Companion = new Companion(null);
        OcafeSearchPostResultDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(20);
        OcafeSearchPostResultDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null, null, null, null, null};
    }

    public OcafeSearchPostResultDTO(int v, List list0, boolean z, boolean z1, int v1, int v2, String s, D0 d00) {
        if(0x3F != (v & 0x3F)) {
            t0.throwMissingFieldException(v, 0x3F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.list = list0;
        this.isMore = z;
        this.isLastPage = z1;
        this.pageableCount = v1;
        this.totalCount = v2;
        this.searchCtx = s;
    }

    public OcafeSearchPostResultDTO(List list0, boolean z, boolean z1, int v, int v1, String s) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(s, "searchCtx");
        super();
        this.list = list0;
        this.isMore = z;
        this.isLastPage = z1;
        this.pageableCount = v;
        this.totalCount = v1;
        this.searchCtx = s;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OcafeSearchedPostDTO.TablePost..serializer.INSTANCE);
    }

    public final List component1() {
        return this.list;
    }

    public final boolean component2() {
        return this.isMore;
    }

    public final boolean component3() {
        return this.isLastPage;
    }

    public final int component4() {
        return this.pageableCount;
    }

    public final int component5() {
        return this.totalCount;
    }

    public final String component6() {
        return this.searchCtx;
    }

    public final OcafeSearchPostResultDTO copy(List list0, boolean z, boolean z1, int v, int v1, String s) {
        A.checkNotNullParameter(list0, "list");
        A.checkNotNullParameter(s, "searchCtx");
        return new OcafeSearchPostResultDTO(list0, z, z1, v, v1, s);
    }

    public static OcafeSearchPostResultDTO copy$default(OcafeSearchPostResultDTO ocafeSearchPostResultDTO0, List list0, boolean z, boolean z1, int v, int v1, String s, int v2, Object object0) {
        if((v2 & 1) != 0) {
            list0 = ocafeSearchPostResultDTO0.list;
        }
        if((v2 & 2) != 0) {
            z = ocafeSearchPostResultDTO0.isMore;
        }
        if((v2 & 4) != 0) {
            z1 = ocafeSearchPostResultDTO0.isLastPage;
        }
        if((v2 & 8) != 0) {
            v = ocafeSearchPostResultDTO0.pageableCount;
        }
        if((v2 & 16) != 0) {
            v1 = ocafeSearchPostResultDTO0.totalCount;
        }
        if((v2 & 0x20) != 0) {
            s = ocafeSearchPostResultDTO0.searchCtx;
        }
        return ocafeSearchPostResultDTO0.copy(list0, z, z1, v, v1, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeSearchPostResultDTO)) {
            return false;
        }
        if(!A.areEqual(this.list, ((OcafeSearchPostResultDTO)object0).list)) {
            return false;
        }
        if(this.isMore != ((OcafeSearchPostResultDTO)object0).isMore) {
            return false;
        }
        if(this.isLastPage != ((OcafeSearchPostResultDTO)object0).isLastPage) {
            return false;
        }
        if(this.pageableCount != ((OcafeSearchPostResultDTO)object0).pageableCount) {
            return false;
        }
        return this.totalCount == ((OcafeSearchPostResultDTO)object0).totalCount ? A.areEqual(this.searchCtx, ((OcafeSearchPostResultDTO)object0).searchCtx) : false;
    }

    public final List getList() {
        return this.list;
    }

    public final int getPageableCount() {
        return this.pageableCount;
    }

    public final String getSearchCtx() {
        return this.searchCtx;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        return this.searchCtx.hashCode() + j0.c(this.totalCount, j0.c(this.pageableCount, j0.f(j0.f(this.list.hashCode() * 0x1F, 0x1F, this.isMore), 0x1F, this.isLastPage), 0x1F), 0x1F);
    }

    public final boolean isLastPage() {
        return this.isLastPage;
    }

    public final boolean isMore() {
        return this.isMore;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public SearchPostResultModel toModel() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.list, 10));
        for(Object object0: this.list) {
            arrayList0.add(((TablePost)object0).toModel());
        }
        return new SearchPostResultModel(arrayList0, this.isMore, this.pageableCount, this.totalCount, this.searchCtx);
    }

    @Override
    public String toString() {
        return "OcafeSearchPostResultDTO(list=" + this.list + ", isMore=" + this.isMore + ", isLastPage=" + this.isLastPage + ", pageableCount=" + this.pageableCount + ", totalCount=" + this.totalCount + ", searchCtx=" + this.searchCtx + ")";
    }

    public static final void write$Self$app_prodRelease(OcafeSearchPostResultDTO ocafeSearchPostResultDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)OcafeSearchPostResultDTO.$childSerializers[0].getValue()), ocafeSearchPostResultDTO0.list);
        h0.encodeBooleanElement(r0, 1, ocafeSearchPostResultDTO0.isMore);
        h0.encodeBooleanElement(r0, 2, ocafeSearchPostResultDTO0.isLastPage);
        h0.encodeIntElement(r0, 3, ocafeSearchPostResultDTO0.pageableCount);
        h0.encodeIntElement(r0, 4, ocafeSearchPostResultDTO0.totalCount);
        h0.encodeStringElement(r0, 5, ocafeSearchPostResultDTO0.searchCtx);
    }
}

