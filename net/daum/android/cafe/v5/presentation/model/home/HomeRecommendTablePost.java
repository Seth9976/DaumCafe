package net.daum.android.cafe.v5.presentation.model.home;

import androidx.compose.animation.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.home.HomeRecommendTablePostModel;
import net.daum.android.cafe.v5.presentation.base.a;
import net.daum.android.cafe.v5.presentation.model.ContentSummary;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B/\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\u0005¢\u0006\u0004\b\n\u0010\u000BJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001A\u00020\bHÆ\u0003J\t\u0010\u0018\u001A\u00020\u0005HÆ\u0003J;\u0010\u0019\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\b2\b\b\u0002\u0010\t\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u001A\u001A\u00020\u001B2\b\u0010\u001C\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001D\u001A\u00020\u001EHÖ\u0001J\t\u0010\u001F\u001A\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001A\u00020\u0005¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000F¨\u0006!"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTablePost;", "", "contentSummary", "Lnet/daum/android/cafe/v5/presentation/model/ContentSummary;", "representationImage", "", "postId", "tableId", "", "title", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/ContentSummary;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getContentSummary", "()Lnet/daum/android/cafe/v5/presentation/model/ContentSummary;", "getRepresentationImage", "()Ljava/lang/String;", "getPostId", "getTableId", "()J", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeRecommendTablePost {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001A\u00020\u00032\u0006\u0010\u0007\u001A\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTablePost$Companion;", "Lnet/daum/android/cafe/v5/presentation/base/BaseView;", "Lnet/daum/android/cafe/v5/domain/model/home/HomeRecommendTablePostModel;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendTablePost;", "<init>", "()V", "from", "model", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Companion implements a {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        @Override  // net.daum.android.cafe.v5.presentation.base.a
        public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
            return this.from(((HomeRecommendTablePostModel)a0));
        }

        public HomeRecommendTablePost from(HomeRecommendTablePostModel homeRecommendTablePostModel0) {
            A.checkNotNullParameter(homeRecommendTablePostModel0, "model");
            return new HomeRecommendTablePost(ContentSummary.Companion.from(homeRecommendTablePostModel0.getContentSummary()), new OcafeImage(homeRecommendTablePostModel0.getContentSummary().representationImage()).getSmall(), homeRecommendTablePostModel0.getPostId(), homeRecommendTablePostModel0.getTableId(), homeRecommendTablePostModel0.getTitle());
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private final ContentSummary contentSummary;
    private final String postId;
    private final String representationImage;
    private final long tableId;
    private final String title;

    static {
        HomeRecommendTablePost.Companion = new Companion(null);
    }

    public HomeRecommendTablePost(ContentSummary contentSummary0, String s, String s1, long v, String s2) {
        A.checkNotNullParameter(contentSummary0, "contentSummary");
        A.checkNotNullParameter(s, "representationImage");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "title");
        super();
        this.contentSummary = contentSummary0;
        this.representationImage = s;
        this.postId = s1;
        this.tableId = v;
        this.title = s2;
    }

    public final ContentSummary component1() {
        return this.contentSummary;
    }

    public final String component2() {
        return this.representationImage;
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

    public final HomeRecommendTablePost copy(ContentSummary contentSummary0, String s, String s1, long v, String s2) {
        A.checkNotNullParameter(contentSummary0, "contentSummary");
        A.checkNotNullParameter(s, "representationImage");
        A.checkNotNullParameter(s1, "postId");
        A.checkNotNullParameter(s2, "title");
        return new HomeRecommendTablePost(contentSummary0, s, s1, v, s2);
    }

    public static HomeRecommendTablePost copy$default(HomeRecommendTablePost homeRecommendTablePost0, ContentSummary contentSummary0, String s, String s1, long v, String s2, int v1, Object object0) {
        if((v1 & 1) != 0) {
            contentSummary0 = homeRecommendTablePost0.contentSummary;
        }
        if((v1 & 2) != 0) {
            s = homeRecommendTablePost0.representationImage;
        }
        if((v1 & 4) != 0) {
            s1 = homeRecommendTablePost0.postId;
        }
        if((v1 & 8) != 0) {
            v = homeRecommendTablePost0.tableId;
        }
        if((v1 & 16) != 0) {
            s2 = homeRecommendTablePost0.title;
        }
        return homeRecommendTablePost0.copy(contentSummary0, s, s1, v, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HomeRecommendTablePost)) {
            return false;
        }
        if(!A.areEqual(this.contentSummary, ((HomeRecommendTablePost)object0).contentSummary)) {
            return false;
        }
        if(!A.areEqual(this.representationImage, ((HomeRecommendTablePost)object0).representationImage)) {
            return false;
        }
        if(!A.areEqual(this.postId, ((HomeRecommendTablePost)object0).postId)) {
            return false;
        }
        return this.tableId == ((HomeRecommendTablePost)object0).tableId ? A.areEqual(this.title, ((HomeRecommendTablePost)object0).title) : false;
    }

    public final ContentSummary getContentSummary() {
        return this.contentSummary;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final String getRepresentationImage() {
        return this.representationImage;
    }

    public final long getTableId() {
        return this.tableId;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        return this.title.hashCode() + androidx.compose.ui.contentcapture.a.c(j0.e(j0.e(this.contentSummary.hashCode() * 0x1F, 0x1F, this.representationImage), 0x1F, this.postId), 0x1F, this.tableId);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("HomeRecommendTablePost(contentSummary=");
        stringBuilder0.append(this.contentSummary);
        stringBuilder0.append(", representationImage=");
        stringBuilder0.append(this.representationImage);
        stringBuilder0.append(", postId=");
        stringBuilder0.append(this.postId);
        stringBuilder0.append(", tableId=");
        stringBuilder0.append(this.tableId);
        return androidx.compose.ui.contentcapture.a.s(stringBuilder0, ", title=", this.title, ")");
    }
}

