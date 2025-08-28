package net.daum.android.cafe.v5.data.model.request;

import I8.a;
import J8.h;
import J8.j;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.domain.model.request.CommentCreateRequestModel;
import net.daum.android.cafe.v5.domain.model.request.CommentEmoticonAttachmentModel;
import net.daum.android.cafe.v5.domain.model.request.CommentImageAttachmentModel;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002*+B9\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\u0004\b\n\u0010\u000BBI\b\u0010\u0012\u0006\u0010\f\u001A\u00020\r\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001A\u0004\u0018\u00010\t\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\n\u0010\u0010J\u000B\u0010\u0018\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010\u0019\u001A\u00020\u0003H\u00C6\u0003J\u0011\u0010\u001A\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u00C6\u0003J\u000B\u0010\u001B\u001A\u0004\u0018\u00010\tH\u00C6\u0003J=\u0010\u001C\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\u0010\b\u0002\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\tH\u00C6\u0001J\u0013\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010 \u001A\u00020\rH\u00D6\u0001J\t\u0010!\u001A\u00020\u0003H\u00D6\u0001J%\u0010\"\u001A\u00020#2\u0006\u0010$\u001A\u00020\u00002\u0006\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020(H\u0001\u00A2\u0006\u0002\b)R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001A\u0004\u0018\u00010\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017\u00A8\u0006,"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CommentCreateRequestDTO;", "", "parentCommentId", "", "content", "images", "", "Lnet/daum/android/cafe/v5/data/model/request/CommentImageAttachmentDTO;", "emoticon", "Lnet/daum/android/cafe/v5/data/model/request/CommentEmoticonAttachmentDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/daum/android/cafe/v5/data/model/request/CommentEmoticonAttachmentDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/daum/android/cafe/v5/data/model/request/CommentEmoticonAttachmentDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getParentCommentId", "()Ljava/lang/String;", "getContent", "getImages", "()Ljava/util/List;", "getEmoticon", "()Lnet/daum/android/cafe/v5/data/model/request/CommentEmoticonAttachmentDTO;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class CommentCreateRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/CommentCreateRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/CommentCreateRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer commentCreateRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = commentCreateRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.CommentCreateRequestDTO", commentCreateRequestDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("parentCommentId", true);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("images", true);
            pluginGeneratedSerialDescriptor0.addElement("emoticon", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = CommentCreateRequestDTO.$childSerializers;
            b b0 = a.getNullable(I0.INSTANCE);
            b b1 = a.getNullable(((b)arr_l[2].getValue()));
            b b2 = a.getNullable(net.daum.android.cafe.v5.data.model.request.CommentEmoticonAttachmentDTO..serializer.INSTANCE);
            return new b[]{b0, I0.INSTANCE, b1, b2};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final CommentCreateRequestDTO deserialize(j j0) {
            String s4;
            int v;
            CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO0;
            String s3;
            List list0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = CommentCreateRequestDTO.$childSerializers;
            String s = null;
            if(f0.decodeSequentially()) {
                String s1 = (String)f0.decodeNullableSerializableElement(r0, 0, I0.INSTANCE, null);
                String s2 = f0.decodeStringElement(r0, 1);
                list0 = (List)f0.decodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), null);
                s3 = s1;
                commentEmoticonAttachmentDTO0 = (CommentEmoticonAttachmentDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.request.CommentEmoticonAttachmentDTO..serializer.INSTANCE, null);
                v = 15;
                s4 = s2;
            }
            else {
                int v1 = 0;
                String s5 = null;
                List list1 = null;
                CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO1 = null;
                boolean z = true;
                while(z) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            s = (String)f0.decodeNullableSerializableElement(r0, 0, I0.INSTANCE, s);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s5 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            list1 = (List)f0.decodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.a)arr_l[2].getValue()), list1);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            commentEmoticonAttachmentDTO1 = (CommentEmoticonAttachmentDTO)f0.decodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.request.CommentEmoticonAttachmentDTO..serializer.INSTANCE, commentEmoticonAttachmentDTO1);
                            v1 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                v = v1;
                s3 = s;
                s4 = s5;
                list0 = list1;
                commentEmoticonAttachmentDTO0 = commentEmoticonAttachmentDTO1;
            }
            f0.endStructure(r0);
            return new CommentCreateRequestDTO(v, s3, s4, list0, commentEmoticonAttachmentDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((CommentCreateRequestDTO)object0));
        }

        public final void serialize(J8.l l0, CommentCreateRequestDTO commentCreateRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(commentCreateRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            CommentCreateRequestDTO.write$Self$app_prodRelease(commentCreateRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/CommentCreateRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/CommentCreateRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/CommentCreateRequestDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(net.daum.android.cafe.v5.domain.base.b b0) {
            return this.from(((CommentCreateRequestModel)b0));
        }

        public CommentCreateRequestDTO from(CommentCreateRequestModel commentCreateRequestModel0) {
            ArrayList arrayList0;
            A.checkNotNullParameter(commentCreateRequestModel0, "requestModel");
            String s = commentCreateRequestModel0.getParentCommentId();
            String s1 = commentCreateRequestModel0.getContent();
            List list0 = commentCreateRequestModel0.getImages();
            CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO0 = null;
            if(list0 == null) {
                arrayList0 = null;
            }
            else {
                net.daum.android.cafe.v5.data.model.request.CommentImageAttachmentDTO.Companion commentImageAttachmentDTO$Companion0 = CommentImageAttachmentDTO.Companion;
                arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    arrayList0.add(commentImageAttachmentDTO$Companion0.from(((CommentImageAttachmentModel)object0)));
                }
            }
            CommentEmoticonAttachmentModel commentEmoticonAttachmentModel0 = commentCreateRequestModel0.getEmoticon();
            if(commentEmoticonAttachmentModel0 != null) {
                commentEmoticonAttachmentDTO0 = new CommentEmoticonAttachmentDTO(commentEmoticonAttachmentModel0.getUrl());
            }
            return new CommentCreateRequestDTO(s, s1, arrayList0, commentEmoticonAttachmentDTO0);
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final String content;
    private final CommentEmoticonAttachmentDTO emoticon;
    private final List images;
    private final String parentCommentId;

    static {
        CommentCreateRequestDTO.Companion = new Companion(null);
        CommentCreateRequestDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.home.a a0 = new net.daum.android.cafe.v5.data.model.home.a(22);
        CommentCreateRequestDTO.$childSerializers = new l[]{null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0), null};
    }

    public CommentCreateRequestDTO(int v, String s, String s1, List list0, CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO0, D0 d00) {
        if(2 != (v & 2)) {
            t0.throwMissingFieldException(v, 2, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.parentCommentId = (v & 1) == 0 ? null : s;
        this.content = s1;
        this.images = (v & 4) == 0 ? null : list0;
        if((v & 8) == 0) {
            this.emoticon = null;
            return;
        }
        this.emoticon = commentEmoticonAttachmentDTO0;
    }

    public CommentCreateRequestDTO(String s, String s1, List list0, CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO0) {
        A.checkNotNullParameter(s1, "content");
        super();
        this.parentCommentId = s;
        this.content = s1;
        this.images = list0;
        this.emoticon = commentEmoticonAttachmentDTO0;
    }

    public CommentCreateRequestDTO(String s, String s1, List list0, CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO0, int v, s s2) {
        if((v & 1) != 0) {
            s = null;
        }
        if((v & 4) != 0) {
            list0 = null;
        }
        if((v & 8) != 0) {
            commentEmoticonAttachmentDTO0 = null;
        }
        this(s, s1, list0, commentEmoticonAttachmentDTO0);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.request.CommentImageAttachmentDTO..serializer.INSTANCE);
    }

    public static b a() {
        return CommentCreateRequestDTO._childSerializers$_anonymous_();
    }

    public final String component1() {
        return this.parentCommentId;
    }

    public final String component2() {
        return this.content;
    }

    public final List component3() {
        return this.images;
    }

    public final CommentEmoticonAttachmentDTO component4() {
        return this.emoticon;
    }

    public final CommentCreateRequestDTO copy(String s, String s1, List list0, CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO0) {
        A.checkNotNullParameter(s1, "content");
        return new CommentCreateRequestDTO(s, s1, list0, commentEmoticonAttachmentDTO0);
    }

    public static CommentCreateRequestDTO copy$default(CommentCreateRequestDTO commentCreateRequestDTO0, String s, String s1, List list0, CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            s = commentCreateRequestDTO0.parentCommentId;
        }
        if((v & 2) != 0) {
            s1 = commentCreateRequestDTO0.content;
        }
        if((v & 4) != 0) {
            list0 = commentCreateRequestDTO0.images;
        }
        if((v & 8) != 0) {
            commentEmoticonAttachmentDTO0 = commentCreateRequestDTO0.emoticon;
        }
        return commentCreateRequestDTO0.copy(s, s1, list0, commentEmoticonAttachmentDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CommentCreateRequestDTO)) {
            return false;
        }
        if(!A.areEqual(this.parentCommentId, ((CommentCreateRequestDTO)object0).parentCommentId)) {
            return false;
        }
        if(!A.areEqual(this.content, ((CommentCreateRequestDTO)object0).content)) {
            return false;
        }
        return A.areEqual(this.images, ((CommentCreateRequestDTO)object0).images) ? A.areEqual(this.emoticon, ((CommentCreateRequestDTO)object0).emoticon) : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final CommentEmoticonAttachmentDTO getEmoticon() {
        return this.emoticon;
    }

    public final List getImages() {
        return this.images;
    }

    public final String getParentCommentId() {
        return this.parentCommentId;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e((this.parentCommentId == null ? 0 : this.parentCommentId.hashCode()) * 0x1F, 0x1F, this.content);
        int v2 = this.images == null ? 0 : this.images.hashCode();
        CommentEmoticonAttachmentDTO commentEmoticonAttachmentDTO0 = this.emoticon;
        if(commentEmoticonAttachmentDTO0 != null) {
            v = commentEmoticonAttachmentDTO0.hashCode();
        }
        return (v1 + v2) * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CommentCreateRequestDTO(parentCommentId=", this.parentCommentId, ", content=", this.content, ", images=");
        stringBuilder0.append(this.images);
        stringBuilder0.append(", emoticon=");
        stringBuilder0.append(this.emoticon);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(CommentCreateRequestDTO commentCreateRequestDTO0, h h0, r r0) {
        l[] arr_l = CommentCreateRequestDTO.$childSerializers;
        if(h0.shouldEncodeElementDefault(r0, 0) || commentCreateRequestDTO0.parentCommentId != null) {
            h0.encodeNullableSerializableElement(r0, 0, I0.INSTANCE, commentCreateRequestDTO0.parentCommentId);
        }
        h0.encodeStringElement(r0, 1, commentCreateRequestDTO0.content);
        if(h0.shouldEncodeElementDefault(r0, 2) || commentCreateRequestDTO0.images != null) {
            h0.encodeNullableSerializableElement(r0, 2, ((kotlinx.serialization.h)arr_l[2].getValue()), commentCreateRequestDTO0.images);
        }
        if(h0.shouldEncodeElementDefault(r0, 3) || commentCreateRequestDTO0.emoticon != null) {
            h0.encodeNullableSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.request.CommentEmoticonAttachmentDTO..serializer.INSTANCE, commentCreateRequestDTO0.emoticon);
        }
    }
}

