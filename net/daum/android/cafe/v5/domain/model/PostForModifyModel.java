package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001A\u00020\u0003HÆ\u0003J\u000F\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001B\u001A\u00020\tHÆ\u0003J\t\u0010\u001C\u001A\u00020\u000BHÆ\u0003JK\u0010\u001D\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\u000E\b\u0002\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001A\u00020\t2\b\b\u0002\u0010\n\u001A\u00020\u000BHÆ\u0001J\u0013\u0010\u001E\u001A\u00020\u000B2\b\u0010\u001F\u001A\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001A\u00020\"HÖ\u0001J\t\u0010#\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000FR\u0017\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001A\u00020\u000B¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u0016¨\u0006$"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/PostForModifyModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "title", "", "content", "writerProfileId", "options", "", "imageSizeConfig", "Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "isPostWriter", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;Z)V", "getTitle", "()Ljava/lang/String;", "getContent", "getWriterProfileId", "getOptions", "()Ljava/util/List;", "getImageSizeConfig", "()Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostForModifyModel implements a {
    public static final int $stable = 8;
    private final String content;
    private final PostImageSizeConfigModel imageSizeConfig;
    private final boolean isPostWriter;
    private final List options;
    private final String title;
    private final String writerProfileId;

    public PostForModifyModel(String s, String s1, String s2, List list0, PostImageSizeConfigModel postImageSizeConfigModel0, boolean z) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(postImageSizeConfigModel0, "imageSizeConfig");
        super();
        this.title = s;
        this.content = s1;
        this.writerProfileId = s2;
        this.options = list0;
        this.imageSizeConfig = postImageSizeConfigModel0;
        this.isPostWriter = z;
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

    public final PostImageSizeConfigModel component5() {
        return this.imageSizeConfig;
    }

    public final boolean component6() {
        return this.isPostWriter;
    }

    public final PostForModifyModel copy(String s, String s1, String s2, List list0, PostImageSizeConfigModel postImageSizeConfigModel0, boolean z) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(s2, "writerProfileId");
        A.checkNotNullParameter(list0, "options");
        A.checkNotNullParameter(postImageSizeConfigModel0, "imageSizeConfig");
        return new PostForModifyModel(s, s1, s2, list0, postImageSizeConfigModel0, z);
    }

    public static PostForModifyModel copy$default(PostForModifyModel postForModifyModel0, String s, String s1, String s2, List list0, PostImageSizeConfigModel postImageSizeConfigModel0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            s = postForModifyModel0.title;
        }
        if((v & 2) != 0) {
            s1 = postForModifyModel0.content;
        }
        if((v & 4) != 0) {
            s2 = postForModifyModel0.writerProfileId;
        }
        if((v & 8) != 0) {
            list0 = postForModifyModel0.options;
        }
        if((v & 16) != 0) {
            postImageSizeConfigModel0 = postForModifyModel0.imageSizeConfig;
        }
        if((v & 0x20) != 0) {
            z = postForModifyModel0.isPostWriter;
        }
        return postForModifyModel0.copy(s, s1, s2, list0, postImageSizeConfigModel0, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostForModifyModel)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostForModifyModel)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((PostForModifyModel)object0).content)) {
            return false;
        }
        if(!A.areEqual(this.writerProfileId, ((PostForModifyModel)object0).writerProfileId)) {
            return false;
        }
        if(!A.areEqual(this.options, ((PostForModifyModel)object0).options)) {
            return false;
        }
        return this.imageSizeConfig == ((PostForModifyModel)object0).imageSizeConfig ? this.isPostWriter == ((PostForModifyModel)object0).isPostWriter : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final PostImageSizeConfigModel getImageSizeConfig() {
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
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("PostForModifyModel(title=", this.title, ", content=", this.content, ", writerProfileId=");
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

