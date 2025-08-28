package net.daum.android.cafe.v5.data.model;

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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentsModel;
import net.daum.android.cafe.v5.domain.model.PostOptionsModel;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000201B1\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\f\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\u0004\b\f\u0010\rBG\b\u0010\u0012\u0006\u0010\u000E\u001A\u00020\u000B\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\u000E\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\u0004\b\f\u0010\u0011J\b\u0010\u001B\u001A\u00020\u0002H\u0016J\t\u0010\u001C\u001A\u00020\u0004H\u00C6\u0003J\u000F\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\tH\u00C6\u0003J\u0010\u0010\u001F\u001A\u0004\u0018\u00010\u000BH\u00C6\u0003\u00A2\u0006\u0002\u0010\u0019J>\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\u000E\b\u0002\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001A\u00020\t2\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000BH\u00C6\u0001\u00A2\u0006\u0002\u0010!J\u0013\u0010\"\u001A\u00020\t2\b\u0010#\u001A\u0004\u0018\u00010$H\u00D6\u0003J\t\u0010%\u001A\u00020\u000BH\u00D6\u0001J\t\u0010&\u001A\u00020\'H\u00D6\u0001J%\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020\u00002\u0006\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020.H\u0001\u00A2\u0006\u0002\b/R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\n\n\u0002\u0010\u001A\u001A\u0004\b\u0018\u0010\u0019\u00A8\u00062"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePostCommentsDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/OtablePostCommentsModel;", "post", "Lnet/daum/android/cafe/v5/data/model/PostOptionsDTO;", "comments", "", "Lnet/daum/android/cafe/v5/data/model/OtablePostCommentDTO;", "hasMore", "", "commentsTotalCount", "", "<init>", "(Lnet/daum/android/cafe/v5/data/model/PostOptionsDTO;Ljava/util/List;ZLjava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/PostOptionsDTO;Ljava/util/List;ZLjava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPost", "()Lnet/daum/android/cafe/v5/data/model/PostOptionsDTO;", "getComments", "()Ljava/util/List;", "getHasMore", "()Z", "getCommentsTotalCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "toModel", "component1", "component2", "component3", "component4", "copy", "(Lnet/daum/android/cafe/v5/data/model/PostOptionsDTO;Ljava/util/List;ZLjava/lang/Integer;)Lnet/daum/android/cafe/v5/data/model/OtablePostCommentsDTO;", "equals", "other", "", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class OtablePostCommentsDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/OtablePostCommentsDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePostCommentsDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer otablePostCommentsDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = otablePostCommentsDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.OtablePostCommentsDTO", otablePostCommentsDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("post", false);
            pluginGeneratedSerialDescriptor0.addElement("comments", false);
            pluginGeneratedSerialDescriptor0.addElement("hasMore", false);
            pluginGeneratedSerialDescriptor0.addElement("commentsTotalCount", true);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = OtablePostCommentsDTO.$childSerializers;
            return new b[]{net.daum.android.cafe.v5.data.model.PostOptionsDTO..serializer.INSTANCE, arr_l[1].getValue(), i.INSTANCE, I8.a.getNullable(S.INSTANCE)};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final OtablePostCommentsDTO deserialize(j j0) {
            int v;
            boolean z1;
            Integer integer0;
            PostOptionsDTO postOptionsDTO1;
            List list1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = OtablePostCommentsDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                PostOptionsDTO postOptionsDTO0 = (PostOptionsDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostOptionsDTO..serializer.INSTANCE, null);
                List list0 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), null);
                boolean z = f0.decodeBooleanElement(r0, 2);
                list1 = list0;
                postOptionsDTO1 = postOptionsDTO0;
                integer0 = (Integer)f0.decodeNullableSerializableElement(r0, 3, S.INSTANCE, null);
                z1 = z;
                v = 15;
            }
            else {
                boolean z2 = false;
                PostOptionsDTO postOptionsDTO2 = null;
                List list2 = null;
                Integer integer1 = null;
                int v1 = 0;
                boolean z3 = true;
                while(z3) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z3 = false;
                            break;
                        }
                        case 0: {
                            postOptionsDTO2 = (PostOptionsDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostOptionsDTO..serializer.INSTANCE, postOptionsDTO2);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            list2 = (List)f0.decodeSerializableElement(r0, 1, ((kotlinx.serialization.a)arr_l[1].getValue()), list2);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            z2 = f0.decodeBooleanElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            integer1 = (Integer)f0.decodeNullableSerializableElement(r0, 3, S.INSTANCE, integer1);
                            v1 |= 8;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z1 = z2;
                v = v1;
                postOptionsDTO1 = postOptionsDTO2;
                list1 = list2;
                integer0 = integer1;
            }
            f0.endStructure(r0);
            return new OtablePostCommentsDTO(v, postOptionsDTO1, list1, z1, integer0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((OtablePostCommentsDTO)object0));
        }

        public final void serialize(J8.l l0, OtablePostCommentsDTO otablePostCommentsDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(otablePostCommentsDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            OtablePostCommentsDTO.write$Self$app_prodRelease(otablePostCommentsDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/OtablePostCommentsDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/OtablePostCommentsDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final List comments;
    private final Integer commentsTotalCount;
    private final boolean hasMore;
    private final PostOptionsDTO post;

    static {
        OtablePostCommentsDTO.Companion = new Companion(null);
        OtablePostCommentsDTO.$stable = 8;
        net.daum.android.cafe.v5.data.model.b b0 = new net.daum.android.cafe.v5.data.model.b(21);
        OtablePostCommentsDTO.$childSerializers = new l[]{null, n.lazy(LazyThreadSafetyMode.PUBLICATION, b0), null, null};
    }

    public OtablePostCommentsDTO(int v, PostOptionsDTO postOptionsDTO0, List list0, boolean z, Integer integer0, D0 d00) {
        if(7 != (v & 7)) {
            t0.throwMissingFieldException(v, 7, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.post = postOptionsDTO0;
        this.comments = list0;
        this.hasMore = z;
        if((v & 8) == 0) {
            this.commentsTotalCount = null;
            return;
        }
        this.commentsTotalCount = integer0;
    }

    public OtablePostCommentsDTO(PostOptionsDTO postOptionsDTO0, List list0, boolean z, Integer integer0) {
        A.checkNotNullParameter(postOptionsDTO0, "post");
        A.checkNotNullParameter(list0, "comments");
        super();
        this.post = postOptionsDTO0;
        this.comments = list0;
        this.hasMore = z;
        this.commentsTotalCount = integer0;
    }

    public OtablePostCommentsDTO(PostOptionsDTO postOptionsDTO0, List list0, boolean z, Integer integer0, int v, s s0) {
        if((v & 8) != 0) {
            integer0 = null;
        }
        this(postOptionsDTO0, list0, z, integer0);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(net.daum.android.cafe.v5.data.model.OtablePostCommentDTO..serializer.INSTANCE);
    }

    public final PostOptionsDTO component1() {
        return this.post;
    }

    public final List component2() {
        return this.comments;
    }

    public final boolean component3() {
        return this.hasMore;
    }

    public final Integer component4() {
        return this.commentsTotalCount;
    }

    public final OtablePostCommentsDTO copy(PostOptionsDTO postOptionsDTO0, List list0, boolean z, Integer integer0) {
        A.checkNotNullParameter(postOptionsDTO0, "post");
        A.checkNotNullParameter(list0, "comments");
        return new OtablePostCommentsDTO(postOptionsDTO0, list0, z, integer0);
    }

    public static OtablePostCommentsDTO copy$default(OtablePostCommentsDTO otablePostCommentsDTO0, PostOptionsDTO postOptionsDTO0, List list0, boolean z, Integer integer0, int v, Object object0) {
        if((v & 1) != 0) {
            postOptionsDTO0 = otablePostCommentsDTO0.post;
        }
        if((v & 2) != 0) {
            list0 = otablePostCommentsDTO0.comments;
        }
        if((v & 4) != 0) {
            z = otablePostCommentsDTO0.hasMore;
        }
        if((v & 8) != 0) {
            integer0 = otablePostCommentsDTO0.commentsTotalCount;
        }
        return otablePostCommentsDTO0.copy(postOptionsDTO0, list0, z, integer0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof OtablePostCommentsDTO)) {
            return false;
        }
        if(!A.areEqual(this.post, ((OtablePostCommentsDTO)object0).post)) {
            return false;
        }
        if(!A.areEqual(this.comments, ((OtablePostCommentsDTO)object0).comments)) {
            return false;
        }
        return this.hasMore == ((OtablePostCommentsDTO)object0).hasMore ? A.areEqual(this.commentsTotalCount, ((OtablePostCommentsDTO)object0).commentsTotalCount) : false;
    }

    public final List getComments() {
        return this.comments;
    }

    public final Integer getCommentsTotalCount() {
        return this.commentsTotalCount;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final PostOptionsDTO getPost() {
        return this.post;
    }

    @Override
    public int hashCode() {
        int v = j0.f(j0.i(this.comments, this.post.hashCode() * 0x1F, 0x1F), 0x1F, this.hasMore);
        return this.commentsTotalCount == null ? v : v + this.commentsTotalCount.hashCode();
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public OtablePostCommentsModel toModel() {
        PostOptionsModel postOptionsModel0 = this.post.toModel();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.comments, 10));
        for(Object object0: this.comments) {
            arrayList0.add(((OtablePostCommentDTO)object0).toModel());
        }
        return this.commentsTotalCount == null ? new OtablePostCommentsModel(postOptionsModel0, arrayList0, this.hasMore, 0) : new OtablePostCommentsModel(postOptionsModel0, arrayList0, this.hasMore, ((int)this.commentsTotalCount));
    }

    @Override
    public String toString() {
        return "OtablePostCommentsDTO(post=" + this.post + ", comments=" + this.comments + ", hasMore=" + this.hasMore + ", commentsTotalCount=" + this.commentsTotalCount + ")";
    }

    public static final void write$Self$app_prodRelease(OtablePostCommentsDTO otablePostCommentsDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.PostOptionsDTO..serializer.INSTANCE, otablePostCommentsDTO0.post);
        h0.encodeSerializableElement(r0, 1, ((kotlinx.serialization.h)OtablePostCommentsDTO.$childSerializers[1].getValue()), otablePostCommentsDTO0.comments);
        h0.encodeBooleanElement(r0, 2, otablePostCommentsDTO0.hasMore);
        if(h0.shouldEncodeElementDefault(r0, 3) || otablePostCommentsDTO0.commentsTotalCount != null) {
            h0.encodeNullableSerializableElement(r0, 3, S.INSTANCE, otablePostCommentsDTO0.commentsTotalCount);
        }
    }
}

