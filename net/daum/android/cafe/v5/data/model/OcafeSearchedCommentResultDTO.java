package net.daum.android.cafe.v5.data.model;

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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.SearchCommentResultModel;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B5\u0012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\f\u0010\rBK\b\u0010\u0012\u0006\u0010\u000E\u001A\u00020\n\u0012\u000E\u0010\u0003\u001A\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\b\u0010\u0018\u001A\u00020\u0002H\u0016J%\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u00002\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001FH\u0001¢\u0006\u0002\b R\u0017\u0010\u0003\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0014R\u0011\u0010\b\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\u0014R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0016¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/SearchCommentResultModel;", "list", "", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentDTO;", "isMore", "", "isLastPage", "pageableCount", "", "totalCount", "<init>", "(Ljava/util/List;ZZII)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;ZZIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getList", "()Ljava/util/List;", "()Z", "getPageableCount", "()I", "getTotalCount", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeSearchedCommentResultDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeSearchedCommentResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeSearchedCommentResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeSearchedCommentResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeSearchedCommentResultDTO", ocafeSearchedCommentResultDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("list", false);
            pluginGeneratedSerialDescriptor0.addElement("isMore", false);
            pluginGeneratedSerialDescriptor0.addElement("isLastPage", false);
            pluginGeneratedSerialDescriptor0.addElement("pageableCount", false);
            pluginGeneratedSerialDescriptor0.addElement("totalCount", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{OcafeSearchedCommentResultDTO.$childSerializers[0].getValue(), i.INSTANCE, i.INSTANCE, S.INSTANCE, S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeSearchedCommentResultDTO deserialize(j j0) {
            int v2;
            boolean z3;
            int v1;
            int v;
            boolean z2;
            List list1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeSearchedCommentResultDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                List list0 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 1);
                boolean z1 = f0.decodeBooleanElement(r0, 2);
                list1 = list0;
                z2 = z;
                v = f0.decodeIntElement(r0, 3);
                v1 = f0.decodeIntElement(r0, 4);
                z3 = z1;
                v2 = 0x1F;
            }
            else {
                boolean z4 = false;
                int v3 = 0;
                boolean z5 = false;
                int v4 = 0;
                List list2 = null;
                int v5 = 0;
                boolean z6 = true;
                while(z6) {
                    int v6 = f0.decodeElementIndex(r0);
                    switch(v6) {
                        case -1: {
                            z6 = false;
                            break;
                        }
                        case 0: {
                            list2 = (List)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), list2);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            z4 = f0.decodeBooleanElement(r0, 1);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            z5 = f0.decodeBooleanElement(r0, 2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            v5 = f0.decodeIntElement(r0, 3);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            v3 = f0.decodeIntElement(r0, 4);
                            v4 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v6);
                        }
                    }
                }
                z2 = z4;
                v = v5;
                v1 = v3;
                z3 = z5;
                v2 = v4;
                list1 = list2;
            }
            f0.endStructure(r0);
            return new OcafeSearchedCommentResultDTO(v2, list1, z2, z3, v, v1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeSearchedCommentResultDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeSearchedCommentResultDTO ocafeSearchedCommentResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeSearchedCommentResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeSearchedCommentResultDTO.write$Self$app_prodRelease(ocafeSearchedCommentResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeSearchedCommentResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final int totalCount;

    static {
        OcafeSearchedCommentResultDTO.Companion = new Companion(null);
        OcafeSearchedCommentResultDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(23);
        OcafeSearchedCommentResultDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null, null, null, null};
    }

    public OcafeSearchedCommentResultDTO(int v, List list0, boolean z, boolean z1, int v1, int v2, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.list = list0;
        this.isMore = z;
        this.isLastPage = z1;
        this.pageableCount = v1;
        this.totalCount = v2;
    }

    public OcafeSearchedCommentResultDTO(List list0, boolean z, boolean z1, int v, int v1) {
        A.checkNotNullParameter(list0, "list");
        super();
        this.list = list0;
        this.isMore = z;
        this.isLastPage = z1;
        this.pageableCount = v;
        this.totalCount = v1;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OcafeSearchedCommentDTO..serializer.INSTANCE);
    }

    public final List getList() {
        return this.list;
    }

    public final int getPageableCount() {
        return this.pageableCount;
    }

    public final int getTotalCount() {
        return this.totalCount;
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

    public SearchCommentResultModel toModel() {
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.list, 10));
        for(Object object0: this.list) {
            arrayList0.add(((OcafeSearchedCommentDTO)object0).toModel());
        }
        return new SearchCommentResultModel(arrayList0, this.isMore, this.pageableCount, this.totalCount);
    }

    public static final void write$Self$app_prodRelease(OcafeSearchedCommentResultDTO ocafeSearchedCommentResultDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)OcafeSearchedCommentResultDTO.$childSerializers[0].getValue()), ocafeSearchedCommentResultDTO0.list);
        h0.encodeBooleanElement(r0, 1, ocafeSearchedCommentResultDTO0.isMore);
        h0.encodeBooleanElement(r0, 2, ocafeSearchedCommentResultDTO0.isLastPage);
        h0.encodeIntElement(r0, 3, ocafeSearchedCommentResultDTO0.pageableCount);
        h0.encodeIntElement(r0, 4, ocafeSearchedCommentResultDTO0.totalCount);
    }
}

