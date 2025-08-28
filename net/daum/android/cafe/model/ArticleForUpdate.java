package net.daum.android.cafe.model;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.WritableContent;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.model.write.WriteOriginContent;
import yb.b;

public class ArticleForUpdate extends RequestResult {
    private Addfiles addfiles;
    private boolean anonymous;
    private String bbsdepth;
    private Board board;
    private CafeInfo cafeInfo;
    private int commentCount;
    private boolean copy;
    private int dataid;
    private String daumqayn;
    private String editorCdm;
    private String fldid;
    private String fldname;
    private boolean guest;
    private boolean guestopenyn;
    private boolean hasNewChild;
    private String headCont;
    private boolean hidden;
    private String imgurl;
    private Member member;
    private boolean mobileEditable;
    private boolean mustreadnoti;
    private String name;
    private int nextDataid;
    private String nextDataname;
    private boolean notice;
    private String notitype;
    private List originContent;
    private int parid;
    private int preDataid;
    private String preDataname;
    private int rate;
    private int recommend;
    private long regDateTime;
    private String regDttm;
    private int replycount;
    private boolean replynewflag;
    private boolean scrap;
    private String scrapCount;
    private boolean searchopenyn;
    private static final long serialVersionUID = 0x46596C01AEBC0850L;
    private boolean useTexticon;
    private String userProfileImg;
    private String userRoleCode;
    private String userid;
    private String username;
    private int viewCount;
    private List writableDataList;

    public ArticleForUpdate() {
        super();
        this.daumqayn = "";
    }

    public void createWritableDataList() {
        this.writableDataList = new ArrayList();
        if(this.isMemoBoard()) {
            WritableContent writableContent0 = new WritableContent(this.name);
            this.writableDataList.add(writableContent0);
            AttachableImage attachableImage0 = b.getAttachableImage(this.addfiles);
            if(attachableImage0 != null) {
                this.writableDataList.add(attachableImage0);
            }
        }
        else {
            for(Object object0: this.originContent) {
                WritableData writableData0 = b.createWritableData(((WriteOriginContent)object0), this.addfiles);
                if(writableData0 != null) {
                    this.writableDataList.add(writableData0);
                }
            }
            List list0 = b.getAttachableFileList(this.addfiles);
            if(list0 != null) {
                this.writableDataList.addAll(list0);
            }
        }
    }

    public Addfiles getAddfiles() {
        return this.addfiles;
    }

    public boolean getAnonymous() {
        return this.anonymous;
    }

    public Board getBoard() {
        return this.board;
    }

    public CafeInfo getCafeInfo() {
        return this.cafeInfo;
    }

    public Integer getCommentCount() {
        return this.commentCount;
    }

    public boolean getCopy() {
        return this.copy;
    }

    public int getDataid() {
        return this.dataid;
    }

    public String getDataidToString() {
        return String.valueOf(this.dataid);
    }

    public String getEditorCdm() {
        return this.editorCdm;
    }

    public String getFldid() {
        return this.fldid == null ? "" : this.fldid;
    }

    public String getFldname() {
        return this.fldname;
    }

    public String getHeadCont() {
        return this.headCont;
    }

    public List getHeadContList() {
        return this.board == null || this.board.getHeadConts() == null ? null : this.board.getHeadConts().getHeadCont();
    }

    public boolean getHidden() {
        return this.hidden;
    }

    public String getImgurl() {
        return this.imgurl;
    }

    public Member getMember() {
        return this.member;
    }

    // 去混淆评级： 低(20)
    public String getName() {
        return this.isMemoBoard() ? "" : this.name;
    }

    public boolean getNotice() {
        return this.notice;
    }

    public Integer getParid() {
        return this.parid;
    }

    public long getRegDateTime() {
        return this.regDateTime;
    }

    public String getRegDttm() {
        return this.regDttm;
    }

    public int getReplycount() {
        return this.replycount;
    }

    public boolean getScrap() {
        return this.scrap;
    }

    public String getUserProfileImg() {
        return this.userProfileImg;
    }

    public String getUserid() {
        return this.userid;
    }

    public String getUsername() {
        return this.username;
    }

    public Integer getViewCount() {
        return this.viewCount;
    }

    public List getWritableDataList() {
        if(this.writableDataList == null) {
            this.createWritableDataList();
        }
        return this.writableDataList;
    }

    public boolean isAdmin() {
        return this.member.isAdmin();
    }

    public boolean isGuestopenyn() {
        return this.guestopenyn;
    }

    public boolean isMemoBoard() {
        return Board.isMemoBoard(this.board.getBoardType());
    }

    public boolean isMine() {
        return this.member.getUserid().equals(this.userid);
    }

    public boolean isMustreadnoti() {
        return this.mustreadnoti;
    }

    public boolean isNotitype() {
        return "H".equals(this.notitype);
    }

    public boolean isSearchopenyn() {
        return this.searchopenyn;
    }

    public void setAddfiles(Addfiles addfiles0) {
        this.addfiles = addfiles0;
    }

    public void setAnonymous(boolean z) {
        this.anonymous = z;
    }

    public void setBoard(Board board0) {
        this.board = board0;
    }

    public void setCafeInfo(CafeInfo cafeInfo0) {
        this.cafeInfo = cafeInfo0;
    }

    public void setCommentCount(Integer integer0) {
        this.commentCount = (int)integer0;
    }

    public void setCopy(boolean z) {
        this.copy = z;
    }

    public void setDataid(Integer integer0) {
        this.dataid = (int)integer0;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setFldname(String s) {
        this.fldname = s;
    }

    public void setHeadCont(String s) {
        this.headCont = s;
    }

    public void setHidden(boolean z) {
        this.hidden = z;
    }

    public void setImgurl(String s) {
        this.imgurl = s;
    }

    public void setMember(Member member0) {
        this.member = member0;
    }

    public void setName(String s) {
        this.name = s;
    }

    public void setNotice(boolean z) {
        this.notice = z;
    }

    public void setParid(Integer integer0) {
        this.parid = (int)integer0;
    }

    public void setUserProfileImg(String s) {
        this.userProfileImg = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }

    public void setUsername(String s) {
        this.username = s;
    }
}

