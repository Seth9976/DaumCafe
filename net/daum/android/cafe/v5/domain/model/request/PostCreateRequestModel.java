package net.daum.android.cafe.v5.domain.model.request;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.base.b;
import net.daum.android.cafe.v5.domain.model.PostImageSizeConfigModel;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001A\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001A\u00020\bHÆ\u0003J1\u0010\u0016\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00062\b\b\u0002\u0010\u0007\u001A\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001A\u00020\u00062\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001A\u001A\u00020\u001BHÖ\u0001J\t\u0010\u001C\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011¨\u0006\u001D"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/request/PostCreateRequestModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseRequestModel;", "title", "", "content", "copyAllowed", "", "imageSizeConfig", "Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getCopyAllowed", "()Z", "getImageSizeConfig", "()Lnet/daum/android/cafe/v5/domain/model/PostImageSizeConfigModel;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PostCreateRequestModel implements b {
    public static final int $stable;
    private final String content;
    private final boolean copyAllowed;
    private final PostImageSizeConfigModel imageSizeConfig;
    private final String title;

    public PostCreateRequestModel(String s, String s1, boolean z, PostImageSizeConfigModel postImageSizeConfigModel0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(postImageSizeConfigModel0, "imageSizeConfig");
        super();
        this.title = s;
        this.content = s1;
        this.copyAllowed = z;
        this.imageSizeConfig = postImageSizeConfigModel0;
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

    public final PostImageSizeConfigModel component4() {
        return this.imageSizeConfig;
    }

    public final PostCreateRequestModel copy(String s, String s1, boolean z, PostImageSizeConfigModel postImageSizeConfigModel0) {
        A.checkNotNullParameter(s, "title");
        A.checkNotNullParameter(s1, "content");
        A.checkNotNullParameter(postImageSizeConfigModel0, "imageSizeConfig");
        return new PostCreateRequestModel(s, s1, z, postImageSizeConfigModel0);
    }

    public static PostCreateRequestModel copy$default(PostCreateRequestModel postCreateRequestModel0, String s, String s1, boolean z, PostImageSizeConfigModel postImageSizeConfigModel0, int v, Object object0) {
        if((v & 1) != 0) {
            s = postCreateRequestModel0.title;
        }
        if((v & 2) != 0) {
            s1 = postCreateRequestModel0.content;
        }
        if((v & 4) != 0) {
            z = postCreateRequestModel0.copyAllowed;
        }
        if((v & 8) != 0) {
            postImageSizeConfigModel0 = postCreateRequestModel0.imageSizeConfig;
        }
        return postCreateRequestModel0.copy(s, s1, z, postImageSizeConfigModel0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof PostCreateRequestModel)) {
            return false;
        }
        if(!A.areEqual(this.title, ((PostCreateRequestModel)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.content, ((PostCreateRequestModel)object0).content)) {
            return false;
        }
        return this.copyAllowed == ((PostCreateRequestModel)object0).copyAllowed ? this.imageSizeConfig == ((PostCreateRequestModel)object0).imageSizeConfig : false;
    }

    public final String getContent() {
        return this.content;
    }

    public final boolean getCopyAllowed() {
        return this.copyAllowed;
    }

    public final PostImageSizeConfigModel getImageSizeConfig() {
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
        StringBuilder stringBuilder0 = a.w("PostCreateRequestModel(title=", this.title, ", content=", this.content, ", copyAllowed=");
        stringBuilder0.append(this.copyAllowed);
        stringBuilder0.append(", imageSizeConfig=");
        stringBuilder0.append(this.imageSizeConfig);
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

