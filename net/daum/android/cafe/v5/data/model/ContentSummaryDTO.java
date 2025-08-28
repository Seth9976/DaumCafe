package net.daum.android.cafe.v5.data.model;

import J8.h;
import J8.j;
import J8.l;
import androidx.compose.animation.j0;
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
import kotlinx.serialization.internal.S;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.ContentSummaryModel;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002/0B7\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\u0004\b\u000B\u0010\fBK\b\u0010\u0012\u0006\u0010\r\u001A\u00020\b\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u000F\u00A2\u0006\u0004\b\u000B\u0010\u0010J\b\u0010\u001A\u001A\u00020\u0002H\u0016J\t\u0010\u001B\u001A\u00020\u0004H\u00C6\u0003J\u0010\u0010\u001C\u001A\u0004\u0018\u00010\u0006H\u00C6\u0003\u00A2\u0006\u0002\u0010\u0014J\t\u0010\u001D\u001A\u00020\bH\u00C6\u0003J\u000B\u0010\u001E\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003J\u000B\u0010\u001F\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003JF\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u0004H\u00C6\u0001\u00A2\u0006\u0002\u0010!J\u0013\u0010\"\u001A\u00020\u00062\b\u0010#\u001A\u0004\u0018\u00010$H\u00D6\u0003J\t\u0010%\u001A\u00020\bH\u00D6\u0001J\t\u0010&\u001A\u00020\u0004H\u00D6\u0001J%\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020\u00002\u0006\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020-H\u0001\u00A2\u0006\u0002\b.R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\n\n\u0002\u0010\u0015\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001A\u0004\u0018\u00010\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0012\u00A8\u00061"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/ContentSummaryModel;", "content", "", "hasMoreContent", "", "imageCount", "", "representationImage", "video", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/Boolean;ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContent", "()Ljava/lang/String;", "getHasMoreContent", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getImageCount", "()I", "getRepresentationImage", "getVideo", "toModel", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;ILjava/lang/String;Ljava/lang/String;)Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class ContentSummaryDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/ContentSummaryDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer contentSummaryDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = contentSummaryDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.ContentSummaryDTO", contentSummaryDTO$$serializer0, 5);
            pluginGeneratedSerialDescriptor0.addElement("content", false);
            pluginGeneratedSerialDescriptor0.addElement("hasMoreContent", true);
            pluginGeneratedSerialDescriptor0.addElement("imageCount", false);
            pluginGeneratedSerialDescriptor0.addElement("representationImage", false);
            pluginGeneratedSerialDescriptor0.addElement("video", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            b b0 = I8.a.getNullable(i.INSTANCE);
            b b1 = I8.a.getNullable(I0.INSTANCE);
            b b2 = I8.a.getNullable(I0.INSTANCE);
            return new b[]{I0.INSTANCE, b0, S.INSTANCE, b1, b2};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final ContentSummaryDTO deserialize(j j0) {
            int v2;
            Boolean boolean1;
            int v1;
            String s3;
            String s2;
            String s1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                Boolean boolean0 = (Boolean)f0.decodeNullableSerializableElement(r0, 1, i.INSTANCE, null);
                int v = f0.decodeIntElement(r0, 2);
                s1 = s;
                s2 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, null);
                s3 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, null);
                v1 = v;
                boolean1 = boolean0;
                v2 = 0x1F;
            }
            else {
                int v3 = 0;
                String s4 = null;
                Boolean boolean2 = null;
                String s5 = null;
                String s6 = null;
                int v4 = 0;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            s4 = f0.decodeStringElement(r0, 0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            boolean2 = (Boolean)f0.decodeNullableSerializableElement(r0, 1, i.INSTANCE, boolean2);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            v3 = f0.decodeIntElement(r0, 2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            s5 = (String)f0.decodeNullableSerializableElement(r0, 3, I0.INSTANCE, s5);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            s6 = (String)f0.decodeNullableSerializableElement(r0, 4, I0.INSTANCE, s6);
                            v4 |= 16;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v3;
                v2 = v4;
                s1 = s4;
                boolean1 = boolean2;
                s2 = s5;
                s3 = s6;
            }
            f0.endStructure(r0);
            return new ContentSummaryDTO(v2, s1, boolean1, v1, s2, s3, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((ContentSummaryDTO)object0));
        }

        public final void serialize(l l0, ContentSummaryDTO contentSummaryDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(contentSummaryDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            ContentSummaryDTO.write$Self$app_prodRelease(contentSummaryDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String content;
    private final Boolean hasMoreContent;
    private final int imageCount;
    private final String representationImage;
    private final String video;

    static {
        ContentSummaryDTO.Companion = new Companion(null);
    }

    public ContentSummaryDTO(int v, String s, Boolean boolean0, int v1, String s1, String s2, D0 d00) {
        if(29 != (v & 29)) {
            t0.throwMissingFieldException(v, 29, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.content = s;
        this.hasMoreContent = (v & 2) == 0 ? null : boolean0;
        this.imageCount = v1;
        this.representationImage = s1;
        this.video = s2;
    }

    public ContentSummaryDTO(String s, Boolean boolean0, int v, String s1, String s2) {
        A.checkNotNullParameter(s, "content");
        super();
        this.content = s;
        this.hasMoreContent = boolean0;
        this.imageCount = v;
        this.representationImage = s1;
        this.video = s2;
    }

    public ContentSummaryDTO(String s, Boolean boolean0, int v, String s1, String s2, int v1, s s3) {
        if((v1 & 2) != 0) {
            boolean0 = null;
        }
        this(s, boolean0, v, s1, s2);
    }

    public final String component1() {
        return this.content;
    }

    public final Boolean component2() {
        return this.hasMoreContent;
    }

    public final int component3() {
        return this.imageCount;
    }

    public final String component4() {
        return this.representationImage;
    }

    public final String component5() {
        return this.video;
    }

    public final ContentSummaryDTO copy(String s, Boolean boolean0, int v, String s1, String s2) {
        A.checkNotNullParameter(s, "content");
        return new ContentSummaryDTO(s, boolean0, v, s1, s2);
    }

    public static ContentSummaryDTO copy$default(ContentSummaryDTO contentSummaryDTO0, String s, Boolean boolean0, int v, String s1, String s2, int v1, Object object0) {
        if((v1 & 1) != 0) {
            s = contentSummaryDTO0.content;
        }
        if((v1 & 2) != 0) {
            boolean0 = contentSummaryDTO0.hasMoreContent;
        }
        if((v1 & 4) != 0) {
            v = contentSummaryDTO0.imageCount;
        }
        if((v1 & 8) != 0) {
            s1 = contentSummaryDTO0.representationImage;
        }
        if((v1 & 16) != 0) {
            s2 = contentSummaryDTO0.video;
        }
        return contentSummaryDTO0.copy(s, boolean0, v, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ContentSummaryDTO)) {
            return false;
        }
        if(!A.areEqual(this.content, ((ContentSummaryDTO)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.hasMoreContent, ((ContentSummaryDTO)object0).hasMoreContent)) {
            return false;
        }
        if(this.imageCount != ((ContentSummaryDTO)object0).imageCount) {
            return false;
        }
        return A.areEqual(this.representationImage, ((ContentSummaryDTO)object0).representationImage) ? A.areEqual(this.video, ((ContentSummaryDTO)object0).video) : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final Boolean getHasMoreContent() {
        return this.hasMoreContent;
    }

    public final int getImageCount() {
        return this.imageCount;
    }

    public final String getRepresentationImage() {
        return this.representationImage;
    }

    public final String getVideo() {
        return this.video;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.c(this.imageCount, (this.content.hashCode() * 0x1F + (this.hasMoreContent == null ? 0 : this.hasMoreContent.hashCode())) * 0x1F, 0x1F);
        int v2 = this.representationImage == null ? 0 : this.representationImage.hashCode();
        String s = this.video;
        if(s != null) {
            v = s.hashCode();
        }
        return (v1 + v2) * 0x1F + v;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public ContentSummaryModel toModel() {
        return this.hasMoreContent == null ? new ContentSummaryModel(this.content, false, this.imageCount, this.representationImage, this.video) : new ContentSummaryModel(this.content, this.hasMoreContent.booleanValue(), this.imageCount, this.representationImage, this.video);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ContentSummaryDTO(content=");
        stringBuilder0.append(this.content);
        stringBuilder0.append(", hasMoreContent=");
        stringBuilder0.append(this.hasMoreContent);
        stringBuilder0.append(", imageCount=");
        j0.y(this.imageCount, ", representationImage=", this.representationImage, ", video=", stringBuilder0);
        return j0.r(stringBuilder0, this.video, ")");
    }

    public static final void write$Self$app_prodRelease(ContentSummaryDTO contentSummaryDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, contentSummaryDTO0.content);
        if(h0.shouldEncodeElementDefault(r0, 1) || contentSummaryDTO0.hasMoreContent != null) {
            h0.encodeNullableSerializableElement(r0, 1, i.INSTANCE, contentSummaryDTO0.hasMoreContent);
        }
        h0.encodeIntElement(r0, 2, contentSummaryDTO0.imageCount);
        h0.encodeNullableSerializableElement(r0, 3, I0.INSTANCE, contentSummaryDTO0.representationImage);
        h0.encodeNullableSerializableElement(r0, 4, I0.INSTANCE, contentSummaryDTO0.video);
    }
}

