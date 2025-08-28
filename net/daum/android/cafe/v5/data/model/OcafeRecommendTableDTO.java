package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.RecommendTableItemModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()BA\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0010\b\u0002\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000E\u0010\u000FB[\b\u0010\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\u000E\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000E\u0010\u0014J\b\u0010\u001F\u001A\u00020\u0002H\u0016J%\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020\u00002\u0006\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&H\u0001¢\u0006\u0002\b\'R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0018R\u0011\u0010\b\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0018R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0019\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001E¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTableDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/RecommendTableItemModel;", "tableId", "", "name", "", "description", "introduction", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "posts", "", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablePostDTO;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getIntroduction", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getPosts", "()Ljava/util/List;", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeRecommendTableDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeRecommendTableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeRecommendTableDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeRecommendTableDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeRecommendTableDTO", ocafeRecommendTableDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("introduction", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("posts", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(((b)OcafeRecommendTableDTO.$childSerializers[5].getValue()));
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, TableTypeDTO.Companion, b0};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeRecommendTableDTO deserialize(j j0) {
            long v2;
            int v1;
            String s6;
            TableTypeDTO tableTypeDTO1;
            String s5;
            String s4;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeRecommendTableDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                String s3 = f0.decodeStringElement(r0, 3);
                TableTypeDTO tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 4, TableTypeDTO.Companion, null);
                list0 = (List)f0.decodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), null);
                s4 = s1;
                s5 = s3;
                tableTypeDTO1 = tableTypeDTO0;
                s6 = s2;
                v1 = 0x3F;
                v2 = v;
            }
            else {
                int v3 = 0;
                TableTypeDTO tableTypeDTO2 = null;
                List list1 = null;
                long v4 = 0L;
                String s7 = null;
                String s8 = null;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v4 = f0.decodeLongElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            s7 = f0.decodeStringElement(r0, 2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            s8 = f0.decodeStringElement(r0, 3);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            tableTypeDTO2 = (TableTypeDTO)f0.decodeSerializableElement(r0, 4, TableTypeDTO.Companion, tableTypeDTO2);
                            v3 |= 16;
                            break;
                        }
                        case 5: {
                            list1 = (List)f0.decodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), list1);
                            v3 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                s4 = s;
                s6 = s7;
                s5 = s8;
                tableTypeDTO1 = tableTypeDTO2;
                list0 = list1;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new OcafeRecommendTableDTO(v1, v2, s4, s6, s5, tableTypeDTO1, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeRecommendTableDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeRecommendTableDTO ocafeRecommendTableDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeRecommendTableDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeRecommendTableDTO.write$Self$app_prodRelease(ocafeRecommendTableDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String description;
    private final String introduction;
    private final String name;
    private final List posts;
    private final long tableId;
    private final TableTypeDTO tableType;

    static {
        OcafeRecommendTableDTO.Companion = new Companion(null);
        OcafeRecommendTableDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(17);
        OcafeRecommendTableDTO.$childSerializers = new l[]{null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public OcafeRecommendTableDTO(int v, long v1, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, List list0, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.name = s;
        this.description = s1;
        this.introduction = s2;
        this.tableType = tableTypeDTO0;
        if((v & 0x20) == 0) {
            this.posts = null;
            return;
        }
        this.posts = list0;
    }

    public OcafeRecommendTableDTO(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "introduction");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.introduction = s2;
        this.tableType = tableTypeDTO0;
        this.posts = list0;
    }

    public OcafeRecommendTableDTO(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, List list0, int v1, s s3) {
        this(v, s, s1, s2, tableTypeDTO0, ((v1 & 0x20) == 0 ? list0 : null));
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OcafeRecommendTablePostDTO..serializer.INSTANCE);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIntroduction() {
        return this.introduction;
    }

    public final String getName() {
        return this.name;
    }

    public final List getPosts() {
        return this.posts;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeDTO getTableType() {
        return this.tableType;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public RecommendTableItemModel toModel() {
        long v = this.tableId;
        String s = this.name;
        String s1 = this.description;
        String s2 = this.introduction;
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        List list0 = this.posts;
        if(list0 != null) {
            List list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                list1.add(((OcafeRecommendTablePostDTO)object0).toModel());
            }
            return new RecommendTableItemModel(v, s, s1, s2, ((TableTypeModel)a0), list1);
        }
        return new RecommendTableItemModel(v, s, s1, s2, ((TableTypeModel)a0), h0.emptyList());
    }

    public static final void write$Self$app_prodRelease(OcafeRecommendTableDTO ocafeRecommendTableDTO0, h h0, r r0) {
        l[] arr_l = OcafeRecommendTableDTO.$childSerializers;
        h0.encodeLongElement(r0, 0, ocafeRecommendTableDTO0.tableId);
        h0.encodeStringElement(r0, 1, ocafeRecommendTableDTO0.name);
        h0.encodeStringElement(r0, 2, ocafeRecommendTableDTO0.description);
        h0.encodeStringElement(r0, 3, ocafeRecommendTableDTO0.introduction);
        h0.encodeSerializableElement(r0, 4, TableTypeDTO.Companion, ocafeRecommendTableDTO0.tableType);
        if(h0.shouldEncodeElementDefault(r0, 5) || ocafeRecommendTableDTO0.posts != null) {
            h0.encodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.h)arr_l[5].getValue()), ocafeRecommendTableDTO0.posts);
        }
    }
}

