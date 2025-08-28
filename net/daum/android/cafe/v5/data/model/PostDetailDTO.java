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
import net.daum.android.cafe.v5.domain.model.PostDetailModel;
import net.daum.android.cafe.v5.domain.model.PostStatusModel;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002EFBk\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u000E\b\u0002\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u0006\u0010\r\u001A\u00020\u000E\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0011\u001A\u00020\n\u0012\b\b\u0002\u0010\u0012\u001A\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\u0004\b\u0015\u0010\u0016B\u0085\u0001\b\u0010\u0012\u0006\u0010\u0017\u001A\u00020\u0013\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u000E\u0010\u000B\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001A\u00020\n\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0013\u0012\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019\u00A2\u0006\u0004\b\u0015\u0010\u001AJ\b\u0010+\u001A\u00020\u0002H\u0016J\t\u0010,\u001A\u00020\u0004H\u00C6\u0003J\t\u0010-\u001A\u00020\u0006H\u00C6\u0003J\t\u0010.\u001A\u00020\u0006H\u00C6\u0003J\t\u0010/\u001A\u00020\u0006H\u00C6\u0003J\t\u00100\u001A\u00020\nH\u00C6\u0003J\u000F\u00101\u001A\b\u0012\u0004\u0012\u00020\u00060\fH\u00C6\u0003J\t\u00102\u001A\u00020\u000EH\u00C6\u0003J\t\u00103\u001A\u00020\u0010H\u00C6\u0003J\t\u00104\u001A\u00020\nH\u00C6\u0003J\t\u00105\u001A\u00020\u0013H\u00C6\u0003J\t\u00106\u001A\u00020\u0013H\u00C6\u0003J}\u00107\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\n2\u000E\b\u0002\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00060\f2\b\b\u0002\u0010\r\u001A\u00020\u000E2\b\b\u0002\u0010\u000F\u001A\u00020\u00102\b\b\u0002\u0010\u0011\u001A\u00020\n2\b\b\u0002\u0010\u0012\u001A\u00020\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u0013H\u00C6\u0001J\u0013\u00108\u001A\u00020\n2\b\u00109\u001A\u0004\u0018\u00010:H\u00D6\u0003J\t\u0010;\u001A\u00020\u0013H\u00D6\u0001J\t\u0010<\u001A\u00020\u0006H\u00D6\u0001J%\u0010=\u001A\u00020>2\u0006\u0010?\u001A\u00020\u00002\u0006\u0010@\u001A\u00020A2\u0006\u0010B\u001A\u00020CH\u0001\u00A2\u0006\u0002\bDR\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001ER\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001ER\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\t\u0010!R\u0017\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\u00060\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\r\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0011\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010!R\u0011\u0010\u0012\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0011\u0010\u0014\u001A\u00020\u0013\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010)\u00A8\u0006G"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostDetailDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/PostDetailModel;", "tableId", "", "postId", "", "title", "writerProfileId", "isCloseComment", "", "options", "", "status", "Lnet/daum/android/cafe/v5/data/model/PostStatusDTO;", "createdAt", "Ljava/time/OffsetDateTime;", "isNew", "commentCount", "", "recommendCount", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lnet/daum/android/cafe/v5/data/model/PostStatusDTO;Ljava/time/OffsetDateTime;ZII)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lnet/daum/android/cafe/v5/data/model/PostStatusDTO;Ljava/time/OffsetDateTime;ZIILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getTitle", "getWriterProfileId", "()Z", "getOptions", "()Ljava/util/List;", "getStatus", "()Lnet/daum/android/cafe/v5/data/model/PostStatusDTO;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getCommentCount", "()I", "getRecommendCount", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class PostDetailDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/PostDetailDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/PostDetailDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer postDetailDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = postDetailDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.PostDetailDTO", postDetailDTO$$serializer0, 11);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("writerProfileId", false);
            pluginGeneratedSerialDescriptor0.addElement("isCloseComment", false);
            pluginGeneratedSerialDescriptor0.addElement("options", true);
            pluginGeneratedSerialDescriptor0.addElement("status", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("isNew", false);
            pluginGeneratedSerialDescriptor0.addElement("commentCount", true);
            pluginGeneratedSerialDescriptor0.addElement("recommendCount", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = PostDetailDTO.$childSerializers;
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, i.INSTANCE, arr_l[5].getValue(), PostStatusDTO.Companion, arr_l[7].getValue(), i.INSTANCE, S.INSTANCE, S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final PostDetailDTO deserialize(j j0) {
            long v6;
            List list1;
            int v5;
            String s5;
            boolean z3;
            boolean z2;
            String s4;
            PostStatusDTO postStatusDTO1;
            int v4;
            int v3;
            String s3;
            OffsetDateTime offsetDateTime1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = PostDetailDTO.$childSerializers;
            int v = 0;
            if(f0.decodeSequentially()) {
                long v1 = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                String s2 = f0.decodeStringElement(r0, 3);
                boolean z = f0.decodeBooleanElement(r0, 4);
                List list0 = (List)f0.decodeSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), null);
                PostStatusDTO postStatusDTO0 = (PostStatusDTO)f0.decodeSerializableElement(r0, 6, PostStatusDTO.Companion, null);
                OffsetDateTime offsetDateTime0 = (OffsetDateTime)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), null);
                boolean z1 = f0.decodeBooleanElement(r0, 8);
                int v2 = f0.decodeIntElement(r0, 9);
                offsetDateTime1 = offsetDateTime0;
                s3 = s;
                v3 = f0.decodeIntElement(r0, 10);
                v4 = v2;
                postStatusDTO1 = postStatusDTO0;
                s4 = s2;
                z2 = z1;
                z3 = z;
                s5 = s1;
                v5 = 0x7FF;
                list1 = list0;
                v6 = v1;
            }
            else {
                int v7 = 0;
                OffsetDateTime offsetDateTime2 = null;
                PostStatusDTO postStatusDTO2 = null;
                List list2 = null;
                String s6 = null;
                String s7 = null;
                String s8 = null;
                long v8 = 0L;
                int v9 = 0;
                boolean z4 = false;
                boolean z5 = false;
                boolean z6 = true;
                while(z6) {
                    int v10 = f0.decodeElementIndex(r0);
                    switch(v10) {
                        case -1: {
                            z6 = false;
                            break;
                        }
                        case 0: {
                            v8 = f0.decodeLongElement(r0, 0);
                            v |= 1;
                            break;
                        }
                        case 1: {
                            s6 = f0.decodeStringElement(r0, 1);
                            v |= 2;
                            break;
                        }
                        case 2: {
                            s7 = f0.decodeStringElement(r0, 2);
                            v |= 4;
                            break;
                        }
                        case 3: {
                            s8 = f0.decodeStringElement(r0, 3);
                            v |= 8;
                            break;
                        }
                        case 4: {
                            z5 = f0.decodeBooleanElement(r0, 4);
                            v |= 16;
                            break;
                        }
                        case 5: {
                            list2 = (List)f0.decodeSerializableElement(r0, 5, ((kotlinx.serialization.a)arr_l[5].getValue()), list2);
                            v |= 0x20;
                            break;
                        }
                        case 6: {
                            postStatusDTO2 = (PostStatusDTO)f0.decodeSerializableElement(r0, 6, PostStatusDTO.Companion, postStatusDTO2);
                            v |= 0x40;
                            break;
                        }
                        case 7: {
                            offsetDateTime2 = (OffsetDateTime)f0.decodeSerializableElement(r0, 7, ((kotlinx.serialization.a)arr_l[7].getValue()), offsetDateTime2);
                            v |= 0x80;
                            break;
                        }
                        case 8: {
                            z4 = f0.decodeBooleanElement(r0, 8);
                            v |= 0x100;
                            break;
                        }
                        case 9: {
                            v9 = f0.decodeIntElement(r0, 9);
                            v |= 0x200;
                            break;
                        }
                        case 10: {
                            v7 = f0.decodeIntElement(r0, 10);
                            v |= 0x400;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v10);
                        }
                    }
                }
                v3 = v7;
                offsetDateTime1 = offsetDateTime2;
                postStatusDTO1 = postStatusDTO2;
                list1 = list2;
                v5 = v;
                v4 = v9;
                z2 = z4;
                z3 = z5;
                s3 = s6;
                s5 = s7;
                s4 = s8;
                v6 = v8;
            }
            f0.endStructure(r0);
            return new PostDetailDTO(v5, v6, s3, s5, s4, z3, list1, postStatusDTO1, offsetDateTime1, z2, v4, v3, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((PostDetailDTO)object0));
        }

        public final void serialize(J8.l l0, PostDetailDTO postDetailDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(postDetailDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            PostDetailDTO.write$Self$app_prodRelease(postDetailDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostDetailDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/PostDetailDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final OffsetDateTime createdAt;
    private final boolean isCloseComment;
    private final boolean isNew;
    private final List options;
    private final String postId;
    private final int recommendCount;
    private final PostStatusDTO status;
    private final long tableId;
    private final String title;
    private final String writerProfileId;

    static {
        PostDetailDTO.Companion = new Companion(null);
        PostDetailDTO.$stable = 8;
        c c0 = new c(2);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c0);
        c c1 = new c(3);
        PostDetailDTO.$childSerializers = new l[]{null, null, null, null, null, l0, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, c1), null, null, null};
    }

    public PostDetailDTO(int v, long v1, String s, String s1, String s2, boolean z, List list0, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, boolean z1, int v2, int v3, D0 d00) {
        if(0x1DF != (v & 0x1DF)) {
            t0.throwMissingFieldException(v, 0x1DF, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.postId = s;
        this.title = s1;
        this.writerProfileId = s2;
        this.isCloseComment = z;
        this.options = (v & 0x20) == 0 ? h0.emptyList() : list0;
        this.status = postStatusDTO0;
        this.createdAt = offsetDateTime0;
        this.isNew = z1;
        this.commentCount = (v & 0x200) == 0 ? 0 : v2;
        if((v & 0x400) == 0) {
            this.recommendCount = 0;
            return;
        }
        this.recommendCount = v3;
    }

    public PostDetailDTO(long v, String s, String s1, String s2, boolean z, List list0, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, boolean z1, int v1, int v2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(postStatusDTO0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        super();
        this.tableId = v;
        this.postId = s;
        this.title = s1;
        this.writerProfileId = s2;
        this.isCloseComment = z;
        this.options = list0;
        this.status = postStatusDTO0;
        this.createdAt = offsetDateTime0;
        this.isNew = z1;
        this.commentCount = v1;
        this.recommendCount = v2;
    }

    public PostDetailDTO(long v, String s, String s1, String s2, boolean z, List list0, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, boolean z1, int v1, int v2, int v3, s s3) {
        this(v, s, s1, s2, z, ((v3 & 0x20) == 0 ? list0 : h0.emptyList()), postStatusDTO0, offsetDateTime0, z1, ((v3 & 0x200) == 0 ? v1 : 0), ((v3 & 0x400) == 0 ? v2 : 0));
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(I0.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$0() {
        return new o();
    }

    public final long component1() {
        return this.tableId;
    }

    public final int component10() {
        return this.commentCount;
    }

    public final int component11() {
        return this.recommendCount;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.writerProfileId;
    }

    public final boolean component5() {
        return this.isCloseComment;
    }

    public final List component6() {
        return this.options;
    }

    public final PostStatusDTO component7() {
        return this.status;
    }

    public final OffsetDateTime component8() {
        return this.createdAt;
    }

    public final boolean component9() {
        return this.isNew;
    }

    public final PostDetailDTO copy(long v, String s, String s1, String s2, boolean z, List list0, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, boolean z1, int v1, int v2) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "title");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(postStatusDTO0, "status");
        A.checkNotNullParameter(offsetDateTime0, "createdAt");
        return new PostDetailDTO(v, s, s1, s2, z, list0, postStatusDTO0, offsetDateTime0, z1, v1, v2);
    }

    public static PostDetailDTO copy$default(PostDetailDTO postDetailDTO0, long v, String s, String s1, String s2, boolean z, List list0, PostStatusDTO postStatusDTO0, OffsetDateTime offsetDateTime0, boolean z1, int v1, int v2, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : postDetailDTO0.tableId;
        String s3 = (v3 & 2) == 0 ? s : postDetailDTO0.postId;
        String s4 = (v3 & 4) == 0 ? s1 : postDetailDTO0.title;
        String s5 = (v3 & 8) == 0 ? s2 : postDetailDTO0.writerProfileId;
        boolean z2 = (v3 & 16) == 0 ? z : postDetailDTO0.isCloseComment;
        List list1 = (v3 & 0x20) == 0 ? list0 : postDetailDTO0.options;
        PostStatusDTO postStatusDTO1 = (v3 & 0x40) == 0 ? postStatusDTO0 : postDetailDTO0.status;
        OffsetDateTime offsetDateTime1 = (v3 & 0x80) == 0 ? offsetDateTime0 : postDetailDTO0.createdAt;
        boolean z3 = (v3 & 0x100) == 0 ? z1 : postDetailDTO0.isNew;
        int v5 = (v3 & 0x200) == 0 ? v1 : postDetailDTO0.commentCount;
        return (v3 & 0x400) == 0 ? postDetailDTO0.copy(v4, s3, s4, s5, z2, list1, postStatusDTO1, offsetDateTime1, z3, v5, v2) : postDetailDTO0.copy(v4, s3, s4, s5, z2, list1, postStatusDTO1, offsetDateTime1, z3, v5, postDetailDTO0.recommendCount);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostDetailDTO)) {
            return false;
        }
        if(this.tableId != ((PostDetailDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((PostDetailDTO)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostDetailDTO)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostDetailDTO)object0).writerProfileId)) {
            return false;
        }
        if(this.isCloseComment != ((PostDetailDTO)object0).isCloseComment) {
            return false;
        }
        if(!A.areEqual(this.options, ((PostDetailDTO)object0).options)) {
            return false;
        }
        if(this.status != ((PostDetailDTO)object0).status) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((PostDetailDTO)object0).createdAt)) {
            return false;
        }
        if(this.isNew != ((PostDetailDTO)object0).isNew) {
            return false;
        }
        return this.commentCount == ((PostDetailDTO)object0).commentCount ? this.recommendCount == ((PostDetailDTO)object0).recommendCount : false;
    }

    public final int getCommentCount() {
        return this.commentCount;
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

    public final PostStatusDTO getStatus() {
        return this.status;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    @Override
    public int hashCode() {
        return this.recommendCount + j0.c(this.commentCount, j0.f(z.c(this.createdAt, (this.status.hashCode() + j0.i(this.options, j0.f(j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.title), 0x1F, this.writerProfileId), 0x1F, this.isCloseComment), 0x1F)) * 0x1F, 0x1F), 0x1F, this.isNew), 0x1F);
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

    public PostDetailModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.status.toModel();
        return new PostDetailModel(this.tableId, this.postId, this.title, this.writerProfileId, this.isCloseComment, this.options, ((PostStatusModel)a0), this.createdAt, this.isNew, this.commentCount, this.recommendCount);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("PostDetailDTO(tableId=", this.tableId, ", postId=", this.postId);
        z.z(stringBuilder0, ", title=", this.title, ", writerProfileId=", this.writerProfileId);
        stringBuilder0.append(", isCloseComment=");
        stringBuilder0.append(this.isCloseComment);
        stringBuilder0.append(", options=");
        stringBuilder0.append(this.options);
        stringBuilder0.append(", status=");
        stringBuilder0.append(this.status);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", isNew=");
        stringBuilder0.append(this.isNew);
        stringBuilder0.append(", commentCount=");
        stringBuilder0.append(this.commentCount);
        stringBuilder0.append(", recommendCount=");
        stringBuilder0.append(this.recommendCount);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(PostDetailDTO postDetailDTO0, h h0, r r0) {
        l[] arr_l = PostDetailDTO.$childSerializers;
        h0.encodeLongElement(r0, 0, postDetailDTO0.tableId);
        h0.encodeStringElement(r0, 1, postDetailDTO0.postId);
        h0.encodeStringElement(r0, 2, postDetailDTO0.title);
        h0.encodeStringElement(r0, 3, postDetailDTO0.writerProfileId);
        h0.encodeBooleanElement(r0, 4, postDetailDTO0.isCloseComment);
        if(h0.shouldEncodeElementDefault(r0, 5) || !A.areEqual(postDetailDTO0.options, h0.emptyList())) {
            h0.encodeSerializableElement(r0, 5, ((kotlinx.serialization.h)arr_l[5].getValue()), postDetailDTO0.options);
        }
        h0.encodeSerializableElement(r0, 6, PostStatusDTO.Companion, postDetailDTO0.status);
        h0.encodeSerializableElement(r0, 7, ((kotlinx.serialization.h)arr_l[7].getValue()), postDetailDTO0.createdAt);
        h0.encodeBooleanElement(r0, 8, postDetailDTO0.isNew);
        if(h0.shouldEncodeElementDefault(r0, 9) || postDetailDTO0.commentCount != 0) {
            h0.encodeIntElement(r0, 9, postDetailDTO0.commentCount);
        }
        if(h0.shouldEncodeElementDefault(r0, 10) || postDetailDTO0.recommendCount != 0) {
            h0.encodeIntElement(r0, 10, postDetailDTO0.recommendCount);
        }
    }
}

