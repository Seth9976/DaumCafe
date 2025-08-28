package net.daum.android.cafe.model.interest;

import android.text.Html;
import androidx.compose.ui.contentcapture.a;
import com.google.common.base.z;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.model.Board;

public class InterestArticle {
    private String dataid;
    private String dataname;
    private String fldid;
    private String fldname;
    private String fldtype;
    private String grpcode;
    private String grpid;
    private String grpname;
    private String iconImage;
    private long id;
    private String regdt;
    private String userid;

    public InterestArticle() {
        super();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            InterestArticle interestArticle0 = (InterestArticle)object0;
            if(this.id != interestArticle0.id) {
                return false;
            }
            String s = this.userid;
            if(s != null) {
                if(!s.equals(interestArticle0.userid)) {
                    return false;
                }
            }
            else if(interestArticle0.userid != null) {
                return false;
            }
            String s1 = this.grpid;
            if(s1 != null) {
                if(!s1.equals(interestArticle0.grpid)) {
                    return false;
                }
            }
            else if(interestArticle0.grpid != null) {
                return false;
            }
            String s2 = this.grpcode;
            if(s2 != null) {
                if(!s2.equals(interestArticle0.grpcode)) {
                    return false;
                }
            }
            else if(interestArticle0.grpcode != null) {
                return false;
            }
            String s3 = this.grpname;
            if(s3 != null) {
                if(!s3.equals(interestArticle0.grpname)) {
                    return false;
                }
            }
            else if(interestArticle0.grpname != null) {
                return false;
            }
            String s4 = this.fldid;
            if(s4 != null) {
                if(!s4.equals(interestArticle0.fldid)) {
                    return false;
                }
            }
            else if(interestArticle0.fldid != null) {
                return false;
            }
            String s5 = this.dataid;
            if(s5 != null) {
                if(!s5.equals(interestArticle0.dataid)) {
                    return false;
                }
            }
            else if(interestArticle0.dataid != null) {
                return false;
            }
            String s6 = this.iconImage;
            if(s6 != null) {
                if(!s6.equals(interestArticle0.iconImage)) {
                    return false;
                }
            }
            else if(interestArticle0.iconImage != null) {
                return false;
            }
            String s7 = this.fldname;
            if(s7 != null) {
                if(!s7.equals(interestArticle0.fldname)) {
                    return false;
                }
            }
            else if(interestArticle0.fldname != null) {
                return false;
            }
            String s8 = this.regdt;
            if(s8 != null) {
                if(!s8.equals(interestArticle0.regdt)) {
                    return false;
                }
            }
            else if(interestArticle0.regdt != null) {
                return false;
            }
            String s9 = this.dataname;
            if(s9 != null) {
                if(!s9.equals(interestArticle0.dataname)) {
                    return false;
                }
            }
            else if(interestArticle0.dataname != null) {
                return false;
            }
            return this.fldtype == null ? interestArticle0.fldtype == null : this.fldtype.equals(interestArticle0.fldtype);
        }
        return false;
    }

    public boolean equals(String s, String s1, String s2) {
        String s3 = this.grpcode;
        if(s3 != null) {
            if(!s3.equals(s)) {
                return false;
            }
        }
        else if(s != null) {
            return false;
        }
        String s4 = this.fldid;
        if(s4 != null) {
            if(!s4.equals(s1)) {
                return false;
            }
        }
        else if(s1 != null) {
            return false;
        }
        return this.dataid == null ? s2 == null : this.dataid.equals(s2);
    }

    // 去混淆评级： 低(20)
    public CafeFragmentType getCafeFragmentType() {
        return this.isMemoBoard() ? CafeFragmentType.INTEREST_FEED_MEMO : CafeFragmentType.INTEREST_FEED_ARTICLE;
    }

    public String getDataid() {
        return this.dataid;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getFldname() {
        return this.fldname;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getGrpname() {
        return this.grpname;
    }

    public String getHtmlDataname() {
        return Html.fromHtml(this.dataname).toString();
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public long getId() {
        return this.id;
    }

    @Override
    public int hashCode() {
        int v = ((int)(this.id ^ this.id >>> 0x20)) * 0x1F;
        int v1 = 0;
        int v2 = this.userid == null ? 0 : this.userid.hashCode();
        int v3 = this.grpid == null ? 0 : this.grpid.hashCode();
        int v4 = this.grpcode == null ? 0 : this.grpcode.hashCode();
        int v5 = this.grpname == null ? 0 : this.grpname.hashCode();
        int v6 = this.fldid == null ? 0 : this.fldid.hashCode();
        int v7 = this.dataid == null ? 0 : this.dataid.hashCode();
        int v8 = this.iconImage == null ? 0 : this.iconImage.hashCode();
        int v9 = this.fldname == null ? 0 : this.fldname.hashCode();
        int v10 = this.regdt == null ? 0 : this.regdt.hashCode();
        int v11 = this.dataname == null ? 0 : this.dataname.hashCode();
        String s = this.fldtype;
        if(s != null) {
            v1 = s.hashCode();
        }
        return ((((((((((v + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v5) * 0x1F + v6) * 0x1F + v7) * 0x1F + v8) * 0x1F + v9) * 0x1F + v10) * 0x1F + v11) * 0x1F + v1;
    }

    public boolean isMemoBoard() {
        return Board.isMemoBoard(this.fldtype);
    }

    @Override
    public String toString() {
        String s = this.grpid;
        String s1 = this.grpcode;
        String s2 = this.grpname;
        String s3 = this.fldid;
        String s4 = this.dataid;
        String s5 = this.iconImage;
        String s6 = this.fldname;
        String s7 = this.regdt;
        String s8 = this.dataname;
        String s9 = this.fldtype;
        StringBuilder stringBuilder0 = z.n("id = ", this.id, ", userid = ", this.userid);
        z.z(stringBuilder0, ", grpid = ", s, ", grpcode = ", s1);
        z.z(stringBuilder0, ", grpname = ", s2, ", fldid = ", s3);
        z.z(stringBuilder0, ", dataid = ", s4, ", iconImage = ", s5);
        z.z(stringBuilder0, ", fldname = ", s6, ", regdt = ", s7);
        return a.t(stringBuilder0, ", dataname = ", s8, ", fldtype = ", s9);
    }
}

