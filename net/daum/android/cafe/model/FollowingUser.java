package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.util.z;

public class FollowingUser implements Serializable {
    private String grpcode;
    private String grpid;
    private String grpname;
    private String lastArticleDttm;
    private String name;
    private boolean newflag;
    private String notiyn;
    private String profileimage;
    private String regdttm;
    private String rolecode;
    private String rolename;
    private String userProfileImg;
    private String userid;

    public FollowingUser() {
        super();
        this.name = "";
        this.rolename = "";
        this.userid = "";
        this.grpid = "";
        this.grpname = "";
        this.rolecode = "";
        this.grpcode = "";
        this.userProfileImg = "";
        this.notiyn = "";
        this.profileimage = "";
        this.lastArticleDttm = "";
        this.newflag = false;
        this.regdttm = "";
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            FollowingUser followingUser0 = (FollowingUser)object0;
            if(this.newflag != followingUser0.newflag) {
                return false;
            }
            String s = this.grpcode;
            if(s != null) {
                if(!s.equals(followingUser0.grpcode)) {
                    return false;
                }
            }
            else if(followingUser0.grpcode != null) {
                return false;
            }
            String s1 = this.grpid;
            if(s1 != null) {
                if(!s1.equals(followingUser0.grpid)) {
                    return false;
                }
            }
            else if(followingUser0.grpid != null) {
                return false;
            }
            String s2 = this.grpname;
            if(s2 != null) {
                if(!s2.equals(followingUser0.grpname)) {
                    return false;
                }
            }
            else if(followingUser0.grpname != null) {
                return false;
            }
            String s3 = this.lastArticleDttm;
            if(s3 != null) {
                if(!s3.equals(followingUser0.lastArticleDttm)) {
                    return false;
                }
            }
            else if(followingUser0.lastArticleDttm != null) {
                return false;
            }
            String s4 = this.name;
            if(s4 != null) {
                if(!s4.equals(followingUser0.name)) {
                    return false;
                }
            }
            else if(followingUser0.name != null) {
                return false;
            }
            String s5 = this.notiyn;
            if(s5 != null) {
                if(!s5.equals(followingUser0.notiyn)) {
                    return false;
                }
            }
            else if(followingUser0.notiyn != null) {
                return false;
            }
            String s6 = this.profileimage;
            if(s6 != null) {
                if(!s6.equals(followingUser0.profileimage)) {
                    return false;
                }
            }
            else if(followingUser0.profileimage != null) {
                return false;
            }
            String s7 = this.regdttm;
            if(s7 != null) {
                if(!s7.equals(followingUser0.regdttm)) {
                    return false;
                }
            }
            else if(followingUser0.regdttm != null) {
                return false;
            }
            String s8 = this.rolecode;
            if(s8 != null) {
                if(!s8.equals(followingUser0.rolecode)) {
                    return false;
                }
            }
            else if(followingUser0.rolecode != null) {
                return false;
            }
            String s9 = this.rolename;
            if(s9 != null) {
                if(!s9.equals(followingUser0.rolename)) {
                    return false;
                }
            }
            else if(followingUser0.rolename != null) {
                return false;
            }
            String s10 = this.userProfileImg;
            if(s10 != null) {
                if(!s10.equals(followingUser0.userProfileImg)) {
                    return false;
                }
            }
            else if(followingUser0.userProfileImg != null) {
                return false;
            }
            return this.userid == null ? followingUser0.userid == null : this.userid.equals(followingUser0.userid);
        }
        return false;
    }

    public FavoriteState getFavoriteState() {
        return "Y".equals(this.notiyn) ? Subscribed.INSTANCE : UnSubscribed.INSTANCE;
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

    public String getLastArticleDttm() {
        return this.lastArticleDttm;
    }

    public String getName() {
        return this.name;
    }

    public String getNotiyn() {
        return this.notiyn;
    }

    public String getProfileimage() {
        return this.profileimage;
    }

    public String getRegdttm() {
        return this.regdttm;
    }

    public String getRolecode() {
        return this.rolecode;
    }

    // 去混淆评级： 低(30)
    public String getRolename() {
        return !z.isEmpty(this.rolename) || !"0".equals(this.rolecode) && !"1Z".equals(this.rolecode) ? this.rolename : "활동중지";
    }

    public String getUserProfileImg() {
        return this.userProfileImg;
    }

    public String getUserid() {
        return this.userid;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = ((((((((((((this.name == null ? 0 : this.name.hashCode()) * 0x1F + (this.rolename == null ? 0 : this.rolename.hashCode())) * 0x1F + (this.userid == null ? 0 : this.userid.hashCode())) * 0x1F + (this.grpid == null ? 0 : this.grpid.hashCode())) * 0x1F + (this.grpname == null ? 0 : this.grpname.hashCode())) * 0x1F + (this.rolecode == null ? 0 : this.rolecode.hashCode())) * 0x1F + (this.grpcode == null ? 0 : this.grpcode.hashCode())) * 0x1F + (this.userProfileImg == null ? 0 : this.userProfileImg.hashCode())) * 0x1F + (this.notiyn == null ? 0 : this.notiyn.hashCode())) * 0x1F + (this.profileimage == null ? 0 : this.profileimage.hashCode())) * 0x1F + (this.lastArticleDttm == null ? 0 : this.lastArticleDttm.hashCode())) * 0x1F + this.newflag) * 0x1F;
        String s = this.regdttm;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 + v;
    }

    public boolean isNewflag() {
        return this.newflag;
    }

    public void setFavoriteState(FavoriteState favoriteState0) {
        if(favoriteState0.isSubscribed()) {
            this.notiyn = "Y";
            return;
        }
        this.notiyn = "N";
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }

    public void setGrpname(String s) {
        this.grpname = s;
    }

    public void setName(String s) {
        this.name = s;
    }

    public void setNotiyn(String s) {
        this.notiyn = s;
    }

    public void setProfileimage(String s) {
        this.profileimage = s;
    }

    public void setRegdttm(String s) {
        this.regdttm = s;
    }

    public void setRolecode(String s) {
        this.rolecode = s;
    }

    public void setRolename(String s) {
        this.rolename = s;
    }

    public void setUserProfileImg(String s) {
        this.userProfileImg = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("FollowingUser{name=\'");
        stringBuilder0.append(this.name);
        stringBuilder0.append("\', rolename=\'");
        stringBuilder0.append(this.rolename);
        stringBuilder0.append("\', userid=\'");
        stringBuilder0.append(this.userid);
        stringBuilder0.append("\', grpid=\'");
        stringBuilder0.append(this.grpid);
        stringBuilder0.append("\', grpname=\'");
        stringBuilder0.append(this.grpname);
        stringBuilder0.append("\', rolecode=\'");
        stringBuilder0.append(this.rolecode);
        stringBuilder0.append("\', grpcode=\'");
        stringBuilder0.append(this.grpcode);
        stringBuilder0.append("\', userProfileImg=\'");
        stringBuilder0.append(this.userProfileImg);
        stringBuilder0.append("\', notiyn=\'");
        stringBuilder0.append(this.notiyn);
        stringBuilder0.append("\', profileimage=\'");
        stringBuilder0.append(this.profileimage);
        stringBuilder0.append("\', lastArticleDttm=\'");
        stringBuilder0.append(this.lastArticleDttm);
        stringBuilder0.append("\', newflag=");
        stringBuilder0.append(this.newflag);
        stringBuilder0.append(", regdttm=\'");
        return j0.r(stringBuilder0, this.regdttm, "\'}");
    }
}

