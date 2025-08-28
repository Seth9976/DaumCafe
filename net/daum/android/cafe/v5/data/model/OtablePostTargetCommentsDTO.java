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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtablePostTargetCommentsModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002$%B/\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rBK\b\u0010\u0012\u0006\u0010\u000E\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\b\u0010\u001B\u001A\u00020\u0002H\u0016J%\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u00002\u0006\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001A¨\u0006&"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePostTargetCommentsDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostTargetCommentsModel;", "post", "Lnet/daum/android/cafe/v5/data/model/PostOptionsDTO;", "targetComment", "Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;", "prev", "Lnet/daum/android/cafe/v5/data/model/OtablePostMoreCommentsDTO;", "next", "commentsTotalCount", "", "<init>", "(Lnet/daum/android/cafe/v5/data/model/PostOptionsDTO;Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;Lnet/daum/android/cafe/v5/data/model/OtablePostMoreCommentsDTO;Lnet/daum/android/cafe/v5/data/model/OtablePostMoreCommentsDTO;I)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/PostOptionsDTO;Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;Lnet/daum/android/cafe/v5/data/model/OtablePostMoreCommentsDTO;Lnet/daum/android/cafe/v5/data/model/OtablePostMoreCommentsDTO;ILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPost", "()Lnet/daum/android/cafe/v5/data/model/PostOptionsDTO;", "getTargetComment", "()Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;", "getPrev", "()Lnet/daum/android/cafe/v5/data/model/OtablePostMoreCommentsDTO;", "getNext", "getCommentsTotalCount", "()I", "toModel", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtablePostTargetCommentsDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtablePostTargetCommentsDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePostTargetCommentsDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otablePostTargetCommentsDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otablePostTargetCommentsDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtablePostTargetCommentsDTO", otablePostTargetCommentsDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("post", false);
            pluginGeneratedSerialDescriptor0.addElement("targetComment", false);
            pluginGeneratedSerialDescriptor0.addElement("prev", false);
            pluginGeneratedSerialDescriptor0.addElement("next", false);
            pluginGeneratedSerialDescriptor0.addElement("commentsTotalCount", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.PostOptionsDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.OtablePostCommentDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.OtablePostMoreCommentsDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.OtablePostMoreCommentsDTO..serializer.INSTANCE, S.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtablePostTargetCommentsDTO deserialize(j j0) {
            int v1;
            OtablePostCommentDTO otablePostCommentDTO1;
            OtablePostMoreCommentsDTO otablePostMoreCommentsDTO2;
            int v;
            OtablePostMoreCommentsDTO otablePostMoreCommentsDTO1;
            PostOptionsDTO postOptionsDTO1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                PostOptionsDTO postOptionsDTO0 = (PostOptionsDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostOptionsDTO..serializer.INSTANCE, null);
                OtablePostCommentDTO otablePostCommentDTO0 = (OtablePostCommentDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.OtablePostCommentDTO..serializer.INSTANCE, null);
                OtablePostMoreCommentsDTO otablePostMoreCommentsDTO0 = (OtablePostMoreCommentsDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.OtablePostMoreCommentsDTO..serializer.INSTANCE, null);
                postOptionsDTO1 = postOptionsDTO0;
                otablePostMoreCommentsDTO1 = (OtablePostMoreCommentsDTO)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.OtablePostMoreCommentsDTO..serializer.INSTANCE, null);
                v = f0.decodeIntElement(r0, 4);
                otablePostMoreCommentsDTO2 = otablePostMoreCommentsDTO0;
                otablePostCommentDTO1 = otablePostCommentDTO0;
                v1 = 0x1F;
            }
            else {
                int v2 = 0;
                PostOptionsDTO postOptionsDTO2 = null;
                OtablePostCommentDTO otablePostCommentDTO2 = null;
                OtablePostMoreCommentsDTO otablePostMoreCommentsDTO3 = null;
                OtablePostMoreCommentsDTO otablePostMoreCommentsDTO4 = null;
                int v3 = 0;
                boolean z = true;
                while(z) {
                    int v4 = f0.decodeElementIndex(r0);
                    switch(v4) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            postOptionsDTO2 = (PostOptionsDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostOptionsDTO..serializer.INSTANCE, postOptionsDTO2);
                            v3 |= 1;
                            break;
                        }
                        case 1: {
                            otablePostCommentDTO2 = (OtablePostCommentDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.OtablePostCommentDTO..serializer.INSTANCE, otablePostCommentDTO2);
                            v3 |= 2;
                            break;
                        }
                        case 2: {
                            otablePostMoreCommentsDTO3 = (OtablePostMoreCommentsDTO)f0.decodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.OtablePostMoreCommentsDTO..serializer.INSTANCE, otablePostMoreCommentsDTO3);
                            v3 |= 4;
                            break;
                        }
                        case 3: {
                            otablePostMoreCommentsDTO4 = (OtablePostMoreCommentsDTO)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.OtablePostMoreCommentsDTO..serializer.INSTANCE, otablePostMoreCommentsDTO4);
                            v3 |= 8;
                            break;
                        }
                        case 4: {
                            v2 = f0.decodeIntElement(r0, 4);
                            v3 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v4);
                        }
                    }
                }
                v = v2;
                v1 = v3;
                postOptionsDTO1 = postOptionsDTO2;
                otablePostCommentDTO1 = otablePostCommentDTO2;
                otablePostMoreCommentsDTO2 = otablePostMoreCommentsDTO3;
                otablePostMoreCommentsDTO1 = otablePostMoreCommentsDTO4;
            }
            f0.endStructure(r0);
            return new OtablePostTargetCommentsDTO(v1, postOptionsDTO1, otablePostCommentDTO1, otablePostMoreCommentsDTO2, otablePostMoreCommentsDTO1, v, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((OtablePostTargetCommentsDTO)object0));
        }

        public final void serialize(l l0, OtablePostTargetCommentsDTO otablePostTargetCommentsDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otablePostTargetCommentsDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtablePostTargetCommentsDTO.write$Self$app_prodRelease(otablePostTargetCommentsDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePostTargetCommentsDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePostTargetCommentsDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final int commentsTotalCount;
    private final OtablePostMoreCommentsDTO next;
    private final PostOptionsDTO post;
    private final OtablePostMoreCommentsDTO prev;
    private final OtablePostCommentDTO targetComment;

    static {
        OtablePostTargetCommentsDTO.Companion = new Companion(null);
        OtablePostTargetCommentsDTO.$stable = 8;
    }

    public OtablePostTargetCommentsDTO(int v, PostOptionsDTO postOptionsDTO0, OtablePostCommentDTO otablePostCommentDTO0, OtablePostMoreCommentsDTO otablePostMoreCommentsDTO0, OtablePostMoreCommentsDTO otablePostMoreCommentsDTO1, int v1, D0 d00) {
        if(0x1F != (v & 0x1F)) {
            t0.throwMissingFieldException(v, 0x1F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.post = postOptionsDTO0;
        this.targetComment = otablePostCommentDTO0;
        this.prev = otablePostMoreCommentsDTO0;
        this.next = otablePostMoreCommentsDTO1;
        this.commentsTotalCount = v1;
    }

    public OtablePostTargetCommentsDTO(PostOptionsDTO postOptionsDTO0, OtablePostCommentDTO otablePostCommentDTO0, OtablePostMoreCommentsDTO otablePostMoreCommentsDTO0, OtablePostMoreCommentsDTO otablePostMoreCommentsDTO1, int v) {
        A.checkNotNullParameter(postOptionsDTO0, "post");
        A.checkNotNullParameter(otablePostCommentDTO0, "targetComment");
        A.checkNotNullParameter(otablePostMoreCommentsDTO0, "prev");
        A.checkNotNullParameter(otablePostMoreCommentsDTO1, "next");
        super();
        this.post = postOptionsDTO0;
        this.targetComment = otablePostCommentDTO0;
        this.prev = otablePostMoreCommentsDTO0;
        this.next = otablePostMoreCommentsDTO1;
        this.commentsTotalCount = v;
    }

    public final int getCommentsTotalCount() {
        return this.commentsTotalCount;
    }

    public final OtablePostMoreCommentsDTO getNext() {
        return this.next;
    }

    public final PostOptionsDTO getPost() {
        return this.post;
    }

    public final OtablePostMoreCommentsDTO getPrev() {
        return this.prev;
    }

    public final OtablePostCommentDTO getTargetComment() {
        return this.targetComment;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtablePostTargetCommentsModel toModel() {
        return new OtablePostTargetCommentsModel(this.post.toModel(), this.targetComment.toModel(), this.prev.toModel(), this.next.toModel(), this.commentsTotalCount);
    }

    public static final void write$Self$app_prodRelease(OtablePostTargetCommentsDTO otablePostTargetCommentsDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostOptionsDTO..serializer.INSTANCE, otablePostTargetCommentsDTO0.post);
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.OtablePostCommentDTO..serializer.INSTANCE, otablePostTargetCommentsDTO0.targetComment);
        h0.encodeSerializableElement(r0, 2, net.daum.android.cafe.v5.data.model.OtablePostMoreCommentsDTO..serializer.INSTANCE, otablePostTargetCommentsDTO0.prev);
        h0.encodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.OtablePostMoreCommentsDTO..serializer.INSTANCE, otablePostTargetCommentsDTO0.next);
        h0.encodeIntElement(r0, 4, otablePostTargetCommentsDTO0.commentsTotalCount);
    }
}

