package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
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
import net.daum.android.cafe.v5.domain.model.BestCommentSummaryModel;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B/\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\u0006\u0012\u0006\u0010\t\u001A\u00020\u0006\u00A2\u0006\u0004\b\n\u0010\u000BBK\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\n\u0010\u0010J\b\u0010\u0018\u001A\u00020\u0002H\u0016J\t\u0010\u0019\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001A\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\u001B\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\u001C\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0006H\u00C6\u0003J;\u0010\u001E\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\u00062\b\b\u0002\u0010\t\u001A\u00020\u0006H\u00C6\u0001J\u0013\u0010\u001F\u001A\u00020 2\b\u0010!\u001A\u0004\u0018\u00010\"H\u00D6\u0003J\t\u0010#\u001A\u00020\rH\u00D6\u0001J\t\u0010$\u001A\u00020\u0006H\u00D6\u0001J%\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020\u00002\u0006\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020+H\u0001\u00A2\u0006\u0002\b,R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0014R\u0011\u0010\b\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0014\u00A8\u0006/"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/BestCommentSummaryDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/BestCommentSummaryModel;", "tableId", "", "postId", "", "commentId", "contentSummary", "writerNickname", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTableId", "()J", "getPostId", "()Ljava/lang/String;", "getCommentId", "getContentSummary", "getWriterNickname", "toModel", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class BestCommentSummaryDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/BestCommentSummaryDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/BestCommentSummaryDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer bestCommentSummaryDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = bestCommentSummaryDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.BestCommentSummaryDTO", bestCommentSummaryDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("commentId", false);
            pluginGeneratedSerialDescriptor0.addElement("contentSummary", false);
            pluginGeneratedSerialDescriptor0.addElement("writerNickname", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final BestCommentSummaryDTO deserialize(j j0) {
            long v2;
            int v1;
            String s5;
            String s4;
            String s3;
            String s2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                long v = f0.decodeLongElement(r0, 0);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                s2 = s;
                s3 = f0.decodeStringElement(r0, 3);
                s4 = f0.decodeStringElement(r0, 4);
                s5 = s1;
                v1 = 0x1F;
                v2 = v;
            }
            else {
                String s6 = null;
                String s7 = null;
                int v3 = 0;
                long v4 = 0L;
                String s8 = null;
                String s9 = null;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            v4 = f0.decodeLongElement(r0, 0);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            s6 = f0.decodeStringElement(r0, 1);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            s7 = f0.decodeStringElement(r0, 2);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            s8 = f0.decodeStringElement(r0, 3);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            s9 = f0.decodeStringElement(r0, 4);
                            v3 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                s2 = s6;
                s3 = s8;
                s4 = s9;
                s5 = s7;
                v1 = v3;
                v2 = v4;
            }
            f0.endStructure(r0);
            return new BestCommentSummaryDTO(v1, v2, s2, s5, s3, s4, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((BestCommentSummaryDTO)object0));
        }

        public final void serialize(l l0, BestCommentSummaryDTO bestCommentSummaryDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(bestCommentSummaryDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            BestCommentSummaryDTO.write$Self$app_prodRelease(bestCommentSummaryDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/BestCommentSummaryDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/BestCommentSummaryDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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

    public static final int $stable;
    public static final Companion Companion;
    private final String commentId;
    private final String contentSummary;
    private final String postId;
    private final long tableId;
    private final String writerNickname;

    static {
        BestCommentSummaryDTO.Companion = new Companion(null);
    }

    public BestCommentSummaryDTO(int v, long v1, String s, String s1, String s2, String s3, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.tableId = v1;
        this.postId = s;
        this.commentId = s1;
        this.contentSummary = s2;
        this.writerNickname = s3;
    }

    public BestCommentSummaryDTO(long v, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        A.checkNotNullParameter(s2, "contentSummary");
        A.checkNotNullParameter(s3, "writerNickname");
        super();
        this.tableId = v;
        this.postId = s;
        this.commentId = s1;
        this.contentSummary = s2;
        this.writerNickname = s3;
    }

    public final long component1() {
        return this.tableId;
    }

    public final String component2() {
        return this.postId;
    }

    public final String component3() {
        return this.commentId;
    }

    public final String component4() {
        return this.contentSummary;
    }

    public final String component5() {
        return this.writerNickname;
    }

    public final BestCommentSummaryDTO copy(long v, String s, String s1, String s2, String s3) {
        A.checkNotNullParameter(s, "postId");
        A.checkNotNullParameter(s1, "commentId");
        A.checkNotNullParameter(s2, "contentSummary");
        A.checkNotNullParameter(s3, "writerNickname");
        return new BestCommentSummaryDTO(v, s, s1, s2, s3);
    }

    public static BestCommentSummaryDTO copy$default(BestCommentSummaryDTO bestCommentSummaryDTO0, long v, String s, String s1, String s2, String s3, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = bestCommentSummaryDTO0.tableId;
        }
        if((v1 & 2) != 0) {
            s = bestCommentSummaryDTO0.postId;
        }
        if((v1 & 4) != 0) {
            s1 = bestCommentSummaryDTO0.commentId;
        }
        if((v1 & 8) != 0) {
            s2 = bestCommentSummaryDTO0.contentSummary;
        }
        if((v1 & 16) != 0) {
            s3 = bestCommentSummaryDTO0.writerNickname;
        }
        return bestCommentSummaryDTO0.copy(v, s, s1, s2, s3);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof BestCommentSummaryDTO)) {
            return false;
        }
        if(this.tableId != ((BestCommentSummaryDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.postId, ((BestCommentSummaryDTO)object0).postId)) {
            return false;
        }
        if(!A.areEqual(this.commentId, ((BestCommentSummaryDTO)object0).commentId)) {
            return false;
        }
        return A.areEqual(this.contentSummary, ((BestCommentSummaryDTO)object0).contentSummary) ? A.areEqual(this.writerNickname, ((BestCommentSummaryDTO)object0).writerNickname) : false;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getContentSummary() {
        return this.contentSummary;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getWriterNickname() {
        return this.writerNickname;
    }

    @Override
    public int hashCode() {
        return this.writerNickname.hashCode() + j0.e(j0.e(j0.e(Long.hashCode(this.tableId) * 0x1F, 0x1F, this.postId), 0x1F, this.commentId), 0x1F, this.contentSummary);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public BestCommentSummaryModel toModel() {
        return new BestCommentSummaryModel(this.tableId, this.postId, this.commentId, this.contentSummary, this.writerNickname);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = z.n("BestCommentSummaryDTO(tableId=", this.tableId, ", postId=", this.postId);
        z.z(stringBuilder0, ", commentId=", this.commentId, ", contentSummary=", this.contentSummary);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", writerNickname=", this.writerNickname, ")");
    }

    public static final void write$Self$app_prodRelease(BestCommentSummaryDTO bestCommentSummaryDTO0, h h0, r r0) {
        h0.encodeLongElement(r0, 0, bestCommentSummaryDTO0.tableId);
        h0.encodeStringElement(r0, 1, bestCommentSummaryDTO0.postId);
        h0.encodeStringElement(r0, 2, bestCommentSummaryDTO0.commentId);
        h0.encodeStringElement(r0, 3, bestCommentSummaryDTO0.contentSummary);
        h0.encodeStringElement(r0, 4, bestCommentSummaryDTO0.writerNickname);
    }
}

