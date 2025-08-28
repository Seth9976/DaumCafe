package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.UserCommentModel;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002*+B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nB9\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\t\u0010\u000FJ\b\u0010\u0016\u001A\u00020\u0002H\u0016J\t\u0010\u0017\u001A\u00020\u0004HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001A\u00020\bHÆ\u0003J\'\u0010\u001A\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u001B\u001A\u00020\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EHÖ\u0003J\t\u0010\u001F\u001A\u00020\fHÖ\u0001J\t\u0010 \u001A\u00020!HÖ\u0001J%\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020\u00002\u0006\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UserCommentDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/UserCommentModel;", "comment", "Lnet/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO;", "post", "Lnet/daum/android/cafe/v5/data/model/PostDetailDTO;", "table", "Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "<init>", "(Lnet/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO;Lnet/daum/android/cafe/v5/data/model/PostDetailDTO;Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO;Lnet/daum/android/cafe/v5/data/model/PostDetailDTO;Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getComment", "()Lnet/daum/android/cafe/v5/data/model/CommentWithRepresentationAttachDTO;", "getPost", "()Lnet/daum/android/cafe/v5/data/model/PostDetailDTO;", "getTable", "()Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "toModel", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class UserCommentDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/UserCommentDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/UserCommentDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer userCommentDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = userCommentDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.UserCommentDTO", userCommentDTO$$serializer0, 3);
            pluginGeneratedSerialDescriptor0.addElement("comment", false);
            pluginGeneratedSerialDescriptor0.addElement("post", false);
            pluginGeneratedSerialDescriptor0.addElement("table", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.CommentWithRepresentationAttachDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.PostDetailDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final UserCommentDTO deserialize(j j0) {
            int v;
            PostDetailDTO postDetailDTO1;
            TableSummaryDTO tableSummaryDTO0;
            CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO0 = null;
            if(f0.decodeSequentially()) {
                CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO1 = (CommentWithRepresentationAttachDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.CommentWithRepresentationAttachDTO..serializer.INSTANCE, null);
                PostDetailDTO postDetailDTO0 = (PostDetailDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.PostDetailDTO..serializer.INSTANCE, null);
                commentWithRepresentationAttachDTO2 = commentWithRepresentationAttachDTO1;
                tableSummaryDTO0 = (TableSummaryDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, null);
                postDetailDTO1 = postDetailDTO0;
                v = 7;
            }
            else {
                int v1 = 0;
                PostDetailDTO postDetailDTO2 = null;
                TableSummaryDTO tableSummaryDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            commentWithRepresentationAttachDTO0 = (CommentWithRepresentationAttachDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.CommentWithRepresentationAttachDTO..serializer.INSTANCE, commentWithRepresentationAttachDTO0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            postDetailDTO2 = (PostDetailDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.PostDetailDTO..serializer.INSTANCE, postDetailDTO2);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            tableSummaryDTO1 = (TableSummaryDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, tableSummaryDTO1);
                            v1 |= 4;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                commentWithRepresentationAttachDTO2 = commentWithRepresentationAttachDTO0;
                postDetailDTO1 = postDetailDTO2;
                tableSummaryDTO0 = tableSummaryDTO1;
            }
            f0.endStructure(r0);
            return new UserCommentDTO(v, commentWithRepresentationAttachDTO2, postDetailDTO1, tableSummaryDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((UserCommentDTO)object0));
        }

        public final void serialize(l l0, UserCommentDTO userCommentDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(userCommentDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            UserCommentDTO.write$Self$app_prodRelease(userCommentDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/UserCommentDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/UserCommentDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final CommentWithRepresentationAttachDTO comment;
    private final PostDetailDTO post;
    private final TableSummaryDTO table;

    static {
        UserCommentDTO.Companion = new Companion(null);
        UserCommentDTO.$stable = 8;
    }

    public UserCommentDTO(int v, CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO0, PostDetailDTO postDetailDTO0, TableSummaryDTO tableSummaryDTO0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.comment = commentWithRepresentationAttachDTO0;
        this.post = postDetailDTO0;
        this.table = tableSummaryDTO0;
    }

    public UserCommentDTO(CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO0, PostDetailDTO postDetailDTO0, TableSummaryDTO tableSummaryDTO0) {
        A.checkNotNullParameter(commentWithRepresentationAttachDTO0, "comment");
        A.checkNotNullParameter(postDetailDTO0, "post");
        A.checkNotNullParameter(tableSummaryDTO0, "table");
        super();
        this.comment = commentWithRepresentationAttachDTO0;
        this.post = postDetailDTO0;
        this.table = tableSummaryDTO0;
    }

    public final CommentWithRepresentationAttachDTO component1() {
        return this.comment;
    }

    public final PostDetailDTO component2() {
        return this.post;
    }

    public final TableSummaryDTO component3() {
        return this.table;
    }

    public final UserCommentDTO copy(CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO0, PostDetailDTO postDetailDTO0, TableSummaryDTO tableSummaryDTO0) {
        A.checkNotNullParameter(commentWithRepresentationAttachDTO0, "comment");
        A.checkNotNullParameter(postDetailDTO0, "post");
        A.checkNotNullParameter(tableSummaryDTO0, "table");
        return new UserCommentDTO(commentWithRepresentationAttachDTO0, postDetailDTO0, tableSummaryDTO0);
    }

    public static UserCommentDTO copy$default(UserCommentDTO userCommentDTO0, CommentWithRepresentationAttachDTO commentWithRepresentationAttachDTO0, PostDetailDTO postDetailDTO0, TableSummaryDTO tableSummaryDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            commentWithRepresentationAttachDTO0 = userCommentDTO0.comment;
        }
        if((v & 2) != 0) {
            postDetailDTO0 = userCommentDTO0.post;
        }
        if((v & 4) != 0) {
            tableSummaryDTO0 = userCommentDTO0.table;
        }
        return userCommentDTO0.copy(commentWithRepresentationAttachDTO0, postDetailDTO0, tableSummaryDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof UserCommentDTO)) {
            return false;
        }
        if(!A.areEqual(this.comment, ((UserCommentDTO)object0).comment)) {
            return false;
        }
        return A.areEqual(this.post, ((UserCommentDTO)object0).post) ? A.areEqual(this.table, ((UserCommentDTO)object0).table) : false;
    }

    public final CommentWithRepresentationAttachDTO getComment() {
        return this.comment;
    }

    public final PostDetailDTO getPost() {
        return this.post;
    }

    public final TableSummaryDTO getTable() {
        return this.table;
    }

    @Override
    public int hashCode() {
        return this.table.hashCode() + (this.post.hashCode() + this.comment.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public UserCommentModel toModel() {
        return new UserCommentModel(this.comment.toModel(), this.post.toModel(), this.table.toModel());
    }

    @Override
    public String toString() {
        return "UserCommentDTO(comment=" + this.comment + ", post=" + this.post + ", table=" + this.table + ")";
    }

    public static final void write$Self$app_prodRelease(UserCommentDTO userCommentDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.CommentWithRepresentationAttachDTO..serializer.INSTANCE, userCommentDTO0.comment);
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.PostDetailDTO..serializer.INSTANCE, userCommentDTO0.post);
        h0.encodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, userCommentDTO0.table);
    }
}

