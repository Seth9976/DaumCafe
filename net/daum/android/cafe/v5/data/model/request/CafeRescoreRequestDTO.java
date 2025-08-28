package net.daum.android.cafe.v5.data.model.request;

import J8.h;
import J8.j;
import U7.p;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.n0;
import kotlin.coroutines.d;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.db.history.visit.VisitActionType;
import net.daum.android.cafe.db.history.visit.VisitLogType;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001E2\u00020\u0001:\u0002\u001E\u001FB\u0015\u0012\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u000E\u0010\u0002\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000BJ\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000F\u001A\u00020\u00002\u000E\b\u0002\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\bHÖ\u0001J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J%\u0010\u0016\u001A\u00020\u00172\u0006\u0010\u0018\u001A\u00020\u00002\u0006\u0010\u0019\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0001¢\u0006\u0002\b\u001DR\u0017\u0010\u0002\u001A\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\r¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreRequestDTO;", "", "factors", "", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDTO;", "<init>", "(Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFactors", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class CafeRescoreRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/CafeRescoreRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer cafeRescoreRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = cafeRescoreRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.CafeRescoreRequestDTO", cafeRescoreRequestDTO$$serializer0, 1);
            pluginGeneratedSerialDescriptor0.addElement("factors", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{CafeRescoreRequestDTO.$childSerializers[0].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final CafeRescoreRequestDTO deserialize(j j0) {
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = CafeRescoreRequestDTO.$childSerializers;
            int v = 1;
            if(f0.decodeSequentially()) {
                list0 = (List)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), null);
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
                            list1 = (List)f0.decodeSerializableElement(r0, 0, ((a)arr_l[0].getValue()), list1);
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
            return new CafeRescoreRequestDTO(v, list0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((CafeRescoreRequestDTO)object0));
        }

        public final void serialize(J8.l l0, CafeRescoreRequestDTO cafeRescoreRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(cafeRescoreRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            CafeRescoreRequestDTO.write$Self$app_prodRelease(cafeRescoreRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001C\u0010\u0004\u001A\u00020\u00052\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u001C\u0010\n\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00072\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J$\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000B0\u00072\u0006\u0010\r\u001A\u00020\u000E2\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J&\u0010\u0010\u001A\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0011*\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J&\u0010\u0013\u001A\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0011*\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J&\u0010\u0014\u001A\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0011*\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\f\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00050\u0017¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreRequestDTO$Companion;", "", "<init>", "()V", "create", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreRequestDTO;", "logs", "", "Lnet/daum/android/cafe/db/history/visit/VisitLogEntity;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDataList", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDataDTO;", "convertLogsToRescoreFactorData", "type", "Lnet/daum/android/cafe/db/history/visit/VisitLogType;", "logsByType", "groupByGrpCode", "", "", "groupByFldId", "groupByTableId", "", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion {
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        public static final class WhenMappings {
            public static final int[] $EnumSwitchMapping$0;

            static {
                int[] arr_v = new int[VisitLogType.values().length];
                try {
                    arr_v[VisitLogType.CAFE.ordinal()] = 1;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[VisitLogType.CAFE_FOLDER.ordinal()] = 2;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[VisitLogType.CAFE_ARTICLE.ordinal()] = 3;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[VisitLogType.TABLE.ordinal()] = 4;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                try {
                    arr_v[VisitLogType.TABLE_POST.ordinal()] = 5;
                }
                catch(NoSuchFieldError unused_ex) {
                }
                WhenMappings.$EnumSwitchMapping$0 = arr_v;
            }
        }

        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        private final List convertLogsToRescoreFactorData(VisitLogType visitLogType0, List list0) {
            List list1;
            switch(WhenMappings.$EnumSwitchMapping$0[visitLogType0.ordinal()]) {
                case 1: {
                    Map map6 = this.groupByGrpCode(list0);
                    list1 = new ArrayList(map6.size());
                    for(Object object10: map6.entrySet()) {
                        Object object11 = ((Map.Entry)object10).getKey();
                        int v4 = ((List)((Map.Entry)object10).getValue()).size();
                        list1.add(new CafeRescoreFactorDataDTO(visitLogType0, VisitActionType.VIEW, v4, ((String)object11), null, null, 0x30, null));
                    }
                    return list1;
                }
                case 2: {
                    Map map4 = this.groupByGrpCode(list0);
                    list1 = new ArrayList();
                    for(Object object7: map4.entrySet()) {
                        String s1 = (String)((Map.Entry)object7).getKey();
                        List list3 = (List)((Map.Entry)object7).getValue();
                        Map map5 = CafeRescoreRequestDTO.Companion.groupByFldId(list3);
                        ArrayList arrayList1 = new ArrayList(map5.size());
                        for(Object object8: map5.entrySet()) {
                            Object object9 = ((Map.Entry)object8).getKey();
                            int v3 = ((List)((Map.Entry)object8).getValue()).size();
                            arrayList1.add(new CafeRescoreFactorDataDTO(visitLogType0, VisitActionType.VIEW, v3, s1, ((String)object9), null, 0x20, null));
                        }
                        n0.addAll(list1, arrayList1);
                    }
                    return list1;
                }
                case 3: {
                    Map map2 = this.groupByGrpCode(list0);
                    list1 = new ArrayList();
                    for(Object object4: map2.entrySet()) {
                        String s = (String)((Map.Entry)object4).getKey();
                        List list2 = (List)((Map.Entry)object4).getValue();
                        Map map3 = CafeRescoreRequestDTO.Companion.groupByFldId(list2);
                        ArrayList arrayList0 = new ArrayList(map3.size());
                        for(Object object5: map3.entrySet()) {
                            Object object6 = ((Map.Entry)object5).getKey();
                            int v2 = ((List)((Map.Entry)object5).getValue()).size();
                            arrayList0.add(new CafeRescoreFactorDataDTO(VisitLogType.CAFE_FOLDER, VisitActionType.ARTICLE_READ, v2, s, ((String)object6), null, 0x20, null));
                        }
                        n0.addAll(list1, arrayList0);
                    }
                    return list1;
                }
                case 4: {
                    Map map1 = this.groupByTableId(list0);
                    list1 = new ArrayList(map1.size());
                    for(Object object2: map1.entrySet()) {
                        Object object3 = ((Map.Entry)object2).getKey();
                        int v1 = ((List)((Map.Entry)object2).getValue()).size();
                        list1.add(new CafeRescoreFactorDataDTO(visitLogType0, VisitActionType.VIEW, v1, null, null, ((Long)object3), 24, null));
                    }
                    return list1;
                }
                case 5: {
                    Map map0 = this.groupByTableId(list0);
                    list1 = new ArrayList(map0.size());
                    for(Object object0: map0.entrySet()) {
                        Object object1 = ((Map.Entry)object0).getKey();
                        int v = ((List)((Map.Entry)object0).getValue()).size();
                        list1.add(new CafeRescoreFactorDataDTO(VisitLogType.TABLE, VisitActionType.ARTICLE_READ, v, null, null, ((Long)object1), 24, null));
                    }
                    return list1;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }

        public final Object create(List list0, d d0) {
            return kotlinx.coroutines.j.withContext(j0.getDefault(), new p(null) {
                final List $logs;
                int label;

                {
                    this.$logs = list0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.v5.data.model.request.CafeRescoreRequestDTO.Companion.create.2(this.$logs, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.v5.data.model.request.CafeRescoreRequestDTO.Companion.create.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    kotlin.r.throwOnFailure(object0);
                    LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                    for(Object object1: this.$logs) {
                        LocalDate localDate0 = ((net.daum.android.cafe.db.history.visit.h)object1).getDate();
                        Object object2 = linkedHashMap0.get(localDate0);
                        if(object2 == null) {
                            object2 = new ArrayList();
                            linkedHashMap0.put(localDate0, object2);
                        }
                        ((List)object2).add(object1);
                    }
                    ArrayList arrayList0 = new ArrayList(linkedHashMap0.size());
                    for(Object object3: linkedHashMap0.entrySet()) {
                        LocalDate localDate1 = (LocalDate)((Map.Entry)object3).getKey();
                        List list0 = (List)((Map.Entry)object3).getValue();
                        arrayList0.add(new CafeRescoreFactorDTO(localDate1, CafeRescoreRequestDTO.Companion.createDataList(list0)));
                    }
                    return new CafeRescoreRequestDTO(arrayList0);
                }
            }, d0);
        }

        private final List createDataList(List list0) {
            LinkedHashMap linkedHashMap0 = new LinkedHashMap();
            for(Object object0: list0) {
                VisitLogType visitLogType0 = ((net.daum.android.cafe.db.history.visit.h)object0).getType();
                Object object1 = linkedHashMap0.get(visitLogType0);
                if(object1 == null) {
                    object1 = new ArrayList();
                    linkedHashMap0.put(visitLogType0, object1);
                }
                ((List)object1).add(object0);
            }
            List list1 = new ArrayList();
            for(Object object2: linkedHashMap0.entrySet()) {
                VisitLogType visitLogType1 = (VisitLogType)((Map.Entry)object2).getKey();
                List list2 = (List)((Map.Entry)object2).getValue();
                n0.addAll(list1, CafeRescoreRequestDTO.Companion.convertLogsToRescoreFactorData(visitLogType1, list2));
            }
            return list1;
        }

        private final Map groupByFldId(List list0) {
            Map map0 = new LinkedHashMap();
            for(Object object0: list0) {
                String s = ((net.daum.android.cafe.db.history.visit.h)object0).getFldid();
                Object object1 = map0.get(s);
                if(object1 == null) {
                    object1 = new ArrayList();
                    map0.put(s, object1);
                }
                ((List)object1).add(object0);
            }
            return map0;
        }

        private final Map groupByGrpCode(List list0) {
            Map map0 = new LinkedHashMap();
            for(Object object0: list0) {
                String s = ((net.daum.android.cafe.db.history.visit.h)object0).getGrpcode();
                Object object1 = map0.get(s);
                if(object1 == null) {
                    object1 = new ArrayList();
                    map0.put(s, object1);
                }
                ((List)object1).add(object0);
            }
            return map0;
        }

        private final Map groupByTableId(List list0) {
            Map map0 = new LinkedHashMap();
            for(Object object0: list0) {
                Long long0 = ((net.daum.android.cafe.db.history.visit.h)object0).getTableid();
                Object object1 = map0.get(long0);
                if(object1 == null) {
                    object1 = new ArrayList();
                    map0.put(long0, object1);
                }
                ((List)object1).add(object0);
            }
            return map0;
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final List factors;

    static {
        CafeRescoreRequestDTO.Companion = new Companion(null);
        CafeRescoreRequestDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(21);
        CafeRescoreRequestDTO.$childSerializers = new l[]{n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public CafeRescoreRequestDTO(int v, List list0, D0 d00) {
        if(1 != (v & 1)) {
            t0.throwMissingFieldException(v, 1, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.factors = list0;
    }

    public CafeRescoreRequestDTO(List list0) {
        A.checkNotNullParameter(list0, "factors");
        super();
        this.factors = list0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.request.CafeRescoreFactorDTO..serializer.INSTANCE);
    }

    public static b a() {
        return CafeRescoreRequestDTO._childSerializers$_anonymous_();
    }

    public final List component1() {
        return this.factors;
    }

    public final CafeRescoreRequestDTO copy(List list0) {
        A.checkNotNullParameter(list0, "factors");
        return new CafeRescoreRequestDTO(list0);
    }

    public static CafeRescoreRequestDTO copy$default(CafeRescoreRequestDTO cafeRescoreRequestDTO0, List list0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = cafeRescoreRequestDTO0.factors;
        }
        return cafeRescoreRequestDTO0.copy(list0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof CafeRescoreRequestDTO ? A.areEqual(this.factors, ((CafeRescoreRequestDTO)object0).factors) : false;
    }

    public final List getFactors() {
        return this.factors;
    }

    @Override
    public int hashCode() {
        return this.factors.hashCode();
    }

    @Override
    public String toString() {
        return "CafeRescoreRequestDTO(factors=" + this.factors + ")";
    }

    public static final void write$Self$app_prodRelease(CafeRescoreRequestDTO cafeRescoreRequestDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)CafeRescoreRequestDTO.$childSerializers[0].getValue()), cafeRescoreRequestDTO0.factors);
    }
}

