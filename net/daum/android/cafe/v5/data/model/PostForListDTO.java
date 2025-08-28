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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.ContentSummaryModel;
import net.daum.android.cafe.v5.domain.model.OcafePostThumbnailModel;
import net.daum.android.cafe.v5.domain.model.PostForListModel;
import net.daum.android.cafe.v5.domain.model.ProfileModel;
import net.daum.android.cafe.v5.domain.model.TableSummaryModel;

@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002`aB\u00A3\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\u000B\u001A\u00020\u0006\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\r\u0012\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u0012\u000E\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u001B\u0018\u00010\u001A\u0012\u0006\u0010\u001C\u001A\u00020\r\u0012\n\b\u0002\u0010\u001D\u001A\u0004\u0018\u00010\u001E\u0012\u0006\u0010\u001F\u001A\u00020\u0006\u00A2\u0006\u0004\b \u0010!B\u00BF\u0001\b\u0010\u0012\u0006\u0010\"\u001A\u00020\t\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\t\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u0012\u0006\u0010\u0010\u001A\u00020\r\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u0012\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u0012\u000E\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u001B\u0018\u00010\u001A\u0012\u0006\u0010\u001C\u001A\u00020\r\u0012\b\u0010\u001D\u001A\u0004\u0018\u00010\u001E\u0012\b\u0010\u001F\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010#\u001A\u0004\u0018\u00010$\u00A2\u0006\u0004\b \u0010%J\b\u0010@\u001A\u00020\u0002H\u0016J\t\u0010A\u001A\u00020\u0004H\u00C6\u0003J\t\u0010B\u001A\u00020\u0006H\u00C6\u0003J\t\u0010C\u001A\u00020\u0006H\u00C6\u0003J\t\u0010D\u001A\u00020\tH\u00C6\u0003J\t\u0010E\u001A\u00020\tH\u00C6\u0003J\t\u0010F\u001A\u00020\u0006H\u00C6\u0003J\t\u0010G\u001A\u00020\rH\u00C6\u0003J\t\u0010H\u001A\u00020\u000FH\u00C6\u0003J\t\u0010I\u001A\u00020\rH\u00C6\u0003J\u000B\u0010J\u001A\u0004\u0018\u00010\u0012H\u00C6\u0003J\t\u0010K\u001A\u00020\u0014H\u00C6\u0003J\u000B\u0010L\u001A\u0004\u0018\u00010\u0016H\u00C6\u0003J\u000B\u0010M\u001A\u0004\u0018\u00010\u0018H\u00C6\u0003J\u0011\u0010N\u001A\n\u0012\u0004\u0012\u00020\u001B\u0018\u00010\u001AH\u00C6\u0003J\t\u0010O\u001A\u00020\rH\u00C6\u0003J\u000B\u0010P\u001A\u0004\u0018\u00010\u001EH\u00C6\u0003J\t\u0010Q\u001A\u00020\u0006H\u00C6\u0003J\u00C3\u0001\u0010R\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\u000B\u001A\u00020\u00062\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\r2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u00142\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u00182\u0010\b\u0002\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u001B\u0018\u00010\u001A2\b\b\u0002\u0010\u001C\u001A\u00020\r2\n\b\u0002\u0010\u001D\u001A\u0004\u0018\u00010\u001E2\b\b\u0002\u0010\u001F\u001A\u00020\u0006H\u00C6\u0001J\u0013\u0010S\u001A\u00020\r2\b\u0010T\u001A\u0004\u0018\u00010UH\u00D6\u0003J\t\u0010V\u001A\u00020\tH\u00D6\u0001J\t\u0010W\u001A\u00020\u0006H\u00D6\u0001J%\u0010X\u001A\u00020Y2\u0006\u0010Z\u001A\u00020\u00002\u0006\u0010[\u001A\u00020\\2\u0006\u0010]\u001A\u00020^H\u0001\u00A2\u0006\u0002\b_R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010)R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0011\u0010\n\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010,R\u0011\u0010\u000B\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010)R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010/R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0011\u0010\u0010\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010/R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00103R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00105R\u0013\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b6\u00107R\u0013\u0010\u0017\u001A\u0004\u0018\u00010\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b8\u00109R\u0019\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u001B\u0018\u00010\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b:\u0010;R\u0011\u0010\u001C\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b<\u0010/R\u0013\u0010\u001D\u001A\u0004\u0018\u00010\u001E\u00A2\u0006\b\n\u0000\u001A\u0004\b=\u0010>R\u0011\u0010\u001F\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b?\u0010)\u00A8\u0006b"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostForListDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/PostForListModel;", "tableId", "", "postId", "", "title", "commentCount", "", "recommendCount", "writerProfileId", "isCloseComment", "", "createdAt", "Ljava/time/OffsetDateTime;", "isNew", "postThumbnail", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "contentSummary", "Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "table", "Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "writer", "Lnet/daum/android/cafe/v5/data/model/ProfileDTO;", "bestComments", "", "Lnet/daum/android/cafe/v5/data/model/BestCommentSummaryDTO;", "didIRecommend", "hiddenTypes", "Lnet/daum/android/cafe/v5/data/model/HiddenTypesDTO;", "latestCommentId", "<init>", "(JLjava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;Lnet/daum/android/cafe/v5/data/model/ProfileDTO;Ljava/util/List;ZLnet/daum/android/cafe/v5/data/model/HiddenTypesDTO;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/time/OffsetDateTime;ZLnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;Lnet/daum/android/cafe/v5/data/model/ProfileDTO;Ljava/util/List;ZLnet/daum/android/cafe/v5/data/model/HiddenTypesDTO;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getCommentCount", "()I", "getRecommendCount", "getWriterProfileId", "()Z", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getPostThumbnail", "()Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "getContentSummary", "()Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "getTable", "()Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "getWriter", "()Lnet/daum/android/cafe/v5/data/model/ProfileDTO;", "getBestComments", "()Ljava/util/List;", "getDidIRecommend", "getHiddenTypes", "()Lnet/daum/android/cafe/v5/data/model/HiddenTypesDTO;", "getLatestCommentId", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class PostForListDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/PostForListDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/PostForListDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer postForListDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = postForListDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.PostForListDTO", postForListDTO$$serializer0, 17);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("commentCount", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("writerProfileId", false);
            pluginGeneratedSerialDescriptor0.addElement("isCloseComment", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            pluginGeneratedSerialDescriptor0.addElement("postThumbnail", true);
            pluginGeneratedSerialDescriptor0.addElement("contentSummary", false);
            pluginGeneratedSerialDescriptor0.addElement("table", false);
            pluginGeneratedSerialDescriptor0.addElement("writer", false);
            pluginGeneratedSerialDescriptor0.addElement("bestComments", false);
            pluginGeneratedSerialDescriptor0.addElement("didIRecommend", false);
            pluginGeneratedSerialDescriptor0.addElement("hiddenTypes", true);
            pluginGeneratedSerialDescriptor0.addElement("latestCommentId", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = PostForListDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, I0.INSTANCE, i.INSTANCE, arr_l[7].getValue(), i.INSTANCE, I8.a.getNullable(((b)arr_l[9].getValue())), net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, I8.a.getNullable(net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE), I8.a.getNullable(net.daum.android.cafe.v5.data.model.ProfileDTO..serializer.INSTANCE), I8.a.getNullable(((b)arr_l[13].getValue())), i.INSTANCE, I8.a.getNullable(net.daum.android.cafe.v5.data.model.HiddenTypesDTO..serializer.INSTANCE), I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final PostForListDTO deserialize(j j0) {
            long v6;
            String s6;
            ProfileDTO profileDTO1;
            List list1;
            boolean z5;
            TableSummaryDTO tableSummaryDTO1;
            boolean z4;
            int v5;
            int v4;
            String s5;
            boolean z3;
            ContentSummaryDTO contentSummaryDTO1;
            int v3;
            String s4;
            OffsetDateTime offsetDateTime1;
            OcafePostThumbnailDTO ocafePostThumbnailDTO1;
            String s3;
            HiddenTypesDTO hiddenTypesDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = PostForListDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                int v1 = f0.decodeIntElement(r0, 3);
                int v2 = f0.decodeIntElement(r0, 4);
                String s2 = f0.decodeStringElement(r0, 5);
                boolean z = f0.decodeBooleanElement(r0, 6);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), null);
                boolean z1 = f0.decodeBooleanElement(r0, 8);
                OcafePostThumbnailDTO ocafePostThumbnailDTO0 = (OcafePostThumbnailDTO)f0.decodeNullableSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), null);
                ContentSummaryDTO contentSummaryDTO0 = (ContentSummaryDTO)f0.decodeSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, null);
                TableSummaryDTO tableSummaryDTO0 = (TableSummaryDTO)f0.decodeNullableSerializableElement(r0, 11, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, null);
                ProfileDTO profileDTO0 = (ProfileDTO)f0.decodeNullableSerializableElement(r0, 12, net.daum.android.cafe.v5.data.model.ProfileDTO..serializer.INSTANCE, null);
                List list0 = (List)f0.decodeNullableSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), null);
                boolean z2 = f0.decodeBooleanElement(r0, 14);
                hiddenTypesDTO0 = (HiddenTypesDTO)f0.decodeNullableSerializableElement(r0, 15, net.daum.android.cafe.v5.data.model.HiddenTypesDTO..serializer.INSTANCE, null);
                s3 = f0.decodeStringElement(r0, 16);
                ocafePostThumbnailDTO1 = ocafePostThumbnailDTO0;
                offsetDateTime1 = offsetDateTime0;
                s4 = s1;
                v3 = 0x1FFFF;
                contentSummaryDTO1 = contentSummaryDTO0;
                z3 = z;
                s5 = s2;
                v4 = v1;
                v5 = v2;
                z4 = z1;
                tableSummaryDTO1 = tableSummaryDTO0;
                z5 = z2;
                list1 = list0;
                profileDTO1 = profileDTO0;
                s6 = s;
                v6 = v;
            }
            else {
                boolean z6 = false;
                int v7 = 0;
                int v8 = 0;
                boolean z7 = false;
                boolean z8 = false;
                HiddenTypesDTO hiddenTypesDTO1 = null;
                List list2 = null;
                TableSummaryDTO tableSummaryDTO2 = null;
                ProfileDTO profileDTO2 = null;
                ContentSummaryDTO contentSummaryDTO2 = null;
                String s7 = null;
                String s8 = null;
                long v9 = 0L;
                OffsetDateTime offsetDateTime2 = null;
                OcafePostThumbnailDTO ocafePostThumbnailDTO2 = null;
                String s9 = null;
                String s10 = null;
                int v10 = 0;
                boolean z9 = true;
                while(z9) {
                    int v11 = f0.decodeElementIndex(r0);
                    switch(v11) {
                        case -1: {
                            z9 = false;
                            break;
                        }
                        case 0: {
                            v9 = f0.decodeLongElement(r0, 0);
                            v10 |= 1;
                            break;
                        }
                        case 1: {
                            s9 = f0.decodeStringElement(r0, 1);
                            v10 |= 2;
                            break;
                        }
                        case 2: {
                            s10 = f0.decodeStringElement(r0, 2);
                            v10 |= 4;
                            break;
                        }
                        case 3: {
                            v7 = f0.decodeIntElement(r0, 3);
                            v10 |= 8;
                            break;
                        }
                        case 4: {
                            v8 = f0.decodeIntElement(r0, 4);
                            v10 |= 16;
                            break;
                        }
                        case 5: {
                            s7 = f0.decodeStringElement(r0, 5);
                            v10 |= 0x20;
                            break;
                        }
                        case 6: {
                            z6 = f0.decodeBooleanElement(r0, 6);
                            v10 |= 0x40;
                            break;
                        }
                        case 7: {
                            offsetDateTime2 = (OffsetDateTime)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), offsetDateTime2);
                            v10 |= 0x80;
                            break;
                        }
                        case 8: {
                            z7 = f0.decodeBooleanElement(r0, 8);
                            v10 |= 0x100;
                            break;
                        }
                        case 9: {
                            ocafePostThumbnailDTO2 = (OcafePostThumbnailDTO)f0.decodeNullableSerializableElement(r0, 9, ((kotlinx.serialization.a)arr_l[9].getValue()), ocafePostThumbnailDTO2);
                            v10 |= 0x200;
                            break;
                        }
                        case 10: {
                            contentSummaryDTO2 = (ContentSummaryDTO)f0.decodeSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, contentSummaryDTO2);
                            v10 |= 0x400;
                            break;
                        }
                        case 11: {
                            tableSummaryDTO2 = (TableSummaryDTO)f0.decodeNullableSerializableElement(r0, 11, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, tableSummaryDTO2);
                            v10 |= 0x800;
                            break;
                        }
                        case 12: {
                            profileDTO2 = (ProfileDTO)f0.decodeNullableSerializableElement(r0, 12, net.daum.android.cafe.v5.data.model.ProfileDTO..serializer.INSTANCE, profileDTO2);
                            v10 |= 0x1000;
                            break;
                        }
                        case 13: {
                            list2 = (List)f0.decodeNullableSerializableElement(r0, 13, ((kotlinx.serialization.a)arr_l[13].getValue()), list2);
                            v10 |= 0x2000;
                            break;
                        }
                        case 14: {
                            z8 = f0.decodeBooleanElement(r0, 14);
                            v10 |= 0x4000;
                            break;
                        }
                        case 15: {
                            hiddenTypesDTO1 = (HiddenTypesDTO)f0.decodeNullableSerializableElement(r0, 15, net.daum.android.cafe.v5.data.model.HiddenTypesDTO..serializer.INSTANCE, hiddenTypesDTO1);
                            v10 |= 0x8000;
                            break;
                        }
                        case 16: {
                            s8 = f0.decodeStringElement(r0, 16);
                            v10 |= 0x10000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v11);
                        }
                    }
                }
                offsetDateTime1 = offsetDateTime2;
                v3 = v10;
                hiddenTypesDTO0 = hiddenTypesDTO1;
                list1 = list2;
                tableSummaryDTO1 = tableSummaryDTO2;
                ocafePostThumbnailDTO1 = ocafePostThumbnailDTO2;
                profileDTO1 = profileDTO2;
                contentSummaryDTO1 = contentSummaryDTO2;
                s6 = s9;
                s4 = s10;
                s5 = s7;
                s3 = s8;
                z3 = z6;
                v4 = v7;
                v5 = v8;
                z4 = z7;
                z5 = z8;
                v6 = v9;
            }
            f0.endStructure(r0);
            return new PostForListDTO(v3, v6, s6, s4, v4, v5, s5, z3, offsetDateTime1, z4, ocafePostThumbnailDTO1, contentSummaryDTO1, tableSummaryDTO1, profileDTO1, list1, z5, hiddenTypesDTO0, s3, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((PostForListDTO)object0));
        }

        public final void serialize(J8.l l0, PostForListDTO postForListDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(postForListDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            PostForListDTO.write$Self$app_prodRelease(postForListDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostForListDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/PostForListDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List bestComments;
    private final int commentCount;
    private final ContentSummaryDTO contentSummary;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final HiddenTypesDTO hiddenTypes;
    private final boolean isCloseComment;
    private final boolean isNew;
    private final String latestCommentId;
    private final String postId;
    private final OcafePostThumbnailDTO postThumbnail;
    private final int recommendCount;
    private final TableSummaryDTO table;
    private final long tableId;
    private final String title;
    private final ProfileDTO writer;
    private final String writerProfileId;

    static {
        PostForListDTO.Companion = new Companion(null);
        PostForListDTO.$stable = 8;
        c c0 = new c(4);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c0);
        c c1 = new c(5);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c1);
        c c2 = new c(6);
        PostForListDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, l0, null, l1, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, c2), null, null, null};
    }

    public PostForListDTO(int v, long v1, String s, String s1, int v2, int v3, String s2, boolean z, OffsetDateTime offsetDateTime0, boolean z1, OcafePostThumbnailDTO ocafePostThumbnailDTO0, ContentSummaryDTO contentSummaryDTO0, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, List list0, boolean z2, HiddenTypesDTO hiddenTypesDTO0, String s3, D0 d00) {
        if(0x17DFF != (v & 0x17DFF)) {
            t0.throwMissingFieldException(v, 0x17DFF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.postId = s;
        this.title = s1;
        this.commentCount = v2;
        this.recommendCount = v3;
        this.writerProfileId = s2;
        this.isCloseComment = z;
        this.createdAt = offsetDateTime0;
        this.isNew = z1;
        this.postThumbnail = (v & 0x200) == 0 ? null : ocafePostThumbnailDTO0;
        this.contentSummary = contentSummaryDTO0;
        this.table = tableSummaryDTO0;
        this.writer = profileDTO0;
        this.bestComments = list0;
        this.didIRecommend = z2;
        this.hiddenTypes = (v & 0x8000) == 0 ? null : hiddenTypesDTO0;
        this.latestCommentId = s3;
    }

    public PostForListDTO(long v, String s, String s1, int v1, int v2, String s2, boolean z, OffsetDateTime offsetDateTime0, boolean z1, OcafePostThumbnailDTO ocafePostThumbnailDTO0, ContentSummaryDTO contentSummaryDTO0, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, List list0, boolean z2, HiddenTypesDTO hiddenTypesDTO0, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(contentSummaryDTO0, "contentSummary");
        A.checkNotNullParameter(s3, "latestCommentId");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.commentCount = v1;
        this.recommendCount = v2;
        this.writerProfileId = s2;
        this.isCloseComment = z;
        this.createdAt = offsetDateTime0;
        this.isNew = z1;
        this.postThumbnail = ocafePostThumbnailDTO0;
        this.contentSummary = contentSummaryDTO0;
        this.table = tableSummaryDTO0;
        this.writer = profileDTO0;
        this.bestComments = list0;
        this.didIRecommend = z2;
        this.hiddenTypes = hiddenTypesDTO0;
        this.latestCommentId = s3;
    }

    public PostForListDTO(long v, String s, String s1, int v1, int v2, String s2, boolean z, OffsetDateTime offsetDateTime0, boolean z1, OcafePostThumbnailDTO ocafePostThumbnailDTO0, ContentSummaryDTO contentSummaryDTO0, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, List list0, boolean z2, HiddenTypesDTO hiddenTypesDTO0, String s3, int v3, s s4) {
        this(v, s, s1, v1, v2, s2, z, offsetDateTime0, z1, ((v3 & 0x200) == 0 ? ocafePostThumbnailDTO0 : null), contentSummaryDTO0, tableSummaryDTO0, profileDTO0, list0, z2, ((v3 & 0x8000) == 0 ? hiddenTypesDTO0 : null), s3);
    }

    private static final b _childSerializers$_anonymous_() {
        return new o();
    }

    private static final b _childSerializers$_anonymous_$1() {
        return new Tb.n();
    }

    private static final b _childSerializers$_anonymous_$2() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.BestCommentSummaryDTO..serializer.INSTANCE);
    }

    public final long component1() {
        return this.tableId;
    }

    public final OcafePostThumbnailDTO component10() {
        return this.postThumbnail;
    }

    public final ContentSummaryDTO component11() {
        return this.contentSummary;
    }

    public final TableSummaryDTO component12() {
        return this.table;
    }

    public final ProfileDTO component13() {
        return this.writer;
    }

    public final List component14() {
        return this.bestComments;
    }

    public final boolean component15() {
        return this.didIRecommend;
    }

    public final HiddenTypesDTO component16() {
        return this.hiddenTypes;
    }

    public final String component17() {
        return this.latestCommentId;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.title;
    }

    public final int component4() {
        return this.commentCount;
    }

    public final int component5() {
        return this.recommendCount;
    }

    public final String component6() {
        return this.writerProfileId;
    }

    public final boolean component7() {
        return this.isCloseComment;
    }

    public final OffsetDateTime component8() {
        return this.createdAt;
    }

    public final boolean component9() {
        return this.isNew;
    }

    public final PostForListDTO copy(long v, String s, String s1, int v1, int v2, String s2, boolean z, OffsetDateTime offsetDateTime0, boolean z1, OcafePostThumbnailDTO ocafePostThumbnailDTO0, ContentSummaryDTO contentSummaryDTO0, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, List list0, boolean z2, HiddenTypesDTO hiddenTypesDTO0, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(contentSummaryDTO0, "contentSummary");
        A.checkNotNullParameter(s3, "latestCommentId");
        return new PostForListDTO(v, s, s1, v1, v2, s2, z, offsetDateTime0, z1, ocafePostThumbnailDTO0, contentSummaryDTO0, tableSummaryDTO0, profileDTO0, list0, z2, hiddenTypesDTO0, s3);
    }

    public static PostForListDTO copy$default(PostForListDTO postForListDTO0, long v, String s, String s1, int v1, int v2, String s2, boolean z, OffsetDateTime offsetDateTime0, boolean z1, OcafePostThumbnailDTO ocafePostThumbnailDTO0, ContentSummaryDTO contentSummaryDTO0, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, List list0, boolean z2, HiddenTypesDTO hiddenTypesDTO0, String s3, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : postForListDTO0.tableId;
        String s4 = (v3 & 2) == 0 ? s : postForListDTO0.postId;
        String s5 = (v3 & 4) == 0 ? s1 : postForListDTO0.title;
        int v5 = (v3 & 8) == 0 ? v1 : postForListDTO0.commentCount;
        int v6 = (v3 & 16) == 0 ? v2 : postForListDTO0.recommendCount;
        String s6 = (v3 & 0x20) == 0 ? s2 : postForListDTO0.writerProfileId;
        boolean z3 = (v3 & 0x40) == 0 ? z : postForListDTO0.isCloseComment;
        OffsetDateTime offsetDateTime1 = (v3 & 0x80) == 0 ? offsetDateTime0 : postForListDTO0.createdAt;
        boolean z4 = (v3 & 0x100) == 0 ? z1 : postForListDTO0.isNew;
        OcafePostThumbnailDTO ocafePostThumbnailDTO1 = (v3 & 0x200) == 0 ? ocafePostThumbnailDTO0 : postForListDTO0.postThumbnail;
        ContentSummaryDTO contentSummaryDTO1 = (v3 & 0x400) == 0 ? contentSummaryDTO0 : postForListDTO0.contentSummary;
        TableSummaryDTO tableSummaryDTO1 = (v3 & 0x800) == 0 ? tableSummaryDTO0 : postForListDTO0.table;
        ProfileDTO profileDTO1 = (v3 & 0x1000) == 0 ? profileDTO0 : postForListDTO0.writer;
        List list1 = (v3 & 0x2000) == 0 ? list0 : postForListDTO0.bestComments;
        boolean z5 = (v3 & 0x4000) == 0 ? z2 : postForListDTO0.didIRecommend;
        HiddenTypesDTO hiddenTypesDTO1 = (v3 & 0x8000) == 0 ? hiddenTypesDTO0 : postForListDTO0.hiddenTypes;
        return (v3 & 0x10000) == 0 ? postForListDTO0.copy(v4, s4, s5, v5, v6, s6, z3, offsetDateTime1, z4, ocafePostThumbnailDTO1, contentSummaryDTO1, tableSummaryDTO1, profileDTO1, list1, z5, hiddenTypesDTO1, s3) : postForListDTO0.copy(v4, s4, s5, v5, v6, s6, z3, offsetDateTime1, z4, ocafePostThumbnailDTO1, contentSummaryDTO1, tableSummaryDTO1, profileDTO1, list1, z5, hiddenTypesDTO1, postForListDTO0.latestCommentId);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostForListDTO)) {
            return false;
        }
        if(this.tableId != ((PostForListDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((PostForListDTO)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostForListDTO)object0).title)) {
            return false;
        }
        if(this.commentCount != ((PostForListDTO)object0).commentCount) {
            return false;
        }
        if(this.recommendCount != ((PostForListDTO)object0).recommendCount) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostForListDTO)object0).writerProfileId)) {
            return false;
        }
        if(this.isCloseComment != ((PostForListDTO)object0).isCloseComment) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((PostForListDTO)object0).createdAt)) {
            return false;
        }
        if(this.isNew != ((PostForListDTO)object0).isNew) {
            return false;
        }
        if(!A.areEqual(this.postThumbnail, ((PostForListDTO)object0).postThumbnail)) {
            return false;
        }
        if(!A.areEqual(this.contentSummary, ((PostForListDTO)object0).contentSummary)) {
            return false;
        }
        if(!A.areEqual(this.table, ((PostForListDTO)object0).table)) {
            return false;
        }
        if(!A.areEqual(this.writer, ((PostForListDTO)object0).writer)) {
            return false;
        }
        if(!A.areEqual(this.bestComments, ((PostForListDTO)object0).bestComments)) {
            return false;
        }
        if(this.didIRecommend != ((PostForListDTO)object0).didIRecommend) {
            return false;
        }
        return A.areEqual(this.hiddenTypes, ((PostForListDTO)object0).hiddenTypes) ? A.areEqual(this.latestCommentId, ((PostForListDTO)object0).latestCommentId) : false;
    }

    public final List getBestComments() {
        return this.bestComments;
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

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final HiddenTypesDTO getHiddenTypes() {
        return this.hiddenTypes;
    }

    public final String getLatestCommentId() {
        return this.latestCommentId;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final OcafePostThumbnailDTO getPostThumbnail() {
        return this.postThumbnail;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final TableSummaryDTO getTable() {
        return this.table;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ProfileDTO getWriter() {
        return this.writer;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(((((this.contentSummary.hashCode() + (j0.f(z.c(this.createdAt, j0.f(j0.e(j0.c(this.recommendCount, j0.c(this.commentCount, j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.title), 0x1F), 0x1F), 0x1F, this.writerProfileId), 0x1F, this.isCloseComment), 0x1F), 0x1F, this.isNew) + (this.postThumbnail == null ? 0 : this.postThumbnail.hashCode())) * 0x1F) * 0x1F + (this.table == null ? 0 : this.table.hashCode())) * 0x1F + (this.writer == null ? 0 : this.writer.hashCode())) * 0x1F + (this.bestComments == null ? 0 : this.bestComments.hashCode())) * 0x1F, 0x1F, this.didIRecommend);
        HiddenTypesDTO hiddenTypesDTO0 = this.hiddenTypes;
        if(hiddenTypesDTO0 != null) {
            v = hiddenTypesDTO0.hashCode();
        }
        return this.latestCommentId.hashCode() + (v1 + v) * 0x1F;
    }

    public final boolean isCloseComment() {
        return this.isCloseComment;
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public PostForListModel toModel() {
        ArrayList arrayList1;
        long v = this.tableId;
        String s = this.postId;
        String s1 = this.title;
        int v1 = this.commentCount;
        int v2 = this.recommendCount;
        String s2 = this.writerProfileId;
        boolean z = this.isCloseComment;
        OffsetDateTime offsetDateTime0 = this.createdAt;
        boolean z1 = this.isNew;
        OcafePostThumbnailModel ocafePostThumbnailModel0 = this.postThumbnail == null ? null : this.postThumbnail.toModel();
        ContentSummaryModel contentSummaryModel0 = this.contentSummary.toModel();
        TableSummaryModel tableSummaryModel0 = this.table == null ? null : this.table.toModel();
        ProfileModel profileModel0 = this.writer == null ? null : this.writer.toModel();
        List list0 = this.bestComments;
        if(list0 == null) {
            arrayList1 = null;
        }
        else {
            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
            for(Object object0: list0) {
                arrayList0.add(((BestCommentSummaryDTO)object0).toModel());
            }
            arrayList1 = arrayList0;
        }
        List list1 = this.hiddenTypes == null ? null : this.hiddenTypes.getTypes();
        return list1 == null || list1.isEmpty() ? new PostForListModel(v, s, s1, v1, v2, s2, z, offsetDateTime0, z1, ocafePostThumbnailModel0, contentSummaryModel0, tableSummaryModel0, profileModel0, arrayList1, this.didIRecommend, ((boolean)0), this.latestCommentId) : new PostForListModel(v, s, s1, v1, v2, s2, z, offsetDateTime0, z1, ocafePostThumbnailModel0, contentSummaryModel0, tableSummaryModel0, profileModel0, arrayList1, this.didIRecommend, ((boolean)1), this.latestCommentId);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("PostForListDTO(tableId=", this.tableId, ", postId=", this.postId);
        stringBuilder0.append(", title=");
        stringBuilder0.append(this.title);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", writerProfileId=");
        stringBuilder0.append(this.writerProfileId);
        stringBuilder0.append(", isCloseComment=");
        stringBuilder0.append(this.isCloseComment);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", postThumbnail=");
        stringBuilder0.append(this.postThumbnail);
        stringBuilder0.append(", contentSummary=");
        stringBuilder0.append(this.contentSummary);
        stringBuilder0.append(", table=");
        stringBuilder0.append(this.table);
        stringBuilder0.append(", writer=");
        stringBuilder0.append(this.writer);
        stringBuilder0.append(", bestComments=");
        stringBuilder0.append(this.bestComments);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", hiddenTypes=");
        stringBuilder0.append(this.hiddenTypes);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", latestCommentId=", this.latestCommentId, ")");
    }

    public static final void write$Self$app_prodRelease(PostForListDTO postForListDTO0, h h0, r r0) {
        l[] arr_l = PostForListDTO.$childSerializers;
        h0.encodeLongElement(r0, 0, postForListDTO0.tableId);
        h0.encodeStringElement(r0, 1, postForListDTO0.postId);
        h0.encodeStringElement(r0, 2, postForListDTO0.title);
        h0.encodeIntElement(r0, 3, postForListDTO0.commentCount);
        h0.encodeIntElement(r0, 4, postForListDTO0.recommendCount);
        h0.encodeStringElement(r0, 5, postForListDTO0.writerProfileId);
        h0.encodeBooleanElement(r0, 6, postForListDTO0.isCloseComment);
        h0.encodeSerializableElement(r0, 7, ((kotlinx.serialization.h)arr_l[7].getValue()), postForListDTO0.createdAt);
        h0.encodeBooleanElement(r0, 8, postForListDTO0.isNew);
        if(h0.shouldEncodeElementDefault(r0, 9) || postForListDTO0.postThumbnail != null) {
            h0.encodeNullableSerializableElement(r0, 9, ((kotlinx.serialization.h)arr_l[9].getValue()), postForListDTO0.postThumbnail);
        }
        h0.encodeSerializableElement(r0, 10, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, postForListDTO0.contentSummary);
        h0.encodeNullableSerializableElement(r0, 11, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, postForListDTO0.table);
        h0.encodeNullableSerializableElement(r0, 12, net.daum.android.cafe.v5.data.model.ProfileDTO..serializer.INSTANCE, postForListDTO0.writer);
        h0.encodeNullableSerializableElement(r0, 13, ((kotlinx.serialization.h)arr_l[13].getValue()), postForListDTO0.bestComments);
        h0.encodeBooleanElement(r0, 14, postForListDTO0.didIRecommend);
        if(h0.shouldEncodeElementDefault(r0, 15) || postForListDTO0.hiddenTypes != null) {
            h0.encodeNullableSerializableElement(r0, 15, net.daum.android.cafe.v5.data.model.HiddenTypesDTO..serializer.INSTANCE, postForListDTO0.hiddenTypes);
        }
        h0.encodeStringElement(r0, 16, postForListDTO0.latestCommentId);
    }
}

