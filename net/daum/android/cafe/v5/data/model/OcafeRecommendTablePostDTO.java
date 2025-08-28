package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import Tb.o;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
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
import kotlinx.serialization.internal.d0;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.ContentSummaryModel;
import net.daum.android.cafe.v5.domain.model.RecommendTablePostModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\'(B;\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\f\u001A\u00020\u0007¢\u0006\u0004\b\r\u0010\u000EBS\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0007\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\b\u0010\u001E\u001A\u00020\u0002H\u0016J%\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u00002\u0006\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020%H\u0001¢\u0006\u0002\b&R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0013\u0010\n\u001A\u0004\u0018\u00010\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0011\u0010\f\u001A\u00020\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0018¨\u0006)"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablePostDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/RecommendTablePostModel;", "tableId", "", "postId", "title", "", "contentSummary", "Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "createdAt", "Ljava/time/OffsetDateTime;", "writerProfileNickname", "<init>", "(JJLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;Ljava/time/OffsetDateTime;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJJLjava/lang/String;Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;Ljava/time/OffsetDateTime;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getPostId", "getTitle", "()Ljava/lang/String;", "getContentSummary", "()Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "getWriterProfileNickname", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OcafeRecommendTablePostDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OcafeRecommendTablePostDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablePostDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer ocafeRecommendTablePostDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = ocafeRecommendTablePostDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OcafeRecommendTablePostDTO", ocafeRecommendTablePostDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("contentSummary", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", true);
            pluginGeneratedSerialDescriptor0.addElement("writerProfileNickname", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(((b)OcafeRecommendTablePostDTO.$childSerializers[4].getValue()));
            return new b[]{d0.INSTANCE, d0.INSTANCE, I0.INSTANCE, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, b0, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OcafeRecommendTablePostDTO deserialize(j j0) {
            long v4;
            long v3;
            int v2;
            ContentSummaryDTO contentSummaryDTO1;
            String s3;
            String s2;
            OffsetDateTime offsetDateTime0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OcafeRecommendTablePostDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                long v1 = f0.decodeLongElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                ContentSummaryDTO contentSummaryDTO0 = (ContentSummaryDTO)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, null);
                offsetDateTime0 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), null);
                s2 = s1;
                s3 = f0.decodeStringElement(r0, 5);
                contentSummaryDTO1 = contentSummaryDTO0;
                v2 = 0x3F;
                v3 = v1;
                v4 = v;
            }
            else {
                long v5 = 0L;
                int v6 = 0;
                ContentSummaryDTO contentSummaryDTO2 = null;
                OffsetDateTime offsetDateTime1 = null;
                String s4 = null;
                long v7 = 0L;
                boolean z = true;
                while(z) {
                    int v8 = f0.decodeElementIndex(r0);
                    switch(v8) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v7 = f0.decodeLongElement(r0, 0);
                            v6 |= 1;
                            break;
                        }
                        case 1: {
                            v5 = f0.decodeLongElement(r0, 1);
                            v6 |= 2;
                            break;
                        }
                        case 2: {
                            s = f0.decodeStringElement(r0, 2);
                            v6 |= 4;
                            break;
                        }
                        case 3: {
                            contentSummaryDTO2 = (ContentSummaryDTO)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, contentSummaryDTO2);
                            v6 |= 8;
                            break;
                        }
                        case 4: {
                            offsetDateTime1 = (OffsetDateTime)f0.decodeNullableSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), offsetDateTime1);
                            v6 |= 16;
                            break;
                        }
                        case 5: {
                            s4 = f0.decodeStringElement(r0, 5);
                            v6 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v8);
                        }
                    }
                }
                v2 = v6;
                s2 = s;
                v3 = v5;
                contentSummaryDTO1 = contentSummaryDTO2;
                offsetDateTime0 = offsetDateTime1;
                s3 = s4;
                v4 = v7;
            }
            f0.endStructure(r0);
            return new OcafeRecommendTablePostDTO(v2, v4, v3, s2, contentSummaryDTO1, offsetDateTime0, s3, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OcafeRecommendTablePostDTO)object0));
        }

        public final void serialize(J8.l l0, OcafeRecommendTablePostDTO ocafeRecommendTablePostDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(ocafeRecommendTablePostDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OcafeRecommendTablePostDTO.write$Self$app_prodRelease(ocafeRecommendTablePostDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablePostDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OcafeRecommendTablePostDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final ContentSummaryDTO contentSummary;
    private final OffsetDateTime createdAt;
    private final long postId;
    private final long tableId;
    private final String title;
    private final String writerProfileNickname;

    static {
        OcafeRecommendTablePostDTO.Companion = new Companion(null);
        OcafeRecommendTablePostDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.a a0 = new net.daum.android.cafe.v5.data.model.a(18);
        OcafeRecommendTablePostDTO.$childSerializers = new l[]{null, null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null};
    }

    public OcafeRecommendTablePostDTO(int v, long v1, long v2, String s, ContentSummaryDTO contentSummaryDTO0, OffsetDateTime offsetDateTime0, String s1, D0 d00) {
        if(0x2F != (v & 0x2F)) {
            t0.throwMissingFieldException(v, 0x2F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.postId = v2;
        this.title = s;
        this.contentSummary = contentSummaryDTO0;
        this.createdAt = (v & 16) == 0 ? null : offsetDateTime0;
        this.writerProfileNickname = s1;
    }

    public OcafeRecommendTablePostDTO(long v, long v1, String s, ContentSummaryDTO contentSummaryDTO0, OffsetDateTime offsetDateTime0, String s1) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(contentSummaryDTO0, "contentSummary");
        A.checkNotNullParameter(s1, "writerProfileNickname");
        super();
        this.tableId = v;
        this.postId = v1;
        this.title = s;
        this.contentSummary = contentSummaryDTO0;
        this.createdAt = offsetDateTime0;
        this.writerProfileNickname = s1;
    }

    public OcafeRecommendTablePostDTO(long v, long v1, String s, ContentSummaryDTO contentSummaryDTO0, OffsetDateTime offsetDateTime0, String s1, int v2, s s2) {
        this(v, v1, s, contentSummaryDTO0, ((v2 & 16) == 0 ? offsetDateTime0 : null), s1);
    }

    private static final b _childSerializers$_anonymous_() {
        return new o();
    }

    public final ContentSummaryDTO getContentSummary() {
        return this.contentSummary;
    }

    public final OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    public final long getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWriterProfileNickname() {
        return this.writerProfileNickname;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public RecommendTablePostModel toModel() {
        ContentSummaryModel contentSummaryModel0 = this.contentSummary.toModel();
        OffsetDateTime offsetDateTime0 = this.createdAt == null ? OffsetDateTime.now(ZoneOffset.UTC) : this.createdAt;
        A.checkNotNull(offsetDateTime0);
        return new RecommendTablePostModel(this.tableId, String.valueOf(this.postId), this.title, contentSummaryModel0, offsetDateTime0, this.writerProfileNickname);
    }

    public static final void write$Self$app_prodRelease(OcafeRecommendTablePostDTO ocafeRecommendTablePostDTO0, h h0, r r0) {
        l[] arr_l = OcafeRecommendTablePostDTO.$childSerializers;
        h0.encodeLongElement(r0, 0, ocafeRecommendTablePostDTO0.tableId);
        h0.encodeLongElement(r0, 1, ocafeRecommendTablePostDTO0.postId);
        h0.encodeStringElement(r0, 2, ocafeRecommendTablePostDTO0.title);
        h0.encodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, ocafeRecommendTablePostDTO0.contentSummary);
        if(h0.shouldEncodeElementDefault(r0, 4) || ocafeRecommendTablePostDTO0.createdAt != null) {
            h0.encodeNullableSerializableElement(r0, 4, ((kotlinx.serialization.h)arr_l[4].getValue()), ocafeRecommendTablePostDTO0.createdAt);
        }
        h0.encodeStringElement(r0, 5, ocafeRecommendTablePostDTO0.writerProfileNickname);
    }
}

