package net.daum.android.cafe.model.mynotice;

import B.e;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0004\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\f¢\u0006\u0004\b\r\u0010\u000EJ\t\u0010\u0019\u001A\u00020\u0004HÆ\u0003J\t\u0010\u001A\u001A\u00020\u0004HÆ\u0003J\t\u0010\u001B\u001A\u00020\u0004HÆ\u0003J\t\u0010\u001C\u001A\u00020\u0004HÆ\u0003J\t\u0010\u001D\u001A\u00020\u0004HÆ\u0003J\t\u0010\u001E\u001A\u00020\nHÆ\u0003J\t\u0010\u001F\u001A\u00020\fHÆ\u0003JO\u0010 \u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\b\b\u0002\u0010\u0005\u001A\u00020\u00042\b\b\u0002\u0010\u0006\u001A\u00020\u00042\b\b\u0002\u0010\u0007\u001A\u00020\u00042\b\b\u0002\u0010\b\u001A\u00020\u00042\b\b\u0002\u0010\t\u001A\u00020\n2\b\b\u0002\u0010\u000B\u001A\u00020\fHÆ\u0001J\u0013\u0010!\u001A\u00020\"2\b\u0010#\u001A\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001A\u00020\nHÖ\u0001J\t\u0010&\u001A\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u000F\u0010\u0010R\u0011\u0010\u0005\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0006\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0007\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0010R\u0011\u0010\b\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0010R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000B\u001A\u00020\f¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018¨\u0006\'"}, d2 = {"Lnet/daum/android/cafe/model/mynotice/NoticeNewComment;", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeItemCompat;", "Ljava/io/Serializable;", "nickname", "", "dataname", "fldtype", "followType", "fldname", "cnt", "", "id", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V", "getNickname", "()Ljava/lang/String;", "getDataname", "getFldtype", "getFollowType", "getFldname", "getCnt", "()I", "getId", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeNewComment extends NoticeCafeItemCompat implements Serializable {
    public static final int $stable = 8;
    private final int cnt;
    private final String dataname;
    private final String fldname;
    private final String fldtype;
    private final String followType;
    private final long id;
    private final String nickname;

    public NoticeNewComment(String s, String s1, String s2, String s3, String s4, int v, long v1) {
        A.checkNotNullParameter(s, "nickname");
        A.checkNotNullParameter(s1, "dataname");
        A.checkNotNullParameter(s2, "fldtype");
        A.checkNotNullParameter(s3, "followType");
        A.checkNotNullParameter(s4, "fldname");
        super();
        this.nickname = s;
        this.dataname = s1;
        this.fldtype = s2;
        this.followType = s3;
        this.fldname = s4;
        this.cnt = v;
        this.id = v1;
    }

    public final String component1() {
        return this.nickname;
    }

    public final String component2() {
        return this.dataname;
    }

    public final String component3() {
        return this.fldtype;
    }

    public final String component4() {
        return this.followType;
    }

    public final String component5() {
        return this.fldname;
    }

    public final int component6() {
        return this.cnt;
    }

    public final long component7() {
        return this.id;
    }

    public final NoticeNewComment copy(String s, String s1, String s2, String s3, String s4, int v, long v1) {
        A.checkNotNullParameter(s, "nickname");
        A.checkNotNullParameter(s1, "dataname");
        A.checkNotNullParameter(s2, "fldtype");
        A.checkNotNullParameter(s3, "followType");
        A.checkNotNullParameter(s4, "fldname");
        return new NoticeNewComment(s, s1, s2, s3, s4, v, v1);
    }

    public static NoticeNewComment copy$default(NoticeNewComment noticeNewComment0, String s, String s1, String s2, String s3, String s4, int v, long v1, int v2, Object object0) {
        String s5 = (v2 & 1) == 0 ? s : noticeNewComment0.nickname;
        String s6 = (v2 & 2) == 0 ? s1 : noticeNewComment0.dataname;
        String s7 = (v2 & 4) == 0 ? s2 : noticeNewComment0.fldtype;
        String s8 = (v2 & 8) == 0 ? s3 : noticeNewComment0.followType;
        String s9 = (v2 & 16) == 0 ? s4 : noticeNewComment0.fldname;
        int v3 = (v2 & 0x20) == 0 ? v : noticeNewComment0.cnt;
        return (v2 & 0x40) == 0 ? noticeNewComment0.copy(s5, s6, s7, s8, s9, v3, v1) : noticeNewComment0.copy(s5, s6, s7, s8, s9, v3, noticeNewComment0.id);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof NoticeNewComment)) {
            return false;
        }
        if(!A.areEqual(this.nickname, ((NoticeNewComment)object0).nickname)) {
            return false;
        }
        if(!A.areEqual(this.dataname, ((NoticeNewComment)object0).dataname)) {
            return false;
        }
        if(!A.areEqual(this.fldtype, ((NoticeNewComment)object0).fldtype)) {
            return false;
        }
        if(!A.areEqual(this.followType, ((NoticeNewComment)object0).followType)) {
            return false;
        }
        if(!A.areEqual(this.fldname, ((NoticeNewComment)object0).fldname)) {
            return false;
        }
        return this.cnt == ((NoticeNewComment)object0).cnt ? this.id == ((NoticeNewComment)object0).id : false;
    }

    public final int getCnt() {
        return this.cnt;
    }

    public final String getDataname() {
        return this.dataname;
    }

    public final String getFldname() {
        return this.fldname;
    }

    public final String getFldtype() {
        return this.fldtype;
    }

    public final String getFollowType() {
        return this.followType;
    }

    public final long getId() {
        return this.id;
    }

    public final String getNickname() {
        return this.nickname;
    }

    @Override
    public int hashCode() {
        return Long.hashCode(this.id) + j0.c(this.cnt, j0.e(j0.e(j0.e(j0.e(this.nickname.hashCode() * 0x1F, 0x1F, this.dataname), 0x1F, this.fldtype), 0x1F, this.followType), 0x1F, this.fldname), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("NoticeNewComment(nickname=", this.nickname, ", dataname=", this.dataname, ", fldtype=");
        z.z(stringBuilder0, this.fldtype, ", followType=", this.followType, ", fldname=");
        a.A(this.cnt, this.fldname, ", cnt=", ", id=", stringBuilder0);
        return e.n(this.id, ")", stringBuilder0);
    }
}

