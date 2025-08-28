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
import net.daum.android.cafe.v5.domain.model.CommentStatusModel;
import net.daum.android.cafe.v5.domain.model.CommentTypeModel;
import net.daum.android.cafe.v5.domain.model.CommentWithRepresentationAttachModel;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 U2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002TUB\u0083\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\u0004\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000F\u001A\u00020\u0004\u0012\u0006\u0010\u0010\u001A\u00020\u0006\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0014\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019\u00A2\u0006\u0004\b\u001A\u0010\u001BB\u00A9\u0001\b\u0010\u0012\u0006\u0010\u001C\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0010\u001A\u00020\u0006\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019\u0012\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E\u00A2\u0006\u0004\b\u001A\u0010\u001FJ\b\u00106\u001A\u00020\u0002H\u0016J\t\u00107\u001A\u00020\u0004H\u00C6\u0003J\t\u00108\u001A\u00020\u0006H\u00C6\u0003J\t\u00109\u001A\u00020\u0004H\u00C6\u0003J\t\u0010:\u001A\u00020\u0004H\u00C6\u0003J\t\u0010;\u001A\u00020\u0004H\u00C6\u0003J\t\u0010<\u001A\u00020\u000BH\u00C6\u0003J\t\u0010=\u001A\u00020\rH\u00C6\u0003J\u000B\u0010>\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003J\t\u0010?\u001A\u00020\u0004H\u00C6\u0003J\t\u0010@\u001A\u00020\u0006H\u00C6\u0003J\t\u0010A\u001A\u00020\u0012H\u00C6\u0003J\t\u0010B\u001A\u00020\u0014H\u00C6\u0003J\t\u0010C\u001A\u00020\u0014H\u00C6\u0003J\t\u0010D\u001A\u00020\u0017H\u00C6\u0003J\u000B\u0010E\u001A\u0004\u0018\u00010\u0019H\u00C6\u0003J\u00A3\u0001\u0010F\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\u00042\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\r2\n\b\u0002\u0010\u000E\u001A\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000F\u001A\u00020\u00042\b\b\u0002\u0010\u0010\u001A\u00020\u00062\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u00142\b\b\u0002\u0010\u0016\u001A\u00020\u00172\n\b\u0002\u0010\u0018\u001A\u0004\u0018\u00010\u0019H\u00C6\u0001J\u0013\u0010G\u001A\u00020\u00172\b\u0010H\u001A\u0004\u0018\u00010IH\u00D6\u0003J\t\u0010J\u001A\u00020\u000BH\u00D6\u0001J\t\u0010K\u001A\u00020\u0004H\u00D6\u0001J%\u0010L\u001A\u00020M2\u0006\u0010N\u001A\u00020\u00002\u0006\u0010O\u001A\u00020P2\u0006\u0010Q\u001A\u00020RH\u0001\u00A2\u0006\u0002\bSR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u0007\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010!R\u0011\u0010\b\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010!R\u0011\u0010\t\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010!R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010!R\u0011\u0010\u000F\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010!R\u0011\u0010\u0010\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010#R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0011\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00101R\u0011\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u00103R\u0013\u0010\u0018\u001A\u0004\u0018\u00010\u0019\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00105\u00A8\u0006V"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/CommentWithRepresentationAttachModel;", "commentId", "", "tableId", "", "postId", "content", "writerProfileId", "recommendCount", "", "commentType", "Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;", "replyTo", "rootCommentId", "parentCommentId", "status", "Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "isNew", "", "thumbnail", "Lnet/daum/android/cafe/v5/data/model/RepresentationThumbnailDTO;", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/CommentTypeDTO;Ljava/lang/String;Ljava/lang/String;JLnet/daum/android/cafe/v5/data/model/CommentStatusDTO;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/data/model/RepresentationThumbnailDTO;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/daum/android/cafe/v5/data/model/CommentTypeDTO;Ljava/lang/String;Ljava/lang/String;JLnet/daum/android/cafe/v5/data/model/CommentStatusDTO;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/data/model/RepresentationThumbnailDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCommentId", "()Ljava/lang/String;", "getTableId", "()J", "getPostId", "getContent", "getWriterProfileId", "getRecommendCount", "()I", "getCommentType", "()Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;", "getReplyTo", "getRootCommentId", "getParentCommentId", "getStatus", "()Lnet/daum/android/cafe/v5/data/model/CommentStatusDTO;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "()Z", "getThumbnail", "()Lnet/daum/android/cafe/v5/data/model/RepresentationThumbnailDTO;", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class CommentWithRepresentationAttachDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer commentWithRepresentationAttachDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = commentWithRepresentationAttachDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.CommentWithRepresentationAttachDTO", commentWithRepresentationAttachDTO$$serializer0, 15);
            pluginGeneratedSerialDescriptor0.addElement("commentId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("writerProfileId", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("commentType", false);
            pluginGeneratedSerialDescriptor0.addElement("replyTo", false);
            pluginGeneratedSerialDescriptor0.addElement("rootCommentId", false);
            pluginGeneratedSerialDescriptor0.addElement("parentCommentId", false);
            pluginGeneratedSerialDescriptor0.addElement("status", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("updatedAt", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            pluginGeneratedSerialDescriptor0.addElement("thumbnail", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = CommentWithRepresentationAttachDTO.$childSerializers;
            return new b[]{I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, arr_l[6].getValue(), I8.a.getNullable(I0.INSTANCE), I0.INSTANCE, d0.INSTANCE, CommentStatusDTO.Companion, arr_l[11].getValue(), arr_l[12].getValue(), i.INSTANCE, I8.a.getNullable(net.daum.android.cafe.v5.data.model.RepresentationThumbnailDTO..serializer.INSTANCE)};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final CommentWithRepresentationAttachDTO deserialize(j j0) {
            String s11;
            long v6;
            OffsetDateTime offsetDateTime3;
            OffsetDateTime offsetDateTime2;
            long v5;
            String s10;
            String s9;
            String s8;
            int v4;
            String s7;
            boolean z1;
            CommentStatusDTO commentStatusDTO1;
            String s6;
            CommentTypeDTO commentTypeDTO1;
            int v3;
            RepresentationThumbnailDTO representationThumbnailDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = CommentWithRepresentationAttachDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                long v = f0.decodeLongElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                String s3 = f0.decodeStringElement(r0, 4);
                int v1 = f0.decodeIntElement(r0, 5);
                CommentTypeDTO commentTypeDTO0 = (CommentTypeDTO)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
                String s4 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, null);
                String s5 = f0.decodeStringElement(r0, 8);
                long v2 = f0.decodeLongElement(r0, 9);
                CommentStatusDTO commentStatusDTO0 = (CommentStatusDTO)f0.decodeSerializableElement(r0, 10, CommentStatusDTO.Companion, null);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 11, ((kotlinx.serialization.a)arr_l[11].getValue()), null);
                OffsetDateTime offsetDateTime1 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 13);
                representationThumbnailDTO0 = (RepresentationThumbnailDTO)f0.decodeNullableSerializableElement(r0, 14, net.daum.android.cafe.v5.data.model.RepresentationThumbnailDTO..serializer.INSTANCE, null);
                v3 = 0x7FFF;
                commentTypeDTO1 = commentTypeDTO0;
                s6 = s1;
                commentStatusDTO1 = commentStatusDTO0;
                z1 = z;
                s7 = s4;
                v4 = v1;
                s8 = s2;
                s9 = s5;
                s10 = s3;
                v5 = v2;
                offsetDateTime2 = offsetDateTime1;
                offsetDateTime3 = offsetDateTime0;
                v6 = v;
                s11 = s;
            }
            else {
                int v7 = 0;
                String s12 = null;
                RepresentationThumbnailDTO representationThumbnailDTO1 = null;
                OffsetDateTime offsetDateTime4 = null;
                OffsetDateTime offsetDateTime5 = null;
                CommentStatusDTO commentStatusDTO2 = null;
                String s13 = null;
                String s14 = null;
                String s15 = null;
                String s16 = null;
                String s17 = null;
                long v8 = 0L;
                long v9 = 0L;
                int v10 = 0;
                CommentTypeDTO commentTypeDTO2 = null;
                boolean z2 = false;
                boolean z3 = true;
                while(z3) {
                    int v11 = f0.decodeElementIndex(r0);
                    switch(v11) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            s13 = f0.decodeStringElement(r0, 0);
                            v7 |= 1;
                            break;
                        }
                        case 1: {
                            v8 = f0.decodeLongElement(r0, 1);
                            v7 |= 2;
                            break;
                        }
                        case 2: {
                            s14 = f0.decodeStringElement(r0, 2);
                            v7 |= 4;
                            break;
                        }
                        case 3: {
                            s15 = f0.decodeStringElement(r0, 3);
                            v7 |= 8;
                            break;
                        }
                        case 4: {
                            s16 = f0.decodeStringElement(r0, 4);
                            v7 |= 16;
                            break;
                        }
                        case 5: {
                            v10 = f0.decodeIntElement(r0, 5);
                            v7 |= 0x20;
                            break;
                        }
                        case 6: {
                            commentTypeDTO2 = (CommentTypeDTO)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), commentTypeDTO2);
                            v7 |= 0x40;
                            break;
                        }
                        case 7: {
                            s12 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, s12);
                            v7 |= 0x80;
                            break;
                        }
                        case 8: {
                            s17 = f0.decodeStringElement(r0, 8);
                            v7 |= 0x100;
                            break;
                        }
                        case 9: {
                            v9 = f0.decodeLongElement(r0, 9);
                            v7 |= 0x200;
                            break;
                        }
                        case 10: {
                            commentStatusDTO2 = (CommentStatusDTO)f0.decodeSerializableElement(r0, 10, CommentStatusDTO.Companion, commentStatusDTO2);
                            v7 |= 0x400;
                            break;
                        }
                        case 11: {
                            offsetDateTime4 = (OffsetDateTime)f0.decodeSerializableElement(r0, 11, ((kotlinx.serialization.a)arr_l[11].getValue()), offsetDateTime4);
                            v7 |= 0x800;
                            break;
                        }
                        case 12: {
                            offsetDateTime5 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), offsetDateTime5);
                            v7 |= 0x1000;
                            break;
                        }
                        case 13: {
                            z2 = f0.decodeBooleanElement(r0, 13);
                            v7 |= 0x2000;
                            break;
                        }
                        case 14: {
                            representationThumbnailDTO1 = (RepresentationThumbnailDTO)f0.decodeNullableSerializableElement(r0, 14, net.daum.android.cafe.v5.data.model.RepresentationThumbnailDTO..serializer.INSTANCE, representationThumbnailDTO1);
                            v7 |= 0x4000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v11);
                        }
                    }
                }
                v3 = v7;
                s7 = s12;
                representationThumbnailDTO0 = representationThumbnailDTO1;
                offsetDateTime3 = offsetDateTime4;
                offsetDateTime2 = offsetDateTime5;
                commentStatusDTO1 = commentStatusDTO2;
                commentTypeDTO1 = commentTypeDTO2;
                z1 = z2;
                v4 = v10;
                v5 = v9;
                s11 = s13;
                s6 = s14;
                s8 = s15;
                s10 = s16;
                s9 = s17;
                v6 = v8;
            }
            f0.endStructure(r0);
            return new CommentWithRepresentationAttachDTO(v3, s11, v6, s6, s8, s10, v4, commentTypeDTO1, s7, s9, v5, commentStatusDTO1, offsetDateTime3, offsetDateTime2, z1, representationThumbnailDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((CommentWithRepresentationAttachDTO)object0));
        }

        public final void serialize(J8.l l0, CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(commentWithRepresentationAttachDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            CommentWithRepresentationAttachDTO.write$Self$app_prodRelease(commentWithRepresentationAttachDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String commentId;
    private final CommentTypeDTO commentType;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean isNew;
    private final long parentCommentId;
    private final String postId;
    private final int recommendCount;
    private final String replyTo;
    private final String rootCommentId;
    private final CommentStatusDTO status;
    private final long tableId;
    private final RepresentationThumbnailDTO thumbnail;
    private final OffsetDateTime updatedAt;
    private final String writerProfileId;

    static {
        CommentWithRepresentationAttachDTO.Companion = new Companion(null);
        CommentWithRepresentationAttachDTO.$stable = 8;
        net.daum.android.cafe.external.editor.g g0 = new net.daum.android.cafe.external.editor.g(13);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, g0);
        net.daum.android.cafe.external.editor.g g1 = new net.daum.android.cafe.external.editor.g(14);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, g1);
        net.daum.android.cafe.external.editor.g g2 = new net.daum.android.cafe.external.editor.g(15);
        CommentWithRepresentationAttachDTO.$childSerializers = new l[]{null, null, null, null, null, null, l0, null, null, null, null, l1, n.lazy(LazyThreadSafetyMode.PUBLICATION, g2), null, null};
    }

    public CommentWithRepresentationAttachDTO(int v, String s, long v1, String s1, String s2, String s3, int v2, CommentTypeDTO commentTypeDTO0, String s4, String s5, long v3, CommentStatusDTO commentStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, RepresentationThumbnailDTO representationThumbnailDTO0, D0 d00) {
        if(0x7FFF != (v & 0x7FFF)) {
            t0.throwMissingFieldException(v, 0x7FFF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.commentId = s;
        this.tableId = v1;
        this.postId = s1;
        this.content = s2;
        this.writerProfileId = s3;
        this.recommendCount = v2;
        this.commentType = commentTypeDTO0;
        this.replyTo = s4;
        this.rootCommentId = s5;
        this.parentCommentId = v3;
        this.status = commentStatusDTO0;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.isNew = z;
        this.thumbnail = representationThumbnailDTO0;
    }

    public CommentWithRepresentationAttachDTO(String s, long v, String s1, String s2, String s3, int v1, CommentTypeDTO commentTypeDTO0, String s4, String s5, long v2, CommentStatusDTO commentStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, RepresentationThumbnailDTO representationThumbnailDTO0) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(s3, "writerProfileId");
        A.checkNotNullParameter(commentTypeDTO0, "commentType");
        A.checkNotNullParameter(s5, "rootCommentId");
        A.checkNotNullParameter(commentStatusDTO0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        super();
        this.commentId = s;
        this.tableId = v;
        this.postId = s1;
        this.content = s2;
        this.writerProfileId = s3;
        this.recommendCount = v1;
        this.commentType = commentTypeDTO0;
        this.replyTo = s4;
        this.rootCommentId = s5;
        this.parentCommentId = v2;
        this.status = commentStatusDTO0;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.isNew = z;
        this.thumbnail = representationThumbnailDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return CommentTypeDTO.Companion.serializer();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$1() {
        return new o();
    }

    public static b a() {
        return CommentWithRepresentationAttachDTO._childSerializers$_anonymous_$0();
    }

    public static b b() {
        return CommentWithRepresentationAttachDTO._childSerializers$_anonymous_$1();
    }

    public static b c() {
        return CommentWithRepresentationAttachDTO._childSerializers$_anonymous_();
    }

    public final String component1() {
        return this.commentId;
    }

    public final long component10() {
        return this.parentCommentId;
    }

    public final CommentStatusDTO component11() {
        return this.status;
    }

    public final OffsetDateTime component12() {
        return this.createdAt;
    }

    public final OffsetDateTime component13() {
        return this.updatedAt;
    }

    public final boolean component14() {
        return this.isNew;
    }

    public final RepresentationThumbnailDTO component15() {
        return this.thumbnail;
    }

    public final long component2() {
        return this.tableId;
    }

    public final String component3() {
        return this.postId;
    }

    public final String component4() {
        return this.content;
    }

    public final String component5() {
        return this.writerProfileId;
    }

    public final int component6() {
        return this.recommendCount;
    }

    public final CommentTypeDTO component7() {
        return this.commentType;
    }

    public final String component8() {
        return this.replyTo;
    }

    public final String component9() {
        return this.rootCommentId;
    }

    public final CommentWithRepresentationAttachDTO copy(String s, long v, String s1, String s2, String s3, int v1, CommentTypeDTO commentTypeDTO0, String s4, String s5, long v2, CommentStatusDTO commentStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, RepresentationThumbnailDTO representationThumbnailDTO0) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "content");
        A.checkNotNullParameter(s3, "writerProfileId");
        A.checkNotNullParameter(commentTypeDTO0, "commentType");
        A.checkNotNullParameter(s5, "rootCommentId");
        A.checkNotNullParameter(commentStatusDTO0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(offsetDateTime1, "updatedAt");
        return new CommentWithRepresentationAttachDTO(s, v, s1, s2, s3, v1, commentTypeDTO0, s4, s5, v2, commentStatusDTO0, offsetDateTime0, offsetDateTime1, z, representationThumbnailDTO0);
    }

    public static CommentWithRepresentationAttachDTO copy$default(CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO0, String s, long v, String s1, String s2, String s3, int v1, CommentTypeDTO commentTypeDTO0, String s4, String s5, long v2, CommentStatusDTO commentStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, boolean z, RepresentationThumbnailDTO representationThumbnailDTO0, int v3, Object object0) {
        String s6 = (v3 & 1) == 0 ? s : commentWithRepresentationAttachDTO0.commentId;
        long v4 = (v3 & 2) == 0 ? v : commentWithRepresentationAttachDTO0.tableId;
        String s7 = (v3 & 4) == 0 ? s1 : commentWithRepresentationAttachDTO0.postId;
        String s8 = (v3 & 8) == 0 ? s2 : commentWithRepresentationAttachDTO0.content;
        String s9 = (v3 & 16) == 0 ? s3 : commentWithRepresentationAttachDTO0.writerProfileId;
        int v5 = (v3 & 0x20) == 0 ? v1 : commentWithRepresentationAttachDTO0.recommendCount;
        CommentTypeDTO commentTypeDTO1 = (v3 & 0x40) == 0 ? commentTypeDTO0 : commentWithRepresentationAttachDTO0.commentType;
        String s10 = (v3 & 0x80) == 0 ? s4 : commentWithRepresentationAttachDTO0.replyTo;
        String s11 = (v3 & 0x100) == 0 ? s5 : commentWithRepresentationAttachDTO0.rootCommentId;
        long v6 = (v3 & 0x200) == 0 ? v2 : commentWithRepresentationAttachDTO0.parentCommentId;
        CommentStatusDTO commentStatusDTO1 = (v3 & 0x400) == 0 ? commentStatusDTO0 : commentWithRepresentationAttachDTO0.status;
        OffsetDateTime offsetDateTime2 = (v3 & 0x800) == 0 ? offsetDateTime0 : commentWithRepresentationAttachDTO0.createdAt;
        OffsetDateTime offsetDateTime3 = (v3 & 0x1000) == 0 ? offsetDateTime1 : commentWithRepresentationAttachDTO0.updatedAt;
        boolean z1 = (v3 & 0x2000) == 0 ? z : commentWithRepresentationAttachDTO0.isNew;
        return (v3 & 0x4000) == 0 ? commentWithRepresentationAttachDTO0.copy(s6, v4, s7, s8, s9, v5, commentTypeDTO1, s10, s11, v6, commentStatusDTO1, offsetDateTime2, offsetDateTime3, z1, representationThumbnailDTO0) : commentWithRepresentationAttachDTO0.copy(s6, v4, s7, s8, s9, v5, commentTypeDTO1, s10, s11, v6, commentStatusDTO1, offsetDateTime2, offsetDateTime3, z1, commentWithRepresentationAttachDTO0.thumbnail);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CommentWithRepresentationAttachDTO)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((CommentWithRepresentationAttachDTO)object0).commentId)) {
            return false;
        }
        if(this.tableId != ((CommentWithRepresentationAttachDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((CommentWithRepresentationAttachDTO)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.content, ((CommentWithRepresentationAttachDTO)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((CommentWithRepresentationAttachDTO)object0).writerProfileId)) {
            return false;
        }
        if(this.recommendCount != ((CommentWithRepresentationAttachDTO)object0).recommendCount) {
            return false;
        }
        if(this.commentType != ((CommentWithRepresentationAttachDTO)object0).commentType) {
            return false;
        }
        if(!A.areEqual(this.replyTo, ((CommentWithRepresentationAttachDTO)object0).replyTo)) {
            return false;
        }
        if(!A.areEqual(this.rootCommentId, ((CommentWithRepresentationAttachDTO)object0).rootCommentId)) {
            return false;
        }
        if(this.parentCommentId != ((CommentWithRepresentationAttachDTO)object0).parentCommentId) {
            return false;
        }
        if(this.status != ((CommentWithRepresentationAttachDTO)object0).status) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((CommentWithRepresentationAttachDTO)object0).createdAt)) {
            return false;
        }
        if(!A.areEqual(this.updatedAt, ((CommentWithRepresentationAttachDTO)object0).updatedAt)) {
            return false;
        }
        return this.isNew == ((CommentWithRepresentationAttachDTO)object0).isNew ? A.areEqual(this.thumbnail, ((CommentWithRepresentationAttachDTO)object0).thumbnail) : false;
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

    public final long getParentCommentId() {
        return this.parentCommentId;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final String getReplyTo() {
        return this.replyTo;
    }

    public final String getRootCommentId() {
        return this.rootCommentId;
    }

    public final CommentStatusDTO getStatus() {
        return this.status;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final RepresentationThumbnailDTO getThumbnail() {
        return this.thumbnail;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(z.c(this.updatedAt, z.c(this.createdAt, (this.status.hashCode() + androidx.compose.ui.contentcapture.a.c(j0.e(((this.commentType.hashCode() + j0.c(this.recommendCount, j0.e(j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(this.commentId.hashCode() * 0x1F, 0x1F, this.tableId), 0x1F, this.postId), 0x1F, this.content), 0x1F, this.writerProfileId), 0x1F)) * 0x1F + (this.replyTo == null ? 0 : this.replyTo.hashCode())) * 0x1F, 0x1F, this.rootCommentId), 0x1F, this.parentCommentId)) * 0x1F, 0x1F), 0x1F), 0x1F, this.isNew);
        RepresentationThumbnailDTO representationThumbnailDTO0 = this.thumbnail;
        if(representationThumbnailDTO0 != null) {
            v = representationThumbnailDTO0.hashCode();
        }
        return v1 + v;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public CommentWithRepresentationAttachModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.commentType.toModel();
        net.daum.android.cafe.v5.domain.base.a a1 = this.status.toModel();
        return this.thumbnail == null ? new CommentWithRepresentationAttachModel(this.commentId, this.tableId, this.postId, this.content, this.writerProfileId, this.recommendCount, ((CommentTypeModel)a0), this.replyTo, this.rootCommentId, this.parentCommentId, ((CommentStatusModel)a1), this.createdAt, this.updatedAt, this.isNew, null) : new CommentWithRepresentationAttachModel(this.commentId, this.tableId, this.postId, this.content, this.writerProfileId, this.recommendCount, ((CommentTypeModel)a0), this.replyTo, this.rootCommentId, this.parentCommentId, ((CommentStatusModel)a1), this.createdAt, this.updatedAt, this.isNew, this.thumbnail.toModel());
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("CommentWithRepresentationAttachDTO(commentId=");
        stringBuilder0.append(this.commentId);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.tableId);
        z.z(stringBuilder0, ", postId=", this.postId, ", content=", this.content);
        stringBuilder0.append(", writerProfileId=");
        stringBuilder0.append(this.writerProfileId);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", commentType=");
        stringBuilder0.append(this.commentType);
        stringBuilder0.append(", replyTo=");
        stringBuilder0.append(this.replyTo);
        stringBuilder0.append(", rootCommentId=");
        stringBuilder0.append(this.rootCommentId);
        stringBuilder0.append(", parentCommentId=");
        stringBuilder0.append(this.parentCommentId);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", updatedAt=");
        stringBuilder0.append(this.updatedAt);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", thumbnail=");
        stringBuilder0.append(this.thumbnail);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, commentWithRepresentationAttachDTO0.commentId);
        h0.encodeLongElement(r0, 1, commentWithRepresentationAttachDTO0.tableId);
        h0.encodeStringElement(r0, 2, commentWithRepresentationAttachDTO0.postId);
        h0.encodeStringElement(r0, 3, commentWithRepresentationAttachDTO0.content);
        h0.encodeStringElement(r0, 4, commentWithRepresentationAttachDTO0.writerProfileId);
        h0.encodeIntElement(r0, 5, commentWithRepresentationAttachDTO0.recommendCount);
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)CommentWithRepresentationAttachDTO.$childSerializers[6].getValue()), commentWithRepresentationAttachDTO0.commentType);
        h0.encodeNullableSerializableElement(r0, 7, I0.INSTANCE, commentWithRepresentationAttachDTO0.replyTo);
        h0.encodeStringElement(r0, 8, commentWithRepresentationAttachDTO0.rootCommentId);
        h0.encodeLongElement(r0, 9, commentWithRepresentationAttachDTO0.parentCommentId);
        h0.encodeSerializableElement(r0, 10, CommentStatusDTO.Companion, commentWithRepresentationAttachDTO0.status);
        h0.encodeSerializableElement(r0, 11, ((kotlinx.serialization.h)CommentWithRepresentationAttachDTO.$childSerializers[11].getValue()), commentWithRepresentationAttachDTO0.createdAt);
        h0.encodeSerializableElement(r0, 12, ((kotlinx.serialization.h)CommentWithRepresentationAttachDTO.$childSerializers[12].getValue()), commentWithRepresentationAttachDTO0.updatedAt);
        h0.encodeBooleanElement(r0, 13, commentWithRepresentationAttachDTO0.isNew);
        h0.encodeNullableSerializableElement(r0, 14, net.daum.android.cafe.v5.data.model.RepresentationThumbnailDTO..serializer.INSTANCE, commentWithRepresentationAttachDTO0.thumbnail);
    }
}

