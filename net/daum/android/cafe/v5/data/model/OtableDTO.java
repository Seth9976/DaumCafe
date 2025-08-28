package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.o;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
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
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.JoinConditionModel;
import net.daum.android.cafe.v5.domain.model.OtableCreatorModel;
import net.daum.android.cafe.v5.domain.model.OtableModel;
import net.daum.android.cafe.v5.domain.model.TableRestrictionStatusModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 [2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002Z[B\u008D\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\n\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\u0006\u0010\u000E\u001A\u00020\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0010\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\u0006\u0010\u0018\u001A\u00020\u0017\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u0017\u00A2\u0006\u0004\b\u001C\u0010\u001DB\u00AD\u0001\b\u0010\u0012\u0006\u0010\u001E\u001A\u00020\u0010\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\u0006\u0010\u000E\u001A\u00020\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0010\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\u0006\u0010\u0018\u001A\u00020\u0017\u0012\b\u0010\u0019\u001A\u0004\u0018\u00010\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u0017\u0012\b\u0010\u001F\u001A\u0004\u0018\u00010 \u00A2\u0006\u0004\b\u001C\u0010!J\b\u0010;\u001A\u00020\u0002H\u0016J\t\u0010<\u001A\u00020\u0004H\u00C6\u0003J\t\u0010=\u001A\u00020\u0006H\u00C6\u0003J\t\u0010>\u001A\u00020\u0006H\u00C6\u0003J\t\u0010?\u001A\u00020\u0006H\u00C6\u0003J\t\u0010@\u001A\u00020\nH\u00C6\u0003J\u000B\u0010A\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\u000B\u0010B\u001A\u0004\u0018\u00010\rH\u00C6\u0003J\t\u0010C\u001A\u00020\u0004H\u00C6\u0003J\t\u0010D\u001A\u00020\u0010H\u00C6\u0003J\t\u0010E\u001A\u00020\u0010H\u00C6\u0003J\t\u0010F\u001A\u00020\u0013H\u00C6\u0003J\t\u0010G\u001A\u00020\u0015H\u00C6\u0003J\t\u0010H\u001A\u00020\u0017H\u00C6\u0003J\t\u0010I\u001A\u00020\u0017H\u00C6\u0003J\t\u0010J\u001A\u00020\u001AH\u00C6\u0003J\t\u0010K\u001A\u00020\u0017H\u00C6\u0003J\u00AD\u0001\u0010L\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\n2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000E\u001A\u00020\u00042\b\b\u0002\u0010\u000F\u001A\u00020\u00102\b\b\u0002\u0010\u0011\u001A\u00020\u00102\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00152\b\b\u0002\u0010\u0016\u001A\u00020\u00172\b\b\u0002\u0010\u0018\u001A\u00020\u00172\b\b\u0002\u0010\u0019\u001A\u00020\u001A2\b\b\u0002\u0010\u001B\u001A\u00020\u0017H\u00C6\u0001J\u0013\u0010M\u001A\u00020\u00172\b\u0010N\u001A\u0004\u0018\u00010OH\u00D6\u0003J\t\u0010P\u001A\u00020\u0010H\u00D6\u0001J\t\u0010Q\u001A\u00020\u0006H\u00D6\u0001J%\u0010R\u001A\u00020S2\u0006\u0010T\u001A\u00020\u00002\u0006\u0010U\u001A\u00020V2\u0006\u0010W\u001A\u00020XH\u0001\u00A2\u0006\u0002\bYR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010%R\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010%R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010%R\u0013\u0010\f\u001A\u0004\u0018\u00010\r\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0011\u0010\u000E\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010#R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0011\u0010\u0011\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010/R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u00102R\u0011\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00104R\u0011\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u00106R\u0011\u0010\u0018\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u00106R\u0011\u0010\u0019\u001A\u00020\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u00109R\u0011\u0010\u001B\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u00106\u00A8\u0006\\"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableModel;", "tableId", "", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "tableOptionType", "joinCondition", "Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO;", "totalPostCount", "favoriteCount", "", "guestCount", "creator", "Lnet/daum/android/cafe/v5/data/model/OtableCreatorDTO;", "createdAt", "Ljava/time/OffsetDateTime;", "closeable", "", "modifiable", "restrictionStatus", "Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "defaultImage", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO;JIILnet/daum/android/cafe/v5/data/model/OtableCreatorDTO;Ljava/time/OffsetDateTime;ZZLnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO;JIILnet/daum/android/cafe/v5/data/model/OtableCreatorDTO;Ljava/time/OffsetDateTime;ZZLnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getTableOptionType", "getJoinCondition", "()Lnet/daum/android/cafe/v5/data/model/JoinConditionDTO;", "getTotalPostCount", "getFavoriteCount", "()I", "getGuestCount", "getCreator", "()Lnet/daum/android/cafe/v5/data/model/OtableCreatorDTO;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getCloseable", "()Z", "getModifiable", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "getDefaultImage", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableDTO", otableDTO$$serializer0, 16);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("tableOptionType", true);
            pluginGeneratedSerialDescriptor0.addElement("joinCondition", false);
            pluginGeneratedSerialDescriptor0.addElement("totalPostCount", false);
            pluginGeneratedSerialDescriptor0.addElement("favoriteCount", false);
            pluginGeneratedSerialDescriptor0.addElement("guestCount", false);
            pluginGeneratedSerialDescriptor0.addElement("creator", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("closeable", false);
            pluginGeneratedSerialDescriptor0.addElement("modifiable", false);
            pluginGeneratedSerialDescriptor0.addElement("restrictionStatus", false);
            pluginGeneratedSerialDescriptor0.addElement("defaultImage", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtableDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, TableTypeDTO.Companion, I8.a.getNullable(I0.INSTANCE), I8.a.getNullable(net.daum.android.cafe.v5.data.model.JoinConditionDTO..serializer.INSTANCE), d0.INSTANCE, S.INSTANCE, S.INSTANCE, net.daum.android.cafe.v5.data.model.OtableCreatorDTO..serializer.INSTANCE, arr_l[11].getValue(), i.INSTANCE, i.INSTANCE, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableDTO deserialize(j j0) {
            long v8;
            long v7;
            OffsetDateTime offsetDateTime1;
            int v6;
            boolean z4;
            boolean z3;
            String s8;
            JoinConditionDTO joinConditionDTO1;
            int v5;
            int v4;
            OtableCreatorDTO otableCreatorDTO1;
            TableTypeDTO tableTypeDTO1;
            String s7;
            boolean z2;
            String s6;
            String s5;
            TableRestrictionStatusDTO tableRestrictionStatusDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                String s3 = f0.decodeStringElement(r0, 3);
                TableTypeDTO tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 4, TableTypeDTO.Companion, null);
                String s4 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, null);
                JoinConditionDTO joinConditionDTO0 = (JoinConditionDTO)f0.decodeNullableSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.JoinConditionDTO..serializer.INSTANCE, null);
                long v1 = f0.decodeLongElement(r0, 7);
                int v2 = f0.decodeIntElement(r0, 8);
                int v3 = f0.decodeIntElement(r0, 9);
                OtableCreatorDTO otableCreatorDTO0 = (OtableCreatorDTO)f0.decodeSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.OtableCreatorDTO..serializer.INSTANCE, null);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 11, ((kotlinx.serialization.a)arr_l[11].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 12);
                boolean z1 = f0.decodeBooleanElement(r0, 13);
                tableRestrictionStatusDTO0 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 14, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, null);
                s5 = s1;
                s6 = s2;
                z2 = f0.decodeBooleanElement(r0, 15);
                s7 = s3;
                tableTypeDTO1 = tableTypeDTO0;
                otableCreatorDTO1 = otableCreatorDTO0;
                v4 = v3;
                v5 = v2;
                joinConditionDTO1 = joinConditionDTO0;
                s8 = s4;
                z3 = z;
                z4 = z1;
                v6 = 0xFFFF;
                offsetDateTime1 = offsetDateTime0;
                v7 = v;
                v8 = v1;
            }
            else {
                JoinConditionDTO joinConditionDTO2 = null;
                TableRestrictionStatusDTO tableRestrictionStatusDTO1 = null;
                OtableCreatorDTO otableCreatorDTO2 = null;
                OffsetDateTime offsetDateTime2 = null;
                int v9 = 0;
                boolean z5 = false;
                int v10 = 0;
                int v11 = 0;
                boolean z6 = false;
                boolean z7 = false;
                long v12 = 0L;
                long v13 = 0L;
                String s9 = null;
                TableTypeDTO tableTypeDTO2 = null;
                String s10 = null;
                String s11 = null;
                boolean z8 = true;
                while(z8) {
                    int v14 = f0.decodeElementIndex(r0);
                    switch(v14) {
                        case -1: {
                            z8 = false;
                            break;
                        }
                        case 0: {
                            v12 = f0.decodeLongElement(r0, 0);
                            v9 |= 1;
                            break;
                        }
                        case 1: {
                            v9 |= 2;
                            s = f0.decodeStringElement(r0, 1);
                            break;
                        }
                        case 2: {
                            s10 = f0.decodeStringElement(r0, 2);
                            v9 |= 4;
                            break;
                        }
                        case 3: {
                            s11 = f0.decodeStringElement(r0, 3);
                            v9 |= 8;
                            break;
                        }
                        case 4: {
                            tableTypeDTO2 = (TableTypeDTO)f0.decodeSerializableElement(r0, 4, TableTypeDTO.Companion, tableTypeDTO2);
                            v9 |= 16;
                            break;
                        }
                        case 5: {
                            s9 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, s9);
                            v9 |= 0x20;
                            break;
                        }
                        case 6: {
                            joinConditionDTO2 = (JoinConditionDTO)f0.decodeNullableSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.JoinConditionDTO..serializer.INSTANCE, joinConditionDTO2);
                            v9 |= 0x40;
                            break;
                        }
                        case 7: {
                            v13 = f0.decodeLongElement(r0, 7);
                            v9 |= 0x80;
                            break;
                        }
                        case 8: {
                            v11 = f0.decodeIntElement(r0, 8);
                            v9 |= 0x100;
                            break;
                        }
                        case 9: {
                            v10 = f0.decodeIntElement(r0, 9);
                            v9 |= 0x200;
                            break;
                        }
                        case 10: {
                            otableCreatorDTO2 = (OtableCreatorDTO)f0.decodeSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.OtableCreatorDTO..serializer.INSTANCE, otableCreatorDTO2);
                            v9 |= 0x400;
                            break;
                        }
                        case 11: {
                            offsetDateTime2 = (OffsetDateTime)f0.decodeSerializableElement(r0, 11, ((kotlinx.serialization.a)arr_l[11].getValue()), offsetDateTime2);
                            v9 |= 0x800;
                            break;
                        }
                        case 12: {
                            z6 = f0.decodeBooleanElement(r0, 12);
                            v9 |= 0x1000;
                            break;
                        }
                        case 13: {
                            z7 = f0.decodeBooleanElement(r0, 13);
                            v9 |= 0x2000;
                            break;
                        }
                        case 14: {
                            tableRestrictionStatusDTO1 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 14, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, tableRestrictionStatusDTO1);
                            v9 |= 0x4000;
                            break;
                        }
                        case 15: {
                            z5 = f0.decodeBooleanElement(r0, 15);
                            v9 |= 0x8000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v14);
                        }
                    }
                }
                joinConditionDTO1 = joinConditionDTO2;
                s5 = s;
                s8 = s9;
                tableTypeDTO1 = tableTypeDTO2;
                v6 = v9;
                tableRestrictionStatusDTO0 = tableRestrictionStatusDTO1;
                otableCreatorDTO1 = otableCreatorDTO2;
                offsetDateTime1 = offsetDateTime2;
                s6 = s10;
                s7 = s11;
                z2 = z5;
                v4 = v10;
                v5 = v11;
                z3 = z6;
                z4 = z7;
                v7 = v12;
                v8 = v13;
            }
            f0.endStructure(r0);
            return new OtableDTO(v6, v7, s5, s6, s7, tableTypeDTO1, s8, joinConditionDTO1, v8, v5, v4, otableCreatorDTO1, offsetDateTime1, z3, z4, tableRestrictionStatusDTO0, z2, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableDTO)object0));
        }

        public final void serialize(J8.l l0, OtableDTO otableDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableDTO.write$Self$app_prodRelease(otableDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final boolean closeable;
    private final OffsetDateTime createdAt;
    private final OtableCreatorDTO creator;
    private final boolean defaultImage;
    private final String description;
    private final int favoriteCount;
    private final int guestCount;
    private final String imageUrl;
    private final JoinConditionDTO joinCondition;
    private final boolean modifiable;
    private final String name;
    private final TableRestrictionStatusDTO restrictionStatus;
    private final long tableId;
    private final String tableOptionType;
    private final TableTypeDTO tableType;
    private final long totalPostCount;

    static {
        OtableDTO.Companion = new Companion(null);
        OtableDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(6);
        OtableDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, b0), null, null, null, null};
    }

    public OtableDTO(int v, long v1, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, JoinConditionDTO joinConditionDTO0, long v2, int v3, int v4, OtableCreatorDTO otableCreatorDTO0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatusDTO tableRestrictionStatusDTO0, boolean z2, D0 d00) {
        if(0xFFDF != (v & 0xFFDF)) {
            t0.throwMissingFieldException(v, 0xFFDF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeDTO0;
        this.tableOptionType = (v & 0x20) == 0 ? null : s3;
        this.joinCondition = joinConditionDTO0;
        this.totalPostCount = v2;
        this.favoriteCount = v3;
        this.guestCount = v4;
        this.creator = otableCreatorDTO0;
        this.createdAt = offsetDateTime0;
        this.closeable = z;
        this.modifiable = z1;
        this.restrictionStatus = tableRestrictionStatusDTO0;
        this.defaultImage = z2;
    }

    public OtableDTO(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, JoinConditionDTO joinConditionDTO0, long v1, int v2, int v3, OtableCreatorDTO otableCreatorDTO0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatusDTO tableRestrictionStatusDTO0, boolean z2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(otableCreatorDTO0, "creator");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeDTO0;
        this.tableOptionType = s3;
        this.joinCondition = joinConditionDTO0;
        this.totalPostCount = v1;
        this.favoriteCount = v2;
        this.guestCount = v3;
        this.creator = otableCreatorDTO0;
        this.createdAt = offsetDateTime0;
        this.closeable = z;
        this.modifiable = z1;
        this.restrictionStatus = tableRestrictionStatusDTO0;
        this.defaultImage = z2;
    }

    public OtableDTO(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, JoinConditionDTO joinConditionDTO0, long v1, int v2, int v3, OtableCreatorDTO otableCreatorDTO0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatusDTO tableRestrictionStatusDTO0, boolean z2, int v4, s s4) {
        this(v, s, s1, s2, tableTypeDTO0, ((v4 & 0x20) == 0 ? s3 : null), joinConditionDTO0, v1, v2, v3, otableCreatorDTO0, offsetDateTime0, z, z1, tableRestrictionStatusDTO0, z2);
    }

    private static final b _childSerializers$_anonymous_() {
        return new o();
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component10() {
        return this.guestCount;
    }

    public final OtableCreatorDTO component11() {
        return this.creator;
    }

    public final OffsetDateTime component12() {
        return this.createdAt;
    }

    public final boolean component13() {
        return this.closeable;
    }

    public final boolean component14() {
        return this.modifiable;
    }

    public final TableRestrictionStatusDTO component15() {
        return this.restrictionStatus;
    }

    public final boolean component16() {
        return this.defaultImage;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.imageUrl;
    }

    public final TableTypeDTO component5() {
        return this.tableType;
    }

    public final String component6() {
        return this.tableOptionType;
    }

    public final JoinConditionDTO component7() {
        return this.joinCondition;
    }

    public final long component8() {
        return this.totalPostCount;
    }

    public final int component9() {
        return this.favoriteCount;
    }

    public final OtableDTO copy(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, JoinConditionDTO joinConditionDTO0, long v1, int v2, int v3, OtableCreatorDTO otableCreatorDTO0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatusDTO tableRestrictionStatusDTO0, boolean z2) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(otableCreatorDTO0, "creator");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        return new OtableDTO(v, s, s1, s2, tableTypeDTO0, s3, joinConditionDTO0, v1, v2, v3, otableCreatorDTO0, offsetDateTime0, z, z1, tableRestrictionStatusDTO0, z2);
    }

    public static OtableDTO copy$default(OtableDTO otableDTO0, long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, JoinConditionDTO joinConditionDTO0, long v1, int v2, int v3, OtableCreatorDTO otableCreatorDTO0, OffsetDateTime offsetDateTime0, boolean z, boolean z1, TableRestrictionStatusDTO tableRestrictionStatusDTO0, boolean z2, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : otableDTO0.tableId;
        String s4 = (v4 & 2) == 0 ? s : otableDTO0.name;
        String s5 = (v4 & 4) == 0 ? s1 : otableDTO0.description;
        String s6 = (v4 & 8) == 0 ? s2 : otableDTO0.imageUrl;
        TableTypeDTO tableTypeDTO1 = (v4 & 16) == 0 ? tableTypeDTO0 : otableDTO0.tableType;
        String s7 = (v4 & 0x20) == 0 ? s3 : otableDTO0.tableOptionType;
        JoinConditionDTO joinConditionDTO1 = (v4 & 0x40) == 0 ? joinConditionDTO0 : otableDTO0.joinCondition;
        long v6 = (v4 & 0x80) == 0 ? v1 : otableDTO0.totalPostCount;
        int v7 = (v4 & 0x100) == 0 ? v2 : otableDTO0.favoriteCount;
        int v8 = (v4 & 0x200) == 0 ? v3 : otableDTO0.guestCount;
        OtableCreatorDTO otableCreatorDTO1 = (v4 & 0x400) == 0 ? otableCreatorDTO0 : otableDTO0.creator;
        OffsetDateTime offsetDateTime1 = (v4 & 0x800) == 0 ? offsetDateTime0 : otableDTO0.createdAt;
        boolean z3 = (v4 & 0x1000) == 0 ? z : otableDTO0.closeable;
        boolean z4 = (v4 & 0x2000) == 0 ? z1 : otableDTO0.modifiable;
        TableRestrictionStatusDTO tableRestrictionStatusDTO1 = (v4 & 0x4000) == 0 ? tableRestrictionStatusDTO0 : otableDTO0.restrictionStatus;
        return (v4 & 0x8000) == 0 ? otableDTO0.copy(v5, s4, s5, s6, tableTypeDTO1, s7, joinConditionDTO1, v6, v7, v8, otableCreatorDTO1, offsetDateTime1, z3, z4, tableRestrictionStatusDTO1, z2) : otableDTO0.copy(v5, s4, s5, s6, tableTypeDTO1, s7, joinConditionDTO1, v6, v7, v8, otableCreatorDTO1, offsetDateTime1, z3, z4, tableRestrictionStatusDTO1, otableDTO0.defaultImage);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableDTO)) {
            return false;
        }
        if(this.tableId != ((OtableDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableDTO)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((OtableDTO)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OtableDTO)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((OtableDTO)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.tableOptionType, ((OtableDTO)object0).tableOptionType)) {
            return false;
        }
        if(!A.areEqual(this.joinCondition, ((OtableDTO)object0).joinCondition)) {
            return false;
        }
        if(this.totalPostCount != ((OtableDTO)object0).totalPostCount) {
            return false;
        }
        if(this.favoriteCount != ((OtableDTO)object0).favoriteCount) {
            return false;
        }
        if(this.guestCount != ((OtableDTO)object0).guestCount) {
            return false;
        }
        if(!A.areEqual(this.creator, ((OtableDTO)object0).creator)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((OtableDTO)object0).createdAt)) {
            return false;
        }
        if(this.closeable != ((OtableDTO)object0).closeable) {
            return false;
        }
        if(this.modifiable != ((OtableDTO)object0).modifiable) {
            return false;
        }
        return A.areEqual(this.restrictionStatus, ((OtableDTO)object0).restrictionStatus) ? this.defaultImage == ((OtableDTO)object0).defaultImage : false;
    }

    public final boolean getCloseable() {
        return this.closeable;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final OtableCreatorDTO getCreator() {
        return this.creator;
    }

    public final boolean getDefaultImage() {
        return this.defaultImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteCount() {
        return this.favoriteCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final JoinConditionDTO getJoinCondition() {
        return this.joinCondition;
    }

    public final boolean getModifiable() {
        return this.modifiable;
    }

    public final String getName() {
        return this.name;
    }

    public final TableRestrictionStatusDTO getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableOptionType() {
        return this.tableOptionType;
    }

    public final TableTypeDTO getTableType() {
        return this.tableType;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }

    @Override
    public int hashCode() {
        int v = j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.imageUrl);
        int v1 = this.tableType.hashCode();
        int v2 = 0;
        int v3 = this.tableOptionType == null ? 0 : this.tableOptionType.hashCode();
        JoinConditionDTO joinConditionDTO0 = this.joinCondition;
        if(joinConditionDTO0 != null) {
            v2 = joinConditionDTO0.hashCode();
        }
        return Boolean.hashCode(this.defaultImage) + (this.restrictionStatus.hashCode() + j0.f(j0.f(z.c(this.createdAt, (this.creator.hashCode() + j0.c(this.guestCount, j0.c(this.favoriteCount, androidx.compose.ui.contentcapture.a.c((((v1 + v) * 0x1F + v3) * 0x1F + v2) * 0x1F, 0x1F, this.totalPostCount), 0x1F), 0x1F)) * 0x1F, 0x1F), 0x1F, this.closeable), 0x1F, this.modifiable)) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        JoinConditionModel joinConditionModel0 = this.joinCondition == null ? null : this.joinCondition.toModel();
        OtableCreatorModel otableCreatorModel0 = this.creator.toModel();
        TableRestrictionStatusModel tableRestrictionStatusModel0 = this.restrictionStatus.toModel();
        return new OtableModel(this.tableId, this.name, this.description, this.imageUrl, ((TableTypeModel)a0), (this.tableOptionType == null ? "" : this.tableOptionType), joinConditionModel0, this.totalPostCount, this.favoriteCount, this.guestCount, otableCreatorModel0, this.createdAt, this.closeable, this.modifiable, tableRestrictionStatusModel0, this.defaultImage);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OtableDTO(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", imageUrl=", this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", tableOptionType=");
        stringBuilder0.append(this.tableOptionType);
        stringBuilder0.append(", joinCondition=");
        stringBuilder0.append(this.joinCondition);
        stringBuilder0.append(", totalPostCount=");
        stringBuilder0.append(this.totalPostCount);
        stringBuilder0.append(", favoriteCount=");
        stringBuilder0.append(this.favoriteCount);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", creator=");
        stringBuilder0.append(this.creator);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", closeable=");
        stringBuilder0.append(this.closeable);
        stringBuilder0.append(", modifiable=");
        stringBuilder0.append(this.modifiable);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(", defaultImage=");
        stringBuilder0.append(this.defaultImage);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(OtableDTO otableDTO0, h h0, r r0) {
        l[] arr_l = OtableDTO.$childSerializers;
        h0.encodeLongElement(r0, 0, otableDTO0.tableId);
        h0.encodeStringElement(r0, 1, otableDTO0.name);
        h0.encodeStringElement(r0, 2, otableDTO0.description);
        h0.encodeStringElement(r0, 3, otableDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 4, TableTypeDTO.Companion, otableDTO0.tableType);
        if(h0.shouldEncodeElementDefault(r0, 5) || otableDTO0.tableOptionType != null) {
            h0.encodeNullableSerializableElement(r0, 5, I0.INSTANCE, otableDTO0.tableOptionType);
        }
        h0.encodeNullableSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.JoinConditionDTO..serializer.INSTANCE, otableDTO0.joinCondition);
        h0.encodeLongElement(r0, 7, otableDTO0.totalPostCount);
        h0.encodeIntElement(r0, 8, otableDTO0.favoriteCount);
        h0.encodeIntElement(r0, 9, otableDTO0.guestCount);
        h0.encodeSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.OtableCreatorDTO..serializer.INSTANCE, otableDTO0.creator);
        h0.encodeSerializableElement(r0, 11, ((kotlinx.serialization.h)arr_l[11].getValue()), otableDTO0.createdAt);
        h0.encodeBooleanElement(r0, 12, otableDTO0.closeable);
        h0.encodeBooleanElement(r0, 13, otableDTO0.modifiable);
        h0.encodeSerializableElement(r0, 14, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, otableDTO0.restrictionStatus);
        h0.encodeBooleanElement(r0, 15, otableDTO0.defaultImage);
    }
}

