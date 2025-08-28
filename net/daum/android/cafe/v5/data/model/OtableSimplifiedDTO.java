package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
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
import net.daum.android.cafe.v5.domain.model.OtableSimplifiedModel;
import net.daum.android.cafe.v5.domain.model.TableTypeModel;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002HIBo\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\n\u0012\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\u0006\u0010\u0011\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0016B\u0089\u0001\b\u0010\u0012\u0006\u0010\u0017\u001A\u00020\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\u0006\u0010\u0011\u001A\u00020\u0004\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019\u00A2\u0006\u0004\b\u0015\u0010\u001AJ\b\u0010-\u001A\u00020\u0002H\u0016J\t\u0010.\u001A\u00020\u0004H\u00C6\u0003J\t\u0010/\u001A\u00020\u0006H\u00C6\u0003J\t\u00100\u001A\u00020\u0006H\u00C6\u0003J\t\u00101\u001A\u00020\u0006H\u00C6\u0003J\t\u00102\u001A\u00020\nH\u00C6\u0003J\u000B\u00103\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\t\u00104\u001A\u00020\rH\u00C6\u0003J\t\u00105\u001A\u00020\u000FH\u00C6\u0003J\t\u00106\u001A\u00020\u000FH\u00C6\u0003J\t\u00107\u001A\u00020\u0004H\u00C6\u0003J\u000B\u00108\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003J\t\u00109\u001A\u00020\u0014H\u00C6\u0003J\u0085\u0001\u0010:\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\n2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\u00042\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0013\u001A\u00020\u0014H\u00C6\u0001J\u0013\u0010;\u001A\u00020\u00142\b\u0010<\u001A\u0004\u0018\u00010=H\u00D6\u0003J\t\u0010>\u001A\u00020\u000FH\u00D6\u0001J\t\u0010?\u001A\u00020\u0006H\u00D6\u0001J%\u0010@\u001A\u00020A2\u0006\u0010B\u001A\u00020\u00002\u0006\u0010C\u001A\u00020D2\u0006\u0010E\u001A\u00020FH\u0001\u00A2\u0006\u0002\bGR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001ER\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001ER\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0010\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\'R\u0011\u0010\u0011\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\u001CR\u0013\u0010\u0012\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010\u001ER\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,\u00A8\u0006J"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableSimplifiedDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableSimplifiedModel;", "tableId", "", "name", "", "description", "imageUrl", "tableType", "Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "tableOptionType", "restrictionStatus", "Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "favoriteUserCount", "", "guestCount", "postCount", "noticePostId", "defaultImage", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;IIJLjava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;IIJLjava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getName", "()Ljava/lang/String;", "getDescription", "getImageUrl", "getTableType", "()Lnet/daum/android/cafe/v5/data/model/TableTypeDTO;", "getTableOptionType", "getRestrictionStatus", "()Lnet/daum/android/cafe/v5/data/model/TableRestrictionStatusDTO;", "getFavoriteUserCount", "()I", "getGuestCount", "getPostCount", "getNoticePostId", "getDefaultImage", "()Z", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableSimplifiedDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableSimplifiedDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableSimplifiedDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableSimplifiedDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableSimplifiedDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableSimplifiedDTO", otableSimplifiedDTO$$serializer0, 12);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("name", false);
            pluginGeneratedSerialDescriptor0.addElement("description", false);
            pluginGeneratedSerialDescriptor0.addElement("imageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("tableType", false);
            pluginGeneratedSerialDescriptor0.addElement("tableOptionType", true);
            pluginGeneratedSerialDescriptor0.addElement("restrictionStatus", false);
            pluginGeneratedSerialDescriptor0.addElement("favoriteUserCount", false);
            pluginGeneratedSerialDescriptor0.addElement("guestCount", false);
            pluginGeneratedSerialDescriptor0.addElement("postCount", false);
            pluginGeneratedSerialDescriptor0.addElement("noticePostId", true);
            pluginGeneratedSerialDescriptor0.addElement("defaultImage", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(I0.INSTANCE);
            b b1 = I8.a.getNullable(I0.INSTANCE);
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, TableTypeDTO.Companion, b0, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, S.INSTANCE, S.INSTANCE, d0.INSTANCE, b1, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableSimplifiedDTO deserialize(j j0) {
            long v8;
            long v7;
            String s9;
            TableTypeDTO tableTypeDTO1;
            int v6;
            String s8;
            String s7;
            TableRestrictionStatusDTO tableRestrictionStatusDTO1;
            int v5;
            int v4;
            String s6;
            boolean z;
            String s5;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                TableTypeDTO tableTypeDTO0 = (TableTypeDTO)f0.decodeSerializableElement(r0, 4, TableTypeDTO.Companion, null);
                String s3 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, null);
                TableRestrictionStatusDTO tableRestrictionStatusDTO0 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, null);
                int v1 = f0.decodeIntElement(r0, 7);
                int v2 = f0.decodeIntElement(r0, 8);
                long v3 = f0.decodeLongElement(r0, 9);
                String s4 = (String)f0.decodeNullableSerializableElement(r0, 10, I0.INSTANCE, null);
                s5 = s;
                z = f0.decodeBooleanElement(r0, 11);
                s6 = s4;
                v4 = 0xFFF;
                v5 = v1;
                tableRestrictionStatusDTO1 = tableRestrictionStatusDTO0;
                s7 = s3;
                s8 = s2;
                v6 = v2;
                tableTypeDTO1 = tableTypeDTO0;
                s9 = s1;
                v7 = v;
                v8 = v3;
            }
            else {
                boolean z1 = false;
                String s10 = null;
                TableRestrictionStatusDTO tableRestrictionStatusDTO2 = null;
                String s11 = null;
                String s12 = null;
                String s13 = null;
                String s14 = null;
                long v9 = 0L;
                long v10 = 0L;
                int v11 = 0;
                int v12 = 0;
                TableTypeDTO tableTypeDTO2 = null;
                int v13 = 0;
                boolean z2 = true;
                while(z2) {
                    int v14 = f0.decodeElementIndex(r0);
                    switch(v14) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            v9 = f0.decodeLongElement(r0, 0);
                            v13 |= 1;
                            break;
                        }
                        case 1: {
                            s12 = f0.decodeStringElement(r0, 1);
                            v13 |= 2;
                            break;
                        }
                        case 2: {
                            s13 = f0.decodeStringElement(r0, 2);
                            v13 |= 4;
                            break;
                        }
                        case 3: {
                            s14 = f0.decodeStringElement(r0, 3);
                            v13 |= 8;
                            break;
                        }
                        case 4: {
                            tableTypeDTO2 = (TableTypeDTO)f0.decodeSerializableElement(r0, 4, TableTypeDTO.Companion, tableTypeDTO2);
                            v13 |= 16;
                            break;
                        }
                        case 5: {
                            s11 = (String)f0.decodeNullableSerializableElement(r0, 5, I0.INSTANCE, s11);
                            v13 |= 0x20;
                            break;
                        }
                        case 6: {
                            tableRestrictionStatusDTO2 = (TableRestrictionStatusDTO)f0.decodeSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, tableRestrictionStatusDTO2);
                            v13 |= 0x40;
                            break;
                        }
                        case 7: {
                            v11 = f0.decodeIntElement(r0, 7);
                            v13 |= 0x80;
                            break;
                        }
                        case 8: {
                            v12 = f0.decodeIntElement(r0, 8);
                            v13 |= 0x100;
                            break;
                        }
                        case 9: {
                            v10 = f0.decodeLongElement(r0, 9);
                            v13 |= 0x200;
                            break;
                        }
                        case 10: {
                            s10 = (String)f0.decodeNullableSerializableElement(r0, 10, I0.INSTANCE, s10);
                            v13 |= 0x400;
                            break;
                        }
                        case 11: {
                            z1 = f0.decodeBooleanElement(r0, 11);
                            v13 |= 0x800;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v14);
                        }
                    }
                }
                z = z1;
                s6 = s10;
                tableRestrictionStatusDTO1 = tableRestrictionStatusDTO2;
                s7 = s11;
                tableTypeDTO1 = tableTypeDTO2;
                v4 = v13;
                v5 = v11;
                v6 = v12;
                s5 = s12;
                s9 = s13;
                s8 = s14;
                v7 = v9;
                v8 = v10;
            }
            f0.endStructure(r0);
            return new OtableSimplifiedDTO(v4, v7, s5, s9, s8, tableTypeDTO1, s7, tableRestrictionStatusDTO1, v5, v6, v8, s6, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtableSimplifiedDTO)object0));
        }

        public final void serialize(l l0, OtableSimplifiedDTO otableSimplifiedDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableSimplifiedDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableSimplifiedDTO.write$Self$app_prodRelease(otableSimplifiedDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableSimplifiedDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableSimplifiedDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    public static final int $stable;
    public static final Companion Companion;
    private final boolean defaultImage;
    private final String description;
    private final int favoriteUserCount;
    private final int guestCount;
    private final String imageUrl;
    private final String name;
    private final String noticePostId;
    private final long postCount;
    private final TableRestrictionStatusDTO restrictionStatus;
    private final long tableId;
    private final String tableOptionType;
    private final TableTypeDTO tableType;

    static {
        OtableSimplifiedDTO.Companion = new Companion(null);
    }

    public OtableSimplifiedDTO(int v, long v1, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, TableRestrictionStatusDTO tableRestrictionStatusDTO0, int v2, int v3, long v4, String s4, boolean z, D0 d00) {
        if(0xBDF != (v & 0xBDF)) {
            t0.throwMissingFieldException(v, 0xBDF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeDTO0;
        this.tableOptionType = (v & 0x20) == 0 ? null : s3;
        this.restrictionStatus = tableRestrictionStatusDTO0;
        this.favoriteUserCount = v2;
        this.guestCount = v3;
        this.postCount = v4;
        this.noticePostId = (v & 0x400) == 0 ? null : s4;
        this.defaultImage = z;
    }

    public OtableSimplifiedDTO(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, TableRestrictionStatusDTO tableRestrictionStatusDTO0, int v1, int v2, long v3, String s4, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        super();
        this.tableId = v;
        this.name = s;
        this.description = s1;
        this.imageUrl = s2;
        this.tableType = tableTypeDTO0;
        this.tableOptionType = s3;
        this.restrictionStatus = tableRestrictionStatusDTO0;
        this.favoriteUserCount = v1;
        this.guestCount = v2;
        this.postCount = v3;
        this.noticePostId = s4;
        this.defaultImage = z;
    }

    public OtableSimplifiedDTO(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, TableRestrictionStatusDTO tableRestrictionStatusDTO0, int v1, int v2, long v3, String s4, boolean z, int v4, s s5) {
        this(v, s, s1, s2, tableTypeDTO0, ((v4 & 0x20) == 0 ? s3 : null), tableRestrictionStatusDTO0, v1, v2, v3, ((v4 & 0x400) == 0 ? s4 : null), z);
    }

    public final long component1() {
        return this.tableId;
    }

    public final long component10() {
        return this.postCount;
    }

    public final String component11() {
        return this.noticePostId;
    }

    public final boolean component12() {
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

    public final TableRestrictionStatusDTO component7() {
        return this.restrictionStatus;
    }

    public final int component8() {
        return this.favoriteUserCount;
    }

    public final int component9() {
        return this.guestCount;
    }

    public final OtableSimplifiedDTO copy(long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, TableRestrictionStatusDTO tableRestrictionStatusDTO0, int v1, int v2, long v3, String s4, boolean z) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "description");
        A.checkNotNullParameter(s2, "imageUrl");
        A.checkNotNullParameter(tableTypeDTO0, "tableType");
        A.checkNotNullParameter(tableRestrictionStatusDTO0, "restrictionStatus");
        return new OtableSimplifiedDTO(v, s, s1, s2, tableTypeDTO0, s3, tableRestrictionStatusDTO0, v1, v2, v3, s4, z);
    }

    public static OtableSimplifiedDTO copy$default(OtableSimplifiedDTO otableSimplifiedDTO0, long v, String s, String s1, String s2, TableTypeDTO tableTypeDTO0, String s3, TableRestrictionStatusDTO tableRestrictionStatusDTO0, int v1, int v2, long v3, String s4, boolean z, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : otableSimplifiedDTO0.tableId;
        String s5 = (v4 & 2) == 0 ? s : otableSimplifiedDTO0.name;
        String s6 = (v4 & 4) == 0 ? s1 : otableSimplifiedDTO0.description;
        String s7 = (v4 & 8) == 0 ? s2 : otableSimplifiedDTO0.imageUrl;
        TableTypeDTO tableTypeDTO1 = (v4 & 16) == 0 ? tableTypeDTO0 : otableSimplifiedDTO0.tableType;
        String s8 = (v4 & 0x20) == 0 ? s3 : otableSimplifiedDTO0.tableOptionType;
        TableRestrictionStatusDTO tableRestrictionStatusDTO1 = (v4 & 0x40) == 0 ? tableRestrictionStatusDTO0 : otableSimplifiedDTO0.restrictionStatus;
        int v6 = (v4 & 0x80) == 0 ? v1 : otableSimplifiedDTO0.favoriteUserCount;
        int v7 = (v4 & 0x100) == 0 ? v2 : otableSimplifiedDTO0.guestCount;
        long v8 = (v4 & 0x200) == 0 ? v3 : otableSimplifiedDTO0.postCount;
        String s9 = (v4 & 0x400) == 0 ? s4 : otableSimplifiedDTO0.noticePostId;
        return (v4 & 0x800) == 0 ? otableSimplifiedDTO0.copy(v5, s5, s6, s7, tableTypeDTO1, s8, tableRestrictionStatusDTO1, v6, v7, v8, s9, z) : otableSimplifiedDTO0.copy(v5, s5, s6, s7, tableTypeDTO1, s8, tableRestrictionStatusDTO1, v6, v7, v8, s9, otableSimplifiedDTO0.defaultImage);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtableSimplifiedDTO)) {
            return false;
        }
        if(this.tableId != ((OtableSimplifiedDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.name, ((OtableSimplifiedDTO)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.description, ((OtableSimplifiedDTO)object0).description)) {
            return false;
        }
        if(!A.areEqual(this.imageUrl, ((OtableSimplifiedDTO)object0).imageUrl)) {
            return false;
        }
        if(this.tableType != ((OtableSimplifiedDTO)object0).tableType) {
            return false;
        }
        if(!A.areEqual(this.tableOptionType, ((OtableSimplifiedDTO)object0).tableOptionType)) {
            return false;
        }
        if(!A.areEqual(this.restrictionStatus, ((OtableSimplifiedDTO)object0).restrictionStatus)) {
            return false;
        }
        if(this.favoriteUserCount != ((OtableSimplifiedDTO)object0).favoriteUserCount) {
            return false;
        }
        if(this.guestCount != ((OtableSimplifiedDTO)object0).guestCount) {
            return false;
        }
        if(this.postCount != ((OtableSimplifiedDTO)object0).postCount) {
            return false;
        }
        return A.areEqual(this.noticePostId, ((OtableSimplifiedDTO)object0).noticePostId) ? this.defaultImage == ((OtableSimplifiedDTO)object0).defaultImage : false;
    }

    public final boolean getDefaultImage() {
        return this.defaultImage;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getFavoriteUserCount() {
        return this.favoriteUserCount;
    }

    public final int getGuestCount() {
        return this.guestCount;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNoticePostId() {
        return this.noticePostId;
    }

    public final long getPostCount() {
        return this.postCount;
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

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = androidx.compose.ui.contentcapture.a.c(j0.c(this.guestCount, j0.c(this.favoriteUserCount, (this.restrictionStatus.hashCode() + ((this.tableType.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.name), 0x1F, this.description), 0x1F, this.imageUrl)) * 0x1F + (this.tableOptionType == null ? 0 : this.tableOptionType.hashCode())) * 0x1F) * 0x1F, 0x1F), 0x1F), 0x1F, this.postCount);
        String s = this.noticePostId;
        if(s != null) {
            v = s.hashCode();
        }
        return Boolean.hashCode(this.defaultImage) + (v1 + v) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableSimplifiedModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.tableType.toModel();
        return new OtableSimplifiedModel(this.tableId, this.name, this.description, this.imageUrl, ((TableTypeModel)a0), (this.tableOptionType == null ? "" : this.tableOptionType), this.restrictionStatus.toModel(), this.favoriteUserCount, this.guestCount, this.postCount, this.noticePostId, this.defaultImage);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OtableSimplifiedDTO(tableId=", this.tableId, ", name=", this.name);
        z.z(stringBuilder0, ", description=", this.description, ", imageUrl=", this.imageUrl);
        stringBuilder0.append(", tableType=");
        stringBuilder0.append(this.tableType);
        stringBuilder0.append(", tableOptionType=");
        stringBuilder0.append(this.tableOptionType);
        stringBuilder0.append(", restrictionStatus=");
        stringBuilder0.append(this.restrictionStatus);
        stringBuilder0.append(", favoriteUserCount=");
        stringBuilder0.append(this.favoriteUserCount);
        stringBuilder0.append(", guestCount=");
        stringBuilder0.append(this.guestCount);
        stringBuilder0.append(", postCount=");
        stringBuilder0.append(this.postCount);
        stringBuilder0.append(", noticePostId=");
        stringBuilder0.append(this.noticePostId);
        stringBuilder0.append(", defaultImage=");
        stringBuilder0.append(this.defaultImage);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(OtableSimplifiedDTO otableSimplifiedDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, otableSimplifiedDTO0.tableId);
        h0.encodeStringElement(r0, 1, otableSimplifiedDTO0.name);
        h0.encodeStringElement(r0, 2, otableSimplifiedDTO0.description);
        h0.encodeStringElement(r0, 3, otableSimplifiedDTO0.imageUrl);
        h0.encodeSerializableElement(r0, 4, TableTypeDTO.Companion, otableSimplifiedDTO0.tableType);
        if(h0.shouldEncodeElementDefault(r0, 5) || otableSimplifiedDTO0.tableOptionType != null) {
            h0.encodeNullableSerializableElement(r0, 5, I0.INSTANCE, otableSimplifiedDTO0.tableOptionType);
        }
        h0.encodeSerializableElement(r0, 6, net.daum.android.cafe.v5.data.model.TableRestrictionStatusDTO..serializer.INSTANCE, otableSimplifiedDTO0.restrictionStatus);
        h0.encodeIntElement(r0, 7, otableSimplifiedDTO0.favoriteUserCount);
        h0.encodeIntElement(r0, 8, otableSimplifiedDTO0.guestCount);
        h0.encodeLongElement(r0, 9, otableSimplifiedDTO0.postCount);
        if(h0.shouldEncodeElementDefault(r0, 10) || otableSimplifiedDTO0.noticePostId != null) {
            h0.encodeNullableSerializableElement(r0, 10, I0.INSTANCE, otableSimplifiedDTO0.noticePostId);
        }
        h0.encodeBooleanElement(r0, 11, otableSimplifiedDTO0.defaultImage);
    }
}

