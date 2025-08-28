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
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.t0;
import net.daum.android.cafe.v5.data.base.a;
import net.daum.android.cafe.v5.domain.model.PostModel;
import net.daum.android.cafe.v5.domain.model.ProfileModel;
import net.daum.android.cafe.v5.domain.model.TableSummaryModel;
import net.daum.android.cafe.v5.domain.model.WebViewPostModel;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000278B?\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f\u0012\u0006\u0010\r\u001A\u00020\b\u0012\u0006\u0010\u000E\u001A\u00020\u0004\u00A2\u0006\u0004\b\u000F\u0010\u0010B]\b\u0010\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\b\u0010\t\u001A\u0004\u0018\u00010\n\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001A\u00020\b\u0012\b\u0010\u000E\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001A\u0004\u0018\u00010\u0014\u00A2\u0006\u0004\b\u000F\u0010\u0015J\b\u0010!\u001A\u00020\u0002H\u0016J\t\u0010\"\u001A\u00020\u0004H\u00C6\u0003J\t\u0010#\u001A\u00020\u0006H\u00C6\u0003J\t\u0010$\u001A\u00020\bH\u00C6\u0003J\t\u0010%\u001A\u00020\nH\u00C6\u0003J\t\u0010&\u001A\u00020\fH\u00C6\u0003J\t\u0010\'\u001A\u00020\bH\u00C6\u0003J\t\u0010(\u001A\u00020\u0004H\u00C6\u0003JO\u0010)\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\f2\b\b\u0002\u0010\r\u001A\u00020\b2\b\b\u0002\u0010\u000E\u001A\u00020\u0004H\u00C6\u0001J\u0013\u0010*\u001A\u00020\b2\b\u0010+\u001A\u0004\u0018\u00010,H\u00D6\u0003J\t\u0010-\u001A\u00020\u0012H\u00D6\u0001J\t\u0010.\u001A\u00020\u0004H\u00D6\u0001J%\u0010/\u001A\u0002002\u0006\u00101\u001A\u00020\u00002\u0006\u00102\u001A\u0002032\u0006\u00104\u001A\u000205H\u0001\u00A2\u0006\u0002\b6R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001DR\u0011\u0010\u000B\u001A\u00020\f\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u0011\u0010\r\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u001BR\u0011\u0010\u000E\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0017\u00A8\u00069"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/WebViewPostDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/WebViewPostModel;", "contentHtml", "", "post", "Lnet/daum/android/cafe/v5/data/model/PostDTO;", "didIRecommend", "", "table", "Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "writer", "Lnet/daum/android/cafe/v5/data/model/ProfileDTO;", "isPostWriter", "latestCommentId", "<init>", "(Ljava/lang/String;Lnet/daum/android/cafe/v5/data/model/PostDTO;ZLnet/daum/android/cafe/v5/data/model/TableSummaryDTO;Lnet/daum/android/cafe/v5/data/model/ProfileDTO;ZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lnet/daum/android/cafe/v5/data/model/PostDTO;ZLnet/daum/android/cafe/v5/data/model/TableSummaryDTO;Lnet/daum/android/cafe/v5/data/model/ProfileDTO;ZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContentHtml", "()Ljava/lang/String;", "getPost", "()Lnet/daum/android/cafe/v5/data/model/PostDTO;", "getDidIRecommend", "()Z", "getTable", "()Lnet/daum/android/cafe/v5/data/model/TableSummaryDTO;", "getWriter", "()Lnet/daum/android/cafe/v5/data/model/ProfileDTO;", "getLatestCommentId", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class WebViewPostDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/WebViewPostDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/WebViewPostDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer webViewPostDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = webViewPostDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.WebViewPostDTO", webViewPostDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("contentHtml", false);
            pluginGeneratedSerialDescriptor0.addElement("post", false);
            pluginGeneratedSerialDescriptor0.addElement("didIRecommend", false);
            pluginGeneratedSerialDescriptor0.addElement("table", false);
            pluginGeneratedSerialDescriptor0.addElement("writer", false);
            pluginGeneratedSerialDescriptor0.addElement("isPostWriter", false);
            pluginGeneratedSerialDescriptor0.addElement("latestCommentId", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{I0.INSTANCE, net.daum.android.cafe.v5.data.model.PostDTO..serializer.INSTANCE, i.INSTANCE, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, net.daum.android.cafe.v5.data.model.ProfileDTO..serializer.INSTANCE, i.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final WebViewPostDTO deserialize(j j0) {
            int v;
            PostDTO postDTO1;
            boolean z3;
            ProfileDTO profileDTO1;
            TableSummaryDTO tableSummaryDTO1;
            boolean z2;
            String s2;
            String s1;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            if(f0.decodeSequentially()) {
                String s = f0.decodeStringElement(r0, 0);
                PostDTO postDTO0 = (PostDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.PostDTO..serializer.INSTANCE, null);
                boolean z = f0.decodeBooleanElement(r0, 2);
                TableSummaryDTO tableSummaryDTO0 = (TableSummaryDTO)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, null);
                ProfileDTO profileDTO0 = (ProfileDTO)f0.decodeSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.ProfileDTO..serializer.INSTANCE, null);
                boolean z1 = f0.decodeBooleanElement(r0, 5);
                s1 = s;
                s2 = f0.decodeStringElement(r0, 6);
                z2 = z1;
                tableSummaryDTO1 = tableSummaryDTO0;
                profileDTO1 = profileDTO0;
                z3 = z;
                postDTO1 = postDTO0;
                v = 0x7F;
            }
            else {
                boolean z4 = false;
                int v1 = 0;
                String s3 = null;
                PostDTO postDTO2 = null;
                TableSummaryDTO tableSummaryDTO2 = null;
                ProfileDTO profileDTO2 = null;
                String s4 = null;
                boolean z5 = false;
                boolean z6 = true;
                while(z6) {
                    int v2 = f0.decodeElementIndex(r0);
                    switch(v2) {
                        case -1: {
                            z6 = false;
                            break;
                        }
                        case 0: {
                            s3 = f0.decodeStringElement(r0, 0);
                            v1 |= 1;
                            break;
                        }
                        case 1: {
                            postDTO2 = (PostDTO)f0.decodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.PostDTO..serializer.INSTANCE, postDTO2);
                            v1 |= 2;
                            break;
                        }
                        case 2: {
                            z5 = f0.decodeBooleanElement(r0, 2);
                            v1 |= 4;
                            break;
                        }
                        case 3: {
                            tableSummaryDTO2 = (TableSummaryDTO)f0.decodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, tableSummaryDTO2);
                            v1 |= 8;
                            break;
                        }
                        case 4: {
                            profileDTO2 = (ProfileDTO)f0.decodeSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.ProfileDTO..serializer.INSTANCE, profileDTO2);
                            v1 |= 16;
                            break;
                        }
                        case 5: {
                            z4 = f0.decodeBooleanElement(r0, 5);
                            v1 |= 0x20;
                            break;
                        }
                        case 6: {
                            s4 = f0.decodeStringElement(r0, 6);
                            v1 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v2);
                        }
                    }
                }
                z2 = z4;
                z3 = z5;
                v = v1;
                s1 = s3;
                postDTO1 = postDTO2;
                tableSummaryDTO1 = tableSummaryDTO2;
                profileDTO1 = profileDTO2;
                s2 = s4;
            }
            f0.endStructure(r0);
            return new WebViewPostDTO(v, s1, postDTO1, z3, tableSummaryDTO1, profileDTO1, z2, s2, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((WebViewPostDTO)object0));
        }

        public final void serialize(l l0, WebViewPostDTO webViewPostDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(webViewPostDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            WebViewPostDTO.write$Self$app_prodRelease(webViewPostDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/WebViewPostDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/WebViewPostDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final String contentHtml;
    private final boolean didIRecommend;
    private final boolean isPostWriter;
    private final String latestCommentId;
    private final PostDTO post;
    private final TableSummaryDTO table;
    private final ProfileDTO writer;

    static {
        WebViewPostDTO.Companion = new Companion(null);
        WebViewPostDTO.$stable = 8;
    }

    public WebViewPostDTO(int v, String s, PostDTO postDTO0, boolean z, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, boolean z1, String s1, D0 d00) {
        if(0x7F != (v & 0x7F)) {
            t0.throwMissingFieldException(v, 0x7F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.contentHtml = s;
        this.post = postDTO0;
        this.didIRecommend = z;
        this.table = tableSummaryDTO0;
        this.writer = profileDTO0;
        this.isPostWriter = z1;
        this.latestCommentId = s1;
    }

    public WebViewPostDTO(String s, PostDTO postDTO0, boolean z, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, boolean z1, String s1) {
        A.checkNotNullParameter(s, "contentHtml");
        A.checkNotNullParameter(postDTO0, "post");
        A.checkNotNullParameter(tableSummaryDTO0, "table");
        A.checkNotNullParameter(profileDTO0, "writer");
        A.checkNotNullParameter(s1, "latestCommentId");
        super();
        this.contentHtml = s;
        this.post = postDTO0;
        this.didIRecommend = z;
        this.table = tableSummaryDTO0;
        this.writer = profileDTO0;
        this.isPostWriter = z1;
        this.latestCommentId = s1;
    }

    public final String component1() {
        return this.contentHtml;
    }

    public final PostDTO component2() {
        return this.post;
    }

    public final boolean component3() {
        return this.didIRecommend;
    }

    public final TableSummaryDTO component4() {
        return this.table;
    }

    public final ProfileDTO component5() {
        return this.writer;
    }

    public final boolean component6() {
        return this.isPostWriter;
    }

    public final String component7() {
        return this.latestCommentId;
    }

    public final WebViewPostDTO copy(String s, PostDTO postDTO0, boolean z, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, boolean z1, String s1) {
        A.checkNotNullParameter(s, "contentHtml");
        A.checkNotNullParameter(postDTO0, "post");
        A.checkNotNullParameter(tableSummaryDTO0, "table");
        A.checkNotNullParameter(profileDTO0, "writer");
        A.checkNotNullParameter(s1, "latestCommentId");
        return new WebViewPostDTO(s, postDTO0, z, tableSummaryDTO0, profileDTO0, z1, s1);
    }

    public static WebViewPostDTO copy$default(WebViewPostDTO webViewPostDTO0, String s, PostDTO postDTO0, boolean z, TableSummaryDTO tableSummaryDTO0, ProfileDTO profileDTO0, boolean z1, String s1, int v, Object object0) {
        if((v & 1) != 0) {
            s = webViewPostDTO0.contentHtml;
        }
        if((v & 2) != 0) {
            postDTO0 = webViewPostDTO0.post;
        }
        if((v & 4) != 0) {
            z = webViewPostDTO0.didIRecommend;
        }
        if((v & 8) != 0) {
            tableSummaryDTO0 = webViewPostDTO0.table;
        }
        if((v & 16) != 0) {
            profileDTO0 = webViewPostDTO0.writer;
        }
        if((v & 0x20) != 0) {
            z1 = webViewPostDTO0.isPostWriter;
        }
        if((v & 0x40) != 0) {
            s1 = webViewPostDTO0.latestCommentId;
        }
        return webViewPostDTO0.copy(s, postDTO0, z, tableSummaryDTO0, profileDTO0, z1, s1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof WebViewPostDTO)) {
            return false;
        }
        if(!A.areEqual(this.contentHtml, ((WebViewPostDTO)object0).contentHtml)) {
            return false;
        }
        if(!A.areEqual(this.post, ((WebViewPostDTO)object0).post)) {
            return false;
        }
        if(this.didIRecommend != ((WebViewPostDTO)object0).didIRecommend) {
            return false;
        }
        if(!A.areEqual(this.table, ((WebViewPostDTO)object0).table)) {
            return false;
        }
        if(!A.areEqual(this.writer, ((WebViewPostDTO)object0).writer)) {
            return false;
        }
        return this.isPostWriter == ((WebViewPostDTO)object0).isPostWriter ? A.areEqual(this.latestCommentId, ((WebViewPostDTO)object0).latestCommentId) : false;
    }

    public final String getContentHtml() {
        return this.contentHtml;
    }

    public final boolean getDidIRecommend() {
        return this.didIRecommend;
    }

    public final String getLatestCommentId() {
        return this.latestCommentId;
    }

    public final PostDTO getPost() {
        return this.post;
    }

    public final TableSummaryDTO getTable() {
        return this.table;
    }

    public final ProfileDTO getWriter() {
        return this.writer;
    }

    @Override
    public int hashCode() {
        return this.latestCommentId.hashCode() + j0.f((this.writer.hashCode() + (this.table.hashCode() + j0.f((this.post.hashCode() + this.contentHtml.hashCode() * 0x1F) * 0x1F, 0x1F, this.didIRecommend)) * 0x1F) * 0x1F, 0x1F, this.isPostWriter);
    }

    public final boolean isPostWriter() {
        return this.isPostWriter;
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public WebViewPostModel toModel() {
        PostModel postModel0 = this.post.toModel();
        TableSummaryModel tableSummaryModel0 = this.table.toModel();
        ProfileModel profileModel0 = this.writer.toModel();
        return new WebViewPostModel(this.contentHtml, postModel0, this.didIRecommend, tableSummaryModel0, profileModel0, this.isPostWriter, this.latestCommentId);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WebViewPostDTO(contentHtml=");
        stringBuilder0.append(this.contentHtml);
        stringBuilder0.append(", post=");
        stringBuilder0.append(this.post);
        stringBuilder0.append(", didIRecommend=");
        stringBuilder0.append(this.didIRecommend);
        stringBuilder0.append(", table=");
        stringBuilder0.append(this.table);
        stringBuilder0.append(", writer=");
        stringBuilder0.append(this.writer);
        stringBuilder0.append(", isPostWriter=");
        stringBuilder0.append(this.isPostWriter);
        stringBuilder0.append(", latestCommentId=");
        return j0.r(stringBuilder0, this.latestCommentId, ")");
    }

    public static final void write$Self$app_prodRelease(WebViewPostDTO webViewPostDTO0, h h0, r r0) {
        h0.encodeStringElement(r0, 0, webViewPostDTO0.contentHtml);
        h0.encodeSerializableElement(r0, 1, net.daum.android.cafe.v5.data.model.PostDTO..serializer.INSTANCE, webViewPostDTO0.post);
        h0.encodeBooleanElement(r0, 2, webViewPostDTO0.didIRecommend);
        h0.encodeSerializableElement(r0, 3, net.daum.android.cafe.v5.data.model.TableSummaryDTO..serializer.INSTANCE, webViewPostDTO0.table);
        h0.encodeSerializableElement(r0, 4, net.daum.android.cafe.v5.data.model.ProfileDTO..serializer.INSTANCE, webViewPostDTO0.writer);
        h0.encodeBooleanElement(r0, 5, webViewPostDTO0.isPostWriter);
        h0.encodeStringElement(r0, 6, webViewPostDTO0.latestCommentId);
    }
}

