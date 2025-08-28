package net.daum.android.cafe.v5.presentation.model;

import androidx.compose.animation.j0;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.v5.domain.model.PostForModifyModel;
import net.daum.android.cafe.v5.presentation.base.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&B?\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000EJ\t\u0010\u001A\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0003HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001E\u001A\u00020\nHÆ\u0003J\t\u0010\u001F\u001A\u00020\fHÆ\u0003JK\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\fHÆ\u0001J\u0013\u0010!\u001A\u00020\f2\b\u0010\"\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001A\u00020$HÖ\u0001J\t\u0010%\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\u0017R\u0011\u0010\u0018\u001A\u00020\f8F¢\u0006\u0006\u001A\u0004\b\u0019\u0010\u0017¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/PostForModify;", "", "title", "", "content", "writerProfileId", "options", "", "Lnet/daum/android/cafe/v5/presentation/model/PostOption;", "imageSizeConfig", "Lnet/daum/android/cafe/util/setting/PhotoSize;", "isPostWriter", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/daum/android/cafe/util/setting/PhotoSize;Z)V", "getTitle", "()Ljava/lang/String;", "getContent", "getWriterProfileId", "getOptions", "()Ljava/util/List;", "getImageSizeConfig", "()Lnet/daum/android/cafe/util/setting/PhotoSize;", "()Z", "copyAllowed", "getCopyAllowed", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostForModify {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/PostForModify$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/PostForModifyModel;", "Lnet/daum/android/cafe/v5/presentation/model/PostForModify;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((PostForModifyModel)a0));
        }

        public PostForModify from(PostForModifyModel postForModifyModel0) {
            A.checkNotNullParameter(postForModifyModel0, "model");
            return new PostForModify(postForModifyModel0.getTitle(), postForModifyModel0.getContent(), postForModifyModel0.getWriterProfileId(), PostOptionKt.toPostOptionList(postForModifyModel0.getOptions()), PhotoSize.Companion.from(postForModifyModel0.getImageSizeConfig()), postForModifyModel0.isPostWriter());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final String content;
    private final PhotoSize imageSizeConfig;
    private final boolean isPostWriter;
    private final List options;
    private final String title;
    private final String writerProfileId;

    static {
        PostForModify.Companion = new Companion(null);
        PostForModify.$stable = 8;
    }

    public PostForModify(String s, String s1, String s2, List list0, PhotoSize photoSize0, boolean z) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(photoSize0, "imageSizeConfig");
        super();
        this.title = s;
        this.content = s1;
        this.writerProfileId = s2;
        this.options = list0;
        this.imageSizeConfig = photoSize0;
        this.isPostWriter = z;
    }

    public PostForModify(String s, String s1, String s2, List list0, PhotoSize photoSize0, boolean z, int v, s s3) {
        if((v & 8) != 0) {
            list0 = h0.emptyList();
        }
        this(s, s1, s2, list0, photoSize0, z);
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

    public final PhotoSize component5() {
        return this.imageSizeConfig;
    }

    public final boolean component6() {
        return this.isPostWriter;
    }

    public final PostForModify copy(String s, String s1, String s2, List list0, PhotoSize photoSize0, boolean z) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(photoSize0, "imageSizeConfig");
        return new PostForModify(s, s1, s2, list0, photoSize0, z);
    }

    public static PostForModify copy$default(PostForModify postForModify0, String s, String s1, String s2, List list0, PhotoSize photoSize0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = postForModify0.title;
        }
        if((v & 2) != 0) {
            s1 = postForModify0.content;
        }
        if((v & 4) != 0) {
            s2 = postForModify0.writerProfileId;
        }
        if((v & 8) != 0) {
            list0 = postForModify0.options;
        }
        if((v & 16) != 0) {
            photoSize0 = postForModify0.imageSizeConfig;
        }
        if((v & 0x20) != 0) {
            z = postForModify0.isPostWriter;
        }
        return postForModify0.copy(s, s1, s2, list0, photoSize0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostForModify)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostForModify)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((PostForModify)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostForModify)object0).writerProfileId)) {
            return false;
        }
        if(!A.areEqual(this.options, ((PostForModify)object0).options)) {
            return false;
        }
        return this.imageSizeConfig == ((PostForModify)object0).imageSizeConfig ? this.isPostWriter == ((PostForModify)object0).isPostWriter : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getCopyAllowed() {
        Iterable iterable0 = this.options;
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object0: iterable0) {
                if(((PostOption)object0) == PostOption.COPY_ALLOWED) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public final PhotoSize getImageSizeConfig() {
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

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("PostForModify(title=", this.title, ", content=", this.content, ", writerProfileId=");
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
}

