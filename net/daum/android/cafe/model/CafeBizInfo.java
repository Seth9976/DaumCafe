package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b%\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\u0003\u0012\u0006\u0010\t\u001A\u00020\u0003\u0012\u0006\u0010\n\u001A\u00020\u0003\u0012\u0006\u0010\u000B\u001A\u00020\u0003\u0012\u0006\u0010\f\u001A\u00020\u0003\u0012\u0006\u0010\r\u001A\u00020\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\t\u0010\u001C\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001D\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001E\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\u001F\u001A\u00020\u0003H\u00C6\u0003J\t\u0010 \u001A\u00020\u0003H\u00C6\u0003J\t\u0010!\u001A\u00020\u0003H\u00C6\u0003J\t\u0010\"\u001A\u00020\u0003H\u00C6\u0003J\t\u0010#\u001A\u00020\u0003H\u00C6\u0003J\t\u0010$\u001A\u00020\u0003H\u00C6\u0003J\t\u0010%\u001A\u00020\u0003H\u00C6\u0003J\t\u0010&\u001A\u00020\u0003H\u00C6\u0003Jw\u0010\'\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0005\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00032\b\b\u0002\u0010\u0007\u001A\u00020\u00032\b\b\u0002\u0010\b\u001A\u00020\u00032\b\b\u0002\u0010\t\u001A\u00020\u00032\b\b\u0002\u0010\n\u001A\u00020\u00032\b\b\u0002\u0010\u000B\u001A\u00020\u00032\b\b\u0002\u0010\f\u001A\u00020\u00032\b\b\u0002\u0010\r\u001A\u00020\u0003H\u00C6\u0001J\u0013\u0010(\u001A\u00020)2\b\u0010*\u001A\u0004\u0018\u00010+H\u00D6\u0003J\t\u0010,\u001A\u00020-H\u00D6\u0001J\t\u0010.\u001A\u00020\u0003H\u00D6\u0001R\u0011\u0010\u0002\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000B\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0011R\u0011\u0010\r\u001A\u00020\u0003\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u0011\u00A8\u0006/"}, d2 = {"Lnet/daum/android/cafe/model/CafeBizInfo;", "Ljava/io/Serializable;", "addr", "", "bizname", "bizregno", "email", "grpid", "morddealerregyn", "mordregno", "provisionurl", "repname", "tel", "userid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddr", "()Ljava/lang/String;", "getBizname", "getBizregno", "getEmail", "getGrpid", "getMorddealerregyn", "getMordregno", "getProvisionurl", "getRepname", "getTel", "getUserid", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeBizInfo implements Serializable {
    public static final int $stable;
    private final String addr;
    private final String bizname;
    private final String bizregno;
    private final String email;
    private final String grpid;
    private final String morddealerregyn;
    private final String mordregno;
    private final String provisionurl;
    private final String repname;
    private final String tel;
    private final String userid;

    public CafeBizInfo(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10) {
        A.checkNotNullParameter(s, "addr");
        A.checkNotNullParameter(s1, "bizname");
        A.checkNotNullParameter(s2, "bizregno");
        A.checkNotNullParameter(s3, "email");
        A.checkNotNullParameter(s4, "grpid");
        A.checkNotNullParameter(s5, "morddealerregyn");
        A.checkNotNullParameter(s6, "mordregno");
        A.checkNotNullParameter(s7, "provisionurl");
        A.checkNotNullParameter(s8, "repname");
        A.checkNotNullParameter(s9, "tel");
        A.checkNotNullParameter(s10, "userid");
        super();
        this.addr = s;
        this.bizname = s1;
        this.bizregno = s2;
        this.email = s3;
        this.grpid = s4;
        this.morddealerregyn = s5;
        this.mordregno = s6;
        this.provisionurl = s7;
        this.repname = s8;
        this.tel = s9;
        this.userid = s10;
    }

    public final String component1() {
        return this.addr;
    }

    public final String component10() {
        return this.tel;
    }

    public final String component11() {
        return this.userid;
    }

    public final String component2() {
        return this.bizname;
    }

    public final String component3() {
        return this.bizregno;
    }

    public final String component4() {
        return this.email;
    }

    public final String component5() {
        return this.grpid;
    }

    public final String component6() {
        return this.morddealerregyn;
    }

    public final String component7() {
        return this.mordregno;
    }

    public final String component8() {
        return this.provisionurl;
    }

    public final String component9() {
        return this.repname;
    }

    public final CafeBizInfo copy(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10) {
        A.checkNotNullParameter(s, "addr");
        A.checkNotNullParameter(s1, "bizname");
        A.checkNotNullParameter(s2, "bizregno");
        A.checkNotNullParameter(s3, "email");
        A.checkNotNullParameter(s4, "grpid");
        A.checkNotNullParameter(s5, "morddealerregyn");
        A.checkNotNullParameter(s6, "mordregno");
        A.checkNotNullParameter(s7, "provisionurl");
        A.checkNotNullParameter(s8, "repname");
        A.checkNotNullParameter(s9, "tel");
        A.checkNotNullParameter(s10, "userid");
        return new CafeBizInfo(s, s1, s2, s3, s4, s5, s6, s7, s8, s9, s10);
    }

    public static CafeBizInfo copy$default(CafeBizInfo cafeBizInfo0, String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, int v, Object object0) {
        String s11 = (v & 1) == 0 ? s : cafeBizInfo0.addr;
        String s12 = (v & 2) == 0 ? s1 : cafeBizInfo0.bizname;
        String s13 = (v & 4) == 0 ? s2 : cafeBizInfo0.bizregno;
        String s14 = (v & 8) == 0 ? s3 : cafeBizInfo0.email;
        String s15 = (v & 16) == 0 ? s4 : cafeBizInfo0.grpid;
        String s16 = (v & 0x20) == 0 ? s5 : cafeBizInfo0.morddealerregyn;
        String s17 = (v & 0x40) == 0 ? s6 : cafeBizInfo0.mordregno;
        String s18 = (v & 0x80) == 0 ? s7 : cafeBizInfo0.provisionurl;
        String s19 = (v & 0x100) == 0 ? s8 : cafeBizInfo0.repname;
        String s20 = (v & 0x200) == 0 ? s9 : cafeBizInfo0.tel;
        return (v & 0x400) == 0 ? cafeBizInfo0.copy(s11, s12, s13, s14, s15, s16, s17, s18, s19, s20, s10) : cafeBizInfo0.copy(s11, s12, s13, s14, s15, s16, s17, s18, s19, s20, cafeBizInfo0.userid);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof CafeBizInfo)) {
            return false;
        }
        if(!A.areEqual(this.addr, ((CafeBizInfo)object0).addr)) {
            return false;
        }
        if(!A.areEqual(this.bizname, ((CafeBizInfo)object0).bizname)) {
            return false;
        }
        if(!A.areEqual(this.bizregno, ((CafeBizInfo)object0).bizregno)) {
            return false;
        }
        if(!A.areEqual(this.email, ((CafeBizInfo)object0).email)) {
            return false;
        }
        if(!A.areEqual(this.grpid, ((CafeBizInfo)object0).grpid)) {
            return false;
        }
        if(!A.areEqual(this.morddealerregyn, ((CafeBizInfo)object0).morddealerregyn)) {
            return false;
        }
        if(!A.areEqual(this.mordregno, ((CafeBizInfo)object0).mordregno)) {
            return false;
        }
        if(!A.areEqual(this.provisionurl, ((CafeBizInfo)object0).provisionurl)) {
            return false;
        }
        if(!A.areEqual(this.repname, ((CafeBizInfo)object0).repname)) {
            return false;
        }
        return A.areEqual(this.tel, ((CafeBizInfo)object0).tel) ? A.areEqual(this.userid, ((CafeBizInfo)object0).userid) : false;
    }

    public final String getAddr() {
        return this.addr;
    }

    public final String getBizname() {
        return this.bizname;
    }

    public final String getBizregno() {
        return this.bizregno;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getGrpid() {
        return this.grpid;
    }

    public final String getMorddealerregyn() {
        return this.morddealerregyn;
    }

    public final String getMordregno() {
        return this.mordregno;
    }

    public final String getProvisionurl() {
        return this.provisionurl;
    }

    public final String getRepname() {
        return this.repname;
    }

    public final String getTel() {
        return this.tel;
    }

    public final String getUserid() {
        return this.userid;
    }

    @Override
    public int hashCode() {
        return this.userid.hashCode() + j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(j0.e(this.addr.hashCode() * 0x1F, 0x1F, this.bizname), 0x1F, this.bizregno), 0x1F, this.email), 0x1F, this.grpid), 0x1F, this.morddealerregyn), 0x1F, this.mordregno), 0x1F, this.provisionurl), 0x1F, this.repname), 0x1F, this.tel);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = a.w("CafeBizInfo(addr=", this.addr, ", bizname=", this.bizname, ", bizregno=");
        z.z(stringBuilder0, this.bizregno, ", email=", this.email, ", grpid=");
        z.z(stringBuilder0, this.grpid, ", morddealerregyn=", this.morddealerregyn, ", mordregno=");
        z.z(stringBuilder0, this.mordregno, ", provisionurl=", this.provisionurl, ", repname=");
        z.z(stringBuilder0, this.repname, ", tel=", this.tel, ", userid=");
        return j0.r(stringBuilder0, this.userid, ")");
    }
}

