package net.daum.android.cafe.v5.data.model.request;

import I8.a;
import J8.h;
import J8.j;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.C;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.db.history.visit.VisitActionType;
import net.daum.android.cafe.db.history.visit.VisitLogType;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245BC\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\f\u00A2\u0006\u0004\b\r\u0010\u000EBU\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\u0007\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\u0004\b\r\u0010\u0012J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\t\u0010 \u001A\u00020\u0005H\u00C6\u0003J\t\u0010!\u001A\u00020\u0007H\u00C6\u0003J\u000B\u0010\"\u001A\u0004\u0018\u00010\tH\u00C6\u0003J\u000B\u0010#\u001A\u0004\u0018\u00010\tH\u00C6\u0003J\u0010\u0010$\u001A\u0004\u0018\u00010\fH\u00C6\u0003\u00A2\u0006\u0002\u0010\u001DJP\u0010%\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00072\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\fH\u00C6\u0001\u00A2\u0006\u0002\u0010&J\u0013\u0010\'\u001A\u00020(2\b\u0010)\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010*\u001A\u00020\u0007H\u00D6\u0001J\t\u0010+\u001A\u00020\tH\u00D6\u0001J%\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020\u00002\u0006\u0010/\u001A\u0002002\u0006\u00101\u001A\u000202H\u0001\u00A2\u0006\u0002\b3R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0013\u0010\n\u001A\u0004\u0018\u00010\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001AR\u0015\u0010\u000B\u001A\u0004\u0018\u00010\f\u00A2\u0006\n\n\u0002\u0010\u001E\u001A\u0004\b\u001C\u0010\u001D\u00A8\u00066"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDataDTO;", "", "type", "Lnet/daum/android/cafe/db/history/visit/VisitLogType;", "actionType", "Lnet/daum/android/cafe/db/history/visit/VisitActionType;", "count", "", "grpcode", "", "fldid", "tableId", "", "<init>", "(Lnet/daum/android/cafe/db/history/visit/VisitLogType;Lnet/daum/android/cafe/db/history/visit/VisitActionType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/db/history/visit/VisitLogType;Lnet/daum/android/cafe/db/history/visit/VisitActionType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getType", "()Lnet/daum/android/cafe/db/history/visit/VisitLogType;", "getActionType", "()Lnet/daum/android/cafe/db/history/visit/VisitActionType;", "getCount", "()I", "getGrpcode", "()Ljava/lang/String;", "getFldid", "getTableId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lnet/daum/android/cafe/db/history/visit/VisitLogType;Lnet/daum/android/cafe/db/history/visit/VisitActionType;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDataDTO;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class CafeRescoreFactorDataDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDataDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDataDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer cafeRescoreFactorDataDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = cafeRescoreFactorDataDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.CafeRescoreFactorDataDTO", cafeRescoreFactorDataDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("type", false);
            pluginGeneratedSerialDescriptor0.addElement("actionType", false);
            pluginGeneratedSerialDescriptor0.addElement("count", false);
            pluginGeneratedSerialDescriptor0.addElement("grpcode", true);
            pluginGeneratedSerialDescriptor0.addElement("fldid", true);
            pluginGeneratedSerialDescriptor0.addElement("tableId", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = CafeRescoreFactorDataDTO.$childSerializers;
            return new b[]{arr_l[0].getValue(), arr_l[1].getValue(), S.INSTANCE, a.getNullable(I0.INSTANCE), a.getNullable(I0.INSTANCE), a.getNullable(d0.INSTANCE)};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final CafeRescoreFactorDataDTO deserialize(j j0) {
            int v2;
            int v1;
            String s3;
            String s2;
            Long long0;
            VisitLogType visitLogType1;
            VisitActionType visitActionType1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = CafeRescoreFactorDataDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                VisitLogType visitLogType0 = (VisitLogType)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), null);
                VisitActionType visitActionType0 = (VisitActionType)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                int v = f0.decodeIntElement(r0, 2);
                String s = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, null);
                String s1 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, null);
                visitActionType1 = visitActionType0;
                visitLogType1 = visitLogType0;
                long0 = (Long)f0.decodeNullableSerializableElement(r0, 5, d0.INSTANCE, null);
                s2 = s;
                s3 = s1;
                v1 = v;
                v2 = 0x3F;
            }
            else {
                int v3 = 0;
                VisitLogType visitLogType2 = null;
                VisitActionType visitActionType2 = null;
                String s4 = null;
                String s5 = null;
                Long long1 = null;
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
                            visitLogType2 = (VisitLogType)f0.decodeSerializableElement(r0, 0, ((kotlinx.serialization.a)arr_l[0].getValue()), visitLogType2);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            visitActionType2 = (VisitActionType)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), visitActionType2);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            v3 = f0.decodeIntElement(r0, 2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            s4 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, s4);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            s5 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, s5);
                            v4 |= 16;
                            break;
                        }
                        case 5: {
                            long1 = (Long)f0.decodeNullableSerializableElement(r0, 5, d0.INSTANCE, long1);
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
                visitLogType1 = visitLogType2;
                visitActionType1 = visitActionType2;
                s2 = s4;
                s3 = s5;
                long0 = long1;
            }
            f0.endStructure(r0);
            return new CafeRescoreFactorDataDTO(v2, visitLogType1, visitActionType1, v1, s2, s3, long0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((CafeRescoreFactorDataDTO)object0));
        }

        public final void serialize(J8.l l0, CafeRescoreFactorDataDTO cafeRescoreFactorDataDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(cafeRescoreFactorDataDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            CafeRescoreFactorDataDTO.write$Self$app_prodRelease(cafeRescoreFactorDataDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDataDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/CafeRescoreFactorDataDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final VisitActionType actionType;
    private final int count;
    private final String fldid;
    private final String grpcode;
    private final Long tableId;
    private final VisitLogType type;

    static {
        CafeRescoreFactorDataDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(19);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.home.a a1 = new net.daum.android.cafe.v5.data.model.home.a(20);
        CafeRescoreFactorDataDTO.$childSerializers = new l[]{l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, a1), null, null, null, null};
    }

    public CafeRescoreFactorDataDTO(int v, VisitLogType visitLogType0, VisitActionType visitActionType0, int v1, String s, String s1, Long long0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.type = visitLogType0;
        this.actionType = visitActionType0;
        this.count = v1;
        this.grpcode = (v & 8) == 0 ? null : s;
        this.fldid = (v & 16) == 0 ? null : s1;
        if((v & 0x20) == 0) {
            this.tableId = null;
            return;
        }
        this.tableId = long0;
    }

    public CafeRescoreFactorDataDTO(VisitLogType visitLogType0, VisitActionType visitActionType0, int v, String s, String s1, Long long0) {
        A.checkNotNullParameter(visitLogType0, "type");
        A.checkNotNullParameter(visitActionType0, "actionType");
        super();
        this.type = visitLogType0;
        this.actionType = visitActionType0;
        this.count = v;
        this.grpcode = s;
        this.fldid = s1;
        this.tableId = long0;
    }

    public CafeRescoreFactorDataDTO(VisitLogType visitLogType0, VisitActionType visitActionType0, int v, String s, String s1, Long long0, int v1, s s2) {
        this(visitLogType0, visitActionType0, v, ((v1 & 8) == 0 ? s : null), ((v1 & 16) == 0 ? s1 : null), ((v1 & 0x20) == 0 ? long0 : null));
    }

    private static final b _childSerializers$_anonymous_() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.db.history.visit.VisitLogType", VisitLogType.values());
    }

    private static final b _childSerializers$_anonymous_$0() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.db.history.visit.VisitActionType", VisitActionType.values());
    }

    public static b a() {
        return CafeRescoreFactorDataDTO._childSerializers$_anonymous_();
    }

    public static b b() {
        return CafeRescoreFactorDataDTO._childSerializers$_anonymous_$0();
    }

    public final VisitLogType component1() {
        return this.type;
    }

    public final VisitActionType component2() {
        return this.actionType;
    }

    public final int component3() {
        return this.count;
    }

    public final String component4() {
        return this.grpcode;
    }

    public final String component5() {
        return this.fldid;
    }

    public final Long component6() {
        return this.tableId;
    }

    public final CafeRescoreFactorDataDTO copy(VisitLogType visitLogType0, VisitActionType visitActionType0, int v, String s, String s1, Long long0) {
        A.checkNotNullParameter(visitLogType0, "type");
        A.checkNotNullParameter(visitActionType0, "actionType");
        return new CafeRescoreFactorDataDTO(visitLogType0, visitActionType0, v, s, s1, long0);
    }

    public static CafeRescoreFactorDataDTO copy$default(CafeRescoreFactorDataDTO cafeRescoreFactorDataDTO0, VisitLogType visitLogType0, VisitActionType visitActionType0, int v, String s, String s1, Long long0, int v1, Object object0) {
        if((v1 & 1) != 0) {
            visitLogType0 = cafeRescoreFactorDataDTO0.type;
        }
        if((v1 & 2) != 0) {
            visitActionType0 = cafeRescoreFactorDataDTO0.actionType;
        }
        if((v1 & 4) != 0) {
            v = cafeRescoreFactorDataDTO0.count;
        }
        if((v1 & 8) != 0) {
            s = cafeRescoreFactorDataDTO0.grpcode;
        }
        if((v1 & 16) != 0) {
            s1 = cafeRescoreFactorDataDTO0.fldid;
        }
        if((v1 & 0x20) != 0) {
            long0 = cafeRescoreFactorDataDTO0.tableId;
        }
        return cafeRescoreFactorDataDTO0.copy(visitLogType0, visitActionType0, v, s, s1, long0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CafeRescoreFactorDataDTO)) {
            return false;
        }
        if(this.type != ((CafeRescoreFactorDataDTO)object0).type) {
            return false;
        }
        if(this.actionType != ((CafeRescoreFactorDataDTO)object0).actionType) {
            return false;
        }
        if(this.count != ((CafeRescoreFactorDataDTO)object0).count) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((CafeRescoreFactorDataDTO)object0).grpcode)) {
            return false;
        }
        return A.areEqual(this.fldid, ((CafeRescoreFactorDataDTO)object0).fldid) ? A.areEqual(this.tableId, ((CafeRescoreFactorDataDTO)object0).tableId) : false;
    }

    public final VisitActionType getActionType() {
        return this.actionType;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final Long getTableId() {
        return this.tableId;
    }

    public final VisitLogType getType() {
        return this.type;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.count, (this.actionType.hashCode() + this.type.hashCode() * 0x1F) * 0x1F, 0x1F);
        int v1 = 0;
        int v2 = this.grpcode == null ? 0 : this.grpcode.hashCode();
        int v3 = this.fldid == null ? 0 : this.fldid.hashCode();
        Long long0 = this.tableId;
        if(long0 != null) {
            v1 = long0.hashCode();
        }
        return ((v + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CafeRescoreFactorDataDTO(type=");
        stringBuilder0.append(this.type);
        stringBuilder0.append(", actionType=");
        stringBuilder0.append(this.actionType);
        stringBuilder0.append(", count=");
        j0.y(this.count, ", grpcode=", this.grpcode, ", fldid=", stringBuilder0);
        stringBuilder0.append(this.fldid);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.tableId);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(CafeRescoreFactorDataDTO cafeRescoreFactorDataDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, ((kotlinx.serialization.h)CafeRescoreFactorDataDTO.$childSerializers[0].getValue()), cafeRescoreFactorDataDTO0.type);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)CafeRescoreFactorDataDTO.$childSerializers[1].getValue()), cafeRescoreFactorDataDTO0.actionType);
        h0.encodeIntElement(r0, 2, cafeRescoreFactorDataDTO0.count);
        if(h0.shouldEncodeElementDefault(r0, 3) || cafeRescoreFactorDataDTO0.grpcode != null) {
            h0.encodeNullableSerializableElement(r0, 3, I0.INSTANCE, cafeRescoreFactorDataDTO0.grpcode);
        }
        if(h0.shouldEncodeElementDefault(r0, 4) || cafeRescoreFactorDataDTO0.fldid != null) {
            h0.encodeNullableSerializableElement(r0, 4, I0.INSTANCE, cafeRescoreFactorDataDTO0.fldid);
        }
        if(h0.shouldEncodeElementDefault(r0, 5) || cafeRescoreFactorDataDTO0.tableId != null) {
            h0.encodeNullableSerializableElement(r0, 5, d0.INSTANCE, cafeRescoreFactorDataDTO0.tableId);
        }
    }
}

