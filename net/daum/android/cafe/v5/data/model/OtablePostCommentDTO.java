package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.o;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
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
import net.daum.android.cafe.v5.domain.model.BadgeTypeModel;
import net.daum.android.cafe.v5.domain.model.CommentStatusModel;
import net.daum.android.cafe.v5.domain.model.CommentTypeModel;
import net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 Z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002YZB\u0095\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001A\u00020\u0004\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\u0006\u0010\u0018\u001A\u00020\u0017\u0012\u0006\u0010\u0019\u001A\u00020\u0017\u0012\n\b\u0002\u0010\u001A\u001A\u0004\u0018\u00010\u001B\u0012\u0006\u0010\u001C\u001A\u00020\u0017\u00A2\u0006\u0004\b\u001D\u0010\u001EB\u00B7\u0001\b\u0010\u0012\u0006\u0010\u001F\u001A\u00020\t\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u0012\u000E\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\u0006\u0010\u0018\u001A\u00020\u0017\u0012\u0006\u0010\u0019\u001A\u00020\u0017\u0012\b\u0010\u001A\u001A\u0004\u0018\u00010\u001B\u0012\u0006\u0010\u001C\u001A\u00020\u0017\u0012\b\u0010 \u001A\u0004\u0018\u00010!\u00A2\u0006\u0004\b\u001D\u0010\"J\b\u0010:\u001A\u00020\u0002H\u0016J\t\u0010;\u001A\u00020\u0004H\u00C6\u0003J\t\u0010<\u001A\u00020\u0004H\u00C6\u0003J\t\u0010=\u001A\u00020\u0007H\u00C6\u0003J\t\u0010>\u001A\u00020\tH\u00C6\u0003J\t\u0010?\u001A\u00020\u000BH\u00C6\u0003J\t\u0010@\u001A\u00020\u000BH\u00C6\u0003J\t\u0010A\u001A\u00020\u000EH\u00C6\u0003J\u000B\u0010B\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003J\t\u0010C\u001A\u00020\u0004H\u00C6\u0003J\t\u0010D\u001A\u00020\u0012H\u00C6\u0003J\u000F\u0010E\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014H\u00C6\u0003J\t\u0010F\u001A\u00020\u0017H\u00C6\u0003J\t\u0010G\u001A\u00020\u0017H\u00C6\u0003J\t\u0010H\u001A\u00020\u0017H\u00C6\u0003J\u000B\u0010I\u001A\u0004\u0018\u00010\u001BH\u00C6\u0003J\t\u0010J\u001A\u00020\u0017H\u00C6\u0003J\u00B3\u0001\u0010K\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u000E2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0010\u001A\u00020\u00042\b\b\u0002\u0010\u0011\u001A\u00020\u00122\u000E\b\u0002\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00150\u00142\b\b\u0002\u0010\u0016\u001A\u00020\u00172\b\b\u0002\u0010\u0018\u001A\u00020\u00172\b\b\u0002\u0010\u0019\u001A\u00020\u00172\n\b\u0002\u0010\u001A\u001A\u0004\u0018\u00010\u001B2\b\b\u0002\u0010\u001C\u001A\u00020\u0017H\u00C6\u0001J\u0013\u0010L\u001A\u00020\u00172\b\u0010M\u001A\u0004\u0018\u00010NH\u00D6\u0003J\t\u0010O\u001A\u00020\tH\u00D6\u0001J\t\u0010P\u001A\u00020\u0004H\u00D6\u0001J%\u0010Q\u001A\u00020R2\u0006\u0010S\u001A\u00020\u00002\u0006\u0010T\u001A\u00020U2\u0006\u0010V\u001A\u00020WH\u0001\u00A2\u0006\u0002\bXR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010$R\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\f\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010+R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010.R\u0013\u0010\u000F\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010$R\u0011\u0010\u0010\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010$R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u00102R\u0017\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00150\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00104R\u0011\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u00105R\u0011\u0010\u0018\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u00105R\u0011\u0010\u0019\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u00105R\u0013\u0010\u001A\u001A\u0004\u0018\u00010\u001B\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u00109R\u0011\u0010\u001C\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u00105\u00A8\u0006["}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "commentId", "", "content", "writer", "Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;", "recommendCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "commentType", "Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;", "mentionedNickname", "rootCommentId", "status", "Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "attachments", "", "Lnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentDTO;", "isFirstComment", "", "didIRecommend", "didIWrite", "badgeType", "Lnet/daum/android/cafe/v5/data/model/BadgeTypeDTO;", "isNew", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;Ljava/util/List;ZZZLnet/daum/android/cafe/v5/data/model/BadgeTypeDTO;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;Ljava/util/List;ZZZLnet/daum/android/cafe/v5/data/model/BadgeTypeDTO;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCommentId", "()Ljava/lang/String;", "getContent", "getWriter", "()Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;", "getRecommendCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "getCommentType", "()Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;", "getMentionedNickname", "getRootCommentId", "getStatus", "()Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "getAttachments", "()Ljava/util/List;", "()Z", "getDidIRecommend", "getDidIWrite", "getBadgeType", "()Lnet/daum/android/cafe/v5/data/model/BadgeTypeDTO;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtablePostCommentDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtablePostCommentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otablePostCommentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otablePostCommentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtablePostCommentDTO", otablePostCommentDTO$$serializer0, 16);
            pluginGeneratedSerialDescriptor0.addElement("commentId", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("writer", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("updatedAt", false);
            pluginGeneratedSerialDescriptor0.addElement("commentType", false);
            pluginGeneratedSerialDescriptor0.addElement("mentionedNickname", true);
            pluginGeneratedSerialDescriptor0.addElement("rootCommentId", false);
            pluginGeneratedSerialDescriptor0.addElement("status", false);
            pluginGeneratedSerialDescriptor0.addElement("attachments", false);
            pluginGeneratedSerialDescriptor0.addElement("isFirstComment", false);
            pluginGeneratedSerialDescriptor0.addElement("didIRecommend", false);
            pluginGeneratedSerialDescriptor0.addElement("didIWrite", false);
            pluginGeneratedSerialDescriptor0.addElement("badgeType", true);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtablePostCommentDTO.$childSerializers;
            return new b[]{I0.INSTANCE, I0.INSTANCE, net.daum.android.cafe.v5.data.model.OtableCommentWriterDTO..serializer.INSTANCE, S.INSTANCE, arr_l[4].getValue(), arr_l[5].getValue(), arr_l[6].getValue(), I8.a.getNullable(I0.INSTANCE), I0.INSTANCE, CommentStatusDTO.Companion, arr_l[10].getValue(), i.INSTANCE, i.INSTANCE, i.INSTANCE, I8.a.getNullable(BadgeTypeDTO.Companion), i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtablePostCommentDTO deserialize(j j0) {
            String s7;
            List list1;
            OtableCommentWriterDTO otableCommentWriterDTO1;
            boolean z6;
            boolean z5;
            CommentTypeDTO commentTypeDTO1;
            String s6;
            int v2;
            String s5;
            CommentStatusDTO commentStatusDTO1;
            boolean z4;
            int v1;
            String s4;
            OffsetDateTime offsetDateTime3;
            OffsetDateTime offsetDateTime2;
            boolean z3;
            BadgeTypeDTO badgeTypeDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtablePostCommentDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                OtableCommentWriterDTO otableCommentWriterDTO0 = (OtableCommentWriterDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.OtableCommentWriterDTO..serializer.INSTANCE, null);
                int v = f0.decodeIntElement(r0, 3);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), null);
                OffsetDateTime offsetDateTime1 = (OffsetDateTime)f0.decodeSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), null);
                CommentTypeDTO commentTypeDTO0 = (CommentTypeDTO)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
                String s2 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, null);
                String s3 = f0.decodeStringElement(r0, 8);
                CommentStatusDTO commentStatusDTO0 = (CommentStatusDTO)f0.decodeSerializableElement(r0, 9, CommentStatusDTO.Companion, null);
                List list0 = (List)f0.decodeSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 11);
                boolean z1 = f0.decodeBooleanElement(r0, 12);
                boolean z2 = f0.decodeBooleanElement(r0, 13);
                badgeTypeDTO0 = (BadgeTypeDTO)f0.decodeNullableSerializableElement(r0, 14, BadgeTypeDTO.Companion, null);
                z3 = f0.decodeBooleanElement(r0, 15);
                offsetDateTime2 = offsetDateTime1;
                offsetDateTime3 = offsetDateTime0;
                s4 = s1;
                v1 = 0xFFFF;
                z4 = z2;
                commentStatusDTO1 = commentStatusDTO0;
                s5 = s2;
                v2 = v;
                s6 = s3;
                commentTypeDTO1 = commentTypeDTO0;
                z5 = z;
                z6 = z1;
                otableCommentWriterDTO1 = otableCommentWriterDTO0;
                list1 = list0;
                s7 = s;
            }
            else {
                int v3 = 0;
                String s8 = null;
                CommentTypeDTO commentTypeDTO2 = null;
                OtableCommentWriterDTO otableCommentWriterDTO2 = null;
                List list2 = null;
                OffsetDateTime offsetDateTime4 = null;
                BadgeTypeDTO badgeTypeDTO1 = null;
                OffsetDateTime offsetDateTime5 = null;
                CommentStatusDTO commentStatusDTO2 = null;
                String s9 = null;
                String s10 = null;
                String s11 = null;
                boolean z7 = false;
                boolean z8 = false;
                int v4 = 0;
                boolean z9 = false;
                boolean z10 = false;
                boolean z11 = true;
                while(z11) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z11 = false;
                            break;
                        }
                        case 0: {
                            s9 = f0.decodeStringElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s10 = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            otableCommentWriterDTO2 = (OtableCommentWriterDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.OtableCommentWriterDTO..serializer.INSTANCE, otableCommentWriterDTO2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            v4 = f0.decodeIntElement(r0, 3);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            offsetDateTime5 = (OffsetDateTime)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), offsetDateTime5);
                            v3 |= 16;
                            break;
                        }
                        case 5: {
                            offsetDateTime4 = (OffsetDateTime)f0.decodeSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), offsetDateTime4);
                            v3 |= 0x20;
                            break;
                        }
                        case 6: {
                            commentTypeDTO2 = (CommentTypeDTO)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), commentTypeDTO2);
                            v3 |= 0x40;
                            break;
                        }
                        case 7: {
                            s8 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, s8);
                            v3 |= 0x80;
                            break;
                        }
                        case 8: {
                            s11 = f0.decodeStringElement(r0, 8);
                            v3 |= 0x100;
                            break;
                        }
                        case 9: {
                            commentStatusDTO2 = (CommentStatusDTO)f0.decodeSerializableElement(r0, 9, CommentStatusDTO.Companion, commentStatusDTO2);
                            v3 |= 0x200;
                            break;
                        }
                        case 10: {
                            list2 = (List)f0.decodeSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), list2);
                            v3 |= 0x400;
                            break;
                        }
                        case 11: {
                            z9 = f0.decodeBooleanElement(r0, 11);
                            v3 |= 0x800;
                            break;
                        }
                        case 12: {
                            z10 = f0.decodeBooleanElement(r0, 12);
                            v3 |= 0x1000;
                            break;
                        }
                        case 13: {
                            z8 = f0.decodeBooleanElement(r0, 13);
                            v3 |= 0x2000;
                            break;
                        }
                        case 14: {
                            badgeTypeDTO1 = (BadgeTypeDTO)f0.decodeNullableSerializableElement(r0, 14, BadgeTypeDTO.Companion, badgeTypeDTO1);
                            v3 |= 0x4000;
                            break;
                        }
                        case 15: {
                            z7 = f0.decodeBooleanElement(r0, 15);
                            v3 |= 0x8000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                s5 = s8;
                commentTypeDTO1 = commentTypeDTO2;
                otableCommentWriterDTO1 = otableCommentWriterDTO2;
                z3 = z7;
                v1 = v3;
                list1 = list2;
                offsetDateTime2 = offsetDateTime4;
                badgeTypeDTO0 = badgeTypeDTO1;
                offsetDateTime3 = offsetDateTime5;
                commentStatusDTO1 = commentStatusDTO2;
                s7 = s9;
                s4 = s10;
                s6 = s11;
                z4 = z8;
                v2 = v4;
                z5 = z9;
                z6 = z10;
            }
            f0.endStructure(r0);
            return new OtablePostCommentDTO(v1, s7, s4, otableCommentWriterDTO1, v2, offsetDateTime3, offsetDateTime2, commentTypeDTO1, s5, s6, commentStatusDTO1, list1, z5, z6, z4, badgeTypeDTO0, z3, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtablePostCommentDTO)object0));
        }

        public final void serialize(J8.l l0, OtablePostCommentDTO otablePostCommentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otablePostCommentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtablePostCommentDTO.write$Self$app_prodRelease(otablePostCommentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List attachments;
    private final BadgeTypeDTO badgeType;
    private final String commentId;
    private final CommentTypeDTO commentType;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final boolean didIWrite;
    private final boolean isFirstComment;
    private final boolean isNew;
    private final String mentionedNickname;
    private final int recommendCount;
    private final String rootCommentId;
    private final CommentStatusDTO status;
    private final OffsetDateTime updatedAt;
    private final OtableCommentWriterDTO writer;

    static {
        OtablePostCommentDTO.Companion = new Companion(null);
        OtablePostCommentDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(17);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b0);
        net.daum.android.cafe.v5.data.model.b b1 = new net.daum.android.cafe.v5.data.model.b(18);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b1);
        net.daum.android.cafe.v5.data.model.b b2 = new net.daum.android.cafe.v5.data.model.b(19);
        l l2 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b2);
        net.daum.android.cafe.v5.data.model.b b3 = new net.daum.android.cafe.v5.data.model.b(20);
        OtablePostCommentDTO.$childSerializers = new l[]{null, null, null, null, l0, l1, l2, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, b3), null, null, null, null, null};
    }

    public OtablePostCommentDTO(int v, String s, String s1, OtableCommentWriterDTO otableCommentWriterDTO0, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeDTO commentTypeDTO0, String s2, String s3, CommentStatusDTO commentStatusDTO0, List list0, boolean z, boolean z1, boolean z2, BadgeTypeDTO badgeTypeDTO0, boolean z3, D0 d00) {
        if(0xBF7F != (v & 0xBF7F)) {
            t0.throwMissingFieldException(v, 0xBF7F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.commentId = s;
        this.content = s1;
        this.writer = otableCommentWriterDTO0;
        this.recommendCount = v1;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.commentType = commentTypeDTO0;
        this.mentionedNickname = (v & 0x80) == 0 ? null : s2;
        this.rootCommentId = s3;
        this.status = commentStatusDTO0;
        this.attachments = list0;
        this.isFirstComment = z;
        this.didIRecommend = z1;
        this.didIWrite = z2;
        this.badgeType = (v & 0x4000) == 0 ? null : badgeTypeDTO0;
        this.isNew = z3;
    }

    public OtablePostCommentDTO(String s, String s1, OtableCommentWriterDTO otableCommentWriterDTO0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeDTO commentTypeDTO0, String s2, String s3, CommentStatusDTO commentStatusDTO0, List list0, boolean z, boolean z1, boolean z2, BadgeTypeDTO badgeTypeDTO0, boolean z3) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(otableCommentWriterDTO0, "writer");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        A.checkNotNullParameter(commentTypeDTO0, "commentType");
        A.checkNotNullParameter(s3, "rootCommentId");
        A.checkNotNullParameter(commentStatusDTO0, "status");
        A.checkNotNullParameter(list0, "attachments");
        super();
        this.commentId = s;
        this.content = s1;
        this.writer = otableCommentWriterDTO0;
        this.recommendCount = v;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.commentType = commentTypeDTO0;
        this.mentionedNickname = s2;
        this.rootCommentId = s3;
        this.status = commentStatusDTO0;
        this.attachments = list0;
        this.isFirstComment = z;
        this.didIRecommend = z1;
        this.didIWrite = z2;
        this.badgeType = badgeTypeDTO0;
        this.isNew = z3;
    }

    public OtablePostCommentDTO(String s, String s1, OtableCommentWriterDTO otableCommentWriterDTO0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeDTO commentTypeDTO0, String s2, String s3, CommentStatusDTO commentStatusDTO0, List list0, boolean z, boolean z1, boolean z2, BadgeTypeDTO badgeTypeDTO0, boolean z3, int v1, s s4) {
        this(s, s1, otableCommentWriterDTO0, v, offsetDateTime0, offsetDateTime1, commentTypeDTO0, ((v1 & 0x80) == 0 ? s2 : null), s3, commentStatusDTO0, list0, z, z1, z2, ((v1 & 0x4000) == 0 ? badgeTypeDTO0 : null), z3);
    }

    private static final b _childSerializers$_anonymous_() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$1() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$2() {
        return CommentTypeDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$3() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OtableCommentAttachmentDTO..serializer.INSTANCE);
    }

    public final String component1() {
        return this.commentId;
    }

    public final CommentStatusDTO component10() {
        return this.status;
    }

    public final List component11() {
        return this.attachments;
    }

    public final boolean component12() {
        return this.isFirstComment;
    }

    public final boolean component13() {
        return this.didIRecommend;
    }

    public final boolean component14() {
        return this.didIWrite;
    }

    public final BadgeTypeDTO component15() {
        return this.badgeType;
    }

    public final boolean component16() {
        return this.isNew;
    }

    public final String component2() {
        return this.content;
    }

    public final OtableCommentWriterDTO component3() {
        return this.writer;
    }

    public final int component4() {
        return this.recommendCount;
    }

    public final OffsetDateTime component5() {
        return this.createdAt;
    }

    public final OffsetDateTime component6() {
        return this.updatedAt;
    }

    public final CommentTypeDTO component7() {
        return this.commentType;
    }

    public final String component8() {
        return this.mentionedNickname;
    }

    public final String component9() {
        return this.rootCommentId;
    }

    public final OtablePostCommentDTO copy(String s, String s1, OtableCommentWriterDTO otableCommentWriterDTO0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeDTO commentTypeDTO0, String s2, String s3, CommentStatusDTO commentStatusDTO0, List list0, boolean z, boolean z1, boolean z2, BadgeTypeDTO badgeTypeDTO0, boolean z3) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(otableCommentWriterDTO0, "writer");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        A.checkNotNullParameter(commentTypeDTO0, "commentType");
        A.checkNotNullParameter(s3, "rootCommentId");
        A.checkNotNullParameter(commentStatusDTO0, "status");
        A.checkNotNullParameter(list0, "attachments");
        return new OtablePostCommentDTO(s, s1, otableCommentWriterDTO0, v, offsetDateTime0, offsetDateTime1, commentTypeDTO0, s2, s3, commentStatusDTO0, list0, z, z1, z2, badgeTypeDTO0, z3);
    }

    public static OtablePostCommentDTO copy$default(OtablePostCommentDTO otablePostCommentDTO0, String s, String s1, OtableCommentWriterDTO otableCommentWriterDTO0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeDTO commentTypeDTO0, String s2, String s3, CommentStatusDTO commentStatusDTO0, List list0, boolean z, boolean z1, boolean z2, BadgeTypeDTO badgeTypeDTO0, boolean z3, int v1, Object object0) {
        String s4 = (v1 & 1) == 0 ? s : otablePostCommentDTO0.commentId;
        String s5 = (v1 & 2) == 0 ? s1 : otablePostCommentDTO0.content;
        OtableCommentWriterDTO otableCommentWriterDTO1 = (v1 & 4) == 0 ? otableCommentWriterDTO0 : otablePostCommentDTO0.writer;
        int v2 = (v1 & 8) == 0 ? v : otablePostCommentDTO0.recommendCount;
        OffsetDateTime offsetDateTime2 = (v1 & 16) == 0 ? offsetDateTime0 : otablePostCommentDTO0.createdAt;
        OffsetDateTime offsetDateTime3 = (v1 & 0x20) == 0 ? offsetDateTime1 : otablePostCommentDTO0.updatedAt;
        CommentTypeDTO commentTypeDTO1 = (v1 & 0x40) == 0 ? commentTypeDTO0 : otablePostCommentDTO0.commentType;
        String s6 = (v1 & 0x80) == 0 ? s2 : otablePostCommentDTO0.mentionedNickname;
        String s7 = (v1 & 0x100) == 0 ? s3 : otablePostCommentDTO0.rootCommentId;
        CommentStatusDTO commentStatusDTO1 = (v1 & 0x200) == 0 ? commentStatusDTO0 : otablePostCommentDTO0.status;
        List list1 = (v1 & 0x400) == 0 ? list0 : otablePostCommentDTO0.attachments;
        boolean z4 = (v1 & 0x800) == 0 ? z : otablePostCommentDTO0.isFirstComment;
        boolean z5 = (v1 & 0x1000) == 0 ? z1 : otablePostCommentDTO0.didIRecommend;
        boolean z6 = (v1 & 0x2000) == 0 ? z2 : otablePostCommentDTO0.didIWrite;
        BadgeTypeDTO badgeTypeDTO1 = (v1 & 0x4000) == 0 ? badgeTypeDTO0 : otablePostCommentDTO0.badgeType;
        return (v1 & 0x8000) == 0 ? otablePostCommentDTO0.copy(s4, s5, otableCommentWriterDTO1, v2, offsetDateTime2, offsetDateTime3, commentTypeDTO1, s6, s7, commentStatusDTO1, list1, z4, z5, z6, badgeTypeDTO1, z3) : otablePostCommentDTO0.copy(s4, s5, otableCommentWriterDTO1, v2, offsetDateTime2, offsetDateTime3, commentTypeDTO1, s6, s7, commentStatusDTO1, list1, z4, z5, z6, badgeTypeDTO1, otablePostCommentDTO0.isNew);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePostCommentDTO)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((OtablePostCommentDTO)object0).commentId)) {
            return false;
        }
        if(!A.areEqual(this.content, ((OtablePostCommentDTO)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.writer, ((OtablePostCommentDTO)object0).writer)) {
            return false;
        }
        if(this.recommendCount != ((OtablePostCommentDTO)object0).recommendCount) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((OtablePostCommentDTO)object0).createdAt)) {
            return false;
        }
        if(!A.areEqual(this.updatedAt, ((OtablePostCommentDTO)object0).updatedAt)) {
            return false;
        }
        if(this.commentType != ((OtablePostCommentDTO)object0).commentType) {
            return false;
        }
        if(!A.areEqual(this.mentionedNickname, ((OtablePostCommentDTO)object0).mentionedNickname)) {
            return false;
        }
        if(!A.areEqual(this.rootCommentId, ((OtablePostCommentDTO)object0).rootCommentId)) {
            return false;
        }
        if(this.status != ((OtablePostCommentDTO)object0).status) {
            return false;
        }
        if(!A.areEqual(this.attachments, ((OtablePostCommentDTO)object0).attachments)) {
            return false;
        }
        if(this.isFirstComment != ((OtablePostCommentDTO)object0).isFirstComment) {
            return false;
        }
        if(this.didIRecommend != ((OtablePostCommentDTO)object0).didIRecommend) {
            return false;
        }
        if(this.didIWrite != ((OtablePostCommentDTO)object0).didIWrite) {
            return false;
        }
        return this.badgeType == ((OtablePostCommentDTO)object0).badgeType ? this.isNew == ((OtablePostCommentDTO)object0).isNew : false;
    }

    public final List getAttachments() {
        return this.attachments;
    }

    public final BadgeTypeDTO getBadgeType() {
        return this.badgeType;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final CommentTypeDTO getCommentType() {
        return this.commentType;
    }

    public final String getContent() {
        return this.content;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final boolean getDidIWrite() {
        return this.didIWrite;
    }

    public final String getMentionedNickname() {
        return this.mentionedNickname;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final String getRootCommentId() {
        return this.rootCommentId;
    }

    public final CommentStatusDTO getStatus() {
        return this.status;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final OtableCommentWriterDTO getWriter() {
        return this.writer;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(j0.f(j0.f(j0.i(this.attachments, (this.status.hashCode() + j0.e(((this.commentType.hashCode() + z.c(this.updatedAt, z.c(this.createdAt, j0.c(this.recommendCount, (this.writer.hashCode() + j0.e(this.commentId.hashCode() * 0x1F, 0x1F, this.content)) * 0x1F, 0x1F), 0x1F), 0x1F)) * 0x1F + (this.mentionedNickname == null ? 0 : this.mentionedNickname.hashCode())) * 0x1F, 0x1F, this.rootCommentId)) * 0x1F, 0x1F), 0x1F, this.isFirstComment), 0x1F, this.didIRecommend), 0x1F, this.didIWrite);
        BadgeTypeDTO badgeTypeDTO0 = this.badgeType;
        if(badgeTypeDTO0 != null) {
            v = badgeTypeDTO0.hashCode();
        }
        return Boolean.hashCode(this.isNew) + (v1 + v) * 0x1F;
    }

    public final boolean isFirstComment() {
        return this.isFirstComment;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtablePostCommentModel toModel() {
        String s = this.commentId;
        String s1 = this.content;
        OtableCommentWriterModel otableCommentWriterModel0 = this.writer.toModel();
        int v = this.recommendCount;
        OffsetDateTime offsetDateTime0 = this.createdAt;
        OffsetDateTime offsetDateTime1 = this.updatedAt;
        net.daum.android.cafe.v5.domain.base.a a0 = this.commentType.toModel();
        String s2 = this.mentionedNickname;
        String s3 = this.rootCommentId;
        net.daum.android.cafe.v5.domain.base.a a1 = this.status.toModel();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.attachments, 10));
        for(Object object0: this.attachments) {
            arrayList0.add(((OtableCommentAttachmentDTO)object0).toModel());
        }
        boolean z = this.isFirstComment;
        boolean z1 = this.didIRecommend;
        boolean z2 = this.didIWrite;
        BadgeTypeDTO badgeTypeDTO0 = this.badgeType;
        if(badgeTypeDTO0 != null) {
            BadgeTypeModel badgeTypeModel0 = (BadgeTypeModel)badgeTypeDTO0.toModel();
            return badgeTypeModel0 == null ? new OtablePostCommentModel(s, s1, otableCommentWriterModel0, v, offsetDateTime0, offsetDateTime1, ((CommentTypeModel)a0), s2, s3, ((CommentStatusModel)a1), arrayList0, z, z1, z2, BadgeTypeModel.UNKNOWN, this.isNew, this.commentId) : new OtablePostCommentModel(s, s1, otableCommentWriterModel0, v, offsetDateTime0, offsetDateTime1, ((CommentTypeModel)a0), s2, s3, ((CommentStatusModel)a1), arrayList0, z, z1, z2, badgeTypeModel0, this.isNew, this.commentId);
        }
        return new OtablePostCommentModel(s, s1, otableCommentWriterModel0, v, offsetDateTime0, offsetDateTime1, ((CommentTypeModel)a0), s2, s3, ((CommentStatusModel)a1), arrayList0, z, z1, z2, BadgeTypeModel.UNKNOWN, this.isNew, this.commentId);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("OtablePostCommentDTO(commentId=", this.commentId, ", content=", this.content, ", writer=");
        stringBuilder0.append(this.writer);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", updatedAt=");
        stringBuilder0.append(this.updatedAt);
        stringBuilder0.append(", commentType=");
        stringBuilder0.append(this.commentType);
        stringBuilder0.append(", mentionedNickname=");
        stringBuilder0.append(this.mentionedNickname);
        stringBuilder0.append(", rootCommentId=");
        stringBuilder0.append(this.rootCommentId);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", attachments=");
        stringBuilder0.append(this.attachments);
        stringBuilder0.append(", isFirstComment=");
        stringBuilder0.append(this.isFirstComment);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", didIWrite=");
        stringBuilder0.append(this.didIWrite);
        stringBuilder0.append(", badgeType=");
        stringBuilder0.append(this.badgeType);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(OtablePostCommentDTO otablePostCommentDTO0, h h0, r r0) {
        l[] arr_l = OtablePostCommentDTO.$childSerializers;
        h0.encodeStringElement(r0, 0, otablePostCommentDTO0.commentId);
        h0.encodeStringElement(r0, 1, otablePostCommentDTO0.content);
        h0.encodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.OtableCommentWriterDTO..serializer.INSTANCE, otablePostCommentDTO0.writer);
        h0.encodeIntElement(r0, 3, otablePostCommentDTO0.recommendCount);
        h0.encodeSerializableElement(r0, 4, ((kotlinx.serialization.h)arr_l[4].getValue()), otablePostCommentDTO0.createdAt);
        h0.encodeSerializableElement(r0, 5, ((kotlinx.serialization.h)arr_l[5].getValue()), otablePostCommentDTO0.updatedAt);
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)arr_l[6].getValue()), otablePostCommentDTO0.commentType);
        if(h0.shouldEncodeElementDefault(r0, 7) || otablePostCommentDTO0.mentionedNickname != null) {
            h0.encodeNullableSerializableElement(r0, 7, I0.INSTANCE, otablePostCommentDTO0.mentionedNickname);
        }
        h0.encodeStringElement(r0, 8, otablePostCommentDTO0.rootCommentId);
        h0.encodeSerializableElement(r0, 9, CommentStatusDTO.Companion, otablePostCommentDTO0.status);
        h0.encodeSerializableElement(r0, 10, ((kotlinx.serialization.h)arr_l[10].getValue()), otablePostCommentDTO0.attachments);
        h0.encodeBooleanElement(r0, 11, otablePostCommentDTO0.isFirstComment);
        h0.encodeBooleanElement(r0, 12, otablePostCommentDTO0.didIRecommend);
        h0.encodeBooleanElement(r0, 13, otablePostCommentDTO0.didIWrite);
        if(h0.shouldEncodeElementDefault(r0, 14) || otablePostCommentDTO0.badgeType != null) {
            h0.encodeNullableSerializableElement(r0, 14, BadgeTypeDTO.Companion, otablePostCommentDTO0.badgeType);
        }
        h0.encodeBooleanElement(r0, 15, otablePostCommentDTO0.isNew);
    }
}

