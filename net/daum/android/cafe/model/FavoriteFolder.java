package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import java.io.Serializable;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.util.z;

public class FavoriteFolder implements Serializable {
    private String fldid;
    private String fldname;
    private String fldtype;
    private String grpcode;
    private String grpid;
    private String grpname;
    private String iconImage;
    private boolean isOpenMenu;
    private boolean newflag;
    private String notiyn;
    private String regdttm;
    private String writtenTimestamp;

    public FavoriteFolder() {
        super();
        this.grpid = "";
        this.grpcode = "";
        this.grpname = "";
        this.fldid = "";
        this.fldtype = "";
        this.fldname = "";
        this.iconImage = "";
        this.newflag = false;
        this.writtenTimestamp = "";
        this.notiyn = "";
        this.regdttm = "";
        this.isOpenMenu = false;
    }

    public FavoriteState getFavoriteState() {
        return "Y".equals(this.notiyn) ? Subscribed.INSTANCE : UnSubscribed.INSTANCE;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getFldname() {
        return this.fldname;
    }

    public String getFldtype() {
        return this.fldtype;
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

    public String getIconImage() {
        return this.iconImage;
    }

    public String getRegdttm() {
        return this.regdttm;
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

    public void setRegdttm(String s) {
        this.regdttm = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("followingUser{grpcode=\'");
        stringBuilder0.append(this.grpcode);
        stringBuilder0.append("\', grpname=\'");
        stringBuilder0.append(this.grpname);
        stringBuilder0.append("\', fldid=\'");
        stringBuilder0.append(this.fldid);
        stringBuilder0.append("\', fldtype=\'");
        stringBuilder0.append(this.fldtype);
        stringBuilder0.append("\', fldname=\'");
        stringBuilder0.append(this.fldname);
        stringBuilder0.append("\', iconImage=\'");
        stringBuilder0.append(this.iconImage);
        stringBuilder0.append("\', newFlag=");
        stringBuilder0.append(this.newflag);
        stringBuilder0.append(", writtenTimestamp=\'");
        stringBuilder0.append(this.writtenTimestamp);
        stringBuilder0.append("\', notiyn=\'");
        stringBuilder0.append(this.notiyn);
        stringBuilder0.append("\', regdttm=\'");
        return j0.r(stringBuilder0, this.regdttm, "\'}");
    }

    public void trimFolderName() {
        if(z.isNotEmpty(this.fldname)) {
            this.fldname = z.replaceFullSpaceToHalfSpace(this.fldname);
        }
    }
}

