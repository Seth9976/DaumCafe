package net.daum.android.cafe.model;

import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.util.z;

public class Board implements Serializable {
    public static class HeadConts implements Serializable {
        private List headCont;

        public HeadConts() {
            super();
            this.headCont = new ArrayList();
        }

        public List getHeadCont() {
            return this.headCont;
        }

        public void setHeadCont(List list0) {
            this.headCont = list0;
        }

        @Override
        public String toString() {
            return a.u(new StringBuilder("HeadConts{headCont="), this.headCont, '}');
        }
    }

    protected boolean anonymous;
    protected String boardType;
    protected boolean display;
    protected String fldDesc;
    protected String fldType;
    protected String fldid;
    protected String groupFoldYn;
    protected boolean guestReply;
    protected boolean hasNewChild;
    protected HeadConts headConts;
    protected String indentYn;
    protected boolean isFavoriteFolder;
    protected long limitUploadSize;
    protected String name;
    protected boolean nickcover;
    protected String notiyn;
    protected String readPerm;
    protected boolean searchOpen;
    private static final long serialVersionUID = 0x2C7623195A2A2B8DL;
    protected boolean showMenuList;
    protected String shrtcmtwPerm;
    protected String status;
    protected boolean useArticleSearchConf;
    protected boolean useTexticon;
    protected String userid;
    protected String writePerm;

    public Board() {
        super();
        this.fldid = "";
        this.name = "";
        this.boardType = "";
        this.readPerm = "";
        this.writePerm = "";
        this.shrtcmtwPerm = "";
        this.userid = "";
        this.notiyn = "";
        this.groupFoldYn = "";
        this.indentYn = "";
        this.headConts = new HeadConts();
        this.showMenuList = true;
        this.status = "";
    }

    public int getBoardIcon() {
        if(this.isBlocked()) {
            return S0.ico_36_menu_blind;
        }
        if(!this.isDisplay()) {
            return S0.ico_36_menu_lock;
        }
        if(this.isAnonymous()) {
            return S0.ico_36_menu_mask;
        }
        String s = this.getBoardType();
        if(this.isEscrowBoard()) {
            return S0.ico_36_menu_bag;
        }
        if(Board.isAlbumBoard(s)) {
            return S0.ico_36_menu_album;
        }
        if(Board.isMemoBoard(s)) {
            return S0.ico_36_menu_memo;
        }
        if(this.isLinkBoard()) {
            return S0.ico_36_menu_link;
        }
        if(this.isApplyBoard()) {
            return S0.ico_36_menu_join;
        }
        return this.isSchedule() ? S0.ico_36_menu_schedule : S0.ico_36_menu_board;
    }

    public String getBoardType() {
        return this.boardType;
    }

    public FavoriteState getFavoriteState() {
        if(this.isFavoriteFolder) {
            return "Y".equals(this.notiyn) ? Subscribed.INSTANCE : UnSubscribed.INSTANCE;
        }
        return None.INSTANCE;
    }

    public String getFldDesc() {
        return this.fldDesc;
    }

    public String getFldid() {
        return this.fldid;
    }

    public HeadConts getHeadConts() {
        return this.headConts;
    }

    public String getName() {
        return this.name;
    }

    public String getNotiyn() {
        return this.notiyn;
    }

    public String getReadPerm() {
        return this.readPerm;
    }

    public String getShrtcmtwPerm() {
        return this.shrtcmtwPerm;
    }

    public String getStatus() {
        return this.status;
    }

    public String getUserid() {
        return this.userid;
    }

    public String getWritePerm() {
        return this.writePerm;
    }

    public boolean hasIndent() {
        return "Y".equals(this.indentYn);
    }

    public static boolean isAlbumBoard(String s) {
        return "5".equals(s);
    }

    public boolean isAlbumBoard() {
        return "5".equals(this.boardType);
    }

    public boolean isAnonymous() {
        return this.anonymous;
    }

    public boolean isApplyBoard() {
        return "L".equals(this.boardType);
    }

    public boolean isBlocked() {
        return z.isNotEmpty(this.getStatus());
    }

    public boolean isDisplay() {
        return this.display;
    }

    private boolean isEmptyLine() {
        return "J".equals(this.boardType);
    }

    public boolean isEscrowBoard() {
        return "V".equals(this.boardType);
    }

    public boolean isFanmagazineBoard() {
        return "Z".equals(this.boardType);
    }

    private boolean isFavorBoard() {
        return "N".equals(this.boardType);
    }

    public boolean isFavoriteFolder() {
        return this.isFavoriteFolder;
    }

    public boolean isGroupFold() {
        return "Y".equals(this.groupFoldYn);
    }

    public boolean isHasNewChild() {
        return this.hasNewChild;
    }

    // 去混淆评级： 低(40)
    public boolean isIgnore() {
        return this.isImageBoard() || this.isFavorBoard() || this.isRecentBoard() || this.isEmptyLine();
    }

    // 去混淆评级： 中等(100)
    public boolean isIgnoreForWriteableBoardList() {
        return this.isImageBoard() || this.isFavorBoard() || this.isRecentBoard() || this.isEmptyLine() || this.isSeparator() || this.isTitle() || this.isLinkBoard() || this.isApplyBoard() || this.isFanmagazineBoard() || this.isSchedule();
    }

    private boolean isImageBoard() {
        return "S".equals(this.boardType);
    }

    public boolean isLinkBoard() {
        return "I".equals(this.boardType);
    }

    public static boolean isMemoBoard(String s) {
        return "C".equals(s);
    }

    public boolean isMemoBoard() {
        return "C".equals(this.boardType);
    }

    public boolean isNickcover() {
        return this.nickcover;
    }

    // 去混淆评级： 低(20)
    public boolean isNoBoard() {
        return this.isSeparator() || this.isTitle();
    }

    private boolean isRecentBoard() {
        return "M".equals(this.boardType);
    }

    public boolean isSchedule() {
        return "Q".equals(this.boardType);
    }

    public boolean isSearchOpen() {
        return this.searchOpen;
    }

    public boolean isSeparator() {
        return "8".equals(this.boardType);
    }

    public boolean isTitle() {
        return "7".equals(this.boardType);
    }

    public boolean isUseArticleSearchConf() {
        return this.useArticleSearchConf;
    }

    public void setAnonymous(boolean z) {
        this.anonymous = z;
    }

    public void setBoardType(String s) {
        this.boardType = s;
    }

    public void setDisplay(boolean z) {
        this.display = z;
    }

    public void setFavoriteFolder(boolean z) {
        this.isFavoriteFolder = z;
    }

    public void setFavoriteState(FavoriteState favoriteState0) {
        this.isFavoriteFolder = favoriteState0.isFavorite();
        this.notiyn = favoriteState0.isSubscribed() ? "Y" : "N";
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setHasNewChild(boolean z) {
        this.hasNewChild = z;
    }

    public void setName(String s) {
        this.name = s;
    }

    public void setNotiyn(String s) {
        this.notiyn = s;
    }

    public void setSearchOpen(boolean z) {
        this.searchOpen = z;
    }

    public void setStatus(String s) {
        this.status = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("SelectedCafeInBoard{fldid=\'");
        stringBuilder0.append(this.fldid);
        stringBuilder0.append("\', name=\'");
        stringBuilder0.append(this.name);
        stringBuilder0.append("\', hasNewChild=");
        stringBuilder0.append(this.hasNewChild);
        stringBuilder0.append(", boardType=\'");
        stringBuilder0.append(this.boardType);
        stringBuilder0.append("\', display=");
        stringBuilder0.append(this.display);
        stringBuilder0.append(", useTexticon=");
        stringBuilder0.append(this.useTexticon);
        stringBuilder0.append(", readPerm=\'");
        stringBuilder0.append(this.readPerm);
        stringBuilder0.append("\', writePerm=\'");
        stringBuilder0.append(this.writePerm);
        stringBuilder0.append("\', shrtcmtwPerm=\'");
        stringBuilder0.append(this.shrtcmtwPerm);
        stringBuilder0.append("\', userid=\'");
        stringBuilder0.append(this.userid);
        stringBuilder0.append("\', notiyn=\'");
        stringBuilder0.append(this.notiyn);
        stringBuilder0.append("\', groupFoldYn=\'");
        stringBuilder0.append(this.groupFoldYn);
        stringBuilder0.append("\', indentYn=\'");
        stringBuilder0.append(this.indentYn);
        stringBuilder0.append("\', anonymous=");
        stringBuilder0.append(this.anonymous);
        stringBuilder0.append(", searchOpen=");
        stringBuilder0.append(this.searchOpen);
        stringBuilder0.append(", limitUploadSize=");
        stringBuilder0.append(this.limitUploadSize);
        stringBuilder0.append(", guestReply=");
        stringBuilder0.append(this.guestReply);
        stringBuilder0.append(", isFavoriteFolder=");
        stringBuilder0.append(this.isFavoriteFolder);
        stringBuilder0.append(", headConts=");
        stringBuilder0.append(this.headConts);
        stringBuilder0.append(", showMenuList=");
        stringBuilder0.append(this.showMenuList);
        stringBuilder0.append(", useArticleSearchConf=");
        stringBuilder0.append(this.useArticleSearchConf);
        stringBuilder0.append(", fldType=\'");
        stringBuilder0.append(this.fldType);
        stringBuilder0.append("\', fldDesc=\'");
        return j0.r(stringBuilder0, this.fldDesc, "\'}");
    }

    public void trimFolderName() {
        if(z.isNotEmpty(this.name)) {
            this.name = z.replaceFullSpaceToHalfSpace(this.name);
        }
    }
}

