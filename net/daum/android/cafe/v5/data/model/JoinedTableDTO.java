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
import net.daum.android.cafe.v5.domain.model.JoinedTableModel;
import net.daum.android.cafe.v5.domain.model.TableClosedTypeModel;
import net.daum.android.cafe.v5.domain.model.TableRestrictionStatusModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002LMBk\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u000F\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018B\u008B\u0001\b\u0010\u0012\u0006\u0010\u0019\u001A\u00020\r\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\u0006\u0010\u000B\u001A\u00020\u0004\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u000F\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u0012\b\u0010\u001A\u001A\u0004\u0018\u00010\u001B\u00A2\u0006\u0004\b\u0017\u0010\u001CJ\b\u00101\u001A\u00020\u0002H\u0016J\t\u00102\u001A\u00020\u0004H\u00C6\u0003J\t\u00103\u001A\u00020\u0006H\u00C6\u0003J\t\u00104\u001A\u00020\u0006H\u00C6\u0003J\t\u00105\u001A\u00020\u0006H\u00C6\u0003J\t\u00106\u001A\u00020\nH\u00C6\u0003J\t\u00107\u001A\u00020\u0004H\u00C6\u0003J\t\u00108\u001A\u00020\rH\u00C6\u0003J\t\u00109\u001A\u00020\u000FH\u00C6\u0003J\u000B\u0010:\u001A\u0004\u0018\u00010\u0011H\u00C6\u0003J\u000B\u0010;\u001A\u0004\u0018\u00010\u000FH\u00C6\u0003J\t\u0010<\u001A\u00020\u0014H\u00C6\u0003J\t\u0010=\u001A\u00020\u0016H\u00C6\u0003J\u0085\u0001\u0010>\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\u00042\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u000F2\b\b\u0002\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u0016H\u00C6\u0001J\u0013\u0010?\u001A\u00020\u00142\b\u0010@\u001A\u0004\u0018\u00010AH\u00D6\u0003J\t\u0010B\u001A\u00020\rH\u00D6\u0001J\t\u0010C\u001A\u00020\u0006H\u00D6\u0001J%\u0010D\u001A\u00020E2\u0006\u0010F\u001A\u00020\u00002\u0006\u0010G\u001A\u00020H2\u0006\u0010I\u001A\u00020JH\u0001\u00A2\u0006\u0002\bKR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010 R\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010 R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u000B\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010\u001ER\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0013\u0010\u0012\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010)R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010.R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100\u00A8\u0006N"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/JoinedTableDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/JoinedTableModel;", "tableId", "", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "totalPostCount", "favoriteCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "closedType", "Lnet/daum/android/cafe/v5/data/model/TableClosedTypeDTO;", "newPostAt", "existNewPost", "", "restrictionStatus", "Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;JILjava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/TableClosedTypeDTO;Ljava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;JILjava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/TableClosedTypeDTO;Ljava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getTotalPostCount", "getFavoriteCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getClosedType", "()Lnet/daum/android/cafe/v5/data/model/TableClosedTypeDTO;", "getNewPostAt", "getExistNewPost", "()Z", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class JoinedTableDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/JoinedTableDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/JoinedTableDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer joinedTableDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = joinedTableDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.JoinedTableDTO", joinedTableDTO$$serializer0, 12);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("totalPostCount", false);
            pluginGeneratedSerialDescriptor0.addElement("favoriteCount", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("closedType", false);
            pluginGeneratedSerialDescriptor0.addElement("newPostAt", false);
            pluginGeneratedSerialDescriptor0.addElement("existNewPost", false);
            pluginGeneratedSerialDescriptor0.addElement("restrictionStatus", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = JoinedTableDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, TableTypeDTO.Companion, d0.INSTANCE, S.INSTANCE, arr_l[7].getValue(), I8.a.getNullable(((b)arr_l[8].getValue())), I8.a.getNullable(((b)arr_l[9].getValue())), i.INSTANCE, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final JoinedTableDTO deserialize(j j0) {
            long v6;
            long v5;
            TableClosedTypeDTO tableClosedTypeDTO1;
            int v4;
            String s6;
            TableTypeDTO tableTypeDTO1;
            String s5;
            OffsetDateTime offsetDateTime3;
            int v3;
            boolean z1;
            TableRestrictionStatusDTO tableRestrictionStatusDTO0;
            String s4;
            OffsetDateTime offsetDateTime2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = JoinedTableDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                String s3 = f0.decodeStringElement(r0, 3);
                TableTypeDTO tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 4, TableTypeDTO.Companion, null);
                long v1 = f0.decodeLongElement(r0, 5);
                int v2 = f0.decodeIntElement(r0, 6);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), null);
                TableClosedTypeDTO tableClosedTypeDTO0 = (TableClosedTypeDTO)f0.decodeNullableSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), null);
                OffsetDateTime offsetDateTime1 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 10);
                offsetDateTime2 = offsetDateTime1;
                s4 = s1;
                tableRestrictionStatusDTO0 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 11, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, null);
                z1 = z;
                v3 = v2;
                offsetDateTime3 = offsetDateTime0;
                s5 = s3;
                tableTypeDTO1 = tableTypeDTO0;
                s6 = s2;
                v4 = 0xFFF;
                tableClosedTypeDTO1 = tableClosedTypeDTO0;
                v5 = v;
                v6 = v1;
            }
            else {
                String s7 = null;
                OffsetDateTime offsetDateTime4 = null;
                TableRestrictionStatusDTO tableRestrictionStatusDTO1 = null;
                TableClosedTypeDTO tableClosedTypeDTO2 = null;
                int v7 = 0;
                boolean z2 = false;
                int v8 = 0;
                long v9 = 0L;
                long v10 = 0L;
                OffsetDateTime offsetDateTime5 = null;
                TableTypeDTO tableTypeDTO2 = null;
                String s8 = null;
                boolean z3 = true;
                while(z3) {
                    int v11 = f0.decodeElementIndex(r0);
                    switch(v11) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            v9 = f0.decodeLongElement(r0, 0);
                            v7 |= 1;
                            break;
                        }
                        case 1: {
                            v7 |= 2;
                            s = f0.decodeStringElement(r0, 1);
                            break;
                        }
                        case 2: {
                            v7 |= 4;
                            s7 = f0.decodeStringElement(r0, 2);
                            break;
                        }
                        case 3: {
                            s8 = f0.decodeStringElement(r0, 3);
                            v7 |= 8;
                            break;
                        }
                        case 4: {
                            tableTypeDTO2 = (TableTypeDTO)f0.decodeSerializableElement(r0, 4, TableTypeDTO.Companion, tableTypeDTO2);
                            v7 |= 16;
                            break;
                        }
                        case 5: {
                            v10 = f0.decodeLongElement(r0, 5);
                            v7 |= 0x20;
                            break;
                        }
                        case 6: {
                            v8 = f0.decodeIntElement(r0, 6);
                            v7 |= 0x40;
                            break;
                        }
                        case 7: {
                            offsetDateTime5 = (OffsetDateTime)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), offsetDateTime5);
                            v7 |= 0x80;
                            break;
                        }
                        case 8: {
                            tableClosedTypeDTO2 = (TableClosedTypeDTO)f0.decodeNullableSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), tableClosedTypeDTO2);
                            v7 |= 0x100;
                            break;
                        }
                        case 9: {
                            offsetDateTime4 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), offsetDateTime4);
                            v7 |= 0x200;
                            break;
                        }
                        case 10: {
                            z2 = f0.decodeBooleanElement(r0, 10);
                            v7 |= 0x400;
                            break;
                        }
                        case 11: {
                            tableRestrictionStatusDTO1 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 11, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, tableRestrictionStatusDTO1);
                            v7 |= 0x800;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v11);
                        }
                    }
                }
                s6 = s7;
                s4 = s;
                v4 = v7;
                offsetDateTime2 = offsetDateTime4;
                tableRestrictionStatusDTO0 = tableRestrictionStatusDTO1;
                tableClosedTypeDTO1 = tableClosedTypeDTO2;
                offsetDateTime3 = offsetDateTime5;
                tableTypeDTO1 = tableTypeDTO2;
                s5 = s8;
                z1 = z2;
                v3 = v8;
                v5 = v9;
                v6 = v10;
            }
            f0.endStructure(r0);
            return new JoinedTableDTO(v4, v5, s4, s6, s5, tableTypeDTO1, v6, v3, offsetDateTime3, tableClosedTypeDTO1, offsetDateTime2, z1, tableRestrictionStatusDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((JoinedTableDTO)object0));
        }

        public final void serialize(J8.l l0, JoinedTableDTO joinedTableDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(joinedTableDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            JoinedTableDTO.write$Self$app_prodRelease(joinedTableDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/JoinedTableDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/JoinedTableDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final TableClosedTypeDTO closedType;
    private final OffsetDateTime createdAt;
    private final String description;
    private final boolean existNewPost;
    private final int favoriteCount;
    private final String imageUrl;
    private final String name;
    private final OffsetDateTime newPostAt;
    private final TableRestrictionStatusDTO restrictionStatus;
    private final long tableId;
    private final TableTypeDTO tableType;
    private final long totalPostCount;

    static {
        JoinedTableDTO.Companion = new Companion(null);
        JoinedTableDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(2);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.a a1 = new net.daum.android.cafe.v5.data.model.a(3);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a1);
        net.daum.android.cafe.v5.data.model.a a2 = new net.daum.android.cafe.v5.data.model.a(4);
        JoinedTableDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, l0, l1, n.lazy(LazyThreadSafetyMode.PUBLICATION, a2), null, null};
    }

    public JoinedTableDTO(int v, long v1, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, long v2, int v3, OffsetDateTime offsetDateTime0, TableClosedTypeDTO tableClosedTypeDTO0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatusDTO tableRestrictionStatusDTO0, D0 d00) {
        if(0xFFF != (v & 0xFFF)) {
            t0.throwMissingFieldException(v, 0xFFF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeDTO0;
        this.totalPostCount = v2;
        this.favoriteCount = v3;
        this.createdAt = offsetDateTime0;
        this.closedType = tableClosedTypeDTO0;
        this.newPostAt = offsetDateTime1;
        this.existNewPost = z;
        this.restrictionStatus = tableRestrictionStatusDTO0;
    }

    public JoinedTableDTO(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, long v1, int v2, OffsetDateTime offsetDateTime0, TableClosedTypeDTO tableClosedTypeDTO0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatusDTO tableRestrictionStatusDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeDTO0;
        this.totalPostCount = v1;
        this.favoriteCount = v2;
        this.createdAt = offsetDateTime0;
        this.closedType = tableClosedTypeDTO0;
        this.newPostAt = offsetDateTime1;
        this.existNewPost = z;
        this.restrictionStatus = tableRestrictionStatusDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return TableClosedTypeDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$1() {
        return new o();
    }

    public final long component1() {
        return this.tableId;
    }

    public final OffsetDateTime component10() {
        return this.newPostAt;
    }

    public final boolean component11() {
        return this.existNewPost;
    }

    public final TableRestrictionStatusDTO component12() {
        return this.restrictionStatus;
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

    public final long component6() {
        return this.totalPostCount;
    }

    public final int component7() {
        return this.favoriteCount;
    }

    public final OffsetDateTime component8() {
        return this.createdAt;
    }

    public final TableClosedTypeDTO component9() {
        return this.closedType;
    }

    public final JoinedTableDTO copy(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, long v1, int v2, OffsetDateTime offsetDateTime0, TableClosedTypeDTO tableClosedTypeDTO0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatusDTO tableRestrictionStatusDTO0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        return new JoinedTableDTO(v, s, s1, s2, tableTypeDTO0, v1, v2, offsetDateTime0, tableClosedTypeDTO0, offsetDateTime1, z, tableRestrictionStatusDTO0);
    }

    public static JoinedTableDTO copy$default(JoinedTableDTO joinedTableDTO0, long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, long v1, int v2, OffsetDateTime offsetDateTime0, TableClosedTypeDTO tableClosedTypeDTO0, OffsetDateTime offsetDateTime1, boolean z, TableRestrictionStatusDTO tableRestrictionStatusDTO0, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : joinedTableDTO0.tableId;
        String s3 = (v3 & 2) == 0 ? s : joinedTableDTO0.name;
        String s4 = (v3 & 4) == 0 ? s1 : joinedTableDTO0.description;
        String s5 = (v3 & 8) == 0 ? s2 : joinedTableDTO0.imageUrl;
        TableTypeDTO tableTypeDTO1 = (v3 & 16) == 0 ? tableTypeDTO0 : joinedTableDTO0.tableType;
        long v5 = (v3 & 0x20) == 0 ? v1 : joinedTableDTO0.totalPostCount;
        int v6 = (v3 & 0x40) == 0 ? v2 : joinedTableDTO0.favoriteCount;
        OffsetDateTime offsetDateTime2 = (v3 & 0x80) == 0 ? offsetDateTime0 : joinedTableDTO0.createdAt;
        TableClosedTypeDTO tableClosedTypeDTO1 = (v3 & 0x100) == 0 ? tableClosedTypeDTO0 : joinedTableDTO0.closedType;
        OffsetDateTime offsetDateTime3 = (v3 & 0x200) == 0 ? offsetDateTime1 : joinedTableDTO0.newPostAt;
        boolean z1 = (v3 & 0x400) == 0 ? z : joinedTableDTO0.existNewPost;
        return (v3 & 0x800) == 0 ? joinedTableDTO0.copy(v4, s3, s4, s5, tableTypeDTO1, v5, v6, offsetDateTime2, tableClosedTypeDTO1, offsetDateTime3, z1, tableRestrictionStatusDTO0) : joinedTableDTO0.copy(v4, s3, s4, s5, tableTypeDTO1, v5, v6, offsetDateTime2, tableClosedTypeDTO1, offsetDateTime3, z1, joinedTableDTO0.restrictionStatus);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof JoinedTableDTO)) {
            return false;
        }
        if(this.tableId != ((JoinedTableDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((JoinedTableDTO)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((JoinedTableDTO)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((JoinedTableDTO)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((JoinedTableDTO)object0).tableType) {
            return false;
        }
        if(this.totalPostCount != ((JoinedTableDTO)object0).totalPostCount) {
            return false;
        }
        if(this.favoriteCount != ((JoinedTableDTO)object0).favoriteCount) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((JoinedTableDTO)object0).createdAt)) {
            return false;
        }
        if(this.closedType != ((JoinedTableDTO)object0).closedType) {
            return false;
        }
        if(!A.areEqual(this.newPostAt, ((JoinedTableDTO)object0).newPostAt)) {
            return false;
        }
        return this.existNewPost == ((JoinedTableDTO)object0).existNewPost ? A.areEqual(this.restrictionStatus, ((JoinedTableDTO)object0).restrictionStatus) : false;
    }

    public final TableClosedTypeDTO getClosedType() {
        return this.closedType;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getExistNewPost() {
        return this.existNewPost;
    }

    public final int getFavoriteCount() {
        return this.favoriteCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final OffsetDateTime getNewPostAt() {
        return this.newPostAt;
    }

    public final TableRestrictionStatusDTO getRestrictionStatus() {
        return this.restrictionStatus;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final TableTypeDTO getTableType() {
        return this.tableType;
    }

    public final long getTotalPostCount() {
        return this.totalPostCount;
    }

    @Override
    public int hashCode() {
        int v = z.c(this.createdAt, j0.c(this.favoriteCount, androidx.compose.ui.contentcapture.a.c((this.tableType.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.imageUrl)) * 0x1F, 0x1F, this.totalPostCount), 0x1F), 0x1F);
        int v1 = 0;
        int v2 = this.closedType == null ? 0 : this.closedType.hashCode();
        OffsetDateTime offsetDateTime0 = this.newPostAt;
        if(offsetDateTime0 != null) {
            v1 = offsetDateTime0.hashCode();
        }
        return this.restrictionStatus.hashCode() + j0.f(((v + v2) * 0x1F + v1) * 0x1F, 0x1F, this.existNewPost);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public JoinedTableModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        TableClosedTypeModel tableClosedTypeModel0 = this.closedType == null ? null : ((TableClosedTypeModel)this.closedType.toModel());
        TableRestrictionStatusModel tableRestrictionStatusModel0 = this.restrictionStatus.toModel();
        return new JoinedTableModel(this.tableId, this.name, this.description, this.imageUrl, ((TableTypeModel)a0), this.totalPostCount, this.favoriteCount, this.createdAt, tableClosedTypeModel0, this.newPostAt, this.existNewPost, tableRestrictionStatusModel0);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("JoinedTableDTO(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", imageUrl=", this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", totalPostCount=");
        stringBuilder0.append(this.totalPostCount);
        stringBuilder0.append(", favoriteCount=");
        stringBuilder0.append(this.favoriteCount);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", closedType=");
        stringBuilder0.append(this.closedType);
        stringBuilder0.append(", newPostAt=");
        stringBuilder0.append(this.newPostAt);
        stringBuilder0.append(", existNewPost=");
        stringBuilder0.append(this.existNewPost);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(JoinedTableDTO joinedTableDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, joinedTableDTO0.tableId);
        h0.encodeStringElement(r0, 1, joinedTableDTO0.name);
        h0.encodeStringElement(r0, 2, joinedTableDTO0.description);
        h0.encodeStringElement(r0, 3, joinedTableDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 4, TableTypeDTO.Companion, joinedTableDTO0.tableType);
        h0.encodeLongElement(r0, 5, joinedTableDTO0.totalPostCount);
        h0.encodeIntElement(r0, 6, joinedTableDTO0.favoriteCount);
        h0.encodeSerializableElement(r0, 7, ((kotlinx.serialization.h)JoinedTableDTO.$childSerializers[7].getValue()), joinedTableDTO0.createdAt);
        h0.encodeNullableSerializableElement(r0, 8, ((kotlinx.serialization.h)JoinedTableDTO.$childSerializers[8].getValue()), joinedTableDTO0.closedType);
        h0.encodeNullableSerializableElement(r0, 9, ((kotlinx.serialization.h)JoinedTableDTO.$childSerializers[9].getValue()), joinedTableDTO0.newPostAt);
        h0.encodeBooleanElement(r0, 10, joinedTableDTO0.existNewPost);
        h0.encodeSerializableElement(r0, 11, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, joinedTableDTO0.restrictionStatus);
    }
}

