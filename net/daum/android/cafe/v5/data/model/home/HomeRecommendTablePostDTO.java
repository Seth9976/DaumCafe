package net.daum.android.cafe.v5.data.model.home;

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
import net.daum.android.cafe.v5.data.model.ContentSummaryDTO;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendTablePostModel;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000256B?\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u0006\u0012\u0006\u0010\u000B\u001A\u00020\u0006\u0012\u0006\u0010\f\u001A\u00020\u0006\u00A2\u0006\u0004\b\r\u0010\u000EB_\b\u0010\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\b\u0010\u0003\u001A\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001A\u00020\t\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u000B\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\u0004\b\r\u0010\u0013J\b\u0010\u001E\u001A\u00020\u0002H\u0016J\t\u0010\u001F\u001A\u00020\u0004H\u00C6\u0003J\t\u0010 \u001A\u00020\u0006H\u00C6\u0003J\t\u0010!\u001A\u00020\u0006H\u00C6\u0003J\t\u0010\"\u001A\u00020\tH\u00C6\u0003J\t\u0010#\u001A\u00020\u0006H\u00C6\u0003J\t\u0010$\u001A\u00020\u0006H\u00C6\u0003J\t\u0010%\u001A\u00020\u0006H\u00C6\u0003JO\u0010&\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\u00062\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u00062\b\b\u0002\u0010\u000B\u001A\u00020\u00062\b\b\u0002\u0010\f\u001A\u00020\u0006H\u00C6\u0001J\u0013\u0010\'\u001A\u00020(2\b\u0010)\u001A\u0004\u0018\u00010*H\u00D6\u0003J\t\u0010+\u001A\u00020\u0010H\u00D6\u0001J\t\u0010,\u001A\u00020\u0006H\u00D6\u0001J%\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u00020\u00002\u0006\u00100\u001A\u0002012\u0006\u00102\u001A\u000203H\u0001\u00A2\u0006\u0002\b4R\u0011\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0017R\u0011\u0010\b\u001A\u00020\t\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\n\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0017R\u0011\u0010\u000B\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0017R\u0011\u0010\f\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0017\u00A8\u00067"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTablePostDTO;", "Lnet/daum/android/cafe/v5/data/base/BaseDTO;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendTablePostModel;", "contentSummary", "Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "createdAt", "", "postId", "tableId", "", "title", "writerProfileId", "writerProfileNickname", "<init>", "(Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getContentSummary", "()Lnet/daum/android/cafe/v5/data/model/ContentSummaryDTO;", "getCreatedAt", "()Ljava/lang/String;", "getPostId", "getTableId", "()J", "getTitle", "getWriterProfileId", "getWriterProfileNickname", "toModel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_prodRelease", "$serializer", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
@g
public final class HomeRecommendTablePostDTO implements a {
    @Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0005\u001A\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\bJ\u000E\u0010\t\u001A\u00020\u00022\u0006\u0010\n\u001A\u00020\u000BJ\u0016\u0010\f\u001A\u00020\r2\u0006\u0010\u000E\u001A\u00020\u000F2\u0006\u0010\u0010\u001A\u00020\u0002R\u0011\u0010\u0011\u001A\u00020\u0012¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"net/daum/android/cafe/v5/data/model/home/HomeRecommendTablePostDTO.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTablePostDTO;", "<init>", "()V", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    @f
    public static final class .serializer implements H {
        public static final int $stable;
        public static final .serializer INSTANCE;
        private static final r descriptor;

        static {
            .serializer homeRecommendTablePostDTO$$serializer0 = new .serializer();
            .serializer.INSTANCE = homeRecommendTablePostDTO$$serializer0;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor0 = new PluginGeneratedSerialDescriptor("net.daum.android.cafe.v5.data.model.home.HomeRecommendTablePostDTO", homeRecommendTablePostDTO$$serializer0, 7);
            pluginGeneratedSerialDescriptor0.addElement("contentSummary", false);
            pluginGeneratedSerialDescriptor0.addElement("createdAt", false);
            pluginGeneratedSerialDescriptor0.addElement("postId", false);
            pluginGeneratedSerialDescriptor0.addElement("tableId", false);
            pluginGeneratedSerialDescriptor0.addElement("title", false);
            pluginGeneratedSerialDescriptor0.addElement("writerProfileId", false);
            pluginGeneratedSerialDescriptor0.addElement("writerProfileNickname", false);
            .serializer.descriptor = pluginGeneratedSerialDescriptor0;
            .serializer.$stable = 8;
        }

        private .serializer() {
            super();
        }

        @Override  // kotlinx.serialization.internal.H
        public final b[] childSerializers() {
            return new b[]{net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, I0.INSTANCE, I0.INSTANCE, d0.INSTANCE, I0.INSTANCE, I0.INSTANCE, I0.INSTANCE};
        }

        @Override  // kotlinx.serialization.internal.H
        public Object deserialize(j j0) {
            return this.deserialize(j0);
        }

        public final HomeRecommendTablePostDTO deserialize(j j0) {
            long v2;
            String s8;
            String s7;
            int v1;
            String s6;
            String s5;
            String s4;
            ContentSummaryDTO contentSummaryDTO2;
            A.checkNotNullParameter(j0, "decoder");
            r r0 = .serializer.descriptor;
            J8.f f0 = j0.beginStructure(r0);
            ContentSummaryDTO contentSummaryDTO0 = null;
            if(f0.decodeSequentially()) {
                ContentSummaryDTO contentSummaryDTO1 = (ContentSummaryDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, null);
                String s = f0.decodeStringElement(r0, 1);
                String s1 = f0.decodeStringElement(r0, 2);
                long v = f0.decodeLongElement(r0, 3);
                String s2 = f0.decodeStringElement(r0, 4);
                String s3 = f0.decodeStringElement(r0, 5);
                contentSummaryDTO2 = contentSummaryDTO1;
                s4 = f0.decodeStringElement(r0, 6);
                s5 = s3;
                s6 = s2;
                v1 = 0x7F;
                s7 = s1;
                s8 = s;
                v2 = v;
            }
            else {
                long v3 = 0L;
                int v4 = 0;
                String s9 = null;
                String s10 = null;
                String s11 = null;
                String s12 = null;
                String s13 = null;
                boolean z = true;
                while(z) {
                    int v5 = f0.decodeElementIndex(r0);
                    switch(v5) {
                        case -1: {
                            z = false;
                            break;
                        }
                        case 0: {
                            contentSummaryDTO0 = (ContentSummaryDTO)f0.decodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, contentSummaryDTO0);
                            v4 |= 1;
                            break;
                        }
                        case 1: {
                            s9 = f0.decodeStringElement(r0, 1);
                            v4 |= 2;
                            break;
                        }
                        case 2: {
                            s10 = f0.decodeStringElement(r0, 2);
                            v4 |= 4;
                            break;
                        }
                        case 3: {
                            v3 = f0.decodeLongElement(r0, 3);
                            v4 |= 8;
                            break;
                        }
                        case 4: {
                            s11 = f0.decodeStringElement(r0, 4);
                            v4 |= 16;
                            break;
                        }
                        case 5: {
                            s12 = f0.decodeStringElement(r0, 5);
                            v4 |= 0x20;
                            break;
                        }
                        case 6: {
                            s13 = f0.decodeStringElement(r0, 6);
                            v4 |= 0x40;
                            break;
                        }
                        default: {
                            throw new UnknownFieldException(v5);
                        }
                    }
                }
                v1 = v4;
                contentSummaryDTO2 = contentSummaryDTO0;
                v2 = v3;
                s8 = s9;
                s7 = s10;
                s6 = s11;
                s5 = s12;
                s4 = s13;
            }
            f0.endStructure(r0);
            return new HomeRecommendTablePostDTO(v1, contentSummaryDTO2, s8, s7, v2, s6, s5, s4, null);
        }

        @Override  // kotlinx.serialization.internal.H
        public final r getDescriptor() {
            return .serializer.descriptor;
        }

        @Override  // kotlinx.serialization.internal.H
        public void serialize(l l0, Object object0) {
            this.serialize(l0, ((HomeRecommendTablePostDTO)object0));
        }

        public final void serialize(l l0, HomeRecommendTablePostDTO homeRecommendTablePostDTO0) {
            A.checkNotNullParameter(l0, "encoder");
            A.checkNotNullParameter(homeRecommendTablePostDTO0, "value");
            h h0 = l0.beginStructure(.serializer.descriptor);
            HomeRecommendTablePostDTO.write$Self$app_prodRelease(homeRecommendTablePostDTO0, h0, .serializer.descriptor);
            h0.endStructure(.serializer.descriptor);
        }

        @Override  // kotlinx.serialization.internal.H
        public b[] typeParametersSerializers() {
            return G.typeParametersSerializers(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTablePostDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lnet/daum/android/cafe/v5/data/model/home/HomeRecommendTablePostDTO;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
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
    private final ContentSummaryDTO contentSummary;
    private final String createdAt;
    private final String postId;
    private final long tableId;
    private final String title;
    private final String writerProfileId;
    private final String writerProfileNickname;

    static {
        HomeRecommendTablePostDTO.Companion = new Companion(null);
    }

    public HomeRecommendTablePostDTO(int v, ContentSummaryDTO contentSummaryDTO0, String s, String s1, long v1, String s2, String s3, String s4, D0 d00) {
        if(0x7F != (v & 0x7F)) {
            t0.throwMissingFieldException(v, 0x7F, .serializer.INSTANCE.getDescriptor());
        }
        super();
        this.contentSummary = contentSummaryDTO0;
        this.createdAt = s;
        this.postId = s1;
        this.tableId = v1;
        this.title = s2;
        this.writerProfileId = s3;
        this.writerProfileNickname = s4;
    }

    public HomeRecommendTablePostDTO(ContentSummaryDTO contentSummaryDTO0, String s, String s1, long v, String s2, String s3, String s4) {
        A.checkNotNullParameter(contentSummaryDTO0, "contentSummary");
        A.checkNotNullParameter(s, "createdAt");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "writerProfileId");
        A.checkNotNullParameter(s4, "writerProfileNickname");
        super();
        this.contentSummary = contentSummaryDTO0;
        this.createdAt = s;
        this.postId = s1;
        this.tableId = v;
        this.title = s2;
        this.writerProfileId = s3;
        this.writerProfileNickname = s4;
    }

    public final ContentSummaryDTO component1() {
        return this.contentSummary;
    }

    public final String component2() {
        return this.createdAt;
    }

    public final String component3() {
        return this.postId;
    }

    public final long component4() {
        return this.tableId;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.writerProfileId;
    }

    public final String component7() {
        return this.writerProfileNickname;
    }

    public final HomeRecommendTablePostDTO copy(ContentSummaryDTO contentSummaryDTO0, String s, String s1, long v, String s2, String s3, String s4) {
        A.checkNotNullParameter(contentSummaryDTO0, "contentSummary");
        A.checkNotNullParameter(s, "createdAt");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "title");
        A.checkNotNullParameter(s3, "writerProfileId");
        A.checkNotNullParameter(s4, "writerProfileNickname");
        return new HomeRecommendTablePostDTO(contentSummaryDTO0, s, s1, v, s2, s3, s4);
    }

    public static HomeRecommendTablePostDTO copy$default(HomeRecommendTablePostDTO homeRecommendTablePostDTO0, ContentSummaryDTO contentSummaryDTO0, String s, String s1, long v, String s2, String s3, String s4, int v1, Object object0) {
        ContentSummaryDTO contentSummaryDTO1 = (v1 & 1) == 0 ? contentSummaryDTO0 : homeRecommendTablePostDTO0.contentSummary;
        String s5 = (v1 & 2) == 0 ? s : homeRecommendTablePostDTO0.createdAt;
        String s6 = (v1 & 4) == 0 ? s1 : homeRecommendTablePostDTO0.postId;
        long v2 = (v1 & 8) == 0 ? v : homeRecommendTablePostDTO0.tableId;
        String s7 = (v1 & 16) == 0 ? s2 : homeRecommendTablePostDTO0.title;
        String s8 = (v1 & 0x20) == 0 ? s3 : homeRecommendTablePostDTO0.writerProfileId;
        return (v1 & 0x40) == 0 ? homeRecommendTablePostDTO0.copy(contentSummaryDTO1, s5, s6, v2, s7, s8, s4) : homeRecommendTablePostDTO0.copy(contentSummaryDTO1, s5, s6, v2, s7, s8, homeRecommendTablePostDTO0.writerProfileNickname);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeRecommendTablePostDTO)) {
            return false;
        }
        if(!A.areEqual(this.contentSummary, ((HomeRecommendTablePostDTO)object0).contentSummary)) {
            return false;
        }
        if(!A.areEqual(this.createdAt, ((HomeRecommendTablePostDTO)object0).createdAt)) {
            return false;
        }
        if(!A.areEqual(this.postId, ((HomeRecommendTablePostDTO)object0).postId)) {
            return false;
        }
        if(this.tableId != ((HomeRecommendTablePostDTO)object0).tableId) {
            return false;
        }
        if(!A.areEqual(this.title, ((HomeRecommendTablePostDTO)object0).title)) {
            return false;
        }
        return A.areEqual(this.writerProfileId, ((HomeRecommendTablePostDTO)object0).writerProfileId) ? A.areEqual(this.writerProfileNickname, ((HomeRecommendTablePostDTO)object0).writerProfileNickname) : false;
    }

    public final ContentSummaryDTO getContentSummary() {
        return this.contentSummary;
    }

    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWriterProfileId() {
        return this.writerProfileId;
    }

    public final String getWriterProfileNickname() {
        return this.writerProfileNickname;
    }

    @Override
    public int hashCode() {
        return this.writerProfileNickname.hashCode() + j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(j0.e(j0.e(this.contentSummary.hashCode() * 0x1F, 0x1F, this.createdAt), 0x1F, this.postId), 0x1F, this.tableId), 0x1F, this.title), 0x1F, this.writerProfileId);
    }

    @Override  // net.daum.android.cafe.v5.data.base.a
    public net.daum.android.cafe.v5.domain.base.a toModel() {
        return this.toModel();
    }

    public HomeRecommendTablePostModel toModel() {
        return new HomeRecommendTablePostModel(this.contentSummary.toModel(), this.createdAt, this.postId, this.tableId, this.title, this.writerProfileId, this.writerProfileNickname);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeRecommendTablePostDTO(contentSummary=");
        stringBuilder0.append(this.contentSummary);
        stringBuilder0.append(", createdAt=");
        stringBuilder0.append(this.createdAt);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.postId);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.tableId);
        z.z(stringBuilder0, ", title=", this.title, ", writerProfileId=", this.writerProfileId);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", writerProfileNickname=", this.writerProfileNickname, ")");
    }

    public static final void write$Self$app_prodRelease(HomeRecommendTablePostDTO homeRecommendTablePostDTO0, h h0, r r0) {
        h0.encodeSerializableElement(r0, 0, net.daum.android.cafe.v5.data.model.ContentSummaryDTO..serializer.INSTANCE, homeRecommendTablePostDTO0.contentSummary);
        h0.encodeStringElement(r0, 1, homeRecommendTablePostDTO0.createdAt);
        h0.encodeStringElement(r0, 2, homeRecommendTablePostDTO0.postId);
        h0.encodeLongElement(r0, 3, homeRecommendTablePostDTO0.tableId);
        h0.encodeStringElement(r0, 4, homeRecommendTablePostDTO0.title);
        h0.encodeStringElement(r0, 5, homeRecommendTablePostDTO0.writerProfileId);
        h0.encodeStringElement(r0, 6, homeRecommendTablePostDTO0.writerProfileNickname);
    }
}

