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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchResultModel;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001D\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002>?Be\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\u0011\u0010\u0012Bk\b\u0010\u0012\u0006\u0010\u0013\u001A\u00020\u0005\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u000E\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000E\u0010\t\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u00A2\u0006\u0004\b\u0011\u0010\u0016J\b\u0010\'\u001A\u00020\u0002H\u0016J\t\u0010(\u001A\u00020\u0005H\u00C6\u0003J\u0011\u0010)\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u00C6\u0003J\u0011\u0010*\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H\u00C6\u0003J\u0010\u0010+\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0002\u0010\u001FJ\u0010\u0010,\u001A\u0004\u0018\u00010\u0005H\u00C6\u0003\u00A2\u0006\u0002\u0010\u001FJ\u000B\u0010-\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003J\u0010\u0010.\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003\u00A2\u0006\u0002\u0010%Jl\u0010/\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00052\u0010\b\u0002\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000E2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0010H\u00C6\u0001\u00A2\u0006\u0002\u00100J\u0013\u00101\u001A\u00020\u00102\b\u00102\u001A\u0004\u0018\u000103H\u00D6\u0003J\t\u00104\u001A\u00020\u0005H\u00D6\u0001J\t\u00105\u001A\u00020\u000EH\u00D6\u0001J%\u00106\u001A\u0002072\u0006\u00108\u001A\u00020\u00002\u0006\u00109\u001A\u00020:2\u0006\u0010;\u001A\u00020<H\u0001\u00A2\u0006\u0002\b=R\u001A\u0010\u0004\u001A\u00020\u0005X\u0096\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u0019\u0010\u0006\u001A\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0019\u0010\t\u001A\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001CR\u0015\u0010\u000B\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\n\n\u0002\u0010 \u001A\u0004\b\u001E\u0010\u001FR\u0015\u0010\f\u001A\u0004\u0018\u00010\u0005\u00A2\u0006\n\n\u0002\u0010 \u001A\u0004\b!\u0010\u001FR\u0013\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0015\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\n\n\u0002\u0010&\u001A\u0004\b$\u0010%\u00A8\u0006@"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchPostResultDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafeShotSearchResultModel;", "Lnet/daum/android/cafe/model/RequestResult;", "resultCode", "", "list", "", "Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchedPostDTO;", "relateShots", "Lnet/daum/android/cafe/v5/data/model/OcafeRelateShotDTO;", "pageableCount", "totalCount", "searchCtx", "", "more", "", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getResultCode", "()I", "setResultCode", "(I)V", "getList", "()Ljava/util/List;", "getRelateShots", "getPageableCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTotalCount", "getSearchCtx", "()Ljava/lang/String;", "getMore", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ILjava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchPostResultDTO;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeShotSearchPostResultDTO extends RequestResult implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeShotSearchPostResultDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchPostResultDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeShotSearchPostResultDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeShotSearchPostResultDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeShotSearchPostResultDTO", ocafeShotSearchPostResultDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("resultCode", true);
            pluginGeneratedSerialDescriptor0.addElement("list", true);
            pluginGeneratedSerialDescriptor0.addElement("relateShots", true);
            pluginGeneratedSerialDescriptor0.addElement("pageableCount", true);
            pluginGeneratedSerialDescriptor0.addElement("totalCount", true);
            pluginGeneratedSerialDescriptor0.addElement("searchCtx", true);
            pluginGeneratedSerialDescriptor0.addElement("more", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OcafeShotSearchPostResultDTO.$childSerializers;
            b b0 = I8.a.getNullable(((b)arr_l[1].getValue()));
            b b1 = I8.a.getNullable(((b)arr_l[2].getValue()));
            b b2 = I8.a.getNullable(S.INSTANCE);
            b b3 = I8.a.getNullable(S.INSTANCE);
            b b4 = I8.a.getNullable(I0.INSTANCE);
            b b5 = I8.a.getNullable(i.INSTANCE);
            return new b[]{S.INSTANCE, b0, b1, b2, b3, b4, b5};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeShotSearchPostResultDTO deserialize(j j0) {
            List list3;
            int v2;
            Integer integer3;
            Integer integer2;
            String s1;
            Boolean boolean0;
            int v1;
            List list2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeShotSearchPostResultDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                int v = f0.decodeIntElement(r0, 0);
                List list0 = (List)f0.decodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                List list1 = (List)f0.decodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                Integer integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 3, S.INSTANCE, null);
                Integer integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 4, S.INSTANCE, null);
                String s = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, null);
                list2 = list1;
                v1 = v;
                boolean0 = (Boolean)f0.decodeNullableSerializableElement(r0, 6, i.INSTANCE, null);
                s1 = s;
                integer2 = integer0;
                integer3 = integer1;
                v2 = 0x7F;
                list3 = list0;
            }
            else {
                int v3 = 0;
                Boolean boolean1 = null;
                List list4 = null;
                List list5 = null;
                Integer integer4 = null;
                Integer integer5 = null;
                String s2 = null;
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
                            list4 = (List)f0.decodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list4);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            list5 = (List)f0.decodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), list5);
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
                            s2 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, s2);
                            v4 |= 0x20;
                            break;
                        }
                        case 6: {
                            boolean1 = (Boolean)f0.decodeNullableSerializableElement(r0, 6, i.INSTANCE, boolean1);
                            v4 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                boolean0 = boolean1;
                s1 = s2;
                v2 = v4;
                list3 = list4;
                list2 = list5;
                integer2 = integer4;
                integer3 = integer5;
            }
            f0.endStructure(r0);
            return new OcafeShotSearchPostResultDTO(v2, v1, list3, list2, integer2, integer3, s1, boolean0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeShotSearchPostResultDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeShotSearchPostResultDTO ocafeShotSearchPostResultDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeShotSearchPostResultDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeShotSearchPostResultDTO.write$Self$app_prodRelease(ocafeShotSearchPostResultDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchPostResultDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchPostResultDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List relateShots;
    private int resultCode;
    private final String searchCtx;
    private final Integer totalCount;

    static {
        OcafeShotSearchPostResultDTO.Companion = new Companion(null);
        OcafeShotSearchPostResultDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(25);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.a a1 = new net.daum.android.cafe.v5.data.model.a(26);
        OcafeShotSearchPostResultDTO.$childSerializers = new l[]{null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, a1), null, null, null, null};
    }

    public OcafeShotSearchPostResultDTO() {
        this(0, null, null, null, null, null, null, 0x7F, null);
    }

    public OcafeShotSearchPostResultDTO(int v, int v1, List list0, List list1, Integer integer0, Integer integer1, String s, Boolean boolean0, D0 d00) {
        super();
        if((v & 1) == 0) {
            v1 = 0;
        }
        this.resultCode = v1;
        this.list = (v & 2) == 0 ? null : list0;
        this.relateShots = (v & 4) == 0 ? null : list1;
        this.pageableCount = (v & 8) == 0 ? null : integer0;
        this.totalCount = (v & 16) == 0 ? null : integer1;
        this.searchCtx = (v & 0x20) == 0 ? null : s;
        if((v & 0x40) == 0) {
            this.more = null;
            return;
        }
        this.more = boolean0;
    }

    public OcafeShotSearchPostResultDTO(int v, List list0, List list1, Integer integer0, Integer integer1, String s, Boolean boolean0) {
        super();
        this.resultCode = v;
        this.list = list0;
        this.relateShots = list1;
        this.pageableCount = integer0;
        this.totalCount = integer1;
        this.searchCtx = s;
        this.more = boolean0;
    }

    public OcafeShotSearchPostResultDTO(int v, List list0, List list1, Integer integer0, Integer integer1, String s, Boolean boolean0, int v1, s s1) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v, ((v1 & 2) == 0 ? list0 : null), ((v1 & 4) == 0 ? list1 : null), ((v1 & 8) == 0 ? integer0 : null), ((v1 & 16) == 0 ? integer1 : null), ((v1 & 0x20) == 0 ? s : null), ((v1 & 0x40) == 0 ? boolean0 : null));
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OcafeShotSearchedPostDTO..serializer.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$2() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OcafeRelateShotDTO..serializer.INSTANCE);
    }

    public final int component1() {
        return this.resultCode;
    }

    public final List component2() {
        return this.list;
    }

    public final List component3() {
        return this.relateShots;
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

    public final Boolean component7() {
        return this.more;
    }

    public final OcafeShotSearchPostResultDTO copy(int v, List list0, List list1, Integer integer0, Integer integer1, String s, Boolean boolean0) {
        return new OcafeShotSearchPostResultDTO(v, list0, list1, integer0, integer1, s, boolean0);
    }

    public static OcafeShotSearchPostResultDTO copy$default(OcafeShotSearchPostResultDTO ocafeShotSearchPostResultDTO0, int v, List list0, List list1, Integer integer0, Integer integer1, String s, Boolean boolean0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = ocafeShotSearchPostResultDTO0.resultCode;
        }
        if((v1 & 2) != 0) {
            list0 = ocafeShotSearchPostResultDTO0.list;
        }
        if((v1 & 4) != 0) {
            list1 = ocafeShotSearchPostResultDTO0.relateShots;
        }
        if((v1 & 8) != 0) {
            integer0 = ocafeShotSearchPostResultDTO0.pageableCount;
        }
        if((v1 & 16) != 0) {
            integer1 = ocafeShotSearchPostResultDTO0.totalCount;
        }
        if((v1 & 0x20) != 0) {
            s = ocafeShotSearchPostResultDTO0.searchCtx;
        }
        if((v1 & 0x40) != 0) {
            boolean0 = ocafeShotSearchPostResultDTO0.more;
        }
        return ocafeShotSearchPostResultDTO0.copy(v, list0, list1, integer0, integer1, s, boolean0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeShotSearchPostResultDTO)) {
            return false;
        }
        if(this.resultCode != ((OcafeShotSearchPostResultDTO)object0).resultCode) {
            return false;
        }
        if(!A.areEqual(this.list, ((OcafeShotSearchPostResultDTO)object0).list)) {
            return false;
        }
        if(!A.areEqual(this.relateShots, ((OcafeShotSearchPostResultDTO)object0).relateShots)) {
            return false;
        }
        if(!A.areEqual(this.pageableCount, ((OcafeShotSearchPostResultDTO)object0).pageableCount)) {
            return false;
        }
        if(!A.areEqual(this.totalCount, ((OcafeShotSearchPostResultDTO)object0).totalCount)) {
            return false;
        }
        return A.areEqual(this.searchCtx, ((OcafeShotSearchPostResultDTO)object0).searchCtx) ? A.areEqual(this.more, ((OcafeShotSearchPostResultDTO)object0).more) : false;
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

    public final List getRelateShots() {
        return this.relateShots;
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
        int v3 = this.relateShots == null ? 0 : this.relateShots.hashCode();
        int v4 = this.pageableCount == null ? 0 : this.pageableCount.hashCode();
        int v5 = this.totalCount == null ? 0 : this.totalCount.hashCode();
        int v6 = this.searchCtx == null ? 0 : this.searchCtx.hashCode();
        Boolean boolean0 = this.more;
        if(boolean0 != null) {
            v1 = boolean0.hashCode();
        }
        return (((((v * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v1;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public void setResultCode(int v) {
        this.resultCode = v;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OcafeShotSearchResultModel toModel() {
        List list3;
        List list1;
        List list0 = this.list;
        if(list0 == null) {
            list1 = h0.emptyList();
        }
        else {
            list1 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                list1.add(((OcafeShotSearchedPostDTO)object0).toModel());
            }
        }
        List list2 = this.relateShots;
        if(list2 == null) {
            list3 = h0.emptyList();
        }
        else {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list2, 10));
            for(Object object1: list2) {
                arrayList0.add(((OcafeRelateShotDTO)object1).toModel());
            }
            list3 = arrayList0;
        }
        int v = this.pageableCount == null ? 0 : ((int)this.pageableCount);
        int v1 = this.totalCount == null ? 0 : ((int)this.totalCount);
        String s = this.searchCtx == null ? "" : this.searchCtx;
        return this.more == null ? new OcafeShotSearchResultModel(list1, list3, v, v1, s, false) : new OcafeShotSearchResultModel(list1, list3, v, v1, s, this.more.booleanValue());
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return "OcafeShotSearchPostResultDTO(resultCode=" + this.resultCode + ", list=" + this.list + ", relateShots=" + this.relateShots + ", pageableCount=" + this.pageableCount + ", totalCount=" + this.totalCount + ", searchCtx=" + this.searchCtx + ", more=" + this.more + ")";
    }

    public static final void write$Self$app_prodRelease(OcafeShotSearchPostResultDTO ocafeShotSearchPostResultDTO0, h h0, r r0) {
        l[] arr_l = OcafeShotSearchPostResultDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || ocafeShotSearchPostResultDTO0.getResultCode() != 0) {
            h0.encodeIntElement(r0, 0, ocafeShotSearchPostResultDTO0.getResultCode());
        }
        if(h0.shouldEncodeElementDefault(r0, 1) || ocafeShotSearchPostResultDTO0.list != null) {
            h0.encodeNullableSerializableElement(r0, 1, ((kotlinx.serialization.h)arr_l[1].getValue()), ocafeShotSearchPostResultDTO0.list);
        }
        if(h0.shouldEncodeElementDefault(r0, 2) || ocafeShotSearchPostResultDTO0.relateShots != null) {
            h0.encodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.h)arr_l[2].getValue()), ocafeShotSearchPostResultDTO0.relateShots);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || ocafeShotSearchPostResultDTO0.pageableCount != null) {
            h0.encodeNullableSerializableElement(r0, 3, S.INSTANCE, ocafeShotSearchPostResultDTO0.pageableCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || ocafeShotSearchPostResultDTO0.totalCount != null) {
            h0.encodeNullableSerializableElement(r0, 4, S.INSTANCE, ocafeShotSearchPostResultDTO0.totalCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 5) || ocafeShotSearchPostResultDTO0.searchCtx != null) {
            h0.encodeNullableSerializableElement(r0, 5, I0.INSTANCE, ocafeShotSearchPostResultDTO0.searchCtx);
        }
        if(h0.shouldEncodeElementDefault(r0, 6) || ocafeShotSearchPostResultDTO0.more != null) {
            h0.encodeNullableSerializableElement(r0, 6, i.INSTANCE, ocafeShotSearchPostResultDTO0.more);
        }
    }
}

