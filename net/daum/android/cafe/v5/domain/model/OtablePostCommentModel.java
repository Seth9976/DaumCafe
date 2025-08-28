package net.daum.android.cafe.v5.domain.model;

import J8.h;
import J8.j;
import Tb.o;
import java.time.OffsetDateTime;
import java.util.List;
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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001A\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 D2\u00020\u0001:\u0002CDB\u0097\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000F\u001A\u00020\u0003\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0016\u0012\u0006\u0010\u0018\u001A\u00020\u0016\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u0016\u0012\u0006\u0010\u001C\u001A\u00020\u0003\u00A2\u0006\u0004\b\u001D\u0010\u001EB\u00C1\u0001\b\u0010\u0012\u0006\u0010\u001F\u001A\u00020\b\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0011\u0012\u000E\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0016\u0012\u0006\u0010\u0018\u001A\u00020\u0016\u0012\b\u0010\u0019\u001A\u0004\u0018\u00010\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u0016\u0012\b\u0010\u001C\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001A\u0004\u0018\u00010!\u00A2\u0006\u0004\b\u001D\u0010\"J%\u0010;\u001A\u00020<2\u0006\u0010=\u001A\u00020\u00002\u0006\u0010>\u001A\u00020?2\u0006\u0010@\u001A\u00020AH\u0001\u00A2\u0006\u0002\bBR\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010$R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u000B\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010+R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010.R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010$R\u0011\u0010\u000F\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010$R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u00102R\u0017\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00140\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00104R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u00105R\u0011\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u00105R\u0011\u0010\u0018\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u00105R\u0011\u0010\u0019\u001A\u00020\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u00109R\u0011\u0010\u001B\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u00105R\u0011\u0010\u001C\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u0010$\u00A8\u0006E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "commentId", "", "content", "writer", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "recommendCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "commentType", "Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;", "mentionedNickname", "rootCommentId", "status", "Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "attachments", "", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel;", "isFirstComment", "", "didIRecommend", "didIWrite", "badgeType", "Lnet/daum/android/cafe/v5/domain/model/BadgeTypeModel;", "isNew", "commentIdString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;Ljava/util/List;ZZZLnet/daum/android/cafe/v5/domain/model/BadgeTypeModel;ZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;Ljava/util/List;ZZZLnet/daum/android/cafe/v5/domain/model/BadgeTypeModel;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCommentId", "()Ljava/lang/String;", "getContent", "getWriter", "()Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "getRecommendCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "getCommentType", "()Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;", "getMentionedNickname", "getRootCommentId", "getStatus", "()Lnet/daum/android/cafe/v5/domain/model/CommentStatusModel;", "getAttachments", "()Ljava/util/List;", "()Z", "getDidIRecommend", "getDidIWrite", "getBadgeType", "()Lnet/daum/android/cafe/v5/domain/model/BadgeTypeModel;", "getCommentIdString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtablePostCommentModel implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/domain/model/OtablePostCommentModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otablePostCommentModel$$serializer0 = new .serializer();
            .serializer.INSTANCE = otablePostCommentModel$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.model.OtablePostCommentModel", otablePostCommentModel$$serializer0, 17);
            pluginGeneratedSerialDescriptor0.addElement("commentId", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("writer", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("updatedAt", false);
            pluginGeneratedSerialDescriptor0.addElement("commentType", false);
            pluginGeneratedSerialDescriptor0.addElement("mentionedNickname", false);
            pluginGeneratedSerialDescriptor0.addElement("rootCommentId", false);
            pluginGeneratedSerialDescriptor0.addElement("status", false);
            pluginGeneratedSerialDescriptor0.addElement("attachments", false);
            pluginGeneratedSerialDescriptor0.addElement("isFirstComment", false);
            pluginGeneratedSerialDescriptor0.addElement("didIRecommend", false);
            pluginGeneratedSerialDescriptor0.addElement("didIWrite", false);
            pluginGeneratedSerialDescriptor0.addElement("badgeType", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            pluginGeneratedSerialDescriptor0.addElement("commentIdString", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtablePostCommentModel.$childSerializers;
            return new b[]{I0.INSTANCE, I0.INSTANCE, net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel..serializer.INSTANCE, S.INSTANCE, arr_l[4].getValue(), arr_l[5].getValue(), arr_l[6].getValue(), I8.a.getNullable(I0.INSTANCE), I0.INSTANCE, arr_l[9].getValue(), arr_l[10].getValue(), i.INSTANCE, i.INSTANCE, i.INSTANCE, arr_l[14].getValue(), i.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtablePostCommentModel deserialize(j j0) {
            String s8;
            boolean z6;
            OtableCommentWriterModel otableCommentWriterModel1;
            int v2;
            boolean z5;
            List list1;
            CommentStatusModel commentStatusModel1;
            OffsetDateTime offsetDateTime3;
            String s7;
            CommentTypeModel commentTypeModel1;
            int v1;
            String s6;
            boolean z4;
            String s5;
            String s4;
            OffsetDateTime offsetDateTime2;
            boolean z3;
            BadgeTypeModel badgeTypeModel0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtablePostCommentModel.$childSerializers;
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                OtableCommentWriterModel otableCommentWriterModel0 = (OtableCommentWriterModel)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel..serializer.INSTANCE, null);
                int v = f0.decodeIntElement(r0, 3);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), null);
                OffsetDateTime offsetDateTime1 = (OffsetDateTime)f0.decodeSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), null);
                CommentTypeModel commentTypeModel0 = (CommentTypeModel)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
                String s2 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, null);
                String s3 = f0.decodeStringElement(r0, 8);
                CommentStatusModel commentStatusModel0 = (CommentStatusModel)f0.decodeSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), null);
                List list0 = (List)f0.decodeSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 11);
                boolean z1 = f0.decodeBooleanElement(r0, 12);
                boolean z2 = f0.decodeBooleanElement(r0, 13);
                badgeTypeModel0 = (BadgeTypeModel)f0.decodeSerializableElement(r0, 14, ((kotlinx.serialization.a)arr_l[14].getValue()), null);
                z3 = f0.decodeBooleanElement(r0, 15);
                offsetDateTime2 = offsetDateTime1;
                s4 = s1;
                s5 = f0.decodeStringElement(r0, 16);
                z4 = z1;
                s6 = s2;
                v1 = v;
                commentTypeModel1 = commentTypeModel0;
                s7 = s3;
                offsetDateTime3 = offsetDateTime0;
                commentStatusModel1 = commentStatusModel0;
                list1 = list0;
                z5 = z;
                v2 = 0x1FFFF;
                otableCommentWriterModel1 = otableCommentWriterModel0;
                z6 = z2;
                s8 = s;
            }
            else {
                CommentStatusModel commentStatusModel2 = null;
                OffsetDateTime offsetDateTime4 = null;
                BadgeTypeModel badgeTypeModel1 = null;
                CommentTypeModel commentTypeModel2 = null;
                List list2 = null;
                OffsetDateTime offsetDateTime5 = null;
                String s9 = null;
                String s10 = null;
                String s11 = null;
                String s12 = null;
                String s13 = null;
                int v3 = 0;
                boolean z7 = false;
                boolean z8 = false;
                int v4 = 0;
                boolean z9 = false;
                boolean z10 = false;
                OtableCommentWriterModel otableCommentWriterModel2 = null;
                boolean z11 = true;
                while(z11) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z11 = false;
                            break;
                        }
                        case 0: {
                            s10 = f0.decodeStringElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s11 = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            otableCommentWriterModel2 = (OtableCommentWriterModel)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel..serializer.INSTANCE, otableCommentWriterModel2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            v4 = f0.decodeIntElement(r0, 3);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            offsetDateTime4 = (OffsetDateTime)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), offsetDateTime4);
                            v3 |= 16;
                            break;
                        }
                        case 5: {
                            offsetDateTime5 = (OffsetDateTime)f0.decodeSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), offsetDateTime5);
                            v3 |= 0x20;
                            break;
                        }
                        case 6: {
                            commentTypeModel2 = (CommentTypeModel)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), commentTypeModel2);
                            v3 |= 0x40;
                            break;
                        }
                        case 7: {
                            s9 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, s9);
                            v3 |= 0x80;
                            break;
                        }
                        case 8: {
                            s12 = f0.decodeStringElement(r0, 8);
                            v3 |= 0x100;
                            break;
                        }
                        case 9: {
                            commentStatusModel2 = (CommentStatusModel)f0.decodeSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), commentStatusModel2);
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
                            z8 = f0.decodeBooleanElement(r0, 12);
                            v3 |= 0x1000;
                            break;
                        }
                        case 13: {
                            z10 = f0.decodeBooleanElement(r0, 13);
                            v3 |= 0x2000;
                            break;
                        }
                        case 14: {
                            badgeTypeModel1 = (BadgeTypeModel)f0.decodeSerializableElement(r0, 14, ((kotlinx.serialization.a)arr_l[14].getValue()), badgeTypeModel1);
                            v3 |= 0x4000;
                            break;
                        }
                        case 15: {
                            z7 = f0.decodeBooleanElement(r0, 15);
                            v3 |= 0x8000;
                            break;
                        }
                        case 16: {
                            s13 = f0.decodeStringElement(r0, 16);
                            v3 |= 0x10000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                commentStatusModel1 = commentStatusModel2;
                offsetDateTime3 = offsetDateTime4;
                z6 = z10;
                otableCommentWriterModel1 = otableCommentWriterModel2;
                badgeTypeModel0 = badgeTypeModel1;
                commentTypeModel1 = commentTypeModel2;
                list1 = list2;
                v2 = v3;
                offsetDateTime2 = offsetDateTime5;
                s6 = s9;
                z3 = z7;
                s8 = s10;
                s4 = s11;
                s7 = s12;
                z4 = z8;
                s5 = s13;
                v1 = v4;
                z5 = z9;
            }
            f0.endStructure(r0);
            return new OtablePostCommentModel(v2, s8, s4, otableCommentWriterModel1, v1, offsetDateTime3, offsetDateTime2, commentTypeModel1, s6, s7, commentStatusModel1, list1, z5, z4, z6, badgeTypeModel0, z3, s5, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtablePostCommentModel)object0));
        }

        public final void serialize(J8.l l0, OtablePostCommentModel otablePostCommentModel0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otablePostCommentModel0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtablePostCommentModel.write$Self$app_prodRelease(otablePostCommentModel0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final BadgeTypeModel badgeType;
    private final String commentId;
    private final String commentIdString;
    private final CommentTypeModel commentType;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final boolean didIWrite;
    private final boolean isFirstComment;
    private final boolean isNew;
    private final String mentionedNickname;
    private final int recommendCount;
    private final String rootCommentId;
    private final CommentStatusModel status;
    private final OffsetDateTime updatedAt;
    private final OtableCommentWriterModel writer;

    static {
        OtablePostCommentModel.Companion = new Companion(null);
        OtablePostCommentModel.$stable = 8;
        net.daum.android.cafe.v5.data.model.request.a a0 = new net.daum.android.cafe.v5.data.model.request.a(19);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.request.a a1 = new net.daum.android.cafe.v5.data.model.request.a(20);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a1);
        net.daum.android.cafe.v5.data.model.request.a a2 = new net.daum.android.cafe.v5.data.model.request.a(21);
        l l2 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a2);
        net.daum.android.cafe.v5.data.model.request.a a3 = new net.daum.android.cafe.v5.data.model.request.a(22);
        l l3 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a3);
        net.daum.android.cafe.v5.data.model.request.a a4 = new net.daum.android.cafe.v5.data.model.request.a(23);
        l l4 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a4);
        net.daum.android.cafe.v5.data.model.request.a a5 = new net.daum.android.cafe.v5.data.model.request.a(24);
        OtablePostCommentModel.$childSerializers = new l[]{null, null, null, null, l0, l1, l2, null, null, l3, l4, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a5), null, null};
    }

    public OtablePostCommentModel(int v, String s, String s1, OtableCommentWriterModel otableCommentWriterModel0, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeModel commentTypeModel0, String s2, String s3, CommentStatusModel commentStatusModel0, List list0, boolean z, boolean z1, boolean z2, BadgeTypeModel badgeTypeModel0, boolean z3, String s4, D0 d00) {
        if(0x1FFFF != (v & 0x1FFFF)) {
            t0.throwMissingFieldException(v, 0x1FFFF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.commentId = s;
        this.content = s1;
        this.writer = otableCommentWriterModel0;
        this.recommendCount = v1;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.commentType = commentTypeModel0;
        this.mentionedNickname = s2;
        this.rootCommentId = s3;
        this.status = commentStatusModel0;
        this.attachments = list0;
        this.isFirstComment = z;
        this.didIRecommend = z1;
        this.didIWrite = z2;
        this.badgeType = badgeTypeModel0;
        this.isNew = z3;
        this.commentIdString = s4;
    }

    public OtablePostCommentModel(String s, String s1, OtableCommentWriterModel otableCommentWriterModel0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeModel commentTypeModel0, String s2, String s3, CommentStatusModel commentStatusModel0, List list0, boolean z, boolean z1, boolean z2, BadgeTypeModel badgeTypeModel0, boolean z3, String s4) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(otableCommentWriterModel0, "writer");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        A.checkNotNullParameter(commentTypeModel0, "commentType");
        A.checkNotNullParameter(s3, "rootCommentId");
        A.checkNotNullParameter(commentStatusModel0, "status");
        A.checkNotNullParameter(list0, "attachments");
        A.checkNotNullParameter(badgeTypeModel0, "badgeType");
        A.checkNotNullParameter(s4, "commentIdString");
        super();
        this.commentId = s;
        this.content = s1;
        this.writer = otableCommentWriterModel0;
        this.recommendCount = v;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.commentType = commentTypeModel0;
        this.mentionedNickname = s2;
        this.rootCommentId = s3;
        this.status = commentStatusModel0;
        this.attachments = list0;
        this.isFirstComment = z;
        this.didIRecommend = z1;
        this.didIWrite = z2;
        this.badgeType = badgeTypeModel0;
        this.isNew = z3;
        this.commentIdString = s4;
    }

    private static final b _childSerializers$_anonymous_() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$1() {
        return CommentTypeModel.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$2() {
        return C.createSimpleEnumSerializer("net.daum.android.cafe.v5.domain.model.CommentStatusModel", CommentStatusModel.values());
    }

    private static final b _childSerializers$_anonymous_$3() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentModel..serializer.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$4() {
        return BadgeTypeModel.Companion.serializer();
    }

    public static b a() {
        return OtablePostCommentModel._childSerializers$_anonymous_$0();
    }

    public static b b() {
        return OtablePostCommentModel._childSerializers$_anonymous_();
    }

    public static b c() {
        return OtablePostCommentModel._childSerializers$_anonymous_$2();
    }

    public static b d() {
        return OtablePostCommentModel._childSerializers$_anonymous_$1();
    }

    public static b e() {
        return OtablePostCommentModel._childSerializers$_anonymous_$3();
    }

    public static b f() {
        return OtablePostCommentModel._childSerializers$_anonymous_$4();
    }

    public final List getAttachments() {
        return this.attachments;
    }

    public final BadgeTypeModel getBadgeType() {
        return this.badgeType;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getCommentIdString() {
        return this.commentIdString;
    }

    public final CommentTypeModel getCommentType() {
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

    public final CommentStatusModel getStatus() {
        return this.status;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final OtableCommentWriterModel getWriter() {
        return this.writer;
    }

    public final boolean isFirstComment() {
        return this.isFirstComment;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public static final void write$Self$app_prodRelease(OtablePostCommentModel otablePostCommentModel0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, otablePostCommentModel0.commentId);
        h0.encodeStringElement(r0, 1, otablePostCommentModel0.content);
        h0.encodeSerializableElement(r0, 2, net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel..serializer.INSTANCE, otablePostCommentModel0.writer);
        h0.encodeIntElement(r0, 3, otablePostCommentModel0.recommendCount);
        h0.encodeSerializableElement(r0, 4, ((kotlinx.serialization.h)OtablePostCommentModel.$childSerializers[4].getValue()), otablePostCommentModel0.createdAt);
        h0.encodeSerializableElement(r0, 5, ((kotlinx.serialization.h)OtablePostCommentModel.$childSerializers[5].getValue()), otablePostCommentModel0.updatedAt);
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)OtablePostCommentModel.$childSerializers[6].getValue()), otablePostCommentModel0.commentType);
        h0.encodeNullableSerializableElement(r0, 7, I0.INSTANCE, otablePostCommentModel0.mentionedNickname);
        h0.encodeStringElement(r0, 8, otablePostCommentModel0.rootCommentId);
        h0.encodeSerializableElement(r0, 9, ((kotlinx.serialization.h)OtablePostCommentModel.$childSerializers[9].getValue()), otablePostCommentModel0.status);
        h0.encodeSerializableElement(r0, 10, ((kotlinx.serialization.h)OtablePostCommentModel.$childSerializers[10].getValue()), otablePostCommentModel0.attachments);
        h0.encodeBooleanElement(r0, 11, otablePostCommentModel0.isFirstComment);
        h0.encodeBooleanElement(r0, 12, otablePostCommentModel0.didIRecommend);
        h0.encodeBooleanElement(r0, 13, otablePostCommentModel0.didIWrite);
        h0.encodeSerializableElement(r0, 14, ((kotlinx.serialization.h)OtablePostCommentModel.$childSerializers[14].getValue()), otablePostCommentModel0.badgeType);
        h0.encodeBooleanElement(r0, 15, otablePostCommentModel0.isNew);
        h0.encodeStringElement(r0, 16, otablePostCommentModel0.commentIdString);
    }
}

