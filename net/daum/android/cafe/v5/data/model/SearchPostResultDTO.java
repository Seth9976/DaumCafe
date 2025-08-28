package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.q;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.SearchPostResultModel;
import net.daum.android.cafe.v5.domain.model.SearchedPostModel;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001B\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002:;BS\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\u0004\b\u000F\u0010\u0010B[\b\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0005\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013\u00A2\u0006\u0004\b\u000F\u0010\u0014J\b\u0010$\u001A\u00020\u0002H\u0016J\t\u0010%\u001A\u00020\u0005H\u00C6\u0003J\u0011\u0010&\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00C6\u0003J\u0010\u0010\'\u001A\u0004\u0018\u00010\nH\u00C6\u0003\u00A2\u0006\u0002\u0010\u001CJ\u0010\u0010(\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0002\u0010\u001FJ\u0010\u0010)\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0002\u0010\u001FJ\u000B\u0010*\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003JZ\u0010+\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000EH\u00C6\u0001\u00A2\u0006\u0002\u0010,J\u0013\u0010-\u001A\u00020\n2\b\u0010.\u001A\u0004\u0018\u00010/H\u00D6\u0003J\t\u00100\u001A\u00020\u0005H\u00D6\u0001J\t\u00101\u001A\u00020\u000EH\u00D6\u0001J%\u00102\u001A\u0002032\u0006\u00104\u001A\u00020\u00002\u0006\u00105\u001A\u0002062\u0006\u00107\u001A\u000208H\u0001\u00A2\u0006\u0002\b9R\u001A\u0010\u0004\u001A\u00020\u0005X\u0096\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0015\u0010\t\u001A\u0004\u0018\u00010\n\u00A2\u0006\n\n\u0002\u0010\u001D\u001A\u0004\b\u001B\u0010\u001CR\u0015\u0010\u000B\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\n\n\u0002\u0010 \u001A\u0004\b\u001E\u0010\u001FR\u0015\u0010\f\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\n\n\u0002\u0010 \u001A\u0004\b!\u0010\u001FR\u0013\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#\u00A8\u0006<"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchPostResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchPostResultModel;", "Lnet/daum/android/cafe/model/RequestResult;", "resultCode", "", "list", "", "Lnet/daum/android/cafe/v5/data/model/SearchedPostDTO;", "more", "", "pageableCount", "totalCount", "searchCtx", "", "<init>", "(ILjava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getResultCode", "()I", "setResultCode", "(I)V", "getList", "()Ljava/util/List;", "getMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPageableCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalCount", "getSearchCtx", "()Ljava/lang/String;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/util/List;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lnet/daum/android/cafe/v5/data/model/SearchPostResultDTO;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class SearchPostResultDTO extends RequestResult implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/SearchPostResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchPostResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer searchPostResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = searchPostResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.SearchPostResultDTO", searchPostResultDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("resultCode", true);
            pluginGeneratedSerialDescriptor0.addElement("list", true);
            pluginGeneratedSerialDescriptor0.addElement("more", true);
            pluginGeneratedSerialDescriptor0.addElement("pageableCount", true);
            pluginGeneratedSerialDescriptor0.addElement("totalCount", true);
            pluginGeneratedSerialDescriptor0.addElement("searchCtx", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(((b)SearchPostResultDTO.$childSerializers[1].getValue()));
            b b1 = I8.a.getNullable(i.INSTANCE);
            b b2 = I8.a.getNullable(S.INSTANCE);
            b b3 = I8.a.getNullable(S.INSTANCE);
            b b4 = I8.a.getNullable(I0.INSTANCE);
            return new b[]{S.INSTANCE, b0, b1, b2, b3, b4};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final SearchPostResultDTO deserialize(j j0) {
            int v2;
            Boolean boolean1;
            Integer integer3;
            Integer integer2;
            String s;
            int v1;
            List list1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = SearchPostResultDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                List list0 = (List)f0.decodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                Boolean boolean0 = (Boolean)f0.decodeNullableSerializableElement(r0, 2, i.INSTANCE, null);
                Integer integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 3, S.INSTANCE, null);
                Integer integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 4, S.INSTANCE, null);
                list1 = list0;
                v1 = v;
                s = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, null);
                integer2 = integer0;
                integer3 = integer1;
                boolean1 = boolean0;
                v2 = 0x3F;
            }
            else {
                int v3 = 0;
                List list2 = null;
                Boolean boolean2 = null;
                Integer integer4 = null;
                Integer integer5 = null;
                String s1 = null;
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
                            boolean2 = (Boolean)f0.decodeNullableSerializableElement(r0, 2, i.INSTANCE, boolean2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            integer4 = (Integer)f0.decodeNullableSerializableElement(r0, 3, S.INSTANCE, integer4);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            integer5 = (Integer)f0.decodeNullableSerializableElement(r0, 4, S.INSTANCE, integer5);
                            v4 |= 16;
                            break;
                        }
                        case 5: {
                            s1 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, s1);
                            v4 |= 0x20;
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
                boolean1 = boolean2;
                integer2 = integer4;
                integer3 = integer5;
                s = s1;
            }
            f0.endStructure(r0);
            return new SearchPostResultDTO(v2, v1, list1, boolean1, integer2, integer3, s, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((SearchPostResultDTO)object0));
        }

        public final void serialize(J8.l l0, SearchPostResultDTO searchPostResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(searchPostResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            SearchPostResultDTO.write$Self$app_prodRelease(searchPostResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/SearchPostResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/SearchPostResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String searchCtx;
    private final Integer totalCount;

    static {
        SearchPostResultDTO.Companion = new Companion(null);
        SearchPostResultDTO.$stable = 8;
        c c0 = new c(14);
        SearchPostResultDTO.$childSerializers = new l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, c0), null, null, null, null};
    }

    public SearchPostResultDTO() {
        this(0, null, null, null, null, null, 0x3F, null);
    }

    public SearchPostResultDTO(int v, int v1, List list0, Boolean boolean0, Integer integer0, Integer integer1, String s, D0 d00) {
        super();
        if((v & 1) == 0) {
            v1 = 0;
        }
        this.resultCode = v1;
        this.list = (v & 2) == 0 ? null : list0;
        this.more = (v & 4) == 0 ? null : boolean0;
        this.pageableCount = (v & 8) == 0 ? null : integer0;
        this.totalCount = (v & 16) == 0 ? null : integer1;
        if((v & 0x20) == 0) {
            this.searchCtx = null;
            return;
        }
        this.searchCtx = s;
    }

    public SearchPostResultDTO(int v, List list0, Boolean boolean0, Integer integer0, Integer integer1, String s) {
        super();
        this.resultCode = v;
        this.list = list0;
        this.more = boolean0;
        this.pageableCount = integer0;
        this.totalCount = integer1;
        this.searchCtx = s;
    }

    public SearchPostResultDTO(int v, List list0, Boolean boolean0, Integer integer0, Integer integer1, String s, int v1, s s1) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v, ((v1 & 2) == 0 ? list0 : null), ((v1 & 4) == 0 ? boolean0 : null), ((v1 & 8) == 0 ? integer0 : null), ((v1 & 16) == 0 ? integer1 : null), ((v1 & 0x20) == 0 ? s : null));
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(new q());
    }

    public final int component1() {
        return this.resultCode;
    }

    public final List component2() {
        return this.list;
    }

    public final Boolean component3() {
        return this.more;
    }

    public final Integer component4() {
        return this.pageableCount;
    }

    public final Integer component5() {
        return this.totalCount;
    }

    public final String component6() {
        return this.searchCtx;
    }

    public final SearchPostResultDTO copy(int v, List list0, Boolean boolean0, Integer integer0, Integer integer1, String s) {
        return new SearchPostResultDTO(v, list0, boolean0, integer0, integer1, s);
    }

    public static SearchPostResultDTO copy$default(SearchPostResultDTO searchPostResultDTO0, int v, List list0, Boolean boolean0, Integer integer0, Integer integer1, String s, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = searchPostResultDTO0.resultCode;
        }
        if((v1 & 2) != 0) {
            list0 = searchPostResultDTO0.list;
        }
        if((v1 & 4) != 0) {
            boolean0 = searchPostResultDTO0.more;
        }
        if((v1 & 8) != 0) {
            integer0 = searchPostResultDTO0.pageableCount;
        }
        if((v1 & 16) != 0) {
            integer1 = searchPostResultDTO0.totalCount;
        }
        if((v1 & 0x20) != 0) {
            s = searchPostResultDTO0.searchCtx;
        }
        return searchPostResultDTO0.copy(v, list0, boolean0, integer0, integer1, s);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof SearchPostResultDTO)) {
            return false;
        }
        if(this.resultCode != ((SearchPostResultDTO)object0).resultCode) {
            return false;
        }
        if(!A.areEqual(this.list, ((SearchPostResultDTO)object0).list)) {
            return false;
        }
        if(!A.areEqual(this.more, ((SearchPostResultDTO)object0).more)) {
            return false;
        }
        if(!A.areEqual(this.pageableCount, ((SearchPostResultDTO)object0).pageableCount)) {
            return false;
        }
        return A.areEqual(this.totalCount, ((SearchPostResultDTO)object0).totalCount) ? A.areEqual(this.searchCtx, ((SearchPostResultDTO)object0).searchCtx) : false;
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

    public final String getSearchCtx() {
        return this.searchCtx;
    }

    public final Integer getTotalCount() {
        return this.totalCount;
    }

    @Override
    public int hashCode() {
        int v = this.resultCode;
        int v1 = 0;
        int v2 = this.list == null ? 0 : this.list.hashCode();
        int v3 = this.more == null ? 0 : this.more.hashCode();
        int v4 = this.pageableCount == null ? 0 : this.pageableCount.hashCode();
        int v5 = this.totalCount == null ? 0 : this.totalCount.hashCode();
        String s = this.searchCtx;
        if(s != null) {
            v1 = s.hashCode();
        }
        return ((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v1;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public void setResultCode(int v) {
        this.resultCode = v;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public SearchPostResultModel toModel() {
        List list0 = this.list;
        if(list0 != null) {
            List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                list1.add(((SearchedPostModel)((SearchedPostDTO)object0).toModel()));
            }
            return new SearchPostResultModel(list1, (this.more == null ? false : this.more.booleanValue()), (this.pageableCount == null ? 0 : ((int)this.pageableCount)), (this.totalCount == null ? 0 : ((int)this.totalCount)), (this.searchCtx == null ? "" : this.searchCtx));
        }
        return new SearchPostResultModel(h0.emptyList(), (this.more == null ? false : this.more.booleanValue()), (this.pageableCount == null ? 0 : ((int)this.pageableCount)), (this.totalCount == null ? 0 : ((int)this.totalCount)), (this.searchCtx == null ? "" : this.searchCtx));
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "SearchPostResultDTO(resultCode=" + this.resultCode + ", list=" + this.list + ", more=" + this.more + ", pageableCount=" + this.pageableCount + ", totalCount=" + this.totalCount + ", searchCtx=" + this.searchCtx + ")";
    }

    public static final void write$Self$app_prodRelease(SearchPostResultDTO searchPostResultDTO0, h h0, r r0) {
        l[] arr_l = SearchPostResultDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || searchPostResultDTO0.getResultCode() != 0) {
            h0.encodeIntElement(r0, 0, searchPostResultDTO0.getResultCode());
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || searchPostResultDTO0.list != null) {
            h0.encodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.h)arr_l[1].getValue()), searchPostResultDTO0.list);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || searchPostResultDTO0.more != null) {
            h0.encodeNullableSerializableElement(r0, 2, i.INSTANCE, searchPostResultDTO0.more);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || searchPostResultDTO0.pageableCount != null) {
            h0.encodeNullableSerializableElement(r0, 3, S.INSTANCE, searchPostResultDTO0.pageableCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || searchPostResultDTO0.totalCount != null) {
            h0.encodeNullableSerializableElement(r0, 4, S.INSTANCE, searchPostResultDTO0.totalCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 5) || searchPostResultDTO0.searchCtx != null) {
            h0.encodeNullableSerializableElement(r0, 5, I0.INSTANCE, searchPostResultDTO0.searchCtx);
        }
    }
}

