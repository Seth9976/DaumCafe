package net.daum.android.cafe.model.write;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TempWriteArticle implements Serializable {
    public static class ArticleAttach implements Serializable {
        public static final String ATTACH_TYPE_CONTENT = "C";
        public static final String ATTACH_TYPE_FILE = "F";
        public static final String ATTACH_TYPE_IMAGE = "I";
        public static final String ATTACH_TYPE_LINK = "L";
        public static final String ATTACH_TYPE_MAP = "M";
        public static final String ATTACH_TYPE_POSITION = "P";
        public static final String ATTACH_TYPE_STICKER = "S";
        public static final String ATTACH_TYPE_VIDEO = "V";
        private int _id;
        private String path;
        private String plainAttachInfo;
        private double positionX;
        private double positionY;
        private static final long serialVersionUID = -7871760056109517756L;
        private int tmpId;
        private String type;

        public ArticleAttach() {
            super();
            this.type = "I";
            this.path = "";
            this.plainAttachInfo = "";
            this.positionX = 0.0;
            this.positionY = 0.0;
        }

        public String getPath() {
            return this.path;
        }

        public String getPlainAttachInfo() {
            return this.plainAttachInfo;
        }

        public String getType() {
            return this.type;
        }

        public int get_id() {
            return this._id;
        }

        public void setPath(String s) {
            this.path = s;
        }

        public void setPlainAttachInfo(String s) {
            this.plainAttachInfo = s;
        }

        public void setTmpId(int v) {
            this.tmpId = v;
        }

        public void setType(String s) {
            this.type = s;
        }

        public void set_id(int v) {
            this._id = v;
        }
    }

    private static final String TAG = "TempWriteArticle";
    private int _id;
    private boolean after316;
    private ArrayList attachList;
    private ArrayList attachs;
    private String boardType;
    private String content;
    private String dataid;
    private String date;
    private String fldName;
    private String fldid;
    private String grpName;
    private String grpcode;
    private String grpid;
    private String headCont;
    private boolean isAutoSave;
    private boolean isCheckedForRemove;
    private boolean isCopy;
    private boolean isHidden;
    private boolean isNotice;
    private boolean isReplyFromDaum;
    private boolean isScrap;
    private String mapkeys;
    private boolean mustreadnoti;
    private String node;
    private String parbbsDepth;
    private String pardataRegdttm;
    private String parid;
    private static final long serialVersionUID = 0xC518B54CF12FE63CL;
    private String subject;
    private ArrayList updatefiles;
    private List writableDataInfoList;

    public TempWriteArticle() {
        super();
        this._id = -1;
        this.isAutoSave = false;
        this.dataid = "";
        this.grpcode = "";
        this.grpid = "";
        this.grpName = "";
        this.node = "";
        this.fldid = "";
        this.fldName = "";
        this.boardType = "";
        this.parid = "";
        this.parbbsDepth = "";
        this.pardataRegdttm = "";
        this.subject = "";
        this.content = "";
        this.headCont = "";
        this.isScrap = false;
        this.isCopy = false;
        this.isHidden = false;
        this.isNotice = false;
        this.mustreadnoti = false;
        this.isReplyFromDaum = false;
        this.mapkeys = "";
        this.date = "";
        this.after316 = false;
        this.attachs = new ArrayList();
        this.updatefiles = new ArrayList();
        this.attachList = new ArrayList();
    }

    private void addArticleAttach(String s, String s1) {
        ArticleAttach tempWriteArticle$ArticleAttach0 = new ArticleAttach();
        tempWriteArticle$ArticleAttach0.setTmpId(this._id);
        tempWriteArticle$ArticleAttach0.setType(s);
        tempWriteArticle$ArticleAttach0.setPlainAttachInfo(s1);
        this.attachs.add(tempWriteArticle$ArticleAttach0);
    }

    public void addArticleAttach(String s, String s1, String s2) {
        ArticleAttach tempWriteArticle$ArticleAttach0 = new ArticleAttach();
        tempWriteArticle$ArticleAttach0.setTmpId(this._id);
        tempWriteArticle$ArticleAttach0.setType(s);
        tempWriteArticle$ArticleAttach0.setPath(s1);
        tempWriteArticle$ArticleAttach0.setPlainAttachInfo(s2);
        this.attachs.add(tempWriteArticle$ArticleAttach0);
    }

    public ArticleAttach getAttach(int v) {
        return (ArticleAttach)this.attachs.get(v);
    }

    public int getAttachSize() {
        return this.attachs.size();
    }

    public ArrayList getAttachs() {
        return this.attachs;
    }

    public String getBoardType() {
        return this.boardType;
    }

    public String getContent() {
        return this.content;
    }

    public String getCopy() {
        return Boolean.toString(this.isCopy);
    }

    public String getDataid() {
        return this.dataid;
    }

    public String getDate() {
        return this.date;
    }

    public String getFldName() {
        return this.fldName;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpName() {
        return this.grpName;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getHeadCont() {
        return this.headCont;
    }

    public String getHidden() {
        return Boolean.toString(this.isHidden);
    }

    public String getMapkeys() {
        return this.mapkeys;
    }

    public String getMustreadnoti() {
        return Boolean.toString(this.mustreadnoti);
    }

    public String getNode() {
        return this.node;
    }

    public String getNotice() {
        return Boolean.toString(this.isNotice);
    }

    public String getParbbsDepth() {
        return this.parbbsDepth;
    }

    public String getPardataRegdttm() {
        return this.pardataRegdttm;
    }

    public String getParid() {
        return this.parid;
    }

    public String getReplyFromDaum() {
        return Boolean.toString(this.isReplyFromDaum);
    }

    public String getScrap() {
        return Boolean.toString(this.isScrap);
    }

    public String getSubject() {
        return this.subject;
    }

    public int get_id() {
        return this._id;
    }

    public boolean isAfter316() {
        return this.after316;
    }

    public boolean isAutoSave() {
        return this.isAutoSave;
    }

    public boolean isCheckedForRemove() {
        return this.isCheckedForRemove;
    }

    public boolean isCopy() {
        return this.isCopy;
    }

    public boolean isHidden() {
        return this.isHidden;
    }

    public boolean isMustreadnoti() {
        return this.mustreadnoti;
    }

    public boolean isNotice() {
        return this.isNotice;
    }

    public boolean isScrap() {
        return this.isScrap;
    }

    public void makeArticleAttach() {
        List list0 = this.writableDataInfoList;
        if(list0 == null) {
            return;
        }
        for(Object object0: list0) {
            ((WritableDataInfo)object0).convertDataForTempWrite();
            this.addArticleAttach(((WritableDataInfo)object0).getAttachType(), ((WritableDataInfo)object0).getJsonString());
        }
    }

    public void setAfter316(String s) {
        this.after316 = "true".equals(s);
    }

    public void setAutoSave(boolean z) {
        this.isAutoSave = z;
    }

    public void setBoardType(String s) {
        this.boardType = s;
    }

    public void setCheckedForRemove(boolean z) {
        this.isCheckedForRemove = z;
    }

    public void setContent(String s) {
        this.content = s;
    }

    public void setCopy(String s) {
        this.isCopy = "true".equals(s);
    }

    public void setCopy(boolean z) {
        this.isCopy = z;
    }

    public void setDataid(String s) {
        this.dataid = s;
    }

    public void setDate(String s) {
        this.date = s;
    }

    public void setFldName(String s) {
        if(s == null) {
            s = "";
        }
        this.fldName = s;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setGrpName(String s) {
        if(s == null) {
            s = "";
        }
        this.grpName = s;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setGrpid(String s) {
        if(s == null) {
            s = "";
        }
        this.grpid = s;
    }

    public void setHeadCont(String s) {
        this.headCont = s;
    }

    public void setHidden(String s) {
        this.isHidden = "true".equals(s);
    }

    public void setHidden(boolean z) {
        this.isHidden = z;
    }

    public void setMapkeys(String s) {
        if(s == null) {
            s = "";
        }
        this.mapkeys = s;
    }

    public void setMustreadnoti(Boolean boolean0) {
        this.mustreadnoti = boolean0.booleanValue();
    }

    public void setMustreadnoti(String s) {
        this.mustreadnoti = "true".equals(s);
    }

    public void setNode(String s) {
        this.node = s;
    }

    public void setNotice(String s) {
        this.isNotice = "true".equals(s);
    }

    public void setNotice(boolean z) {
        this.isNotice = z;
    }

    public void setParbbsDepth(String s) {
        if(s == null) {
            s = "";
        }
        this.parbbsDepth = s;
    }

    public void setPardataRegdttm(String s) {
        this.pardataRegdttm = s;
    }

    public void setParid(String s) {
        if(s == null) {
            s = "";
        }
        this.parid = s;
    }

    public void setReplyFromDaum(String s) {
        this.isReplyFromDaum = "true".equals(s);
    }

    public void setReplyFromDaum(boolean z) {
        this.isReplyFromDaum = z;
    }

    public void setScrap(String s) {
        this.isScrap = "true".equals(s);
    }

    public void setScrap(boolean z) {
        this.isScrap = z;
    }

    public void setSubject(String s) {
        this.subject = s;
    }

    public void setTmpWrite(WriteArticleEntity writeArticleEntity0) {
        this.setDataid("" + writeArticleEntity0.getDataid());
        this.setGrpcode(writeArticleEntity0.getGrpcode());
        this.setFldid(writeArticleEntity0.getFldid());
        this.setParid("" + writeArticleEntity0.getParid());
        this.setParbbsDepth(writeArticleEntity0.getParbbsdepth());
        this.setSubject(writeArticleEntity0.getSubject());
        this.setContent(writeArticleEntity0.getContent());
        this.setCopy(writeArticleEntity0.isDragpermyn());
        this.setScrap(writeArticleEntity0.isScrappermyn());
        this.setHidden(writeArticleEntity0.isHiddenyn());
        this.setNotice(writeArticleEntity0.isNotice());
        this.setMustreadnoti(Boolean.valueOf(writeArticleEntity0.isMustreadnoti()));
        this.setMapkeys(writeArticleEntity0.getMapkeys());
        this.setHeadCont(writeArticleEntity0.getHeadCont());
        this.setWritableDataInfo(writeArticleEntity0.getWritableDataInfoList());
    }

    private void setWritableDataInfo(List list0) {
        this.writableDataInfoList = list0;
    }

    public void set_id(int v) {
        this._id = v;
    }
}

