package net.daum.android.cafe.model.myfeed;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0002\b\r\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\b\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000B\u0010\f\u001A\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001A\u00020\u0003HÆ\u0003J\u000B\u0010\u000E\u001A\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000F\u001A\u00020\u00002\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001A\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001A\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/model/myfeed/Writer;", "", "nickName", "", "userid", "userProfileImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNickName", "()Ljava/lang/String;", "getUserid", "getUserProfileImage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Writer {
    public static final int $stable;
    private final String nickName;
    private final String userProfileImage;
    private final String userid;

    public Writer(String s, String s1, String s2) {
        A.checkNotNullParameter(s1, "userid");
        super();
        this.nickName = s;
        this.userid = s1;
        this.userProfileImage = s2;
    }

    public final String component1() {
        return this.nickName;
    }

    public final String component2() {
        return this.userid;
    }

    public final String component3() {
        return this.userProfileImage;
    }

    public final Writer copy(String s, String s1, String s2) {
        A.checkNotNullParameter(s1, "userid");
        return new Writer(s, s1, s2);
    }

    public static Writer copy$default(Writer writer0, String s, String s1, String s2, int v, Object object0) {
        if((v & 1) != 0) {
            s = writer0.nickName;
        }
        if((v & 2) != 0) {
            s1 = writer0.userid;
        }
        if((v & 4) != 0) {
            s2 = writer0.userProfileImage;
        }
        return writer0.copy(s, s1, s2);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Writer)) {
            return false;
        }
        if(!A.areEqual(this.nickName, ((Writer)object0).nickName)) {
            return false;
        }
        return A.areEqual(this.userid, ((Writer)object0).userid) ? A.areEqual(this.userProfileImage, ((Writer)object0).userProfileImage) : false;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getUserProfileImage() {
        return this.userProfileImage;
    }

    public final String getUserid() {
        return this.userid;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = j0.e((this.nickName == null ? 0 : this.nickName.hashCode()) * 0x1F, 0x1F, this.userid);
        String s = this.userProfileImage;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 + v;
    }

    @Override
    public String toString() {
        return j0.r(a.w("Writer(nickName=", this.nickName, ", userid=", this.userid, ", userProfileImage="), this.userProfileImage, ")");
    }
}

