package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.m;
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
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemListModel;
import net.daum.android.cafe.v5.domain.model.OcafeMainHomeItemModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002)*BW\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\n\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\f\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\r¢\u0006\u0004\b\u000F\u0010\u0010Bc\b\u0010\u0012\u0006\u0010\u0011\u001A\u00020\n\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\u000E\u0010\f\u001A\n\u0012\u0004\u0012\u00020\u000E\u0018\u00010\r\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000F\u0010\u0014J\b\u0010 \u001A\u00020\u0002H\u0016J%\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020\u00002\u0006\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0007\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0018R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0018R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0013\u0010\u000B\u001A\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0018R\u0017\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\r¢\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001F¨\u0006+"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemListDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafeMainHomeItemListModel;", "hasMore", "", "lastToken", "", "firstToken", "secondLastToken", "poolDepth", "", "postsType", "items", "", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemDTO;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getHasMore", "()Z", "getLastToken", "()Ljava/lang/String;", "getFirstToken", "getSecondLastToken", "getPoolDepth", "()I", "getPostsType", "getItems", "()Ljava/util/List;", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeMainHomeItemListDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeMainHomeItemListDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemListDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeMainHomeItemListDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeMainHomeItemListDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeMainHomeItemListDTO", ocafeMainHomeItemListDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("hasMore", false);
            pluginGeneratedSerialDescriptor0.addElement("lastToken", true);
            pluginGeneratedSerialDescriptor0.addElement("firstToken", true);
            pluginGeneratedSerialDescriptor0.addElement("secondLastToken", true);
            pluginGeneratedSerialDescriptor0.addElement("poolDepth", true);
            pluginGeneratedSerialDescriptor0.addElement("postsType", true);
            pluginGeneratedSerialDescriptor0.addElement("items", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OcafeMainHomeItemListDTO.$childSerializers;
            return new b[]{i.INSTANCE, I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(I0.INSTANCE), S.INSTANCE, I8.a.getNullable(I0.INSTANCE), arr_l[6].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeMainHomeItemListDTO deserialize(j j0) {
            String s7;
            int v2;
            String s6;
            int v1;
            String s5;
            String s4;
            boolean z1;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeMainHomeItemListDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                boolean z = f0.decodeBooleanElement(r0, 0);
                String s = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, null);
                String s1 = (String)f0.decodeNullableSerializableElement(r0, 2, I0.INSTANCE, null);
                String s2 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, null);
                int v = f0.decodeIntElement(r0, 4);
                String s3 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, null);
                list0 = (List)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
                z1 = z;
                s4 = s3;
                s5 = s2;
                v1 = v;
                s6 = s1;
                v2 = 0x7F;
                s7 = s;
            }
            else {
                boolean z2 = false;
                int v3 = 0;
                List list1 = null;
                String s8 = null;
                String s9 = null;
                String s10 = null;
                String s11 = null;
                int v4 = 0;
                boolean z3 = true;
                while(z3) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            z2 = f0.decodeBooleanElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s8 = (String)f0.decodeNullableSerializableElement(r0, 1, I0.INSTANCE, s8);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            s9 = (String)f0.decodeNullableSerializableElement(r0, 2, I0.INSTANCE, s9);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            s10 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, s10);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            v4 = f0.decodeIntElement(r0, 4);
                            v3 |= 16;
                            break;
                        }
                        case 5: {
                            s11 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, s11);
                            v3 |= 0x20;
                            break;
                        }
                        case 6: {
                            list1 = (List)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), list1);
                            v3 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                z1 = z2;
                list0 = list1;
                s4 = s11;
                v1 = v4;
                v2 = v3;
                s7 = s8;
                s6 = s9;
                s5 = s10;
            }
            f0.endStructure(r0);
            return new OcafeMainHomeItemListDTO(v2, z1, s7, s6, s5, v1, s4, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeMainHomeItemListDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeMainHomeItemListDTO ocafeMainHomeItemListDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeMainHomeItemListDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeMainHomeItemListDTO.write$Self$app_prodRelease(ocafeMainHomeItemListDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemListDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeMainHomeItemListDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String firstToken;
    private final boolean hasMore;
    private final List items;
    private final String lastToken;
    private final int poolDepth;
    private final String postsType;
    private final String secondLastToken;

    static {
        OcafeMainHomeItemListDTO.Companion = new Companion(null);
        OcafeMainHomeItemListDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(13);
        OcafeMainHomeItemListDTO.$childSerializers = new l[]{null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public OcafeMainHomeItemListDTO(int v, boolean z, String s, String s1, String s2, int v1, String s3, List list0, D0 d00) {
        if(65 != (v & 65)) {
            t0.throwMissingFieldException(v, 65, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.hasMore = z;
        this.lastToken = (v & 2) == 0 ? null : s;
        this.firstToken = (v & 4) == 0 ? null : s1;
        this.secondLastToken = (v & 8) == 0 ? null : s2;
        this.poolDepth = (v & 16) == 0 ? 0 : v1;
        this.postsType = (v & 0x20) == 0 ? null : s3;
        this.items = list0;
    }

    public OcafeMainHomeItemListDTO(boolean z, String s, String s1, String s2, int v, String s3, List list0) {
        A.checkNotNullParameter(list0, "items");
        super();
        this.hasMore = z;
        this.lastToken = s;
        this.firstToken = s1;
        this.secondLastToken = s2;
        this.poolDepth = v;
        this.postsType = s3;
        this.items = list0;
    }

    public OcafeMainHomeItemListDTO(boolean z, String s, String s1, String s2, int v, String s3, List list0, int v1, s s4) {
        this(z, ((v1 & 2) == 0 ? s : null), ((v1 & 4) == 0 ? s1 : null), ((v1 & 8) == 0 ? s2 : null), ((v1 & 16) == 0 ? v : 0), ((v1 & 0x20) == 0 ? s3 : null), list0);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(new m());
    }

    public final String getFirstToken() {
        return this.firstToken;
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

    public final int getPoolDepth() {
        return this.poolDepth;
    }

    public final String getPostsType() {
        return this.postsType;
    }

    public final String getSecondLastToken() {
        return this.secondLastToken;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OcafeMainHomeItemListModel toModel() {
        boolean z = this.hasMore;
        String s = this.lastToken;
        String s1 = this.firstToken;
        String s2 = this.secondLastToken;
        int v = this.poolDepth;
        String s3 = this.postsType;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.items, 10));
        for(Object object0: this.items) {
            arrayList0.add(((OcafeMainHomeItemModel)((OcafeMainHomeItemDTO)object0).toModel()));
        }
        return new OcafeMainHomeItemListModel(z, s, s1, s2, v, s3, arrayList0);
    }

    public static final void write$Self$app_prodRelease(OcafeMainHomeItemListDTO ocafeMainHomeItemListDTO0, h h0, r r0) {
        l[] arr_l = OcafeMainHomeItemListDTO.$childSerializers;
        h0.encodeBooleanElement(r0, 0, ocafeMainHomeItemListDTO0.hasMore);
        if(h0.shouldEncodeElementDefault(r0, 1) || ocafeMainHomeItemListDTO0.lastToken != null) {
            h0.encodeNullableSerializableElement(r0, 1, I0.INSTANCE, ocafeMainHomeItemListDTO0.lastToken);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || ocafeMainHomeItemListDTO0.firstToken != null) {
            h0.encodeNullableSerializableElement(r0, 2, I0.INSTANCE, ocafeMainHomeItemListDTO0.firstToken);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || ocafeMainHomeItemListDTO0.secondLastToken != null) {
            h0.encodeNullableSerializableElement(r0, 3, I0.INSTANCE, ocafeMainHomeItemListDTO0.secondLastToken);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || ocafeMainHomeItemListDTO0.poolDepth != 0) {
            h0.encodeIntElement(r0, 4, ocafeMainHomeItemListDTO0.poolDepth);
        }
        if(h0.shouldEncodeElementDefault(r0, 5) || ocafeMainHomeItemListDTO0.postsType != null) {
            h0.encodeNullableSerializableElement(r0, 5, I0.INSTANCE, ocafeMainHomeItemListDTO0.postsType);
        }
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)arr_l[6].getValue()), ocafeMainHomeItemListDTO0.items);
    }
}

