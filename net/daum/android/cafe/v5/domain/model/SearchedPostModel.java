package net.daum.android.cafe.v5.domain.model;

import androidx.compose.animation.j0;
import com.google.common.base.z;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.base.a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel;", "Lnet/daum/android/cafe/v5/domain/base/BaseModel;", "<init>", "()V", "TablePost", "CafeArticle", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel$CafeArticle;", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel$TablePost;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class SearchedPostModel implements a {
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\b\u0010\n\u001A\u0004\u0018\u00010\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u0003\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0011\u001A\u00020\r\u0012\u0006\u0010\u0012\u001A\u00020\u0003\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u0012\u0006\u0010\u0015\u001A\u00020\u0016\u0012\u0006\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u000B\u0010.\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\t\u00100\u001A\u00020\u0003H\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00105\u001A\u0004\u0018\u00010\u000BH\u00C6\u0003J\t\u00106\u001A\u00020\rH\u00C6\u0003J\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00108\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u00109\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010:\u001A\u00020\rH\u00C6\u0003J\t\u0010;\u001A\u00020\u0003H\u00C6\u0003J\t\u0010<\u001A\u00020\u0014H\u00C6\u0003J\t\u0010=\u001A\u00020\u0016H\u00C6\u0003J\t\u0010>\u001A\u00020\u0016H\u00C6\u0003J\u00BB\u0001\u0010?\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000B2\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u00032\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001A\u00020\r2\b\b\u0002\u0010\u0012\u001A\u00020\u00032\b\b\u0002\u0010\u0013\u001A\u00020\u00142\b\b\u0002\u0010\u0015\u001A\u00020\u00162\b\b\u0002\u0010\u0017\u001A\u00020\u0016H\u00C6\u0001J\u0013\u0010@\u001A\u00020\u00162\b\u0010A\u001A\u0004\u0018\u00010BH\u00D6\u0003J\t\u0010C\u001A\u00020\rH\u00D6\u0001J\t\u0010D\u001A\u00020\u0003H\u00D6\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001BR\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001BR\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001BR\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001BR\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001BR\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001BR\u0013\u0010\n\u001A\u0004\u0018\u00010\u000B\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010%R\u0011\u0010\u000E\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001BR\u0013\u0010\u000F\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u001BR\u0013\u0010\u0010\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010\u001BR\u0011\u0010\u0011\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010%R\u0011\u0010\u0012\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010\u001BR\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0011\u0010\u0015\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010-R\u0011\u0010\u0017\u001A\u00020\u0016\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010-\u00A8\u0006E"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel$CafeArticle;", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel;", "id", "", "title", "description", "link", "cafeName", "cafeUrl", "thumbnailUrl", "pubDate", "Ljava/time/OffsetDateTime;", "commentCount", "", "grpId", "grpCode", "fldId", "dataId", "nickname", "type", "Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "isNew", "", "isSearchOpen", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/OffsetDateTime;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;ZZ)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getLink", "getCafeName", "getCafeUrl", "getThumbnailUrl", "getPubDate", "()Ljava/time/OffsetDateTime;", "getCommentCount", "()I", "getGrpId", "getGrpCode", "getFldId", "getDataId", "getNickname", "getType", "()Lnet/daum/android/cafe/v5/domain/model/SearchResultTypeModel;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class CafeArticle extends SearchedPostModel {
        public static final int $stable = 8;
        private final String cafeName;
        private final String cafeUrl;
        private final int commentCount;
        private final int dataId;
        private final String description;
        private final String fldId;
        private final String grpCode;
        private final String grpId;
        private final String id;
        private final boolean isNew;
        private final boolean isSearchOpen;
        private final String link;
        private final String nickname;
        private final OffsetDateTime pubDate;
        private final String thumbnailUrl;
        private final String title;
        private final SearchResultTypeModel type;

        public CafeArticle(String s, String s1, String s2, String s3, String s4, String s5, String s6, OffsetDateTime offsetDateTime0, int v, String s7, String s8, String s9, int v1, String s10, SearchResultTypeModel searchResultTypeModel0, boolean z, boolean z1) {
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "description");
            A.checkNotNullParameter(s3, "link");
            A.checkNotNullParameter(s4, "cafeName");
            A.checkNotNullParameter(s5, "cafeUrl");
            A.checkNotNullParameter(s6, "thumbnailUrl");
            A.checkNotNullParameter(s7, "grpId");
            A.checkNotNullParameter(s10, "nickname");
            A.checkNotNullParameter(searchResultTypeModel0, "type");
            super(null);
            this.id = s;
            this.title = s1;
            this.description = s2;
            this.link = s3;
            this.cafeName = s4;
            this.cafeUrl = s5;
            this.thumbnailUrl = s6;
            this.pubDate = offsetDateTime0;
            this.commentCount = v;
            this.grpId = s7;
            this.grpCode = s8;
            this.fldId = s9;
            this.dataId = v1;
            this.nickname = s10;
            this.type = searchResultTypeModel0;
            this.isNew = z;
            this.isSearchOpen = z1;
        }

        public final String component1() {
            return this.id;
        }

        public final String component10() {
            return this.grpId;
        }

        public final String component11() {
            return this.grpCode;
        }

        public final String component12() {
            return this.fldId;
        }

        public final int component13() {
            return this.dataId;
        }

        public final String component14() {
            return this.nickname;
        }

        public final SearchResultTypeModel component15() {
            return this.type;
        }

        public final boolean component16() {
            return this.isNew;
        }

        public final boolean component17() {
            return this.isSearchOpen;
        }

        public final String component2() {
            return this.title;
        }

        public final String component3() {
            return this.description;
        }

        public final String component4() {
            return this.link;
        }

        public final String component5() {
            return this.cafeName;
        }

        public final String component6() {
            return this.cafeUrl;
        }

        public final String component7() {
            return this.thumbnailUrl;
        }

        public final OffsetDateTime component8() {
            return this.pubDate;
        }

        public final int component9() {
            return this.commentCount;
        }

        public final CafeArticle copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, OffsetDateTime offsetDateTime0, int v, String s7, String s8, String s9, int v1, String s10, SearchResultTypeModel searchResultTypeModel0, boolean z, boolean z1) {
            A.checkNotNullParameter(s1, "title");
            A.checkNotNullParameter(s2, "description");
            A.checkNotNullParameter(s3, "link");
            A.checkNotNullParameter(s4, "cafeName");
            A.checkNotNullParameter(s5, "cafeUrl");
            A.checkNotNullParameter(s6, "thumbnailUrl");
            A.checkNotNullParameter(s7, "grpId");
            A.checkNotNullParameter(s10, "nickname");
            A.checkNotNullParameter(searchResultTypeModel0, "type");
            return new CafeArticle(s, s1, s2, s3, s4, s5, s6, offsetDateTime0, v, s7, s8, s9, v1, s10, searchResultTypeModel0, z, z1);
        }

        public static CafeArticle copy$default(CafeArticle searchedPostModel$CafeArticle0, String s, String s1, String s2, String s3, String s4, String s5, String s6, OffsetDateTime offsetDateTime0, int v, String s7, String s8, String s9, int v1, String s10, SearchResultTypeModel searchResultTypeModel0, boolean z, boolean z1, int v2, Object object0) {
            String s11 = (v2 & 1) == 0 ? s : searchedPostModel$CafeArticle0.id;
            String s12 = (v2 & 2) == 0 ? s1 : searchedPostModel$CafeArticle0.title;
            String s13 = (v2 & 4) == 0 ? s2 : searchedPostModel$CafeArticle0.description;
            String s14 = (v2 & 8) == 0 ? s3 : searchedPostModel$CafeArticle0.link;
            String s15 = (v2 & 16) == 0 ? s4 : searchedPostModel$CafeArticle0.cafeName;
            String s16 = (v2 & 0x20) == 0 ? s5 : searchedPostModel$CafeArticle0.cafeUrl;
            String s17 = (v2 & 0x40) == 0 ? s6 : searchedPostModel$CafeArticle0.thumbnailUrl;
            OffsetDateTime offsetDateTime1 = (v2 & 0x80) == 0 ? offsetDateTime0 : searchedPostModel$CafeArticle0.pubDate;
            int v3 = (v2 & 0x100) == 0 ? v : searchedPostModel$CafeArticle0.commentCount;
            String s18 = (v2 & 0x200) == 0 ? s7 : searchedPostModel$CafeArticle0.grpId;
            String s19 = (v2 & 0x400) == 0 ? s8 : searchedPostModel$CafeArticle0.grpCode;
            String s20 = (v2 & 0x800) == 0 ? s9 : searchedPostModel$CafeArticle0.fldId;
            int v4 = (v2 & 0x1000) == 0 ? v1 : searchedPostModel$CafeArticle0.dataId;
            String s21 = (v2 & 0x2000) == 0 ? s10 : searchedPostModel$CafeArticle0.nickname;
            SearchResultTypeModel searchResultTypeModel1 = (v2 & 0x4000) == 0 ? searchResultTypeModel0 : searchedPostModel$CafeArticle0.type;
            boolean z2 = (v2 & 0x8000) == 0 ? z : searchedPostModel$CafeArticle0.isNew;
            return (v2 & 0x10000) == 0 ? searchedPostModel$CafeArticle0.copy(s11, s12, s13, s14, s15, s16, s17, offsetDateTime1, v3, s18, s19, s20, v4, s21, searchResultTypeModel1, z2, z1) : searchedPostModel$CafeArticle0.copy(s11, s12, s13, s14, s15, s16, s17, offsetDateTime1, v3, s18, s19, s20, v4, s21, searchResultTypeModel1, z2, searchedPostModel$CafeArticle0.isSearchOpen);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof CafeArticle)) {
                return false;
            }
            if(!A.areEqual(this.id, ((CafeArticle)object0).id)) {
                return false;
            }
            if(!A.areEqual(this.title, ((CafeArticle)object0).title)) {
                return false;
            }
            if(!A.areEqual(this.description, ((CafeArticle)object0).description)) {
                return false;
            }
            if(!A.areEqual(this.link, ((CafeArticle)object0).link)) {
                return false;
            }
            if(!A.areEqual(this.cafeName, ((CafeArticle)object0).cafeName)) {
                return false;
            }
            if(!A.areEqual(this.cafeUrl, ((CafeArticle)object0).cafeUrl)) {
                return false;
            }
            if(!A.areEqual(this.thumbnailUrl, ((CafeArticle)object0).thumbnailUrl)) {
                return false;
            }
            if(!A.areEqual(this.pubDate, ((CafeArticle)object0).pubDate)) {
                return false;
            }
            if(this.commentCount != ((CafeArticle)object0).commentCount) {
                return false;
            }
            if(!A.areEqual(this.grpId, ((CafeArticle)object0).grpId)) {
                return false;
            }
            if(!A.areEqual(this.grpCode, ((CafeArticle)object0).grpCode)) {
                return false;
            }
            if(!A.areEqual(this.fldId, ((CafeArticle)object0).fldId)) {
                return false;
            }
            if(this.dataId != ((CafeArticle)object0).dataId) {
                return false;
            }
            if(!A.areEqual(this.nickname, ((CafeArticle)object0).nickname)) {
                return false;
            }
            if(this.type != ((CafeArticle)object0).type) {
                return false;
            }
            return this.isNew == ((CafeArticle)object0).isNew ? this.isSearchOpen == ((CafeArticle)object0).isSearchOpen : false;
        }

        public final String getCafeName() {
            return this.cafeName;
        }

        public final String getCafeUrl() {
            return this.cafeUrl;
        }

        public final int getCommentCount() {
            return this.commentCount;
        }

        public final int getDataId() {
            return this.dataId;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getFldId() {
            return this.fldId;
        }

        public final String getGrpCode() {
            return this.grpCode;
        }

        public final String getGrpId() {
            return this.grpId;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLink() {
            return this.link;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final OffsetDateTime getPubDate() {
            return this.pubDate;
        }

        public final String getThumbnailUrl() {
            return this.thumbnailUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public final SearchResultTypeModel getType() {
            return this.type;
        }

        @Override
        public int hashCode() {
            int v = 0;
            int v1 = j0.e(j0.c(this.commentCount, (j0.e(j0.e(j0.e(j0.e(j0.e(j0.e((this.id == null ? 0 : this.id.hashCode()) * 0x1F, 0x1F, this.title), 0x1F, this.description), 0x1F, this.link), 0x1F, this.cafeName), 0x1F, this.cafeUrl), 0x1F, this.thumbnailUrl) + (this.pubDate == null ? 0 : this.pubDate.hashCode())) * 0x1F, 0x1F), 0x1F, this.grpId);
            int v2 = this.grpCode == null ? 0 : this.grpCode.hashCode();
            String s = this.fldId;
            if(s != null) {
                v = s.hashCode();
            }
            return Boolean.hashCode(this.isSearchOpen) + j0.f((this.type.hashCode() + j0.e(j0.c(this.dataId, ((v1 + v2) * 0x1F + v) * 0x1F, 0x1F), 0x1F, this.nickname)) * 0x1F, 0x1F, this.isNew);
        }

        public final boolean isNew() {
            return this.isNew;
        }

        public final boolean isSearchOpen() {
            return this.isSearchOpen;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CafeArticle(id=", this.id, ", title=", this.title, ", description=");
            z.z(stringBuilder0, this.description, ", link=", this.link, ", cafeName=");
            z.z(stringBuilder0, this.cafeName, ", cafeUrl=", this.cafeUrl, ", thumbnailUrl=");
            stringBuilder0.append(this.thumbnailUrl);
            stringBuilder0.append(", pubDate=");
            stringBuilder0.append(this.pubDate);
            stringBuilder0.append(", commentCount=");
            j0.y(this.commentCount, ", grpId=", this.grpId, ", grpCode=", stringBuilder0);
            z.z(stringBuilder0, this.grpCode, ", fldId=", this.fldId, ", dataId=");
            j0.y(this.dataId, ", nickname=", this.nickname, ", type=", stringBuilder0);
            stringBuilder0.append(this.type);
            stringBuilder0.append(", isNew=");
            stringBuilder0.append(this.isNew);
            stringBuilder0.append(", isSearchOpen=");
            return z.l(stringBuilder0, this.isSearchOpen, ")");
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0003\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u000F\u0012\u0006\u0010\u0011\u001A\u00020\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0016J\t\u0010)\u001A\u00020\u0003H\u00C6\u0003J\t\u0010*\u001A\u00020\u0005H\u00C6\u0003J\t\u0010+\u001A\u00020\u0003H\u00C6\u0003J\t\u0010,\u001A\u00020\u0003H\u00C6\u0003J\t\u0010-\u001A\u00020\u0003H\u00C6\u0003J\t\u0010.\u001A\u00020\u0003H\u00C6\u0003J\t\u0010/\u001A\u00020\u0003H\u00C6\u0003J\t\u00100\u001A\u00020\u0003H\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\t\u00102\u001A\u00020\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u000FH\u00C6\u0003J\t\u00104\u001A\u00020\u000FH\u00C6\u0003J\t\u00105\u001A\u00020\u0012H\u00C6\u0003J\t\u00106\u001A\u00020\u0014H\u00C6\u0003J\u0095\u0001\u00107\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u00032\b\b\u0002\u0010\u000E\u001A\u00020\u000F2\b\b\u0002\u0010\u0010\u001A\u00020\u000F2\b\b\u0002\u0010\u0011\u001A\u00020\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u0014H\u00C6\u0001J\u0013\u00108\u001A\u00020\u00142\b\u00109\u001A\u0004\u0018\u00010:H\u00D6\u0003J\t\u0010;\u001A\u00020\u000FH\u00D6\u0001J\t\u0010<\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0018R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0018R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0018R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0018R\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0018R\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0018R\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u0018R\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u0018R\u0011\u0010\u000E\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u0011\u0010\u0010\u001A\u00020\u000F\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010$R\u0011\u0010\u0011\u001A\u00020\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0011\u0010\u0013\u001A\u00020\u0014\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010(\u00A8\u0006="}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel$TablePost;", "Lnet/daum/android/cafe/v5/domain/model/SearchedPostModel;", "postId", "", "tableId", "", "tableName", "title", "content", "imageUrl", "url", "tableUrl", "profileId", "nickname", "recommendCount", "", "commentCount", "createdAt", "Ljava/time/OffsetDateTime;", "isNew", "", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/time/OffsetDateTime;Z)V", "getPostId", "()Ljava/lang/String;", "getTableId", "()J", "getTableName", "getTitle", "getContent", "getImageUrl", "getUrl", "getTableUrl", "getProfileId", "getNickname", "getRecommendCount", "()I", "getCommentCount", "getCreatedAt", "()Ljava/time/OffsetDateTime;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class TablePost extends SearchedPostModel {
        public static final int $stable = 8;
        private final int commentCount;
        private final String content;
        private final OffsetDateTime createdAt;
        private final String imageUrl;
        private final boolean isNew;
        private final String nickname;
        private final String postId;
        private final String profileId;
        private final int recommendCount;
        private final long tableId;
        private final String tableName;
        private final String tableUrl;
        private final String title;
        private final String url;

        public TablePost(String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, boolean z) {
            A.checkNotNullParameter(s, "postId");
            A.checkNotNullParameter(s1, "tableName");
            A.checkNotNullParameter(s2, "title");
            A.checkNotNullParameter(s3, "content");
            A.checkNotNullParameter(s4, "imageUrl");
            A.checkNotNullParameter(s5, "url");
            A.checkNotNullParameter(s6, "tableUrl");
            A.checkNotNullParameter(s7, "profileId");
            A.checkNotNullParameter(s8, "nickname");
            A.checkNotNullParameter(offsetDateTime0, "createdAt");
            super(null);
            this.postId = s;
            this.tableId = v;
            this.tableName = s1;
            this.title = s2;
            this.content = s3;
            this.imageUrl = s4;
            this.url = s5;
            this.tableUrl = s6;
            this.profileId = s7;
            this.nickname = s8;
            this.recommendCount = v1;
            this.commentCount = v2;
            this.createdAt = offsetDateTime0;
            this.isNew = z;
        }

        public final String component1() {
            return this.postId;
        }

        public final String component10() {
            return this.nickname;
        }

        public final int component11() {
            return this.recommendCount;
        }

        public final int component12() {
            return this.commentCount;
        }

        public final OffsetDateTime component13() {
            return this.createdAt;
        }

        public final boolean component14() {
            return this.isNew;
        }

        public final long component2() {
            return this.tableId;
        }

        public final String component3() {
            return this.tableName;
        }

        public final String component4() {
            return this.title;
        }

        public final String component5() {
            return this.content;
        }

        public final String component6() {
            return this.imageUrl;
        }

        public final String component7() {
            return this.url;
        }

        public final String component8() {
            return this.tableUrl;
        }

        public final String component9() {
            return this.profileId;
        }

        public final TablePost copy(String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, boolean z) {
            A.checkNotNullParameter(s, "postId");
            A.checkNotNullParameter(s1, "tableName");
            A.checkNotNullParameter(s2, "title");
            A.checkNotNullParameter(s3, "content");
            A.checkNotNullParameter(s4, "imageUrl");
            A.checkNotNullParameter(s5, "url");
            A.checkNotNullParameter(s6, "tableUrl");
            A.checkNotNullParameter(s7, "profileId");
            A.checkNotNullParameter(s8, "nickname");
            A.checkNotNullParameter(offsetDateTime0, "createdAt");
            return new TablePost(s, v, s1, s2, s3, s4, s5, s6, s7, s8, v1, v2, offsetDateTime0, z);
        }

        public static TablePost copy$default(TablePost searchedPostModel$TablePost0, String s, long v, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, int v1, int v2, OffsetDateTime offsetDateTime0, boolean z, int v3, Object object0) {
            String s9 = (v3 & 1) == 0 ? s : searchedPostModel$TablePost0.postId;
            long v4 = (v3 & 2) == 0 ? v : searchedPostModel$TablePost0.tableId;
            String s10 = (v3 & 4) == 0 ? s1 : searchedPostModel$TablePost0.tableName;
            String s11 = (v3 & 8) == 0 ? s2 : searchedPostModel$TablePost0.title;
            String s12 = (v3 & 16) == 0 ? s3 : searchedPostModel$TablePost0.content;
            String s13 = (v3 & 0x20) == 0 ? s4 : searchedPostModel$TablePost0.imageUrl;
            String s14 = (v3 & 0x40) == 0 ? s5 : searchedPostModel$TablePost0.url;
            String s15 = (v3 & 0x80) == 0 ? s6 : searchedPostModel$TablePost0.tableUrl;
            String s16 = (v3 & 0x100) == 0 ? s7 : searchedPostModel$TablePost0.profileId;
            String s17 = (v3 & 0x200) == 0 ? s8 : searchedPostModel$TablePost0.nickname;
            int v5 = (v3 & 0x400) == 0 ? v1 : searchedPostModel$TablePost0.recommendCount;
            int v6 = (v3 & 0x800) == 0 ? v2 : searchedPostModel$TablePost0.commentCount;
            OffsetDateTime offsetDateTime1 = (v3 & 0x1000) == 0 ? offsetDateTime0 : searchedPostModel$TablePost0.createdAt;
            return (v3 & 0x2000) == 0 ? searchedPostModel$TablePost0.copy(s9, v4, s10, s11, s12, s13, s14, s15, s16, s17, v5, v6, offsetDateTime1, z) : searchedPostModel$TablePost0.copy(s9, v4, s10, s11, s12, s13, s14, s15, s16, s17, v5, v6, offsetDateTime1, searchedPostModel$TablePost0.isNew);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof TablePost)) {
                return false;
            }
            if(!A.areEqual(this.postId, ((TablePost)object0).postId)) {
                return false;
            }
            if(this.tableId != ((TablePost)object0).tableId) {
                return false;
            }
            if(!A.areEqual(this.tableName, ((TablePost)object0).tableName)) {
                return false;
            }
            if(!A.areEqual(this.title, ((TablePost)object0).title)) {
                return false;
            }
            if(!A.areEqual(this.content, ((TablePost)object0).content)) {
                return false;
            }
            if(!A.areEqual(this.imageUrl, ((TablePost)object0).imageUrl)) {
                return false;
            }
            if(!A.areEqual(this.url, ((TablePost)object0).url)) {
                return false;
            }
            if(!A.areEqual(this.tableUrl, ((TablePost)object0).tableUrl)) {
                return false;
            }
            if(!A.areEqual(this.profileId, ((TablePost)object0).profileId)) {
                return false;
            }
            if(!A.areEqual(this.nickname, ((TablePost)object0).nickname)) {
                return false;
            }
            if(this.recommendCount != ((TablePost)object0).recommendCount) {
                return false;
            }
            if(this.commentCount != ((TablePost)object0).commentCount) {
                return false;
            }
            return A.areEqual(this.createdAt, ((TablePost)object0).createdAt) ? this.isNew == ((TablePost)object0).isNew : false;
        }

        public final int getCommentCount() {
            return this.commentCount;
        }

        public final String getContent() {
            return this.content;
        }

        public final OffsetDateTime getCreatedAt() {
            return this.createdAt;
        }

        public final String getImageUrl() {
            return this.imageUrl;
        }

        public final String getNickname() {
            return this.nickname;
        }

        public final String getPostId() {
            return this.postId;
        }

        public final String getProfileId() {
            return this.profileId;
        }

        public final int getRecommendCount() {
            return this.recommendCount;
        }

        public final long getTableId() {
            return this.tableId;
        }

        public final String getTableName() {
            return this.tableName;
        }

        public final String getTableUrl() {
            return this.tableUrl;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }

        @Override
        public int hashCode() {
            return Boolean.hashCode(this.isNew) + z.c(this.createdAt, j0.c(this.commentCount, j0.c(this.recommendCount, j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(androidx.compose.ui.contentcapture.a.c(this.postId.hashCode() * 0x1F, 0x1F, this.tableId), 0x1F, this.tableName), 0x1F, this.title), 0x1F, this.content), 0x1F, this.imageUrl), 0x1F, this.url), 0x1F, this.tableUrl), 0x1F, this.profileId), 0x1F, this.nickname), 0x1F), 0x1F), 0x1F);
        }

        public final boolean isNew() {
            return this.isNew;
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("TablePost(postId=");
            stringBuilder0.append(this.postId);
            stringBuilder0.append(", tableId=");
            stringBuilder0.append(this.tableId);
            z.z(stringBuilder0, ", tableName=", this.tableName, ", title=", this.title);
            z.z(stringBuilder0, ", content=", this.content, ", imageUrl=", this.imageUrl);
            z.z(stringBuilder0, ", url=", this.url, ", tableUrl=", this.tableUrl);
            z.z(stringBuilder0, ", profileId=", this.profileId, ", nickname=", this.nickname);
            stringBuilder0.append(", recommendCount=");
            stringBuilder0.append(this.recommendCount);
            stringBuilder0.append(", commentCount=");
            stringBuilder0.append(this.commentCount);
            stringBuilder0.append(", createdAt=");
            stringBuilder0.append(this.createdAt);
            stringBuilder0.append(", isNew=");
            stringBuilder0.append(this.isNew);
            stringBuilder0.append(")");
            return stringBuilder0.toString();
        }
    }

    public static final int $stable;

    private SearchedPostModel() {
        super();
    }

    public SearchedPostModel(s s0) {
        this();
    }
}

