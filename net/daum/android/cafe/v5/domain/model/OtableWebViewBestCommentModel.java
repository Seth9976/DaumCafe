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
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 <2\u00020\u0001:\u0002;<B\u0081\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u0012\f\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0013\u0012\u0006\u0010\u0016\u001A\u00020\u0013\u0012\u0006\u0010\u0017\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0018\u0010\u0019B\u00A3\u0001\b\u0010\u0012\u0006\u0010\u001A\u001A\u00020\b\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\n\u0012\b\u0010\f\u001A\u0004\u0018\u00010\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u0012\u000E\u0010\u000F\u001A\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0013\u0012\u0006\u0010\u0015\u001A\u00020\u0013\u0012\u0006\u0010\u0016\u001A\u00020\u0013\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u001B\u001A\u0004\u0018\u00010\u001C\u00A2\u0006\u0004\b\u0018\u0010\u001DJ%\u00103\u001A\u0002042\u0006\u00105\u001A\u00020\u00002\u0006\u00106\u001A\u0002072\u0006\u00108\u001A\u000209H\u0001\u00A2\u0006\u0002\b:R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001FR\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0013\u0010\u000B\u001A\u0004\u0018\u00010\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010&R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0013\u0010\u000E\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010\u001FR\u0017\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010.R\u0011\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010.R\u0011\u0010\u0015\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010.R\u001A\u0010\u0016\u001A\u00020\u0013X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0016\u0010.\"\u0004\b0\u00101R\u0011\u0010\u0017\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u0010\u001F\u00A8\u0006="}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableWebViewBestCommentModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "commentId", "", "content", "writer", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "recommendCount", "", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "commentType", "Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;", "mentionedNickname", "attachments", "", "Lnet/daum/android/cafe/v5/domain/model/OtableCommentAttachmentModel;", "didIRecommend", "", "didIWrite", "isNew", "isBlocked", "commentIdString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;Ljava/lang/String;Ljava/util/List;ZZZZLjava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;ILjava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;Ljava/lang/String;Ljava/util/List;ZZZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCommentId", "()Ljava/lang/String;", "getContent", "getWriter", "()Lnet/daum/android/cafe/v5/domain/model/OtableCommentWriterModel;", "getRecommendCount", "()I", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "getCommentType", "()Lnet/daum/android/cafe/v5/domain/model/CommentTypeModel;", "getMentionedNickname", "getAttachments", "()Ljava/util/List;", "getDidIRecommend", "()Z", "getDidIWrite", "setBlocked", "(Z)V", "getCommentIdString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtableWebViewBestCommentModel implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/domain/model/OtableWebViewBestCommentModel.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/domain/model/OtableWebViewBestCommentModel;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otableWebViewBestCommentModel$$serializer0 = new .serializer();
            .serializer.INSTANCE = otableWebViewBestCommentModel$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.domain.model.OtableWebViewBestCommentModel", otableWebViewBestCommentModel$$serializer0, 14);
            pluginGeneratedSerialDescriptor0.addElement("commentId", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("writer", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("updatedAt", false);
            pluginGeneratedSerialDescriptor0.addElement("commentType", false);
            pluginGeneratedSerialDescriptor0.addElement("mentionedNickname", false);
            pluginGeneratedSerialDescriptor0.addElement("attachments", false);
            pluginGeneratedSerialDescriptor0.addElement("didIRecommend", false);
            pluginGeneratedSerialDescriptor0.addElement("didIWrite", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            pluginGeneratedSerialDescriptor0.addElement("isBlocked", false);
            pluginGeneratedSerialDescriptor0.addElement("commentIdString", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtableWebViewBestCommentModel.$childSerializers;
            return new b[]{I0.INSTANCE, I0.INSTANCE, net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel..serializer.INSTANCE, S.INSTANCE, arr_l[4].getValue(), I8.a.getNullable(((b)arr_l[5].getValue())), arr_l[6].getValue(), I8.a.getNullable(I0.INSTANCE), arr_l[8].getValue(), i.INSTANCE, i.INSTANCE, i.INSTANCE, i.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtableWebViewBestCommentModel deserialize(j j0) {
            int v2;
            String s7;
            boolean z3;
            OffsetDateTime offsetDateTime3;
            CommentTypeModel commentTypeModel1;
            OffsetDateTime offsetDateTime2;
            int v1;
            String s6;
            boolean z2;
            boolean z1;
            boolean z;
            OtableCommentWriterModel otableCommentWriterModel1;
            String s5;
            String s4;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtableWebViewBestCommentModel.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = f0.decodeStringElement(r0, 0);
                String s2 = f0.decodeStringElement(r0, 1);
                OtableCommentWriterModel otableCommentWriterModel0 = (OtableCommentWriterModel)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel..serializer.INSTANCE, null);
                int v = f0.decodeIntElement(r0, 3);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), null);
                OffsetDateTime offsetDateTime1 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), null);
                CommentTypeModel commentTypeModel0 = (CommentTypeModel)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), null);
                String s3 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, null);
                list0 = (List)f0.decodeSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), null);
                s4 = s1;
                s5 = s2;
                otableCommentWriterModel1 = otableCommentWriterModel0;
                z = f0.decodeBooleanElement(r0, 9);
                z1 = f0.decodeBooleanElement(r0, 10);
                z2 = f0.decodeBooleanElement(r0, 11);
                s6 = s3;
                v1 = v;
                offsetDateTime2 = offsetDateTime0;
                commentTypeModel1 = commentTypeModel0;
                offsetDateTime3 = offsetDateTime1;
                z3 = f0.decodeBooleanElement(r0, 12);
                s7 = f0.decodeStringElement(r0, 13);
                v2 = 0x3FFF;
            }
            else {
                int v3 = 0;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = false;
                int v4 = 0;
                boolean z7 = false;
                OffsetDateTime offsetDateTime4 = null;
                OtableCommentWriterModel otableCommentWriterModel2 = null;
                CommentTypeModel commentTypeModel2 = null;
                OffsetDateTime offsetDateTime5 = null;
                List list1 = null;
                String s8 = null;
                String s9 = null;
                String s10 = null;
                boolean z8 = true;
                while(z8) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z8 = false;
                            break;
                        }
                        case 0: {
                            v3 |= 1;
                            s = f0.decodeStringElement(r0, 0);
                            break;
                        }
                        case 1: {
                            s9 = f0.decodeStringElement(r0, 1);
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
                            offsetDateTime5 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), offsetDateTime5);
                            v3 |= 0x20;
                            break;
                        }
                        case 6: {
                            commentTypeModel2 = (CommentTypeModel)f0.decodeSerializableElement(r0, 6, ((kotlinx.serialization.a)arr_l[6].getValue()), commentTypeModel2);
                            v3 |= 0x40;
                            break;
                        }
                        case 7: {
                            s8 = (String)f0.decodeNullableSerializableElement(r0, 7, I0.INSTANCE, s8);
                            v3 |= 0x80;
                            break;
                        }
                        case 8: {
                            list1 = (List)f0.decodeSerializableElement(r0, 8, ((kotlinx.serialization.a)arr_l[8].getValue()), list1);
                            v3 |= 0x100;
                            break;
                        }
                        case 9: {
                            z4 = f0.decodeBooleanElement(r0, 9);
                            v3 |= 0x200;
                            break;
                        }
                        case 10: {
                            z5 = f0.decodeBooleanElement(r0, 10);
                            v3 |= 0x400;
                            break;
                        }
                        case 11: {
                            z6 = f0.decodeBooleanElement(r0, 11);
                            v3 |= 0x800;
                            break;
                        }
                        case 12: {
                            z7 = f0.decodeBooleanElement(r0, 12);
                            v3 |= 0x1000;
                            break;
                        }
                        case 13: {
                            s10 = f0.decodeStringElement(r0, 13);
                            v3 |= 0x2000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                offsetDateTime2 = offsetDateTime4;
                otableCommentWriterModel1 = otableCommentWriterModel2;
                s4 = s;
                commentTypeModel1 = commentTypeModel2;
                offsetDateTime3 = offsetDateTime5;
                v2 = v3;
                list0 = list1;
                s6 = s8;
                s5 = s9;
                z = z4;
                s7 = s10;
                z1 = z5;
                z2 = z6;
                v1 = v4;
                z3 = z7;
            }
            f0.endStructure(r0);
            return new OtableWebViewBestCommentModel(v2, s4, s5, otableCommentWriterModel1, v1, offsetDateTime2, offsetDateTime3, commentTypeModel1, s6, list0, z, z1, z2, z3, s7, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtableWebViewBestCommentModel)object0));
        }

        public final void serialize(J8.l l0, OtableWebViewBestCommentModel otableWebViewBestCommentModel0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otableWebViewBestCommentModel0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtableWebViewBestCommentModel.write$Self$app_prodRelease(otableWebViewBestCommentModel0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/OtableWebViewBestCommentModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/domain/model/OtableWebViewBestCommentModel;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String commentIdString;
    private final CommentTypeModel commentType;
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final boolean didIWrite;
    private boolean isBlocked;
    private final boolean isNew;
    private final String mentionedNickname;
    private final int recommendCount;
    private final OffsetDateTime updatedAt;
    private final OtableCommentWriterModel writer;

    static {
        OtableWebViewBestCommentModel.Companion = new Companion(null);
        OtableWebViewBestCommentModel.$stable = 8;
        net.daum.android.cafe.v5.data.model.request.a a0 = new net.daum.android.cafe.v5.data.model.request.a(25);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.request.a a1 = new net.daum.android.cafe.v5.data.model.request.a(26);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a1);
        net.daum.android.cafe.v5.data.model.request.a a2 = new net.daum.android.cafe.v5.data.model.request.a(27);
        l l2 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a2);
        net.daum.android.cafe.v5.data.model.request.a a3 = new net.daum.android.cafe.v5.data.model.request.a(28);
        OtableWebViewBestCommentModel.$childSerializers = new l[]{null, null, null, null, l0, l1, l2, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a3), null, null, null, null, null};
    }

    public OtableWebViewBestCommentModel(int v, String s, String s1, OtableCommentWriterModel otableCommentWriterModel0, int v1, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeModel commentTypeModel0, String s2, List list0, boolean z, boolean z1, boolean z2, boolean z3, String s3, D0 d00) {
        if(0x3FFF != (v & 0x3FFF)) {
            t0.throwMissingFieldException(v, 0x3FFF, .serializer.INSTANCE.getDescriptor());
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
        this.attachments = list0;
        this.didIRecommend = z;
        this.didIWrite = z1;
        this.isNew = z2;
        this.isBlocked = z3;
        this.commentIdString = s3;
    }

    public OtableWebViewBestCommentModel(String s, String s1, OtableCommentWriterModel otableCommentWriterModel0, int v, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, CommentTypeModel commentTypeModel0, String s2, List list0, boolean z, boolean z1, boolean z2, boolean z3, String s3) {
        A.checkNotNullParameter(s, "commentId");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(otableCommentWriterModel0, "writer");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(commentTypeModel0, "commentType");
        A.checkNotNullParameter(list0, "attachments");
        A.checkNotNullParameter(s3, "commentIdString");
        super();
        this.commentId = s;
        this.content = s1;
        this.writer = otableCommentWriterModel0;
        this.recommendCount = v;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
        this.commentType = commentTypeModel0;
        this.mentionedNickname = s2;
        this.attachments = list0;
        this.didIRecommend = z;
        this.didIWrite = z1;
        this.isNew = z2;
        this.isBlocked = z3;
        this.commentIdString = s3;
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
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.domain.model.OtableCommentAttachmentModel..serializer.INSTANCE);
    }

    public static b a() {
        return OtableWebViewBestCommentModel._childSerializers$_anonymous_$1();
    }

    public static b b() {
        return OtableWebViewBestCommentModel._childSerializers$_anonymous_$0();
    }

    public static b c() {
        return OtableWebViewBestCommentModel._childSerializers$_anonymous_();
    }

    public static b d() {
        return OtableWebViewBestCommentModel._childSerializers$_anonymous_$2();
    }

    public final List getAttachments() {
        return this.attachments;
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

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final OtableCommentWriterModel getWriter() {
        return this.writer;
    }

    public final boolean isBlocked() {
        return this.isBlocked;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    public final void setBlocked(boolean z) {
        this.isBlocked = z;
    }

    public static final void write$Self$app_prodRelease(OtableWebViewBestCommentModel otableWebViewBestCommentModel0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, otableWebViewBestCommentModel0.commentId);
        h0.encodeStringElement(r0, 1, otableWebViewBestCommentModel0.content);
        h0.encodeSerializableElement(r0, 2, net.daum.android.cafe.v5.domain.model.OtableCommentWriterModel..serializer.INSTANCE, otableWebViewBestCommentModel0.writer);
        h0.encodeIntElement(r0, 3, otableWebViewBestCommentModel0.recommendCount);
        h0.encodeSerializableElement(r0, 4, ((kotlinx.serialization.h)OtableWebViewBestCommentModel.$childSerializers[4].getValue()), otableWebViewBestCommentModel0.createdAt);
        h0.encodeNullableSerializableElement(r0, 5, ((kotlinx.serialization.h)OtableWebViewBestCommentModel.$childSerializers[5].getValue()), otableWebViewBestCommentModel0.updatedAt);
        h0.encodeSerializableElement(r0, 6, ((kotlinx.serialization.h)OtableWebViewBestCommentModel.$childSerializers[6].getValue()), otableWebViewBestCommentModel0.commentType);
        h0.encodeNullableSerializableElement(r0, 7, I0.INSTANCE, otableWebViewBestCommentModel0.mentionedNickname);
        h0.encodeSerializableElement(r0, 8, ((kotlinx.serialization.h)OtableWebViewBestCommentModel.$childSerializers[8].getValue()), otableWebViewBestCommentModel0.attachments);
        h0.encodeBooleanElement(r0, 9, otableWebViewBestCommentModel0.didIRecommend);
        h0.encodeBooleanElement(r0, 10, otableWebViewBestCommentModel0.didIWrite);
        h0.encodeBooleanElement(r0, 11, otableWebViewBestCommentModel0.isNew);
        h0.encodeBooleanElement(r0, 12, otableWebViewBestCommentModel0.isBlocked);
        h0.encodeStringElement(r0, 13, otableWebViewBestCommentModel0.commentIdString);
    }
}

