package net.daum.android.cafe.v5.data.model.request;

import J8.h;
import J8.j;
import androidx.compose.animation.j0;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.a;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.D0;
import kotlinx.serialization.internal.G;
import kotlinx.serialization.internal.H;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.d;
import net.daum.android.cafe.v5.data.model.PostImageSizeConfigDTO;
import net.daum.android.cafe.v5.domain.model.request.PostCreateRequestModel;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002()B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\b\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E¢\u0006\u0004\b\t\u0010\u000FJ\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0006HÆ\u0003J\t\u0010\u001A\u001A\u00020\bHÆ\u0003J1\u0010\u001B\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u001C\u001A\u00020\u00062\b\u0010\u001D\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001E\u001A\u00020\fHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0003HÖ\u0001J%\u0010 \u001A\u00020!2\u0006\u0010\"\u001A\u00020\u00002\u0006\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&H\u0001¢\u0006\u0002\b\'R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/PostCreateRequestDTO;", "", "title", "", "content", "copyAllowed", "", "imageSizeConfig", "Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;ZLnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getCopyAllowed", "()Z", "getImageSizeConfig", "()Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "Companion", "$serializer", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class PostCreateRequestDTO {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/request/PostCreateRequestDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/request/PostCreateRequestDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer postCreateRequestDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = postCreateRequestDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.request.PostCreateRequestDTO", postCreateRequestDTO$$serializer0, 4);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("copyAllowed", false);
            pluginGeneratedSerialDescriptor0.addElement("imageSizeConfig", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = PostCreateRequestDTO.$childSerializers;
            return new b[]{I0.INSTANCE, I0.INSTANCE, i.INSTANCE, arr_l[3].getValue()};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final PostCreateRequestDTO deserialize(j j0) {
            String s3;
            int v;
            boolean z1;
            String s2;
            PostImageSizeConfigDTO postImageSizeConfigDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = PostCreateRequestDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                boolean z = f0.decodeBooleanElement(r0, 2);
                postImageSizeConfigDTO0 = (PostImageSizeConfigDTO)f0.decodeSerializableElement(r0, 3, ((a)arr_l[3].getValue()), null);
                s2 = s;
                z1 = z;
                v = 15;
                s3 = s1;
            }
            else {
                boolean z2 = false;
                String s4 = null;
                String s5 = null;
                PostImageSizeConfigDTO postImageSizeConfigDTO1 = null;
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
                            s4 = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s5 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            z2 = f0.decodeBooleanElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            postImageSizeConfigDTO1 = (PostImageSizeConfigDTO)f0.decodeSerializableElement(r0, 3, ((a)arr_l[3].getValue()), postImageSizeConfigDTO1);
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
                s2 = s4;
                s3 = s5;
                postImageSizeConfigDTO0 = postImageSizeConfigDTO1;
            }
            f0.endStructure(r0);
            return new PostCreateRequestDTO(v, s2, s3, z1, postImageSizeConfigDTO0, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((PostCreateRequestDTO)object0));
        }

        public final void serialize(J8.l l0, PostCreateRequestDTO postCreateRequestDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(postCreateRequestDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            PostCreateRequestDTO.write$Self$app_prodRelease(postCreateRequestDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016J\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00030\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/request/PostCreateRequestDTO$Companion;", "Lnet/daum/android/cafe/v5/data/base/BaseRequestDTO;", "Lnet/daum/android/cafe/v5/domain/model/request/PostCreateRequestModel;", "Lnet/daum/android/cafe/v5/data/model/request/PostCreateRequestDTO;", "<init>", "()V", "from", "requestModel", "serializer", "Lkotlinx/serialization/KSerializer;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements d {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.data.base.d
        public Object from(net.daum.android.cafe.v5.domain.base.b b0) {
            return this.from(((PostCreateRequestModel)b0));
        }

        public PostCreateRequestDTO from(PostCreateRequestModel postCreateRequestModel0) {
            A.checkNotNullParameter(postCreateRequestModel0, "requestModel");
            return new PostCreateRequestDTO(postCreateRequestModel0.getTitle(), postCreateRequestModel0.getContent(), postCreateRequestModel0.getCopyAllowed(), PostImageSizeConfigDTO.Companion.from(postCreateRequestModel0.getImageSizeConfig()));
        }

        public final b serializer() {
            return .serializer.INSTANCE;
        }
    }

    private static final l[] $childSerializers;
    public static final int $stable;
    public static final Companion Companion;
    private final String content;
    private final boolean copyAllowed;
    private final PostImageSizeConfigDTO imageSizeConfig;
    private final String title;

    static {
        PostCreateRequestDTO.Companion = new Companion(null);
        net.daum.android.cafe.v5.data.model.request.a a0 = new net.daum.android.cafe.v5.data.model.request.a(0);
        PostCreateRequestDTO.$childSerializers = new l[]{null, null, null, n.lazy(LazyThreadSafetyMode.PUBLICATION, a0)};
    }

    public PostCreateRequestDTO(int v, String s, String s1, boolean z, PostImageSizeConfigDTO postImageSizeConfigDTO0, D0 d00) {
        if(15 != (v & 15)) {
            t0.throwMissingFieldException(v, 15, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.title = s;
        this.content = s1;
        this.copyAllowed = z;
        this.imageSizeConfig = postImageSizeConfigDTO0;
    }

    public PostCreateRequestDTO(String s, String s1, boolean z, PostImageSizeConfigDTO postImageSizeConfigDTO0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(postImageSizeConfigDTO0, "imageSizeConfig");
        super();
        this.title = s;
        this.content = s1;
        this.copyAllowed = z;
        this.imageSizeConfig = postImageSizeConfigDTO0;
    }

    private static final b _childSerializers$_anonymous_() {
        return PostImageSizeConfigDTO.Companion.serializer();
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.content;
    }

    public final boolean component3() {
        return this.copyAllowed;
    }

    public final PostImageSizeConfigDTO component4() {
        return this.imageSizeConfig;
    }

    public final PostCreateRequestDTO copy(String s, String s1, boolean z, PostImageSizeConfigDTO postImageSizeConfigDTO0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(postImageSizeConfigDTO0, "imageSizeConfig");
        return new PostCreateRequestDTO(s, s1, z, postImageSizeConfigDTO0);
    }

    public static PostCreateRequestDTO copy$default(PostCreateRequestDTO postCreateRequestDTO0, String s, String s1, boolean z, PostImageSizeConfigDTO postImageSizeConfigDTO0, int v, Object object0) {
        if((v & 1) != 0) {
            s = postCreateRequestDTO0.title;
        }
        if((v & 2) != 0) {
            s1 = postCreateRequestDTO0.content;
        }
        if((v & 4) != 0) {
            z = postCreateRequestDTO0.copyAllowed;
        }
        if((v & 8) != 0) {
            postImageSizeConfigDTO0 = postCreateRequestDTO0.imageSizeConfig;
        }
        return postCreateRequestDTO0.copy(s, s1, z, postImageSizeConfigDTO0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostCreateRequestDTO)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostCreateRequestDTO)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((PostCreateRequestDTO)object0).content)) {
            return false;
        }
        return this.copyAllowed == ((PostCreateRequestDTO)object0).copyAllowed ? this.imageSizeConfig == ((PostCreateRequestDTO)object0).imageSizeConfig : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getCopyAllowed() {
        return this.copyAllowed;
    }

    public final PostImageSizeConfigDTO getImageSizeConfig() {
        return this.imageSizeConfig;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return this.imageSizeConfig.hashCode() + j0.f(j0.e(this.title.hashCode() * 0x1F, 0x1F, this.content), 0x1F, this.copyAllowed);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("PostCreateRequestDTO(title=", this.title, ", content=", this.content, ", copyAllowed=");
        stringBuilder0.append(this.copyAllowed);
        stringBuilder0.append(", imageSizeConfig=");
        stringBuilder0.append(this.imageSizeConfig);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(PostCreateRequestDTO postCreateRequestDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, postCreateRequestDTO0.title);
        h0.encodeStringElement(r0, 1, postCreateRequestDTO0.content);
        h0.encodeBooleanElement(r0, 2, postCreateRequestDTO0.copyAllowed);
        h0.encodeSerializableElement(r0, 3, ((kotlinx.serialization.h)PostCreateRequestDTO.$childSerializers[3].getValue()), postCreateRequestDTO0.imageSizeConfig);
    }
}

