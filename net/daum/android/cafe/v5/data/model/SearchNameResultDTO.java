package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.p;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.SearchNameResultModel;
import net.daum.android.cafe.v5.domain.model.SearchedNameModel;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u000267BG\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\f\u00A2\u0006\u0004\b\r\u0010\u000EBQ\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\u0005\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\u0004\b\r\u0010\u0012J\b\u0010 \u001A\u00020\u0002H\u0016J\t\u0010!\u001A\u00020\u0005H\u00C6\u0003J\u0011\u0010\"\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00C6\u0003J\u0010\u0010#\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0002\u0010\u001AJ\u0010\u0010$\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0002\u0010\u001AJ\u0010\u0010%\u001A\u0004\u0018\u00010\fH\u00C6\u0003\u00A2\u0006\u0002\u0010\u001EJN\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\fH\u00C6\u0001\u00A2\u0006\u0002\u0010\'J\u0013\u0010(\u001A\u00020\f2\b\u0010)\u001A\u0004\u0018\u00010*H\u00D6\u0003J\t\u0010+\u001A\u00020\u0005H\u00D6\u0001J\t\u0010,\u001A\u00020-H\u00D6\u0001J%\u0010.\u001A\u00020/2\u0006\u00100\u001A\u00020\u00002\u0006\u00101\u001A\u0002022\u0006\u00103\u001A\u000204H\u0001\u00A2\u0006\u0002\b5R\u001A\u0010\u0004\u001A\u00020\u0005X\u0096\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0015\u0010\t\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\n\n\u0002\u0010\u001B\u001A\u0004\b\u0019\u0010\u001AR\u0015\u0010\n\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\n\n\u0002\u0010\u001B\u001A\u0004\b\u001C\u0010\u001AR\u0015\u0010\u000B\u001A\u0004\u0018\u00010\f\u00A2\u0006\n\n\u0002\u0010\u001F\u001A\u0004\b\u001D\u0010\u001E\u00A8\u00068"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchNameResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchNameResultModel;", "Lnet/daum/android/cafe/model/RequestResult;", "resultCode", "", "list", "", "Lnet/daum/android/cafe/v5/data/model/SearchedNameDTO;", "pageableCount", "totalCount", "more", "", "<init>", "(ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getResultCode", "()I", "setResultCode", "(I)V", "getList", "()Ljava/util/List;", "getPageableCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalCount", "getMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "toModel", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lnet/daum/android/cafe/v5/data/model/SearchNameResultDTO;", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class SearchNameResultDTO extends RequestResult implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchNameResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchNameResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer searchNameResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = searchNameResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.SearchNameResultDTO", searchNameResultDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("resultCode", true);
            pluginGeneratedSerialDescriptor0.addElement("list", true);
            pluginGeneratedSerialDescriptor0.addElement("pageableCount", true);
            pluginGeneratedSerialDescriptor0.addElement("totalCount", true);
            pluginGeneratedSerialDescriptor0.addElement("more", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(((b)SearchNameResultDTO.$childSerializers[1].getValue()));
            b b1 = I8.a.getNullable(S.INSTANCE);
            b b2 = I8.a.getNullable(S.INSTANCE);
            b b3 = I8.a.getNullable(i.INSTANCE);
            return new b[]{S.INSTANCE, b0, b1, b2, b3};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final SearchNameResultDTO deserialize(j j0) {
            int v2;
            Integer integer2;
            Boolean boolean0;
            Integer integer1;
            int v1;
            List list1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = SearchNameResultDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                List list0 = (List)f0.decodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                Integer integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 2, S.INSTANCE, null);
                list1 = list0;
                v1 = v;
                integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 3, S.INSTANCE, null);
                boolean0 = (Boolean)f0.decodeNullableSerializableElement(r0, 4, i.INSTANCE, null);
                integer2 = integer0;
                v2 = 0x1F;
            }
            else {
                int v3 = 0;
                List list2 = null;
                Integer integer3 = null;
                Integer integer4 = null;
                Boolean boolean1 = null;
                int v4 = 0;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v3 = f0.decodeIntElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            list2 = (List)f0.decodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list2);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            integer3 = (Integer)f0.decodeNullableSerializableElement(r0, 2, S.INSTANCE, integer3);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            integer4 = (Integer)f0.decodeNullableSerializableElement(r0, 3, S.INSTANCE, integer4);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            boolean1 = (Boolean)f0.decodeNullableSerializableElement(r0, 4, i.INSTANCE, boolean1);
                            v4 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                v2 = v4;
                list1 = list2;
                integer2 = integer3;
                integer1 = integer4;
                boolean0 = boolean1;
            }
            f0.endStructure(r0);
            return new SearchNameResultDTO(v2, v1, list1, integer2, integer1, boolean0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((SearchNameResultDTO)object0));
        }

        public final void serialize(J8.l l0, SearchNameResultDTO searchNameResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(searchNameResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            SearchNameResultDTO.write$Self$app_prodRelease(searchNameResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchNameResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchNameResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List list;
    private final Boolean more;
    private final Integer pageableCount;
    private int resultCode;
    private final Integer totalCount;

    static {
        SearchNameResultDTO.Companion = new Companion(null);
        SearchNameResultDTO.$stable = 8;
        c c0 = new c(13);
        SearchNameResultDTO.$childSerializers = new l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, c0), null, null, null};
    }

    public SearchNameResultDTO() {
        this(0, null, null, null, null, 0x1F, null);
    }

    public SearchNameResultDTO(int v, int v1, List list0, Integer integer0, Integer integer1, Boolean boolean0, D0 d00) {
        super();
        if((v & 1) == 0) {
            v1 = 0;
        }
        this.resultCode = v1;
        this.list = (v & 2) == 0 ? null : list0;
        this.pageableCount = (v & 4) == 0 ? null : integer0;
        this.totalCount = (v & 8) == 0 ? null : integer1;
        if((v & 16) == 0) {
            this.more = null;
            return;
        }
        this.more = boolean0;
    }

    public SearchNameResultDTO(int v, List list0, Integer integer0, Integer integer1, Boolean boolean0) {
        super();
        this.resultCode = v;
        this.list = list0;
        this.pageableCount = integer0;
        this.totalCount = integer1;
        this.more = boolean0;
    }

    public SearchNameResultDTO(int v, List list0, Integer integer0, Integer integer1, Boolean boolean0, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v, ((v1 & 2) == 0 ? list0 : null), ((v1 & 4) == 0 ? integer0 : null), ((v1 & 8) == 0 ? integer1 : null), ((v1 & 16) == 0 ? boolean0 : null));
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(new p());
    }

    public final int component1() {
        return this.resultCode;
    }

    public final List component2() {
        return this.list;
    }

    public final Integer component3() {
        return this.pageableCount;
    }

    public final Integer component4() {
        return this.totalCount;
    }

    public final Boolean component5() {
        return this.more;
    }

    public final SearchNameResultDTO copy(int v, List list0, Integer integer0, Integer integer1, Boolean boolean0) {
        return new SearchNameResultDTO(v, list0, integer0, integer1, boolean0);
    }

    public static SearchNameResultDTO copy$default(SearchNameResultDTO searchNameResultDTO0, int v, List list0, Integer integer0, Integer integer1, Boolean boolean0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = searchNameResultDTO0.resultCode;
        }
        if((v1 & 2) != 0) {
            list0 = searchNameResultDTO0.list;
        }
        if((v1 & 4) != 0) {
            integer0 = searchNameResultDTO0.pageableCount;
        }
        if((v1 & 8) != 0) {
            integer1 = searchNameResultDTO0.totalCount;
        }
        if((v1 & 16) != 0) {
            boolean0 = searchNameResultDTO0.more;
        }
        return searchNameResultDTO0.copy(v, list0, integer0, integer1, boolean0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SearchNameResultDTO)) {
            return false;
        }
        if(this.resultCode != ((SearchNameResultDTO)object0).resultCode) {
            return false;
        }
        if(!A.areEqual(this.list, ((SearchNameResultDTO)object0).list)) {
            return false;
        }
        if(!A.areEqual(this.pageableCount, ((SearchNameResultDTO)object0).pageableCount)) {
            return false;
        }
        return A.areEqual(this.totalCount, ((SearchNameResultDTO)object0).totalCount) ? A.areEqual(this.more, ((SearchNameResultDTO)object0).more) : false;
    }

    public final List getList() {
        return this.list;
    }

    public final Boolean getMore() {
        return this.more;
    }

    public final Integer getPageableCount() {
        return this.pageableCount;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public int getResultCode() {
        return this.resultCode;
    }

    public final Integer getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        int v = this.resultCode;
        int v1 = 0;
        int v2 = this.list == null ? 0 : this.list.hashCode();
        int v3 = this.pageableCount == null ? 0 : this.pageableCount.hashCode();
        int v4 = this.totalCount == null ? 0 : this.totalCount.hashCode();
        Boolean boolean0 = this.more;
        if(boolean0 != null) {
            v1 = boolean0.hashCode();
        }
        return (((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v1;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public void setResultCode(int v) {
        this.resultCode = v;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public SearchNameResultModel toModel() {
        List list1;
        List list0 = this.list;
        if(list0 == null) {
            list1 = h0.emptyList();
        }
        else {
            list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                list1.add(((SearchedNameModel)((SearchedNameDTO)object0).toModel()));
            }
        }
        boolean z = false;
        int v = this.pageableCount == null ? 0 : ((int)this.pageableCount);
        int v1 = this.totalCount == null ? 0 : ((int)this.totalCount);
        Boolean boolean0 = this.more;
        if(boolean0 != null) {
            z = boolean0.booleanValue();
        }
        return new SearchNameResultModel(list1, v, v1, z);
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "SearchNameResultDTO(resultCode=" + this.resultCode + ", list=" + this.list + ", pageableCount=" + this.pageableCount + ", totalCount=" + this.totalCount + ", more=" + this.more + ")";
    }

    public static final void write$Self$app_prodRelease(SearchNameResultDTO searchNameResultDTO0, h h0, r r0) {
        l[] arr_l = SearchNameResultDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || searchNameResultDTO0.getResultCode() != 0) {
            h0.encodeIntElement(r0, 0, searchNameResultDTO0.getResultCode());
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || searchNameResultDTO0.list != null) {
            h0.encodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.h)arr_l[1].getValue()), searchNameResultDTO0.list);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || searchNameResultDTO0.pageableCount != null) {
            h0.encodeNullableSerializableElement(r0, 2, S.INSTANCE, searchNameResultDTO0.pageableCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || searchNameResultDTO0.totalCount != null) {
            h0.encodeNullableSerializableElement(r0, 3, S.INSTANCE, searchNameResultDTO0.totalCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || searchNameResultDTO0.more != null) {
            h0.encodeNullableSerializableElement(r0, 4, i.INSTANCE, searchNameResultDTO0.more);
        }
    }
}

