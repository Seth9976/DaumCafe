package net.daum.android.cafe.model.profile;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.Addfiles;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\b\u0010\b\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0005\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u0005\u0012\u0006\u0010\u000F\u001A\u00020\u0010\u0012\b\u0010\u0011\u001A\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0014\u001A\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010-\u001A\u00020\u0010J\t\u0010.\u001A\u00020\u0003H\u00C6\u0003J\t\u0010/\u001A\u00020\u0005H\u00C6\u0003J\t\u00100\u001A\u00020\u0003H\u00C6\u0003J\t\u00101\u001A\u00020\u0003H\u00C6\u0003J\u000B\u00102\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\t\u00103\u001A\u00020\u0003H\u00C6\u0003J\t\u00104\u001A\u00020\u0003H\u00C6\u0003J\t\u00105\u001A\u00020\u0005H\u00C6\u0003J\t\u00106\u001A\u00020\rH\u00C6\u0003J\t\u00107\u001A\u00020\u0005H\u00C6\u0003J\t\u00108\u001A\u00020\u0010H\u00C6\u0003J\u000B\u00109\u001A\u0004\u0018\u00010\u0003H\u00C6\u0003J\u000B\u0010:\u001A\u0004\u0018\u00010\u0013H\u00C2\u0003J\t\u0010;\u001A\u00020\u0010H\u00C6\u0003J\t\u0010<\u001A\u00020\u0003H\u00C6\u0003J\u00A5\u0001\u0010=\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00052\b\b\u0002\u0010\f\u001A\u00020\r2\b\b\u0002\u0010\u000E\u001A\u00020\u00052\b\b\u0002\u0010\u000F\u001A\u00020\u00102\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001A\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001A\u00020\u00102\b\b\u0002\u0010\u0015\u001A\u00020\u0003H\u00C6\u0001J\u0013\u0010>\u001A\u00020\u00102\b\u0010?\u001A\u0004\u0018\u00010@H\u00D6\u0003J\t\u0010A\u001A\u00020\u0005H\u00D6\u0001J\t\u0010B\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001C\u0010\u0019R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u0019R\u0013\u0010\b\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u0019R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0019R\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b \u0010\u0019R\u0011\u0010\u000B\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001BR\u0011\u0010\f\u001A\u00020\r\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010#R\u0011\u0010\u000E\u001A\u00020\u0005\u00A2\u0006\b\n\u0000\u001A\u0004\b$\u0010\u001BR\u0011\u0010\u000F\u001A\u00020\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b%\u0010&R\u0013\u0010\u0011\u001A\u0004\u0018\u00010\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u0019R\u0010\u0010\u0012\u001A\u0004\u0018\u00010\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010\u0014\u001A\u00020\u0010X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010&\"\u0004\b(\u0010)R\u001A\u0010\u0015\u001A\u00020\u0003X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b*\u0010\u0019\"\u0004\b+\u0010,\u00A8\u0006C"}, d2 = {"Lnet/daum/android/cafe/model/profile/Article;", "Ljava/io/Serializable;", "grpid", "", "dataid", "", "name", "fldid", "fldname", "userid", "username", "commentCount", "regDateTime", "", "viewCount", "new", "", "imgurl", "addfiles", "Lnet/daum/android/cafe/model/Addfiles;", "isMyArticle", "searchCtx", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJIZLjava/lang/String;Lnet/daum/android/cafe/model/Addfiles;ZLjava/lang/String;)V", "getGrpid", "()Ljava/lang/String;", "getDataid", "()I", "getName", "getFldid", "getFldname", "getUserid", "getUsername", "getCommentCount", "getRegDateTime", "()J", "getViewCount", "getNew", "()Z", "getImgurl", "setMyArticle", "(Z)V", "getSearchCtx", "setSearchCtx", "(Ljava/lang/String;)V", "hasImage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Article implements Serializable {
    public static final int $stable = 8;
    private final Addfiles addfiles;
    private final int commentCount;
    private final int dataid;
    private final String fldid;
    private final String fldname;
    private final String grpid;
    private final String imgurl;
    private boolean isMyArticle;
    private final String name;
    private final boolean new;
    private final long regDateTime;
    private String searchCtx;
    private final String userid;
    private final String username;
    private final int viewCount;

    public Article(String s, int v, String s1, String s2, String s3, String s4, String s5, int v1, long v2, int v3, boolean z, String s6, Addfiles addfiles0, boolean z1, String s7) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "name");
        A.checkNotNullParameter(s2, "fldid");
        A.checkNotNullParameter(s4, "userid");
        A.checkNotNullParameter(s5, "username");
        A.checkNotNullParameter(s7, "searchCtx");
        super();
        this.grpid = s;
        this.dataid = v;
        this.name = s1;
        this.fldid = s2;
        this.fldname = s3;
        this.userid = s4;
        this.username = s5;
        this.commentCount = v1;
        this.regDateTime = v2;
        this.viewCount = v3;
        this.new = z;
        this.imgurl = s6;
        this.addfiles = addfiles0;
        this.isMyArticle = z1;
        this.searchCtx = s7;
    }

    public Article(String s, int v, String s1, String s2, String s3, String s4, String s5, int v1, long v2, int v3, boolean z, String s6, Addfiles addfiles0, boolean z1, String s7, int v4, s s8) {
        this(s, v, s1, s2, s3, s4, s5, v1, v2, v3, z, s6, addfiles0, ((v4 & 0x2000) == 0 ? z1 : false), ((v4 & 0x4000) == 0 ? s7 : ""));
    }

    public final String component1() {
        return this.grpid;
    }

    public final int component10() {
        return this.viewCount;
    }

    public final boolean component11() {
        return this.new;
    }

    public final String component12() {
        return this.imgurl;
    }

    private final Addfiles component13() {
        return this.addfiles;
    }

    public final boolean component14() {
        return this.isMyArticle;
    }

    public final String component15() {
        return this.searchCtx;
    }

    public final int component2() {
        return this.dataid;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.fldid;
    }

    public final String component5() {
        return this.fldname;
    }

    public final String component6() {
        return this.userid;
    }

    public final String component7() {
        return this.username;
    }

    public final int component8() {
        return this.commentCount;
    }

    public final long component9() {
        return this.regDateTime;
    }

    public final Article copy(String s, int v, String s1, String s2, String s3, String s4, String s5, int v1, long v2, int v3, boolean z, String s6, Addfiles addfiles0, boolean z1, String s7) {
        A.checkNotNullParameter(s, "grpid");
        A.checkNotNullParameter(s1, "name");
        A.checkNotNullParameter(s2, "fldid");
        A.checkNotNullParameter(s4, "userid");
        A.checkNotNullParameter(s5, "username");
        A.checkNotNullParameter(s7, "searchCtx");
        return new Article(s, v, s1, s2, s3, s4, s5, v1, v2, v3, z, s6, addfiles0, z1, s7);
    }

    public static Article copy$default(Article article0, String s, int v, String s1, String s2, String s3, String s4, String s5, int v1, long v2, int v3, boolean z, String s6, Addfiles addfiles0, boolean z1, String s7, int v4, Object object0) {
        String s8 = (v4 & 1) == 0 ? s : article0.grpid;
        int v5 = (v4 & 2) == 0 ? v : article0.dataid;
        String s9 = (v4 & 4) == 0 ? s1 : article0.name;
        String s10 = (v4 & 8) == 0 ? s2 : article0.fldid;
        String s11 = (v4 & 16) == 0 ? s3 : article0.fldname;
        String s12 = (v4 & 0x20) == 0 ? s4 : article0.userid;
        String s13 = (v4 & 0x40) == 0 ? s5 : article0.username;
        int v6 = (v4 & 0x80) == 0 ? v1 : article0.commentCount;
        long v7 = (v4 & 0x100) == 0 ? v2 : article0.regDateTime;
        int v8 = (v4 & 0x200) == 0 ? v3 : article0.viewCount;
        boolean z2 = (v4 & 0x400) == 0 ? z : article0.new;
        String s14 = (v4 & 0x800) == 0 ? s6 : article0.imgurl;
        Addfiles addfiles1 = (v4 & 0x1000) == 0 ? addfiles0 : article0.addfiles;
        boolean z3 = (v4 & 0x2000) == 0 ? z1 : article0.isMyArticle;
        return (v4 & 0x4000) == 0 ? article0.copy(s8, v5, s9, s10, s11, s12, s13, v6, v7, v8, z2, s14, addfiles1, z3, s7) : article0.copy(s8, v5, s9, s10, s11, s12, s13, v6, v7, v8, z2, s14, addfiles1, z3, article0.searchCtx);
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
        if(this.dataid != ((Article)object0).dataid) {
            return false;
        }
        if(!A.areEqual(this.name, ((Article)object0).name)) {
            return false;
        }
        if(!A.areEqual(this.fldid, ((Article)object0).fldid)) {
            return false;
        }
        if(!A.areEqual(this.fldname, ((Article)object0).fldname)) {
            return false;
        }
        if(!A.areEqual(this.userid, ((Article)object0).userid)) {
            return false;
        }
        if(!A.areEqual(this.username, ((Article)object0).username)) {
            return false;
        }
        if(this.commentCount != ((Article)object0).commentCount) {
            return false;
        }
        if(this.regDateTime != ((Article)object0).regDateTime) {
            return false;
        }
        if(this.viewCount != ((Article)object0).viewCount) {
            return false;
        }
        if(this.new != ((Article)object0).new) {
            return false;
        }
        if(!A.areEqual(this.imgurl, ((Article)object0).imgurl)) {
            return false;
        }
        if(!A.areEqual(this.addfiles, ((Article)object0).addfiles)) {
            return false;
        }
        return this.isMyArticle == ((Article)object0).isMyArticle ? A.areEqual(this.searchCtx, ((Article)object0).searchCtx) : false;
    }

    public final int getCommentCount() {
        return this.commentCount;
    }

    public final int getDataid() {
        return this.dataid;
    }

    public final String getFldid() {
        return this.fldid;
    }

    public final String getFldname() {
        return this.fldname;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getImgurl() {
        return this.imgurl;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getNew() {
        return this.new;
    }

    public final long getRegDateTime() {
        return this.regDateTime;
    }

    public final String getSearchCtx() {
        return this.searchCtx;
    }

    public final String getUserid() {
        return this.userid;
    }

    public final String getUsername() {
        return this.username;
    }

    public final int getViewCount() {
        return this.viewCount;
    }

    public final boolean hasImage() {
        return this.addfiles == null ? false : this.addfiles.isHasImage();
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.f(j0.c(this.viewCount, a.c(j0.c(this.commentCount, j0.e(j0.e((j0.e(j0.e(j0.c(this.dataid, this.grpid.hashCode() * 0x1F, 0x1F), 0x1F, this.name), 0x1F, this.fldid) + (this.fldname == null ? 0 : this.fldname.hashCode())) * 0x1F, 0x1F, this.userid), 0x1F, this.username), 0x1F), 0x1F, this.regDateTime), 0x1F), 0x1F, this.new);
        int v2 = this.imgurl == null ? 0 : this.imgurl.hashCode();
        Addfiles addfiles0 = this.addfiles;
        if(addfiles0 != null) {
            v = addfiles0.hashCode();
        }
        return this.searchCtx.hashCode() + j0.f(((v1 + v2) * 0x1F + v) * 0x1F, 0x1F, this.isMyArticle);
    }

    public final boolean isMyArticle() {
        return this.isMyArticle;
    }

    public final void setMyArticle(boolean z) {
        this.isMyArticle = z;
    }

    public final void setSearchCtx(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.searchCtx = s;
    }

    @Override
    public String toString() {
        boolean z = this.isMyArticle;
        String s = this.searchCtx;
        StringBuilder stringBuilder0 = a.v("Article(grpid=", this.dataid, this.grpid, ", dataid=", ", name=");
        z.z(stringBuilder0, this.name, ", fldid=", this.fldid, ", fldname=");
        z.z(stringBuilder0, this.fldname, ", userid=", this.userid, ", username=");
        a.A(this.commentCount, this.username, ", commentCount=", ", regDateTime=", stringBuilder0);
        stringBuilder0.append(this.regDateTime);
        stringBuilder0.append(", viewCount=");
        stringBuilder0.append(this.viewCount);
        stringBuilder0.append(", new=");
        stringBuilder0.append(this.new);
        stringBuilder0.append(", imgurl=");
        stringBuilder0.append(this.imgurl);
        stringBuilder0.append(", addfiles=");
        stringBuilder0.append(this.addfiles);
        stringBuilder0.append(", isMyArticle=");
        stringBuilder0.append(z);
        return a.s(stringBuilder0, ", searchCtx=", s, ")");
    }
}

