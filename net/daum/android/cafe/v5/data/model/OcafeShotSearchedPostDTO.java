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
import net.daum.android.cafe.v5.domain.model.OcafeShotSearchPostModel;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002abB\u00AB\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\f\u001A\u00020\u0006\u0012\u0006\u0010\r\u001A\u00020\u0006\u0012\u0006\u0010\u000E\u001A\u00020\u0006\u0012\u0006\u0010\u000F\u001A\u00020\u0006\u0012\u0006\u0010\u0010\u001A\u00020\u0006\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0012\u0012\u0006\u0010\u0014\u001A\u00020\u000B\u0012\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u0012\f\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00060\u0018\u0012\u0006\u0010\u0019\u001A\u00020\u001A\u0012\u0006\u0010\u001B\u001A\u00020\u0006\u0012\u0006\u0010\u001C\u001A\u00020\u000B\u00A2\u0006\u0004\b\u001D\u0010\u001EB\u00D5\u0001\b\u0010\u0012\u0006\u0010\u001F\u001A\u00020\u0012\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0012\u0012\u0006\u0010\u0014\u001A\u00020\u000B\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u0012\u000E\u0010\u0017\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0018\u0012\b\u0010\u0019\u001A\u0004\u0018\u00010\u001A\u0012\b\u0010\u001B\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u001C\u001A\u00020\u000B\u0012\b\u0010 \u001A\u0004\u0018\u00010!\u00A2\u0006\u0004\b\u001D\u0010\"J\b\u0010>\u001A\u00020\u0002H\u0016J\t\u0010?\u001A\u00020\u0004H\u00C6\u0003J\t\u0010@\u001A\u00020\u0006H\u00C6\u0003J\t\u0010A\u001A\u00020\u0006H\u00C6\u0003J\t\u0010B\u001A\u00020\u0006H\u00C6\u0003J\t\u0010C\u001A\u00020\u0006H\u00C6\u0003J\u0010\u0010D\u001A\u0004\u0018\u00010\u000BH\u00C6\u0003\u00A2\u0006\u0002\u0010+J\t\u0010E\u001A\u00020\u0006H\u00C6\u0003J\t\u0010F\u001A\u00020\u0006H\u00C6\u0003J\t\u0010G\u001A\u00020\u0006H\u00C6\u0003J\t\u0010H\u001A\u00020\u0006H\u00C6\u0003J\t\u0010I\u001A\u00020\u0006H\u00C6\u0003J\t\u0010J\u001A\u00020\u0012H\u00C6\u0003J\t\u0010K\u001A\u00020\u0012H\u00C6\u0003J\t\u0010L\u001A\u00020\u000BH\u00C6\u0003J\u000B\u0010M\u001A\u0004\u0018\u00010\u0016H\u00C6\u0003J\u000F\u0010N\u001A\b\u0012\u0004\u0012\u00020\u00060\u0018H\u00C6\u0003J\t\u0010O\u001A\u00020\u001AH\u00C6\u0003J\t\u0010P\u001A\u00020\u0006H\u00C6\u0003J\t\u0010Q\u001A\u00020\u000BH\u00C6\u0003J\u00D6\u0001\u0010R\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\u00062\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000B2\b\b\u0002\u0010\f\u001A\u00020\u00062\b\b\u0002\u0010\r\u001A\u00020\u00062\b\b\u0002\u0010\u000E\u001A\u00020\u00062\b\b\u0002\u0010\u000F\u001A\u00020\u00062\b\b\u0002\u0010\u0010\u001A\u00020\u00062\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u00122\b\b\u0002\u0010\u0014\u001A\u00020\u000B2\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u00162\u000E\b\u0002\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00060\u00182\b\b\u0002\u0010\u0019\u001A\u00020\u001A2\b\b\u0002\u0010\u001B\u001A\u00020\u00062\b\b\u0002\u0010\u001C\u001A\u00020\u000BH\u00C6\u0001\u00A2\u0006\u0002\u0010SJ\u0013\u0010T\u001A\u00020\u000B2\b\u0010U\u001A\u0004\u0018\u00010VH\u00D6\u0003J\t\u0010W\u001A\u00020\u0012H\u00D6\u0001J\t\u0010X\u001A\u00020\u0006H\u00D6\u0001J%\u0010Y\u001A\u00020Z2\u0006\u0010[\u001A\u00020\u00002\u0006\u0010\\\u001A\u00020]2\u0006\u0010^\u001A\u00020_H\u0001\u00A2\u0006\u0002\b`R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010&R\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010&R\u0011\u0010\t\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010&R\u0015\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\n\n\u0002\u0010,\u001A\u0004\b*\u0010+R\u0011\u0010\f\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b-\u0010&R\u0011\u0010\r\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010&R\u0011\u0010\u000E\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010&R\u0011\u0010\u000F\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u0010&R\u0011\u0010\u0010\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b1\u0010&R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u00103R\u0011\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b4\u00103R\u0011\u0010\u0014\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u00106R\u0013\u0010\u0015\u001A\u0004\u0018\u00010\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b7\u00108R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00060\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b9\u0010:R\u0011\u0010\u0019\u001A\u00020\u001A\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010<R\u0011\u0010\u001B\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b=\u0010&R\u0011\u0010\u001C\u001A\u00020\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u00106\u00A8\u0006c"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchedPostDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OcafeShotSearchPostModel;", "tableId", "", "tableName", "", "tableImageUrl", "title", "content", "hasMoreContent", "", "postImageUrl", "postUrl", "tableUrl", "profileId", "nickname", "recommendCount", "", "commentCount", "didIRecommend", "postThumbnail", "Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "shots", "", "createdAt", "Ljava/time/OffsetDateTime;", "postId", "isNew", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/lang/String;Z)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/lang/String;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getTableName", "()Ljava/lang/String;", "getTableImageUrl", "getTitle", "getContent", "getHasMoreContent", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPostImageUrl", "getPostUrl", "getTableUrl", "getProfileId", "getNickname", "getRecommendCount", "()I", "getCommentCount", "getDidIRecommend", "()Z", "getPostThumbnail", "()Lnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;", "getShots", "()Ljava/util/List;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getPostId", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLnet/daum/android/cafe/v5/data/model/OcafePostThumbnailDTO;Ljava/util/List;Ljava/time/OffsetDateTime;Ljava/lang/String;Z)Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchedPostDTO;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeShotSearchedPostDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeShotSearchedPostDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchedPostDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeShotSearchedPostDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeShotSearchedPostDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeShotSearchedPostDTO", ocafeShotSearchedPostDTO$$serializer0, 19);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableName", false);
            pluginGeneratedSerialDescriptor0.addElement("tableImageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("hasMoreContent", false);
            pluginGeneratedSerialDescriptor0.addElement("postImageUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("postUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("tableUrl", false);
            pluginGeneratedSerialDescriptor0.addElement("profileId", false);
            pluginGeneratedSerialDescriptor0.addElement("nickname", false);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", false);
            pluginGeneratedSerialDescriptor0.addElement("commentCount", false);
            pluginGeneratedSerialDescriptor0.addElement("didIRecommend", false);
            pluginGeneratedSerialDescriptor0.addElement("postThumbnail", true);
            pluginGeneratedSerialDescriptor0.addElement("shots", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OcafeShotSearchedPostDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I8.a.getNullable(i.INSTANCE), I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, S.INSTANCE, S.INSTANCE, i.INSTANCE, I8.a.getNullable(((b)arr_l[14].getValue())), arr_l[15].getValue(), arr_l[16].getValue(), I0.INSTANCE, i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeShotSearchedPostDTO deserialize(j j0) {
            long v6;
            OcafePostThumbnailDTO ocafePostThumbnailDTO1;
            String s18;
            Boolean boolean1;
            String s17;
            int v5;
            int v4;
            int v3;
            String s16;
            String s15;
            String s14;
            String s13;
            String s12;
            boolean z2;
            boolean z1;
            String s11;
            String s10;
            String s9;
            List list1;
            OffsetDateTime offsetDateTime0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeShotSearchedPostDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                String s3 = f0.decodeStringElement(r0, 4);
                Boolean boolean0 = (Boolean)f0.decodeNullableSerializableElement(r0, 5, i.INSTANCE, null);
                String s4 = f0.decodeStringElement(r0, 6);
                String s5 = f0.decodeStringElement(r0, 7);
                String s6 = f0.decodeStringElement(r0, 8);
                String s7 = f0.decodeStringElement(r0, 9);
                String s8 = f0.decodeStringElement(r0, 10);
                int v1 = f0.decodeIntElement(r0, 11);
                int v2 = f0.decodeIntElement(r0, 12);
                boolean z = f0.decodeBooleanElement(r0, 13);
                OcafePostThumbnailDTO ocafePostThumbnailDTO0 = (OcafePostThumbnailDTO)f0.decodeNullableSerializableElement(r0, 14, ((kotlinx.serialization.a)arr_l[14].getValue()), null);
                List list0 = (List)f0.decodeSerializableElement(r0, 15, ((kotlinx.serialization.a)arr_l[15].getValue()), null);
                offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 16, ((kotlinx.serialization.a)arr_l[16].getValue()), null);
                list1 = list0;
                s9 = f0.decodeStringElement(r0, 17);
                s10 = s1;
                s11 = s2;
                z1 = f0.decodeBooleanElement(r0, 18);
                z2 = z;
                s12 = s8;
                s13 = s7;
                s14 = s5;
                s15 = s4;
                s16 = s6;
                v3 = v1;
                v4 = v2;
                v5 = 0x7FFFF;
                s17 = s;
                boolean1 = boolean0;
                s18 = s3;
                ocafePostThumbnailDTO1 = ocafePostThumbnailDTO0;
                v6 = v;
            }
            else {
                List list2 = null;
                OcafePostThumbnailDTO ocafePostThumbnailDTO2 = null;
                OffsetDateTime offsetDateTime1 = null;
                String s19 = null;
                String s20 = null;
                String s21 = null;
                String s22 = null;
                String s23 = null;
                String s24 = null;
                String s25 = null;
                String s26 = null;
                int v7 = 0;
                boolean z3 = false;
                int v8 = 0;
                int v9 = 0;
                long v10 = 0L;
                String s27 = null;
                String s28 = null;
                boolean z4 = false;
                Boolean boolean2 = null;
                boolean z5 = true;
                while(z5) {
                    int v11 = f0.decodeElementIndex(r0);
                    switch(v11) {
                        case -1: {
                            z5 = false;
                            break;
                        }
                        case 0: {
                            v10 = f0.decodeLongElement(r0, 0);
                            v7 |= 1;
                            break;
                        }
                        case 1: {
                            s27 = f0.decodeStringElement(r0, 1);
                            v7 |= 2;
                            break;
                        }
                        case 2: {
                            s28 = f0.decodeStringElement(r0, 2);
                            v7 |= 4;
                            break;
                        }
                        case 3: {
                            s19 = f0.decodeStringElement(r0, 3);
                            v7 |= 8;
                            break;
                        }
                        case 4: {
                            s20 = f0.decodeStringElement(r0, 4);
                            v7 |= 16;
                            break;
                        }
                        case 5: {
                            boolean2 = (Boolean)f0.decodeNullableSerializableElement(r0, 5, i.INSTANCE, boolean2);
                            v7 |= 0x20;
                            break;
                        }
                        case 6: {
                            s21 = f0.decodeStringElement(r0, 6);
                            v7 |= 0x40;
                            break;
                        }
                        case 7: {
                            s22 = f0.decodeStringElement(r0, 7);
                            v7 |= 0x80;
                            break;
                        }
                        case 8: {
                            s23 = f0.decodeStringElement(r0, 8);
                            v7 |= 0x100;
                            break;
                        }
                        case 9: {
                            s24 = f0.decodeStringElement(r0, 9);
                            v7 |= 0x200;
                            break;
                        }
                        case 10: {
                            s25 = f0.decodeStringElement(r0, 10);
                            v7 |= 0x400;
                            break;
                        }
                        case 11: {
                            v8 = f0.decodeIntElement(r0, 11);
                            v7 |= 0x800;
                            break;
                        }
                        case 12: {
                            v9 = f0.decodeIntElement(r0, 12);
                            v7 |= 0x1000;
                            break;
                        }
                        case 13: {
                            z3 = f0.decodeBooleanElement(r0, 13);
                            v7 |= 0x2000;
                            break;
                        }
                        case 14: {
                            ocafePostThumbnailDTO2 = (OcafePostThumbnailDTO)f0.decodeNullableSerializableElement(r0, 14, ((kotlinx.serialization.a)arr_l[14].getValue()), ocafePostThumbnailDTO2);
                            v7 |= 0x4000;
                            break;
                        }
                        case 15: {
                            list2 = (List)f0.decodeSerializableElement(r0, 15, ((kotlinx.serialization.a)arr_l[15].getValue()), list2);
                            v7 |= 0x8000;
                            break;
                        }
                        case 16: {
                            offsetDateTime1 = (OffsetDateTime)f0.decodeSerializableElement(r0, 16, ((kotlinx.serialization.a)arr_l[16].getValue()), offsetDateTime1);
                            v7 |= 0x10000;
                            break;
                        }
                        case 17: {
                            s26 = f0.decodeStringElement(r0, 17);
                            v7 |= 0x20000;
                            break;
                        }
                        case 18: {
                            z4 = f0.decodeBooleanElement(r0, 18);
                            v7 |= 0x40000;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v11);
                        }
                    }
                }
                v5 = v7;
                list1 = list2;
                ocafePostThumbnailDTO1 = ocafePostThumbnailDTO2;
                z1 = z4;
                boolean1 = boolean2;
                offsetDateTime0 = offsetDateTime1;
                s17 = s27;
                s10 = s28;
                s11 = s19;
                s18 = s20;
                s15 = s21;
                s14 = s22;
                s16 = s23;
                s13 = s24;
                s12 = s25;
                z2 = z3;
                s9 = s26;
                v3 = v8;
                v4 = v9;
                v6 = v10;
            }
            f0.endStructure(r0);
            return new OcafeShotSearchedPostDTO(v5, v6, s17, s10, s11, s18, boolean1, s15, s14, s16, s13, s12, v3, v4, z2, ocafePostThumbnailDTO1, list1, offsetDateTime0, s9, z1, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeShotSearchedPostDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeShotSearchedPostDTO ocafeShotSearchedPostDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeShotSearchedPostDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeShotSearchedPostDTO.write$Self$app_prodRelease(ocafeShotSearchedPostDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchedPostDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeShotSearchedPostDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String content;
    private final OffsetDateTime createdAt;
    private final boolean didIRecommend;
    private final Boolean hasMoreContent;
    private final boolean isNew;
    private final String nickname;
    private final String postId;
    private final String postImageUrl;
    private final OcafePostThumbnailDTO postThumbnail;
    private final String postUrl;
    private final String profileId;
    private final int recommendCount;
    private final List shots;
    private final long tableId;
    private final String tableImageUrl;
    private final String tableName;
    private final String tableUrl;
    private final String title;

    static {
        OcafeShotSearchedPostDTO.Companion = new Companion(null);
        OcafeShotSearchedPostDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(27);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a0);
        net.daum.android.cafe.v5.data.model.a a1 = new net.daum.android.cafe.v5.data.model.a(28);
        l l1 = n.lazy(LazyThreadSafetyMode.PUBLICATION, a1);
        net.daum.android.cafe.v5.data.model.a a2 = new net.daum.android.cafe.v5.data.model.a(29);
        OcafeShotSearchedPostDTO.$childSerializers = new l[]{null, null, null, null, null, null, null, null, null, null, null, null, null, null, l0, l1, n.lazy(LazyThreadSafetyMode.PUBLICATION, a2), null, null};
    }

    public OcafeShotSearchedPostDTO(int v, long v1, String s, String s1, String s2, String s3, Boolean boolean0, String s4, String s5, String s6, String s7, String s8, int v2, int v3, boolean z, OcafePostThumbnailDTO ocafePostThumbnailDTO0, List list0, OffsetDateTime offsetDateTime0, String s9, boolean z1, D0 d00) {
        if(0x7BFFF != (v & 0x7BFFF)) {
            t0.throwMissingFieldException(v, 0x7BFFF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.tableName = s;
        this.tableImageUrl = s1;
        this.title = s2;
        this.content = s3;
        this.hasMoreContent = boolean0;
        this.postImageUrl = s4;
        this.postUrl = s5;
        this.tableUrl = s6;
        this.profileId = s7;
        this.nickname = s8;
        this.recommendCount = v2;
        this.commentCount = v3;
        this.didIRecommend = z;
        this.postThumbnail = (v & 0x4000) == 0 ? null : ocafePostThumbnailDTO0;
        this.shots = list0;
        this.createdAt = offsetDateTime0;
        this.postId = s9;
        this.isNew = z1;
    }

    public OcafeShotSearchedPostDTO(long v, String s, String s1, String s2, String s3, Boolean boolean0, String s4, String s5, String s6, String s7, String s8, int v1, int v2, boolean z, OcafePostThumbnailDTO ocafePostThumbnailDTO0, List list0, OffsetDateTime offsetDateTime0, String s9, boolean z1) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableImageUrl");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "content");
        A.checkNotNullParameter(s4, "postImageUrl");
        A.checkNotNullParameter(s5, "postUrl");
        A.checkNotNullParameter(s6, "tableUrl");
        A.checkNotNullParameter(s7, "profileId");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s9, "postId");
        super();
        this.tableId = v;
        this.tableName = s;
        this.tableImageUrl = s1;
        this.title = s2;
        this.content = s3;
        this.hasMoreContent = boolean0;
        this.postImageUrl = s4;
        this.postUrl = s5;
        this.tableUrl = s6;
        this.profileId = s7;
        this.nickname = s8;
        this.recommendCount = v1;
        this.commentCount = v2;
        this.didIRecommend = z;
        this.postThumbnail = ocafePostThumbnailDTO0;
        this.shots = list0;
        this.createdAt = offsetDateTime0;
        this.postId = s9;
        this.isNew = z1;
    }

    public OcafeShotSearchedPostDTO(long v, String s, String s1, String s2, String s3, Boolean boolean0, String s4, String s5, String s6, String s7, String s8, int v1, int v2, boolean z, OcafePostThumbnailDTO ocafePostThumbnailDTO0, List list0, OffsetDateTime offsetDateTime0, String s9, boolean z1, int v3, s s10) {
        this(v, s, s1, s2, s3, boolean0, s4, s5, s6, s7, s8, v1, v2, z, ((v3 & 0x4000) == 0 ? ocafePostThumbnailDTO0 : null), list0, offsetDateTime0, s9, z1);
    }

    private static final b _childSerializers$_anonymous_() {
        return new Tb.n();
    }

    private static final b _childSerializers$_anonymous_$0() {
        return new kotlinx.serialization.internal.f(I0.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$1() {
        return new o();
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component10() {
        return this.profileId;
    }

    public final String component11() {
        return this.nickname;
    }

    public final int component12() {
        return this.recommendCount;
    }

    public final int component13() {
        return this.commentCount;
    }

    public final boolean component14() {
        return this.didIRecommend;
    }

    public final OcafePostThumbnailDTO component15() {
        return this.postThumbnail;
    }

    public final List component16() {
        return this.shots;
    }

    public final OffsetDateTime component17() {
        return this.createdAt;
    }

    public final String component18() {
        return this.postId;
    }

    public final boolean component19() {
        return this.isNew;
    }

    public final String component2() {
        return this.tableName;
    }

    public final String component3() {
        return this.tableImageUrl;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.content;
    }

    public final Boolean component6() {
        return this.hasMoreContent;
    }

    public final String component7() {
        return this.postImageUrl;
    }

    public final String component8() {
        return this.postUrl;
    }

    public final String component9() {
        return this.tableUrl;
    }

    public final OcafeShotSearchedPostDTO copy(long v, String s, String s1, String s2, String s3, Boolean boolean0, String s4, String s5, String s6, String s7, String s8, int v1, int v2, boolean z, OcafePostThumbnailDTO ocafePostThumbnailDTO0, List list0, OffsetDateTime offsetDateTime0, String s9, boolean z1) {
        A.checkNotNullParameter(s, "tableName");
        A.checkNotNullParameter(s1, "tableImageUrl");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "content");
        A.checkNotNullParameter(s4, "postImageUrl");
        A.checkNotNullParameter(s5, "postUrl");
        A.checkNotNullParameter(s6, "tableUrl");
        A.checkNotNullParameter(s7, "profileId");
        A.checkNotNullParameter(s8, "nickname");
        A.checkNotNullParameter(list0, "shots");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        A.checkNotNullParameter(s9, "postId");
        return new OcafeShotSearchedPostDTO(v, s, s1, s2, s3, boolean0, s4, s5, s6, s7, s8, v1, v2, z, ocafePostThumbnailDTO0, list0, offsetDateTime0, s9, z1);
    }

    public static OcafeShotSearchedPostDTO copy$default(OcafeShotSearchedPostDTO ocafeShotSearchedPostDTO0, long v, String s, String s1, String s2, String s3, Boolean boolean0, String s4, String s5, String s6, String s7, String s8, int v1, int v2, boolean z, OcafePostThumbnailDTO ocafePostThumbnailDTO0, List list0, OffsetDateTime offsetDateTime0, String s9, boolean z1, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : ocafeShotSearchedPostDTO0.tableId;
        String s10 = (v3 & 2) == 0 ? s : ocafeShotSearchedPostDTO0.tableName;
        String s11 = (v3 & 4) == 0 ? s1 : ocafeShotSearchedPostDTO0.tableImageUrl;
        String s12 = (v3 & 8) == 0 ? s2 : ocafeShotSearchedPostDTO0.title;
        String s13 = (v3 & 16) == 0 ? s3 : ocafeShotSearchedPostDTO0.content;
        Boolean boolean1 = (v3 & 0x20) == 0 ? boolean0 : ocafeShotSearchedPostDTO0.hasMoreContent;
        String s14 = (v3 & 0x40) == 0 ? s4 : ocafeShotSearchedPostDTO0.postImageUrl;
        String s15 = (v3 & 0x80) == 0 ? s5 : ocafeShotSearchedPostDTO0.postUrl;
        String s16 = (v3 & 0x100) == 0 ? s6 : ocafeShotSearchedPostDTO0.tableUrl;
        String s17 = (v3 & 0x200) == 0 ? s7 : ocafeShotSearchedPostDTO0.profileId;
        String s18 = (v3 & 0x400) == 0 ? s8 : ocafeShotSearchedPostDTO0.nickname;
        int v5 = (v3 & 0x800) == 0 ? v1 : ocafeShotSearchedPostDTO0.recommendCount;
        int v6 = (v3 & 0x1000) == 0 ? v2 : ocafeShotSearchedPostDTO0.commentCount;
        boolean z2 = (v3 & 0x2000) == 0 ? z : ocafeShotSearchedPostDTO0.didIRecommend;
        OcafePostThumbnailDTO ocafePostThumbnailDTO1 = (v3 & 0x4000) == 0 ? ocafePostThumbnailDTO0 : ocafeShotSearchedPostDTO0.postThumbnail;
        List list1 = (v3 & 0x8000) == 0 ? list0 : ocafeShotSearchedPostDTO0.shots;
        OffsetDateTime offsetDateTime1 = (v3 & 0x10000) == 0 ? offsetDateTime0 : ocafeShotSearchedPostDTO0.createdAt;
        String s19 = (v3 & 0x20000) == 0 ? s9 : ocafeShotSearchedPostDTO0.postId;
        return (v3 & 0x40000) == 0 ? ocafeShotSearchedPostDTO0.copy(v4, s10, s11, s12, s13, boolean1, s14, s15, s16, s17, s18, v5, v6, z2, ocafePostThumbnailDTO1, list1, offsetDateTime1, s19, z1) : ocafeShotSearchedPostDTO0.copy(v4, s10, s11, s12, s13, boolean1, s14, s15, s16, s17, s18, v5, v6, z2, ocafePostThumbnailDTO1, list1, offsetDateTime1, s19, ocafeShotSearchedPostDTO0.isNew);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OcafeShotSearchedPostDTO)) {
            return false;
        }
        if(this.tableId != ((OcafeShotSearchedPostDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.tableName, ((OcafeShotSearchedPostDTO)object0).tableName)) {
            return false;
        }
        if(!A.areEqual(this.tableImageUrl, ((OcafeShotSearchedPostDTO)object0).tableImageUrl)) {
            return false;
        }
        if(!A.areEqual(this.title, ((OcafeShotSearchedPostDTO)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((OcafeShotSearchedPostDTO)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.hasMoreContent, ((OcafeShotSearchedPostDTO)object0).hasMoreContent)) {
            return false;
        }
        if(!A.areEqual(this.postImageUrl, ((OcafeShotSearchedPostDTO)object0).postImageUrl)) {
            return false;
        }
        if(!A.areEqual(this.postUrl, ((OcafeShotSearchedPostDTO)object0).postUrl)) {
            return false;
        }
        if(!A.areEqual(this.tableUrl, ((OcafeShotSearchedPostDTO)object0).tableUrl)) {
            return false;
        }
        if(!A.areEqual(this.profileId, ((OcafeShotSearchedPostDTO)object0).profileId)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((OcafeShotSearchedPostDTO)object0).nickname)) {
            return false;
        }
        if(this.recommendCount != ((OcafeShotSearchedPostDTO)object0).recommendCount) {
            return false;
        }
        if(this.commentCount != ((OcafeShotSearchedPostDTO)object0).commentCount) {
            return false;
        }
        if(this.didIRecommend != ((OcafeShotSearchedPostDTO)object0).didIRecommend) {
            return false;
        }
        if(!A.areEqual(this.postThumbnail, ((OcafeShotSearchedPostDTO)object0).postThumbnail)) {
            return false;
        }
        if(!A.areEqual(this.shots, ((OcafeShotSearchedPostDTO)object0).shots)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((OcafeShotSearchedPostDTO)object0).createdAt)) {
            return false;
        }
        return A.areEqual(this.postId, ((OcafeShotSearchedPostDTO)object0).postId) ? this.isNew == ((OcafeShotSearchedPostDTO)object0).isNew : false;
    }

    public final int getCommentCount() {
        return this.commentCount;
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

    public final Boolean getHasMoreContent() {
        return this.hasMoreContent;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getPostImageUrl() {
        return this.postImageUrl;
    }

    public final OcafePostThumbnailDTO getPostThumbnail() {
        return this.postThumbnail;
    }

    public final String getPostUrl() {
        return this.postUrl;
    }

    public final String getProfileId() {
        return this.profileId;
    }

    public final int getRecommendCount() {
        return this.recommendCount;
    }

    public final List getShots() {
        return this.shots;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTableImageUrl() {
        return this.tableImageUrl;
    }

    public final String getTableName() {
        return this.tableName;
    }

    public final String getTableUrl() {
        return this.tableUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(j0.c(this.commentCount, j0.c(this.recommendCount, j0.e(j0.e(j0.e(j0.e(j0.e((j0.e(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.tableName), 0x1F, this.tableImageUrl), 0x1F, this.title), 0x1F, this.content) + (this.hasMoreContent == null ? 0 : this.hasMoreContent.hashCode())) * 0x1F, 0x1F, this.postImageUrl), 0x1F, this.postUrl), 0x1F, this.tableUrl), 0x1F, this.profileId), 0x1F, this.nickname), 0x1F), 0x1F), 0x1F, this.didIRecommend);
        OcafePostThumbnailDTO ocafePostThumbnailDTO0 = this.postThumbnail;
        if(ocafePostThumbnailDTO0 != null) {
            v = ocafePostThumbnailDTO0.hashCode();
        }
        return Boolean.hashCode(this.isNew) + j0.e(z.c(this.createdAt, j0.i(this.shots, (v1 + v) * 0x1F, 0x1F), 0x1F), 0x1F, this.postId);
    }

    public final boolean isNew() {
        return this.isNew;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OcafeShotSearchPostModel toModel() {
        boolean z = this.hasMoreContent == null ? false : this.hasMoreContent.booleanValue();
        return this.postThumbnail == null ? new OcafeShotSearchPostModel(this.tableId, this.tableName, this.tableImageUrl, this.title, this.content, z, this.postImageUrl, this.postUrl, this.tableUrl, this.profileId, this.nickname, this.recommendCount, this.commentCount, this.didIRecommend, null, this.shots, this.createdAt, this.postId, this.isNew) : new OcafeShotSearchPostModel(this.tableId, this.tableName, this.tableImageUrl, this.title, this.content, z, this.postImageUrl, this.postUrl, this.tableUrl, this.profileId, this.nickname, this.recommendCount, this.commentCount, this.didIRecommend, this.postThumbnail.toModel(), this.shots, this.createdAt, this.postId, this.isNew);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("OcafeShotSearchedPostDTO(tableId=", this.tableId, ", tableName=", this.tableName);
        z.z(stringBuilder0, ", tableImageUrl=", this.tableImageUrl, ", title=", this.title);
        stringBuilder0.append(", content=");
        stringBuilder0.append(this.content);
        stringBuilder0.append(", hasMoreContent=");
        stringBuilder0.append(this.hasMoreContent);
        z.z(stringBuilder0, ", postImageUrl=", this.postImageUrl, ", postUrl=", this.postUrl);
        z.z(stringBuilder0, ", tableUrl=", this.tableUrl, ", profileId=", this.profileId);
        stringBuilder0.append(", nickname=");
        stringBuilder0.append(this.nickname);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", postThumbnail=");
        stringBuilder0.append(this.postThumbnail);
        stringBuilder0.append(", shots=");
        stringBuilder0.append(this.shots);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.postId);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(OcafeShotSearchedPostDTO ocafeShotSearchedPostDTO0, h h0, r r0) {
        l[] arr_l = OcafeShotSearchedPostDTO.$childSerializers;
        h0.encodeLongElement(r0, 0, ocafeShotSearchedPostDTO0.tableId);
        h0.encodeStringElement(r0, 1, ocafeShotSearchedPostDTO0.tableName);
        h0.encodeStringElement(r0, 2, ocafeShotSearchedPostDTO0.tableImageUrl);
        h0.encodeStringElement(r0, 3, ocafeShotSearchedPostDTO0.title);
        h0.encodeStringElement(r0, 4, ocafeShotSearchedPostDTO0.content);
        h0.encodeNullableSerializableElement(r0, 5, i.INSTANCE, ocafeShotSearchedPostDTO0.hasMoreContent);
        h0.encodeStringElement(r0, 6, ocafeShotSearchedPostDTO0.postImageUrl);
        h0.encodeStringElement(r0, 7, ocafeShotSearchedPostDTO0.postUrl);
        h0.encodeStringElement(r0, 8, ocafeShotSearchedPostDTO0.tableUrl);
        h0.encodeStringElement(r0, 9, ocafeShotSearchedPostDTO0.profileId);
        h0.encodeStringElement(r0, 10, ocafeShotSearchedPostDTO0.nickname);
        h0.encodeIntElement(r0, 11, ocafeShotSearchedPostDTO0.recommendCount);
        h0.encodeIntElement(r0, 12, ocafeShotSearchedPostDTO0.commentCount);
        h0.encodeBooleanElement(r0, 13, ocafeShotSearchedPostDTO0.didIRecommend);
        if(h0.shouldEncodeElementDefault(r0, 14) || ocafeShotSearchedPostDTO0.postThumbnail != null) {
            h0.encodeNullableSerializableElement(r0, 14, ((kotlinx.serialization.h)arr_l[14].getValue()), ocafeShotSearchedPostDTO0.postThumbnail);
        }
        h0.encodeSerializableElement(r0, 15, ((kotlinx.serialization.h)arr_l[15].getValue()), ocafeShotSearchedPostDTO0.shots);
        h0.encodeSerializableElement(r0, 16, ((kotlinx.serialization.h)arr_l[16].getValue()), ocafeShotSearchedPostDTO0.createdAt);
        h0.encodeStringElement(r0, 17, ocafeShotSearchedPostDTO0.postId);
        h0.encodeBooleanElement(r0, 18, ocafeShotSearchedPostDTO0.isNew);
    }
}

