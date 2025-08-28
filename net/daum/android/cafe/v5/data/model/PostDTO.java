package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.o;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.h0;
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
import net.daum.android.cafe.v5.domain.model.ContentSummaryModel;
import net.daum.android.cafe.v5.domain.model.PostModel;
import net.daum.android.cafe.v5.domain.model.PostStatusModel;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002QRB\u0091\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\u0006\u0010\r\u001A\u00020\u0006\u0012\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\f\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F\u0012\f\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017\u00A2\u0006\u0004\b\u0019\u0010\u001AB\u00B1\u0001\b\u0010\u0012\u0006\u0010\u001B\u001A\u00020\u000B\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\u000B\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0006\u0012\u000E\u0010\u000E\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u000E\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000F\u0012\u000E\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000F\u0012\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015\u0012\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017\u0012\b\u0010\u001C\u001A\u0004\u0018\u00010\u001D\u00A2\u0006\u0004\b\u0019\u0010\u001EJ\b\u00104\u001A\u00020\u0002H\u0016J\t\u00105\u001A\u00020\u0004H\u00C6\u0003J\t\u00106\u001A\u00020\u0006H\u00C6\u0003J\t\u00107\u001A\u00020\u0006H\u00C6\u0003J\u000B\u00108\u001A\u0004\u0018\u00010\tH\u00C6\u0003J\t\u00109\u001A\u00020\u000BH\u00C6\u0003J\t\u0010:\u001A\u00020\u000BH\u00C6\u0003J\t\u0010;\u001A\u00020\u0006H\u00C6\u0003J\u000F\u0010<\u001A\b\u0012\u0004\u0012\u00020\u00060\u000FH\u00C6\u0003J\t\u0010=\u001A\u00020\u0011H\u00C6\u0003J\u000F\u0010>\u001A\b\u0012\u0004\u0012\u00020\u00060\u000FH\u00C6\u0003J\u000F\u0010?\u001A\b\u0012\u0004\u0012\u00020\u00060\u000FH\u00C6\u0003J\t\u0010@\u001A\u00020\u0015H\u00C6\u0003J\t\u0010A\u001A\u00020\u0017H\u00C6\u0003J\u000B\u0010B\u001A\u0004\u0018\u00010\u0017H\u00C6\u0003J\u00AB\u0001\u0010C\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001A\u00020\u000B2\b\b\u0002\u0010\f\u001A\u00020\u000B2\b\b\u0002\u0010\r\u001A\u00020\u00062\u000E\b\u0002\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u00112\u000E\b\u0002\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F2\u000E\b\u0002\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F2\b\b\u0002\u0010\u0014\u001A\u00020\u00152\b\b\u0002\u0010\u0016\u001A\u00020\u00172\n\b\u0002\u0010\u0018\u001A\u0004\u0018\u00010\u0017H\u00C6\u0001J\u0013\u0010D\u001A\u00020\u00112\b\u0010E\u001A\u0004\u0018\u00010FH\u00D6\u0003J\t\u0010G\u001A\u00020\u000BH\u00D6\u0001J\t\u0010H\u001A\u00020\u0006H\u00D6\u0001J%\u0010I\u001A\u00020J2\u0006\u0010K\u001A\u00020\u00002\u0006\u0010L\u001A\u00020M2\u0006\u0010N\u001A\u00020OH\u0001\u00A2\u0006\u0002\bPR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\"R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\"R\u0013\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\n\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\f\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\'R\u0011\u0010\r\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010\"R\u0017\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u0010\u001A\u00020\u0011\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010,R\u0017\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010+R\u0017\u0010\u0013\u001A\b\u0012\u0004\u0012\u00020\u00060\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010+R\u0011\u0010\u0014\u001A\u00020\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100R\u0011\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u00102R\u0013\u0010\u0018\u001A\u0004\u0018\u00010\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b3\u00102\u00A8\u0006S"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/PostModel;", "tableId", "", "postId", "", "title", "contentSummary", "Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "commentCount", "", "recommendCount", "writerProfileId", "options", "", "isCloseComment", "", "shots", "userShots", "status", "Lnet/daum/android/cafe/v5/data/model/PostStatusDTO;", "createdAt", "Ljava/time/OffsetDateTime;", "updatedAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;IILjava/lang/String;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Lnet/daum/android/cafe/v5/data/model/PostStatusDTO;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;IILjava/lang/String;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Lnet/daum/android/cafe/v5/data/model/PostStatusDTO;Ljava/time/OffsetDateTime;Ljava/time/OffsetDateTime;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getContentSummary", "()Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "getCommentCount", "()I", "getRecommendCount", "getWriterProfileId", "getOptions", "()Ljava/util/List;", "()Z", "getShots", "getUserShots", "getStatus", "()Lnet/daum/android/cafe/v5/data/model/PostStatusDTO;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getUpdatedAt", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class PostDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/PostDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/PostDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer postDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = postDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.PostDTO", postDTO$$serializer0, 14);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("contentSummary", true);
            pluginGeneratedSerialDescriptor0.addElement("commentCount", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("writerProfileId", false);
            pluginGeneratedSerialDescriptor0.addElement("options", true);
            pluginGeneratedSerialDescriptor0.addElement("isCloseComment", false);
            pluginGeneratedSerialDescriptor0.addElement("shots", false);
            pluginGeneratedSerialDescriptor0.addElement("userShots", false);
            pluginGeneratedSerialDescriptor0.addElement("status", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("updatedAt", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = PostDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I8.a.getNullable(net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE), S.INSTANCE, S.INSTANCE, I0.INSTANCE, arr_l[7].getValue(), i.INSTANCE, arr_l[9].getValue(), arr_l[10].getValue(), PostStatusDTO.Companion, arr_l[12].getValue(), I8.a.getNullable(((b)arr_l[13].getValue()))};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final PostDTO deserialize(j j0) {
            long v6;
            String s5;
            PostStatusDTO postStatusDTO1;
            List list5;
            List list4;
            List list3;
            String s4;
            int v5;
            boolean z1;
            ContentSummaryDTO contentSummaryDTO1;
            int v4;
            String s3;
            int v3;
            OffsetDateTime offsetDateTime2;
            OffsetDateTime offsetDateTime1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = PostDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                ContentSummaryDTO contentSummaryDTO0 = (ContentSummaryDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, null);
                int v1 = f0.decodeIntElement(r0, 4);
                int v2 = f0.decodeIntElement(r0, 5);
                String s2 = f0.decodeStringElement(r0, 6);
                List list0 = (List)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 8);
                List list1 = (List)f0.decodeSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), null);
                List list2 = (List)f0.decodeSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), null);
                PostStatusDTO postStatusDTO0 = (PostStatusDTO)f0.decodeSerializableElement(r0, 11, PostStatusDTO.Companion, null);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), null);
                offsetDateTime1 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), null);
                offsetDateTime2 = offsetDateTime0;
                v3 = 0x3FFF;
                s3 = s2;
                v4 = v2;
                contentSummaryDTO1 = contentSummaryDTO0;
                z1 = z;
                v5 = v1;
                s4 = s1;
                list3 = list0;
                list4 = list1;
                list5 = list2;
                postStatusDTO1 = postStatusDTO0;
                s5 = s;
                v6 = v;
            }
            else {
                String s6 = null;
                OffsetDateTime offsetDateTime3 = null;
                OffsetDateTime offsetDateTime4 = null;
                List list6 = null;
                PostStatusDTO postStatusDTO2 = null;
                List list7 = null;
                String s7 = null;
                int v7 = 0;
                boolean z2 = false;
                int v8 = 0;
                long v9 = 0L;
                List list8 = null;
                String s8 = null;
                int v10 = 0;
                ContentSummaryDTO contentSummaryDTO2 = null;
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
                            v10 |= 1;
                            break;
                        }
                        case 1: {
                            v10 |= 2;
                            s6 = f0.decodeStringElement(r0, 1);
                            break;
                        }
                        case 2: {
                            s8 = f0.decodeStringElement(r0, 2);
                            v10 |= 4;
                            break;
                        }
                        case 3: {
                            contentSummaryDTO2 = (ContentSummaryDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, contentSummaryDTO2);
                            v10 |= 8;
                            break;
                        }
                        case 4: {
                            v8 = f0.decodeIntElement(r0, 4);
                            v10 |= 16;
                            break;
                        }
                        case 5: {
                            v7 = f0.decodeIntElement(r0, 5);
                            v10 |= 0x20;
                            break;
                        }
                        case 6: {
                            s7 = f0.decodeStringElement(r0, 6);
                            v10 |= 0x40;
                            break;
                        }
                        case 7: {
                            list8 = (List)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), list8);
                            v10 |= 0x80;
                            break;
                        }
                        case 8: {
                            z2 = f0.decodeBooleanElement(r0, 8);
                            v10 |= 0x100;
                            break;
                        }
                        case 9: {
                            list7 = (List)f0.decodeSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), list7);
                            v10 |= 0x200;
                            break;
                        }
                        case 10: {
                            list6 = (List)f0.decodeSerializableElement(r0, 10, ((kotlinx.serialization.a)arr_l[10].getValue()), list6);
                            v10 |= 0x400;
                            break;
                        }
                        case 11: {
                            postStatusDTO2 = (PostStatusDTO)f0.decodeSerializableElement(r0, 11, PostStatusDTO.Companion, postStatusDTO2);
                            v10 |= 0x800;
                            break;
                        }
                        case 12: {
                            offsetDateTime4 = (OffsetDateTime)f0.decodeSerializableElement(r0, 12, ((kotlinx.serialization.a)arr_l[12].getValue()), offsetDateTime4);
                            v10 |= 0x1000;
                            break;
                        }
                        case 13: {
                            offsetDateTime3 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), offsetDateTime3);
                            v10 |= 0x2000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v11);
                        }
                    }
                }
                s5 = s6;
                v3 = v10;
                offsetDateTime1 = offsetDateTime3;
                offsetDateTime2 = offsetDateTime4;
                list5 = list6;
                postStatusDTO1 = postStatusDTO2;
                list4 = list7;
                list3 = list8;
                contentSummaryDTO1 = contentSummaryDTO2;
                s4 = s8;
                s3 = s7;
                v4 = v7;
                z1 = z2;
                v5 = v8;
                v6 = v9;
            }
            f0.endStructure(r0);
            return new PostDTO(v3, v6, s5, s4, contentSummaryDTO1, v5, v4, s3, list3, z1, list4, list5, postStatusDTO1, offsetDateTime2, offsetDateTime1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((PostDTO)object0));
        }

        public final void serialize(J8.l l0, PostDTO postDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(postDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            PostDTO.write$Self$app_prodRelease(postDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/PostDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final int commentCount;
    private final ContentSummaryDTO contentSummary;
    private final OffsetDateTime createdAt;
    private final boolean isCloseComment;
    private final List options;
    private final String postId;
    private final int recommendCount;
    private final List shots;
    private final PostStatusDTO status;
    private final long tableId;
    private final String title;
    private final OffsetDateTime updatedAt;
    private final List userShots;
    private final String writerProfileId;

    static {
        PostDTO.Companion = new Companion(null);
        PostDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(27);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b0);
        net.daum.android.cafe.v5.data.model.b b1 = new net.daum.android.cafe.v5.data.model.b(28);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b1);
        net.daum.android.cafe.v5.data.model.b b2 = new net.daum.android.cafe.v5.data.model.b(29);
        l l2 = n.lazy(LazyThreadSafetyMode.PUBLICATION, b2);
        c c0 = new c(0);
        l l3 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c0);
        c c1 = new c(1);
        PostDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, l0, null, l1, l2, null, l3, n.lazy(LazyThreadSafetyMode.PUBLICATION, c1)};
    }

    public PostDTO(int v, long v1, String s, String s1, ContentSummaryDTO contentSummaryDTO0, int v2, int v3, String s2, List list0, boolean z, List list1, List list2, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, D0 d00) {
        if(0x3F77 != (v & 0x3F77)) {
            t0.throwMissingFieldException(v, 0x3F77, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.postId = s;
        this.title = s1;
        this.contentSummary = (v & 8) == 0 ? null : contentSummaryDTO0;
        this.commentCount = v2;
        this.recommendCount = v3;
        this.writerProfileId = s2;
        this.options = (v & 0x80) == 0 ? h0.emptyList() : list0;
        this.isCloseComment = z;
        this.shots = list1;
        this.userShots = list2;
        this.status = postStatusDTO0;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
    }

    public PostDTO(long v, String s, String s1, ContentSummaryDTO contentSummaryDTO0, int v1, int v2, String s2, List list0, boolean z, List list1, List list2, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(list1, "shots");
        A.checkNotNullParameter(list2, "userShots");
        A.checkNotNullParameter(postStatusDTO0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.contentSummary = contentSummaryDTO0;
        this.commentCount = v1;
        this.recommendCount = v2;
        this.writerProfileId = s2;
        this.options = list0;
        this.isCloseComment = z;
        this.shots = list1;
        this.userShots = list2;
        this.status = postStatusDTO0;
        this.createdAt = offsetDateTime0;
        this.updatedAt = offsetDateTime1;
    }

    public PostDTO(long v, String s, String s1, ContentSummaryDTO contentSummaryDTO0, int v1, int v2, String s2, List list0, boolean z, List list1, List list2, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, int v3, s s3) {
        this(v, s, s1, ((v3 & 8) == 0 ? contentSummaryDTO0 : null), v1, v2, s2, ((v3 & 0x80) == 0 ? list0 : h0.emptyList()), z, list1, list2, postStatusDTO0, offsetDateTime0, offsetDateTime1);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(I0.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$0() {
        return new kotlinx.serialization.internal.f(I0.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$1() {
        return new kotlinx.serialization.internal.f(I0.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$2() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$3() {
        return new o();
    }

    public final long component1() {
        return this.tableId;
    }

    public final List component10() {
        return this.shots;
    }

    public final List component11() {
        return this.userShots;
    }

    public final PostStatusDTO component12() {
        return this.status;
    }

    public final OffsetDateTime component13() {
        return this.createdAt;
    }

    public final OffsetDateTime component14() {
        return this.updatedAt;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.title;
    }

    public final ContentSummaryDTO component4() {
        return this.contentSummary;
    }

    public final int component5() {
        return this.commentCount;
    }

    public final int component6() {
        return this.recommendCount;
    }

    public final String component7() {
        return this.writerProfileId;
    }

    public final List component8() {
        return this.options;
    }

    public final boolean component9() {
        return this.isCloseComment;
    }

    public final PostDTO copy(long v, String s, String s1, ContentSummaryDTO contentSummaryDTO0, int v1, int v2, String s2, List list0, boolean z, List list1, List list2, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(list1, "shots");
        A.checkNotNullParameter(list2, "userShots");
        A.checkNotNullParameter(postStatusDTO0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        return new PostDTO(v, s, s1, contentSummaryDTO0, v1, v2, s2, list0, z, list1, list2, postStatusDTO0, offsetDateTime0, offsetDateTime1);
    }

    public static PostDTO copy$default(PostDTO postDTO0, long v, String s, String s1, ContentSummaryDTO contentSummaryDTO0, int v1, int v2, String s2, List list0, boolean z, List list1, List list2, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, OffsetDateTime offsetDateTime1, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : postDTO0.tableId;
        String s3 = (v3 & 2) == 0 ? s : postDTO0.postId;
        String s4 = (v3 & 4) == 0 ? s1 : postDTO0.title;
        ContentSummaryDTO contentSummaryDTO1 = (v3 & 8) == 0 ? contentSummaryDTO0 : postDTO0.contentSummary;
        int v5 = (v3 & 16) == 0 ? v1 : postDTO0.commentCount;
        int v6 = (v3 & 0x20) == 0 ? v2 : postDTO0.recommendCount;
        String s5 = (v3 & 0x40) == 0 ? s2 : postDTO0.writerProfileId;
        List list3 = (v3 & 0x80) == 0 ? list0 : postDTO0.options;
        boolean z1 = (v3 & 0x100) == 0 ? z : postDTO0.isCloseComment;
        List list4 = (v3 & 0x200) == 0 ? list1 : postDTO0.shots;
        List list5 = (v3 & 0x400) == 0 ? list2 : postDTO0.userShots;
        PostStatusDTO postStatusDTO1 = (v3 & 0x800) == 0 ? postStatusDTO0 : postDTO0.status;
        OffsetDateTime offsetDateTime2 = (v3 & 0x1000) == 0 ? offsetDateTime0 : postDTO0.createdAt;
        return (v3 & 0x2000) == 0 ? postDTO0.copy(v4, s3, s4, contentSummaryDTO1, v5, v6, s5, list3, z1, list4, list5, postStatusDTO1, offsetDateTime2, offsetDateTime1) : postDTO0.copy(v4, s3, s4, contentSummaryDTO1, v5, v6, s5, list3, z1, list4, list5, postStatusDTO1, offsetDateTime2, postDTO0.updatedAt);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostDTO)) {
            return false;
        }
        if(this.tableId != ((PostDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((PostDTO)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostDTO)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.contentSummary, ((PostDTO)object0).contentSummary)) {
            return false;
        }
        if(this.commentCount != ((PostDTO)object0).commentCount) {
            return false;
        }
        if(this.recommendCount != ((PostDTO)object0).recommendCount) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostDTO)object0).writerProfileId)) {
            return false;
        }
        if(!A.areEqual(this.options, ((PostDTO)object0).options)) {
            return false;
        }
        if(this.isCloseComment != ((PostDTO)object0).isCloseComment) {
            return false;
        }
        if(!A.areEqual(this.shots, ((PostDTO)object0).shots)) {
            return false;
        }
        if(!A.areEqual(this.userShots, ((PostDTO)object0).userShots)) {
            return false;
        }
        if(this.status != ((PostDTO)object0).status) {
            return false;
        }
        return A.areEqual(this.createdAt, ((PostDTO)object0).createdAt) ? A.areEqual(this.updatedAt, ((PostDTO)object0).updatedAt) : false;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final ContentSummaryDTO getContentSummary() {
        return this.contentSummary;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final List getOptions() {
        return this.options;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final List getShots() {
        return this.shots;
    }

    public final PostStatusDTO getStatus() {
        return this.status;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final OffsetDateTime getUpdatedAt() {
        return this.updatedAt;
    }

    public final List getUserShots() {
        return this.userShots;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = z.c(this.createdAt, (this.status.hashCode() + j0.i(this.userShots, j0.i(this.shots, j0.f(j0.i(this.options, j0.e(j0.c(this.recommendCount, j0.c(this.commentCount, (j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.title) + (this.contentSummary == null ? 0 : this.contentSummary.hashCode())) * 0x1F, 0x1F), 0x1F), 0x1F, this.writerProfileId), 0x1F), 0x1F, this.isCloseComment), 0x1F), 0x1F)) * 0x1F, 0x1F);
        OffsetDateTime offsetDateTime0 = this.updatedAt;
        if(offsetDateTime0 != null) {
            v = offsetDateTime0.hashCode();
        }
        return v1 + v;
    }

    public final boolean isCloseComment() {
        return this.isCloseComment;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public PostModel toModel() {
        ContentSummaryModel contentSummaryModel0 = this.contentSummary == null ? null : this.contentSummary.toModel();
        net.daum.android.cafe.v5.domain.base.a a0 = this.status.toModel();
        return new PostModel(this.tableId, this.postId, this.title, contentSummaryModel0, this.commentCount, this.recommendCount, this.writerProfileId, this.options, this.isCloseComment, this.shots, this.userShots, ((PostStatusModel)a0), this.createdAt, this.updatedAt);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("PostDTO(tableId=", this.tableId, ", postId=", this.postId);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.title);
        stringBuilder0.append(", contentSummary=");
        stringBuilder0.append(this.contentSummary);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", writerProfileId=");
        stringBuilder0.append(this.writerProfileId);
        stringBuilder0.append(", options=");
        stringBuilder0.append(this.options);
        stringBuilder0.append(", isCloseComment=");
        stringBuilder0.append(this.isCloseComment);
        stringBuilder0.append(", shots=");
        stringBuilder0.append(this.shots);
        stringBuilder0.append(", userShots=");
        stringBuilder0.append(this.userShots);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", updatedAt=");
        stringBuilder0.append(this.updatedAt);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(PostDTO postDTO0, h h0, r r0) {
        l[] arr_l = PostDTO.$childSerializers;
        h0.encodeLongElement(r0, 0, postDTO0.tableId);
        h0.encodeStringElement(r0, 1, postDTO0.postId);
        h0.encodeStringElement(r0, 2, postDTO0.title);
        if(h0.shouldEncodeElementDefault(r0, 3) || postDTO0.contentSummary != null) {
            h0.encodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, postDTO0.contentSummary);
        }
        h0.encodeIntElement(r0, 4, postDTO0.commentCount);
        h0.encodeIntElement(r0, 5, postDTO0.recommendCount);
        h0.encodeStringElement(r0, 6, postDTO0.writerProfileId);
        if(h0.shouldEncodeElementDefault(r0, 7) || !A.areEqual(postDTO0.options, h0.emptyList())) {
            h0.encodeSerializableElement(r0, 7, ((kotlinx.serialization.h)arr_l[7].getValue()), postDTO0.options);
        }
        h0.encodeBooleanElement(r0, 8, postDTO0.isCloseComment);
        h0.encodeSerializableElement(r0, 9, ((kotlinx.serialization.h)arr_l[9].getValue()), postDTO0.shots);
        h0.encodeSerializableElement(r0, 10, ((kotlinx.serialization.h)arr_l[10].getValue()), postDTO0.userShots);
        h0.encodeSerializableElement(r0, 11, PostStatusDTO.Companion, postDTO0.status);
        h0.encodeSerializableElement(r0, 12, ((kotlinx.serialization.h)arr_l[12].getValue()), postDTO0.createdAt);
        h0.encodeNullableSerializableElement(r0, 13, ((kotlinx.serialization.h)arr_l[13].getValue()), postDTO0.updatedAt);
    }
}

