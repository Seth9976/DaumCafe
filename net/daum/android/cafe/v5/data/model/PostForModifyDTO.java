package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.PostForModifyModel;
import net.daum.android.cafe.v5.domain.model.PostImageSizeConfigModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000223B?\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u00A2\u0006\u0004\b\r\u0010\u000EB[\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\u000E\u0010\u0007\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\u0004\b\r\u0010\u0013J\b\u0010\u001D\u001A\u00020\u0002H\u0016J\t\u0010\u001E\u001A\u00020\u0004H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0004H\u00C6\u0003J\t\u0010 \u001A\u00020\u0004H\u00C6\u0003J\u000F\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00040\bH\u00C6\u0003J\t\u0010\"\u001A\u00020\nH\u00C6\u0003J\t\u0010#\u001A\u00020\fH\u00C6\u0003JK\u0010$\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\u000E\b\u0002\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\fH\u00C6\u0001J\u0013\u0010%\u001A\u00020\f2\b\u0010&\u001A\u0004\u0018\u00010\'H\u00D6\u0003J\t\u0010(\u001A\u00020\u0010H\u00D6\u0001J\t\u0010)\u001A\u00020\u0004H\u00D6\u0001J%\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020\u00002\u0006\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u000200H\u0001\u00A2\u0006\u0002\b1R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0006\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00040\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\u001C\u00A8\u00064"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostForModifyDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/PostForModifyModel;", "title", "", "content", "writerProfileId", "options", "", "imageSizeConfig", "Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;", "isPostWriter", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;Z)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;ZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getWriterProfileId", "getOptions", "()Ljava/util/List;", "getImageSizeConfig", "()Lnet/daum/android/cafe/v5/data/model/PostImageSizeConfigDTO;", "()Z", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class PostForModifyDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/PostForModifyDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/PostForModifyDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer postForModifyDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = postForModifyDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.PostForModifyDTO", postForModifyDTO$$serializer0, 6);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("writerProfileId", false);
            pluginGeneratedSerialDescriptor0.addElement("options", true);
            pluginGeneratedSerialDescriptor0.addElement("imageSizeConfig", false);
            pluginGeneratedSerialDescriptor0.addElement("isPostWriter", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            l[] arr_l = PostForModifyDTO.$childSerializers;
            return new b[]{I0.INSTANCE, I0.INSTANCE, I0.INSTANCE, arr_l[3].getValue(), arr_l[4].getValue(), i.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final PostForModifyDTO deserialize(j j0) {
            String s5;
            int v;
            List list1;
            String s4;
            boolean z;
            String s3;
            PostImageSizeConfigDTO postImageSizeConfigDTO0;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            l[] arr_l = PostForModifyDTO.$childSerializers;
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                String s1 = f0.decodeStringElement(r0, 1);
                String s2 = f0.decodeStringElement(r0, 2);
                List list0 = (List)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), null);
                postImageSizeConfigDTO0 = (PostImageSizeConfigDTO)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), null);
                s3 = s;
                z = f0.decodeBooleanElement(r0, 5);
                s4 = s2;
                list1 = list0;
                v = 0x3F;
                s5 = s1;
            }
            else {
                boolean z1 = false;
                String s6 = null;
                String s7 = null;
                String s8 = null;
                List list2 = null;
                PostImageSizeConfigDTO postImageSizeConfigDTO1 = null;
                int v1 = 0;
                boolean z2 = true;
                while(z2) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z2 = false;
                            break;
                        }
                        case 0: {
                            s6 = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            s7 = f0.decodeStringElement(r0, 1);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            s8 = f0.decodeStringElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            list2 = (List)f0.decodeSerializableElement(r0, 3, ((kotlinx.serialization.a)arr_l[3].getValue()), list2);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            postImageSizeConfigDTO1 = (PostImageSizeConfigDTO)f0.decodeSerializableElement(r0, 4, ((kotlinx.serialization.a)arr_l[4].getValue()), postImageSizeConfigDTO1);
                            v1 |= 16;
                            break;
                        }
                        case 5: {
                            z1 = f0.decodeBooleanElement(r0, 5);
                            v1 |= 0x20;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z = z1;
                v = v1;
                s3 = s6;
                s5 = s7;
                s4 = s8;
                list1 = list2;
                postImageSizeConfigDTO0 = postImageSizeConfigDTO1;
            }
            f0.endStructure(r0);
            return new PostForModifyDTO(v, s3, s5, s4, list1, postImageSizeConfigDTO0, z, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(J8.l l0, Object object0) {
            this.serialize(l0, ((PostForModifyDTO)object0));
        }

        public final void serialize(J8.l l0, PostForModifyDTO postForModifyDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(postForModifyDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            PostForModifyDTO.write$Self$app_prodRelease(postForModifyDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/PostForModifyDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/PostForModifyDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String content;
    private final PostImageSizeConfigDTO imageSizeConfig;
    private final boolean isPostWriter;
    private final List options;
    private final String title;
    private final String writerProfileId;

    static {
        PostForModifyDTO.Companion = new Companion(null);
        PostForModifyDTO.$stable = 8;
        c c0 = new c(7);
        l l0 = n.lazy(LazyThreadSafetyMode.PUBLICATION, c0);
        c c1 = new c(8);
        PostForModifyDTO.$childSerializers = new l[]{null, null, null, l0, n.lazy(LazyThreadSafetyMode.PUBLICATION, c1), null};
    }

    public PostForModifyDTO(int v, String s, String s1, String s2, List list0, PostImageSizeConfigDTO postImageSizeConfigDTO0, boolean z, D0 d00) {
        if(55 != (v & 55)) {
            t0.throwMissingFieldException(v, 55, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.title = s;
        this.content = s1;
        this.writerProfileId = s2;
        this.options = (v & 8) == 0 ? h0.emptyList() : list0;
        this.imageSizeConfig = postImageSizeConfigDTO0;
        this.isPostWriter = z;
    }

    public PostForModifyDTO(String s, String s1, String s2, List list0, PostImageSizeConfigDTO postImageSizeConfigDTO0, boolean z) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(postImageSizeConfigDTO0, "imageSizeConfig");
        super();
        this.title = s;
        this.content = s1;
        this.writerProfileId = s2;
        this.options = list0;
        this.imageSizeConfig = postImageSizeConfigDTO0;
        this.isPostWriter = z;
    }

    public PostForModifyDTO(String s, String s1, String s2, List list0, PostImageSizeConfigDTO postImageSizeConfigDTO0, boolean z, int v, s s3) {
        if((v & 8) != 0) {
            list0 = h0.emptyList();
        }
        this(s, s1, s2, list0, postImageSizeConfigDTO0, z);
    }

    private static final b _childSerializers$_anonymous_() {
        return new kotlinx.serialization.internal.f(I0.INSTANCE);
    }

    private static final b _childSerializers$_anonymous_$0() {
        return PostImageSizeConfigDTO.Companion.serializer();
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.writerProfileId;
    }

    public final List component4() {
        return this.options;
    }

    public final PostImageSizeConfigDTO component5() {
        return this.imageSizeConfig;
    }

    public final boolean component6() {
        return this.isPostWriter;
    }

    public final PostForModifyDTO copy(String s, String s1, String s2, List list0, PostImageSizeConfigDTO postImageSizeConfigDTO0, boolean z) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(postImageSizeConfigDTO0, "imageSizeConfig");
        return new PostForModifyDTO(s, s1, s2, list0, postImageSizeConfigDTO0, z);
    }

    public static PostForModifyDTO copy$default(PostForModifyDTO postForModifyDTO0, String s, String s1, String s2, List list0, PostImageSizeConfigDTO postImageSizeConfigDTO0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = postForModifyDTO0.title;
        }
        if((v & 2) != 0) {
            s1 = postForModifyDTO0.content;
        }
        if((v & 4) != 0) {
            s2 = postForModifyDTO0.writerProfileId;
        }
        if((v & 8) != 0) {
            list0 = postForModifyDTO0.options;
        }
        if((v & 16) != 0) {
            postImageSizeConfigDTO0 = postForModifyDTO0.imageSizeConfig;
        }
        if((v & 0x20) != 0) {
            z = postForModifyDTO0.isPostWriter;
        }
        return postForModifyDTO0.copy(s, s1, s2, list0, postImageSizeConfigDTO0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostForModifyDTO)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostForModifyDTO)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((PostForModifyDTO)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostForModifyDTO)object0).writerProfileId)) {
            return false;
        }
        if(!A.areEqual(this.options, ((PostForModifyDTO)object0).options)) {
            return false;
        }
        return this.imageSizeConfig == ((PostForModifyDTO)object0).imageSizeConfig ? this.isPostWriter == ((PostForModifyDTO)object0).isPostWriter : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final PostImageSizeConfigDTO getImageSizeConfig() {
        return this.imageSizeConfig;
    }

    public final List getOptions() {
        return this.options;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.isPostWriter) + (this.imageSizeConfig.hashCode() + j0.i(this.options, j0.e(j0.e(this.title.hashCode() * 0x1F, 0x1F, this.content), 0x1F, this.writerProfileId), 0x1F)) * 0x1F;
    }

    public final boolean isPostWriter() {
        return this.isPostWriter;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public PostForModifyModel toModel() {
        net.daum.android.cafe.v5.domain.base.a a0 = this.imageSizeConfig.toModel();
        return new PostForModifyModel(this.title, this.content, this.writerProfileId, this.options, ((PostImageSizeConfigModel)a0), this.isPostWriter);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("PostForModifyDTO(title=", this.title, ", content=", this.content, ", writerProfileId=");
        stringBuilder0.append(this.writerProfileId);
        stringBuilder0.append(", options=");
        stringBuilder0.append(this.options);
        stringBuilder0.append(", imageSizeConfig=");
        stringBuilder0.append(this.imageSizeConfig);
        stringBuilder0.append(", isPostWriter=");
        stringBuilder0.append(this.isPostWriter);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }

    public static final void write$Self$app_prodRelease(PostForModifyDTO postForModifyDTO0, h h0, r r0) {
        l[] arr_l = PostForModifyDTO.$childSerializers;
        h0.encodeStringElement(r0, 0, postForModifyDTO0.title);
        h0.encodeStringElement(r0, 1, postForModifyDTO0.content);
        h0.encodeStringElement(r0, 2, postForModifyDTO0.writerProfileId);
        if(h0.shouldEncodeElementDefault(r0, 3) || !A.areEqual(postForModifyDTO0.options, h0.emptyList())) {
            h0.encodeSerializableElement(r0, 3, ((kotlinx.serialization.h)arr_l[3].getValue()), postForModifyDTO0.options);
        }
        h0.encodeSerializableElement(r0, 4, ((kotlinx.serialization.h)arr_l[4].getValue()), postForModifyDTO0.imageSizeConfig);
        h0.encodeBooleanElement(r0, 5, postForModifyDTO0.isPostWriter);
    }
}

