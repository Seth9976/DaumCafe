package net.daum.android.cafe.model.myfeed;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001B\u009B\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\b\u0010\t\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\b\u0010\f\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001A\u0004\u0018\u00010\u000E\u0012\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001A\u00020\u000E\u0012\u0006\u0010\u0014\u001A\u00020\u000E\u0012\b\u0010\u0015\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\u0004\b\u0018\u0010\u0019J\t\u00102\u001A\u00020\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\t\u00105\u001A\u00020\u0003H\u00C6\u0003J\t\u00106\u001A\u00020\u0003H\u00C6\u0003J\t\u00107\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00108\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u00109\u001A\u00020\u0003H\u00C6\u0003J\t\u0010:\u001A\u00020\u0003H\u00C6\u0003J\u000B\u0010;\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u0010\u0010<\u001A\u0004\u0018\u00010\u000EH\u00C6\u0003\u00A2\u0006\u0002\u0010&J\u000B\u0010=\u001A\u0004\u0018\u00010\u0010H\u00C6\u0003J\u000B\u0010>\u001A\u0004\u0018\u00010\u0012H\u00C6\u0003J\t\u0010?\u001A\u00020\u000EH\u00C6\u0003J\t\u0010@\u001A\u00020\u000EH\u00C6\u0003J\u000B\u0010A\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u0010B\u001A\u00020\u0017H\u00C6\u0003J\u00C4\u0001\u0010C\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000E2\n\b\u0002\u0010\u000F\u001A\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001A\u00020\u000E2\b\b\u0002\u0010\u0014\u001A\u00020\u000E2\n\b\u0002\u0010\u0015\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001A\u00020\u0017H\u00C6\u0001\u00A2\u0006\u0002\u0010DJ\u0013\u0010E\u001A\u00020\u00172\b\u0010F\u001A\u0004\u0018\u00010\u0001H\u00D6\u0003J\t\u0010G\u001A\u00020\u000EH\u00D6\u0001J\t\u0010H\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u001BR\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001BR\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001BR\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u001BR\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u001BR\u0013\u0010\t\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001BR\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001BR\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010\u001BR\u0013\u0010\f\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001BR\u0015\u0010\r\u001A\u0004\u0018\u00010\u000E\u00A2\u0006\n\n\u0002\u0010\'\u001A\u0004\b%\u0010&R\u0013\u0010\u000F\u001A\u0004\u0018\u00010\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b(\u0010)R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0012\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010+R\u0011\u0010\u0013\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-R\u0011\u0010\u0014\u001A\u00020\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010-R\u0013\u0010\u0015\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u0010\u001BR\u0011\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101\u00A8\u0006I"}, d2 = {"Lnet/daum/android/cafe/model/myfeed/Article;", "", "grpid", "", "grpcode", "grpname", "cafeProfileImage", "fldid", "fldname", "fldtype", "dataid", "title", "summary", "commentCnt", "", "mainImage", "Lnet/daum/android/cafe/model/myfeed/Image;", "mainMovie", "Lnet/daum/android/cafe/model/myfeed/Movie;", "imageCount", "movieCount", "regdttm", "deleted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lnet/daum/android/cafe/model/myfeed/Image;Lnet/daum/android/cafe/model/myfeed/Movie;IILjava/lang/String;Z)V", "getGrpid", "()Ljava/lang/String;", "getGrpcode", "getGrpname", "getCafeProfileImage", "getFldid", "getFldname", "getFldtype", "getDataid", "getTitle", "getSummary", "getCommentCnt", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMainImage", "()Lnet/daum/android/cafe/model/myfeed/Image;", "getMainMovie", "()Lnet/daum/android/cafe/model/myfeed/Movie;", "getImageCount", "()I", "getMovieCount", "getRegdttm", "getDeleted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lnet/daum/android/cafe/model/myfeed/Image;Lnet/daum/android/cafe/model/myfeed/Movie;IILjava/lang/String;Z)Lnet/daum/android/cafe/model/myfeed/Article;", "equals", "other", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Article {
    public static final int $stable;
    private final String cafeProfileImage;
    private final Integer commentCnt;
    private final String dataid;
    private final boolean deleted;
    private final String fldid;
    private final String fldname;
    private final String fldtype;
    private final String grpcode;
    private final String grpid;
    private final String grpname;
    private final int imageCount;
    private final Image mainImage;
    private final Movie mainMovie;
    private final int movieCount;
    private final String regdttm;
    private final String summary;
    private final String title;

    public Article(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, Integer integer0, Image image0, Movie movie0, int v, int v1, String s10, boolean z) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "grpcode");
        A.checkNotNullParameter(s2, "grpname");
        A.checkNotNullParameter(s3, "cafeProfileImage");
        A.checkNotNullParameter(s4, "fldid");
        A.checkNotNullParameter(s5, "fldname");
        A.checkNotNullParameter(s7, "dataid");
        A.checkNotNullParameter(s8, "title");
        super();
        this.grpid = s;
        this.grpcode = s1;
        this.grpname = s2;
        this.cafeProfileImage = s3;
        this.fldid = s4;
        this.fldname = s5;
        this.fldtype = s6;
        this.dataid = s7;
        this.title = s8;
        this.summary = s9;
        this.commentCnt = integer0;
        this.mainImage = image0;
        this.mainMovie = movie0;
        this.imageCount = v;
        this.movieCount = v1;
        this.regdttm = s10;
        this.deleted = z;
    }

    public final String component1() {
        return this.grpid;
    }

    public final String component10() {
        return this.summary;
    }

    public final Integer component11() {
        return this.commentCnt;
    }

    public final Image component12() {
        return this.mainImage;
    }

    public final Movie component13() {
        return this.mainMovie;
    }

    public final int component14() {
        return this.imageCount;
    }

    public final int component15() {
        return this.movieCount;
    }

    public final String component16() {
        return this.regdttm;
    }

    public final boolean component17() {
        return this.deleted;
    }

    public final String component2() {
        return this.grpcode;
    }

    public final String component3() {
        return this.grpname;
    }

    public final String component4() {
        return this.cafeProfileImage;
    }

    public final String component5() {
        return this.fldid;
    }

    public final String component6() {
        return this.fldname;
    }

    public final String component7() {
        return this.fldtype;
    }

    public final String component8() {
        return this.dataid;
    }

    public final String component9() {
        return this.title;
    }

    public final Article copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, Integer integer0, Image image0, Movie movie0, int v, int v1, String s10, boolean z) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "grpcode");
        A.checkNotNullParameter(s2, "grpname");
        A.checkNotNullParameter(s3, "cafeProfileImage");
        A.checkNotNullParameter(s4, "fldid");
        A.checkNotNullParameter(s5, "fldname");
        A.checkNotNullParameter(s7, "dataid");
        A.checkNotNullParameter(s8, "title");
        return new Article(s, s1, s2, s3, s4, s5, s6, s7, s8, s9, integer0, image0, movie0, v, v1, s10, z);
    }

    public static Article copy$default(Article article0, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, Integer integer0, Image image0, Movie movie0, int v, int v1, String s10, boolean z, int v2, Object object0) {
        String s11 = (v2 & 1) == 0 ? s : article0.grpid;
        String s12 = (v2 & 2) == 0 ? s1 : article0.grpcode;
        String s13 = (v2 & 4) == 0 ? s2 : article0.grpname;
        String s14 = (v2 & 8) == 0 ? s3 : article0.cafeProfileImage;
        String s15 = (v2 & 16) == 0 ? s4 : article0.fldid;
        String s16 = (v2 & 0x20) == 0 ? s5 : article0.fldname;
        String s17 = (v2 & 0x40) == 0 ? s6 : article0.fldtype;
        String s18 = (v2 & 0x80) == 0 ? s7 : article0.dataid;
        String s19 = (v2 & 0x100) == 0 ? s8 : article0.title;
        String s20 = (v2 & 0x200) == 0 ? s9 : article0.summary;
        Integer integer1 = (v2 & 0x400) == 0 ? integer0 : article0.commentCnt;
        Image image1 = (v2 & 0x800) == 0 ? image0 : article0.mainImage;
        Movie movie1 = (v2 & 0x1000) == 0 ? movie0 : article0.mainMovie;
        int v3 = (v2 & 0x2000) == 0 ? v : article0.imageCount;
        int v4 = (v2 & 0x4000) == 0 ? v1 : article0.movieCount;
        String s21 = (v2 & 0x8000) == 0 ? s10 : article0.regdttm;
        return (v2 & 0x10000) == 0 ? article0.copy(s11, s12, s13, s14, s15, s16, s17, s18, s19, s20, integer1, image1, movie1, v3, v4, s21, z) : article0.copy(s11, s12, s13, s14, s15, s16, s17, s18, s19, s20, integer1, image1, movie1, v3, v4, s21, article0.deleted);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Article)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((Article)object0).grpid)) {
            return false;
        }
        if(!A.areEqual(this.grpcode, ((Article)object0).grpcode)) {
            return false;
        }
        if(!A.areEqual(this.grpname, ((Article)object0).grpname)) {
            return false;
        }
        if(!A.areEqual(this.cafeProfileImage, ((Article)object0).cafeProfileImage)) {
            return false;
        }
        if(!A.areEqual(this.fldid, ((Article)object0).fldid)) {
            return false;
        }
        if(!A.areEqual(this.fldname, ((Article)object0).fldname)) {
            return false;
        }
        if(!A.areEqual(this.fldtype, ((Article)object0).fldtype)) {
            return false;
        }
        if(!A.areEqual(this.dataid, ((Article)object0).dataid)) {
            return false;
        }
        if(!A.areEqual(this.title, ((Article)object0).title)) {
            return false;
        }
        if(!A.areEqual(this.summary, ((Article)object0).summary)) {
            return false;
        }
        if(!A.areEqual(this.commentCnt, ((Article)object0).commentCnt)) {
            return false;
        }
        if(!A.areEqual(this.mainImage, ((Article)object0).mainImage)) {
            return false;
        }
        if(!A.areEqual(this.mainMovie, ((Article)object0).mainMovie)) {
            return false;
        }
        if(this.imageCount != ((Article)object0).imageCount) {
            return false;
        }
        if(this.movieCount != ((Article)object0).movieCount) {
            return false;
        }
        return A.areEqual(this.regdttm, ((Article)object0).regdttm) ? this.deleted == ((Article)object0).deleted : false;
    }

    public final String getCafeProfileImage() {
        return this.cafeProfileImage;
    }

    public final Integer getCommentCnt() {
        return this.commentCnt;
    }

    public final String getDataid() {
        return this.dataid;
    }

    public final boolean getDeleted() {
        return this.deleted;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getFldname() {
        return this.fldname;
    }

    public final String getFldtype() {
        return this.fldtype;
    }

    public final String getGrpcode() {
        return this.grpcode;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getGrpname() {
        return this.grpname;
    }

    public final int getImageCount() {
        return this.imageCount;
    }

    public final Image getMainImage() {
        return this.mainImage;
    }

    public final Movie getMainMovie() {
        return this.mainMovie;
    }

    public final int getMovieCount() {
        return this.movieCount;
    }

    public final String getRegdttm() {
        return this.regdttm;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.c(this.movieCount, j0.c(this.imageCount, ((((j0.e(j0.e((j0.e(j0.e(j0.e(j0.e(j0.e(this.grpid.hashCode() * 0x1F, 0x1F, this.grpcode), 0x1F, this.grpname), 0x1F, this.cafeProfileImage), 0x1F, this.fldid), 0x1F, this.fldname) + (this.fldtype == null ? 0 : this.fldtype.hashCode())) * 0x1F, 0x1F, this.dataid), 0x1F, this.title) + (this.summary == null ? 0 : this.summary.hashCode())) * 0x1F + (this.commentCnt == null ? 0 : this.commentCnt.hashCode())) * 0x1F + (this.mainImage == null ? 0 : this.mainImage.hashCode())) * 0x1F + (this.mainMovie == null ? 0 : this.mainMovie.hashCode())) * 0x1F, 0x1F), 0x1F);
        String s = this.regdttm;
        if(s != null) {
            v = s.hashCode();
        }
        return Boolean.hashCode(this.deleted) + (v1 + v) * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("Article(grpid=", this.grpid, ", grpcode=", this.grpcode, ", grpname=");
        z.z(stringBuilder0, this.grpname, ", cafeProfileImage=", this.cafeProfileImage, ", fldid=");
        z.z(stringBuilder0, this.fldid, ", fldname=", this.fldname, ", fldtype=");
        z.z(stringBuilder0, this.fldtype, ", dataid=", this.dataid, ", title=");
        z.z(stringBuilder0, this.title, ", summary=", this.summary, ", commentCnt=");
        stringBuilder0.append(this.commentCnt);
        stringBuilder0.append(", mainImage=");
        stringBuilder0.append(this.mainImage);
        stringBuilder0.append(", mainMovie=");
        stringBuilder0.append(this.mainMovie);
        stringBuilder0.append(", imageCount=");
        stringBuilder0.append(this.imageCount);
        stringBuilder0.append(", movieCount=");
        j0.y(this.movieCount, ", regdttm=", this.regdttm, ", deleted=", stringBuilder0);
        return z.l(stringBuilder0, this.deleted, ")");
    }
}

