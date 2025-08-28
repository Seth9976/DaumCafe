package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.o;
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
import net.daum.android.cafe.v5.domain.model.CommentTypeModel;
import net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel;
import net.daum.android.cafe.v5.domain.model.OtableWebViewBestCommentModel;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000289Bs\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u0004\u0012\f\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0014\u0012\u0006\u0010\u0016\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0017\u0010\u0018B\u0091\u0001\b\u0010\u0012\u0006\u0010\u0019\u001A\u00020\t\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0004\u0012\u000E\u0010\u0010\u001A\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0014\u0012\u0006\u0010\u0016\u001A\u00020\u0014\u0012\b\u0010\u001A\u001A\u0004\u0018\u00010\u001B\u00A2\u0006\u0004\b\u0017\u0010\u001CJ\b\u0010/\u001A\u00020\u0002H\u0016J%\u00100\u001A\u0002012\u0006\u00102\u001A\u00020\u00002\u0006\u00103\u001A\u0002042\u0006\u00105\u001A\u000206H\u0001\u00A2\u0006\u0002\b7R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\u0006\u001A\u00020\u0007\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010!R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0013\u0010\f\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010%R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0013\u0010\u000F\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\u001ER\u0017\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010-R\u0011\u0010\u0016\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010-\u00A8\u0006:"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableWebViewBestCommentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtableWebViewBestCommentModel;", "commentId", "", "content", "writer", "Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;", "recommendCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "commentType", "Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;", "mentionedNickname", "attachments", "", "Lnet/daum/android/cafe/v5/data/model/OtableCommentAttachmentDTO;", "didIRecommend", "", "didIWrite", "isNew", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;Ljava/lang/String;Ljava/util/List;ZZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;Ljava/lang/String;Ljava/util/List;ZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCommentId", "()Ljava/lang/String;", "getContent", "getWriter", "()Lnet/daum/android/cafe/v5/data/model/OtableCommentWriterDTO;", "getRecommendCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "getCommentType", "()Lnet/daum/android/cafe/v5/data/model/CommentTypeDTO;", "getMentionedNickname", "getAttachments", "()Ljava/util/List;", "getDidIRecommend", "()Z", "getDidIWrite", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableWebViewBestCommentDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtableWebViewBestCommentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableWebViewBestCommentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableWebViewBestCommentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableWebViewBestCommentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtableWebViewBestCommentDTO", otableWebViewBestCommentDTO$$serializer0, 12);
            pluginGeneratedSerialDescriptor0.addElement("commentId", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("writer", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("updatedAt", false);
            pluginGeneratedSerialDescriptor0.addElement("commentType", false);
            pluginGeneratedSerialDescriptor0.addElement("mentionedNickname", true);
            pluginGeneratedSerialDescriptor0.addElement("attachments", false);
            pluginGeneratedSerialDescriptor0.addElement("didIRecommend", false);
            pluginGeneratedSerialDescriptor0.addElement("didIWrite", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtableWebViewBestCommentDTO.$childSerializers;
            return new b[]{I0.INSTANCE, I0.INSTANCE, net.daum.android.cafe.v5.data.model.OtableCommentWriterDTO..serializer.INSTANCE, S.INSTANCE, arr_l[4].getValue(), I8.a.getNullable(((b)arr_l[5].getValue())), arr_l[6].getValue(), I8.a.getNullable(I0.INSTANCE), arr_l[8].getValue(), i.INSTANCE, i.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableWebViewBestCommentDTO deserialize(j j0) {
            String s6;
            OffsetDateTime offsetDateTime3;
            int v2;
            OffsetDateTime offsetDateTime2;
            CommentTypeDTO commentTypeDTO1;
            OtableCommentWriterDTO otableCommentWriterDTO1;
            int v1;
            String s5;
            boolean z2;
            boolean z1;
            boolean z;
            String s4;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableWebViewBestCommentDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = f0.decodeStringElement(r0, 0);
                String s2 = f0.decodeStringElement(r0, 1);
                OtableCommentWriterDTO otableCommentWriterDTO0 = (OtableCommentWriterDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.OtableCommentWriterDTO..serializer.INSTANCE, null);
                int v = f0.decodeIntElement(r0, 3);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), null);
                OffsetDateTime offsetDateTime1 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), null);
                CommentTypeDTO commentTypeDTO0 = (CommentTypeDTO)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
                String s3 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, null);
                list0 = (List)f0.decodeSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), null);
                s4 = s1;
                z = f0.decodeBooleanElement(r0, 9);
                z1 = f0.decodeBooleanElement(r0, 10);
                z2 = f0.decodeBooleanElement(r0, 11);
                s5 = s3;
                v1 = v;
                otableCommentWriterDTO1 = otableCommentWriterDTO0;
                commentTypeDTO1 = commentTypeDTO0;
                offsetDateTime2 = offsetDateTime1;
                v2 = 0xFFF;
                offsetDateTime3 = offsetDateTime0;
                s6 = s2;
            }
            else {
                CommentTypeDTO commentTypeDTO2 = null;
                OffsetDateTime offsetDateTime4 = null;
                List list1 = null;
                String s7 = null;
                String s8 = null;
                int v3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                int v4 = 0;
                OffsetDateTime offsetDateTime5 = null;
                OtableCommentWriterDTO otableCommentWriterDTO2 = null;
                boolean z6 = true;
                while(z6) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z6 = false;
                            break;
                        }
                        case 0: {
                            v3 |= 1;
                            s = f0.decodeStringElement(r0, 0);
                            break;
                        }
                        case 1: {
                            s8 = f0.decodeStringElement(r0, 1);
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
                            offsetDateTime4 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), offsetDateTime4);
                            v3 |= 0x20;
                            break;
                        }
                        case 6: {
                            commentTypeDTO2 = (CommentTypeDTO)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), commentTypeDTO2);
                            v3 |= 0x40;
                            break;
                        }
                        case 7: {
                            s7 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, s7);
                            v3 |= 0x80;
                            break;
                        }
                        case 8: {
                            list1 = (List)f0.decodeSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), list1);
                            v3 |= 0x100;
                            break;
                        }
                        case 9: {
                            z3 = f0.decodeBooleanElement(r0, 9);
                            v3 |= 0x200;
                            break;
                        }
                        case 10: {
                            z4 = f0.decodeBooleanElement(r0, 10);
                            v3 |= 0x400;
                            break;
                        }
                        case 11: {
                            z5 = f0.decodeBooleanElement(r0, 11);
                            v3 |= 0x800;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                s4 = s;
                commentTypeDTO1 = commentTypeDTO2;
                offsetDateTime2 = offsetDateTime4;
                v2 = v3;
                list0 = list1;
                s5 = s7;
                offsetDateTime3 = offsetDateTime5;
                otableCommentWriterDTO1 = otableCommentWriterDTO2;
                s6 = s8;
                z = z3;
                z1 = z4;
                z2 = z5;
                v1 = v4;
            }
            f0.endStructure(r0);
            return new OtableWebViewBestCommentDTO(v2, s4, s6, otableCommentWriterDTO1, v1, offsetDateTime3, offsetDateTime2, commentTypeDTO1, s5, list0, z, z1, z2, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableWebViewBestCommentDTO)object0));
        }

        public final void serialize(J8.l l0, OtableWebViewBestCommentDTO otableWebViewBestCommentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableWebViewBestCommentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableWebViewBestCommentDTO.write$Self$app_prodRelease(otableWebViewBestCommentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtableWebViewBestCommentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtableWebViewBestCommentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String commentId;
    private final CommentTypeDTO commentType;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final boolean didIWrite;
    private final boolean isNew;
    private final String mentionedNickname;
    private final int recommendCount;
    private final OffsetDateTime updatedAt;
    private final OtableCommentWriterDTO writer;

    static {
        OtableWebViewBestCommentDTO.Companion = new Companion(null);
        OtableWebViewBestCommentDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(23);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b0);
        net.daum.android.cafe.v5.data.model.b b1 = new net.daum.android.cafe.v5.data.model.b(24);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b1);
        net.daum.android.cafe.v5.data.model.b b2 = new net.daum.android.cafe.v5.data.model.b(25);
        l l2 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b2);
        net.daum.android.cafe.v5.data.model.b b3 = new net.daum.android.cafe.v5.data.model.b(26);
        OtableWebViewBestCommentDTO.$childSerializers = new l[]{null, null, null, null, l0, l1, l2, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, b3), null, null, null};
    }

    public OtableWebViewBestCommentDTO(int v, String s, String s1, OtableCommentWriterDTO otableCommentWriterDTO0, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeDTO commentTypeDTO0, String s2, List list0, boolean z, boolean z1, boolean z2, D0 d00) {
        if(0xF7F != (v & 0xF7F)) {
            t0.throwMissingFieldException(v, 0xF7F, .serializer.INSTANCE.getDescriptor());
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
        this.attachments = list0;
        this.didIRecommend = z;
        this.didIWrite = z1;
        this.isNew = z2;
    }

    public OtableWebViewBestCommentDTO(String s, String s1, OtableCommentWriterDTO otableCommentWriterDTO0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeDTO commentTypeDTO0, String s2, List list0, boolean z, boolean z1, boolean z2) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(otableCommentWriterDTO0, "writer");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(commentTypeDTO0, "commentType");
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
        this.attachments = list0;
        this.didIRecommend = z;
        this.didIWrite = z1;
        this.isNew = z2;
    }

    public OtableWebViewBestCommentDTO(String s, String s1, OtableCommentWriterDTO otableCommentWriterDTO0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeDTO commentTypeDTO0, String s2, List list0, boolean z, boolean z1, boolean z2, int v1, s s3) {
        this(s, s1, otableCommentWriterDTO0, v, offsetDateTime0, offsetDateTime1, commentTypeDTO0, ((v1 & 0x80) == 0 ? s2 : null), list0, z, z1, z2);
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

    public final List getAttachments() {
        return this.attachments;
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

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final OtableCommentWriterDTO getWriter() {
        return this.writer;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtableWebViewBestCommentModel toModel() {
        String s = this.commentId;
        String s1 = this.content;
        OtableCommentWriterModel otableCommentWriterModel0 = this.writer.toModel();
        int v = this.recommendCount;
        OffsetDateTime offsetDateTime0 = this.createdAt;
        OffsetDateTime offsetDateTime1 = this.updatedAt;
        net.daum.android.cafe.v5.domain.base.a a0 = this.commentType.toModel();
        String s2 = this.mentionedNickname;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.attachments, 10));
        for(Object object0: this.attachments) {
            arrayList0.add(((OtableCommentAttachmentDTO)object0).toModel());
        }
        return new OtableWebViewBestCommentModel(s, s1, otableCommentWriterModel0, v, offsetDateTime0, offsetDateTime1, ((CommentTypeModel)a0), s2, arrayList0, this.didIRecommend, this.didIWrite, this.isNew, false, this.commentId);
    }

    public static final void write$Self$app_prodRelease(OtableWebViewBestCommentDTO otableWebViewBestCommentDTO0, h h0, r r0) {
        l[] arr_l = OtableWebViewBestCommentDTO.$childSerializers;
        h0.encodeStringElement(r0, 0, otableWebViewBestCommentDTO0.commentId);
        h0.encodeStringElement(r0, 1, otableWebViewBestCommentDTO0.content);
        h0.encodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.OtableCommentWriterDTO..serializer.INSTANCE, otableWebViewBestCommentDTO0.writer);
        h0.encodeIntElement(r0, 3, otableWebViewBestCommentDTO0.recommendCount);
        h0.encodeSerializableElement(r0, 4, ((kotlinx.serialization.h)arr_l[4].getValue()), otableWebViewBestCommentDTO0.createdAt);
        h0.encodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.h)arr_l[5].getValue()), otableWebViewBestCommentDTO0.updatedAt);
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)arr_l[6].getValue()), otableWebViewBestCommentDTO0.commentType);
        if(h0.shouldEncodeElementDefault(r0, 7) || otableWebViewBestCommentDTO0.mentionedNickname != null) {
            h0.encodeNullableSerializableElement(r0, 7, I0.INSTANCE, otableWebViewBestCommentDTO0.mentionedNickname);
        }
        h0.encodeSerializableElement(r0, 8, ((kotlinx.serialization.h)arr_l[8].getValue()), otableWebViewBestCommentDTO0.attachments);
        h0.encodeBooleanElement(r0, 9, otableWebViewBestCommentDTO0.didIRecommend);
        h0.encodeBooleanElement(r0, 10, otableWebViewBestCommentDTO0.didIWrite);
        h0.encodeBooleanElement(r0, 11, otableWebViewBestCommentDTO0.isNew);
    }
}

