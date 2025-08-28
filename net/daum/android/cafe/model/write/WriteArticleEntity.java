package net.daum.android.cafe.model.write;

import Ab.w;
import B.e;
import android.text.Html;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.util.z;

public class WriteArticleEntity implements Serializable {
    public static final String ENTER_TAG = "<p><br /></p>";
    private List attachableDataList;
    private String boardtype;
    private String content;
    private int dataid;
    private boolean dragpermyn;
    private String fldid;
    private String grpcode;
    private boolean guestOpen;
    private String headCont;
    private boolean hiddenyn;
    private boolean isMemoBoard;
    private boolean isUpdateArticle;
    private String mapkeys;
    private long maxAttachFileSize;
    private boolean mustReadNoti;
    private boolean notice;
    private boolean notitype;
    private String parbbsdepth;
    private int parid;
    private boolean scrappermyn;
    private boolean searchOpen;
    private int seq;
    private String subject;
    private String suffix;
    private int tempArticleId;
    private List writableDataInfoList;

    public WriteArticleEntity() {
        super();
        this.fldid = "";
        this.grpcode = "";
        this.subject = "";
        this.headCont = "";
        this.content = "";
        this.writableDataInfoList = new ArrayList();
        this.suffix = "";
        this.mapkeys = "";
        this.parbbsdepth = "";
    }

    public WriteArticleEntity(TempWriteArticle tempWriteArticle0) {
        super();
        this.fldid = "";
        this.grpcode = "";
        this.subject = "";
        this.headCont = "";
        this.content = "";
        this.writableDataInfoList = new ArrayList();
        this.suffix = "";
        this.mapkeys = "";
        this.parbbsdepth = "";
        this.tempArticleId = tempWriteArticle0.get_id();
        this.fldid = tempWriteArticle0.getFldid();
        this.setSubject(tempWriteArticle0.getSubject());
        this.content = tempWriteArticle0.getContent();
        this.dataid = z.isEmpty(tempWriteArticle0.getDataid()) ? 0 : Integer.parseInt(tempWriteArticle0.getDataid());
        this.headCont = tempWriteArticle0.getHeadCont();
        this.notice = tempWriteArticle0.isNotice();
        this.mustReadNoti = tempWriteArticle0.isMustreadnoti();
        this.hiddenyn = tempWriteArticle0.isHidden();
        this.scrappermyn = tempWriteArticle0.isScrap();
        this.dragpermyn = tempWriteArticle0.isCopy();
        this.mapkeys = tempWriteArticle0.getMapkeys();
    }

    public boolean checkExceedImageAttachSizePerFile() {
        for(Object object0: this.writableDataInfoList) {
            if(((WritableDataInfo)object0).hasValidImage() && ((WritableDataInfo)object0).getImageSize() > 0xA00000L) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public boolean checkExceedMaxFileAttachSize() {
        long v = 0L;
        for(Object object0: this.writableDataInfoList) {
            WritableDataInfo writableDataInfo0 = (WritableDataInfo)object0;
            if(writableDataInfo0.isFile()) {
                v = writableDataInfo0.getFileSize() + v;
            }
        }
        return v > this.maxAttachFileSize;
    }

    public boolean checkExceedMaxImageAttachSize() {
        long v = 0L;
        for(Object object0: this.writableDataInfoList) {
            WritableDataInfo writableDataInfo0 = (WritableDataInfo)object0;
            if(writableDataInfo0.hasValidImage()) {
                v = writableDataInfo0.getImageSize() + v;
            }
        }
        return v > 0x3200000L;
    }

    public boolean checkExceedMaxVideoAttachSize() {
        for(Object object0: this.writableDataInfoList) {
            if(((WritableDataInfo)object0).isVideo() && ((WritableDataInfo)object0).getVideoSize() > 0x1F400000L) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public String getArticleContent() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: this.writableDataInfoList) {
            stringBuilder0.append(((WritableDataInfo)object0).getArticleContent());
        }
        try {
            s = stringBuilder0.toString();
            return URLEncoder.encode(s, "utf-8");
        }
        catch(UnsupportedEncodingException unused_ex) {
            return s;
        }
    }

    public String getArticleContentForMemo() {
        String s;
        if(this.writableDataInfoList.isEmpty()) {
            s = w.replaceNewLineCharFromTag(this.content);
        }
        else {
            s = "";
            for(Object object0: this.writableDataInfoList) {
                WritableDataInfo writableDataInfo0 = (WritableDataInfo)object0;
                if(writableDataInfo0.isText()) {
                    s = w.replaceNewLineCharFromTag(writableDataInfo0.getContent());
                    break;
                }
            }
        }
        try {
            return URLEncoder.encode(s, "utf-8");
        }
        catch(UnsupportedEncodingException unused_ex) {
            return s;
        }
    }

    public List getAttachableDataList() {
        return this.attachableDataList;
    }

    public String getAttachableFileListString() {
        if(!this.hasAttachable()) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(0x100);
        for(Object object0: this.attachableDataList) {
            AttachableData attachableData0 = (AttachableData)object0;
            if(attachableData0.isFile()) {
                String s = attachableData0.getUploadedUri();
                if(z.isNotEmpty(s)) {
                    if(stringBuilder0.length() > 0) {
                        stringBuilder0.append("|");
                    }
                    stringBuilder0.append(s);
                }
            }
        }
        return stringBuilder0.toString();
    }

    public String getAttachableImageListString() {
        if(!this.hasAttachable()) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder(0x100);
        for(Object object0: this.attachableDataList) {
            AttachableData attachableData0 = (AttachableData)object0;
            if(attachableData0.isImage() && this.isNotArticleTemplateImage(attachableData0)) {
                String s = attachableData0.getUploadedUri();
                if(z.isNotEmpty(s) && !"noimage".equals(s)) {
                    if(stringBuilder0.length() > 0) {
                        stringBuilder0.append("|");
                    }
                    stringBuilder0.append(s);
                }
            }
        }
        return stringBuilder0.toString();
    }

    public AttachableVideo getAttachableVideo() {
        for(Object object0: this.writableDataInfoList) {
            WritableDataInfo writableDataInfo0 = (WritableDataInfo)object0;
            if(writableDataInfo0.isVideo()) {
                return (AttachableVideo)writableDataInfo0.getWritableData();
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public String getBoardtype() {
        return this.boardtype;
    }

    public String getContent() {
        return this.content;
    }

    public int getDataid() {
        return this.dataid;
    }

    public String getEncodedHeadCont() {
        if(z.isEmpty(this.headCont)) {
            return "";
        }
        try {
            return URLEncoder.encode(this.headCont, "utf-8");
        }
        catch(UnsupportedEncodingException unused_ex) {
            return this.headCont;
        }
    }

    public String getEncodedSubject() {
        try {
            return URLEncoder.encode(Html.fromHtml(this.subject).toString(), "utf-8");
        }
        catch(UnsupportedEncodingException unused_ex) {
            return Html.fromHtml(this.subject).toString();
        }
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getHeadCont() {
        return this.headCont;
    }

    public int getImageCount() {
        int v = 0;
        for(Object object0: this.writableDataInfoList) {
            if(((WritableDataInfo)object0).hasValidImage()) {
                ++v;
            }
        }
        return v;
    }

    public String getMapkeys() {
        return this.mapkeys;
    }

    public long getMaxAttachFileSize() {
        return this.maxAttachFileSize;
    }

    public String getParbbsdepth() {
        return this.parbbsdepth;
    }

    public int getParid() {
        return this.parid;
    }

    public int getSeq() {
        return this.seq;
    }

    public String getSubject() {
        return Html.fromHtml(this.subject).toString();
    }

    public String getSuffix() {
        return this.suffix;
    }

    public int getTempArticleId() {
        return this.tempArticleId;
    }

    public List getWritableDataInfoList() {
        return this.writableDataInfoList;
    }

    public boolean hasAttachable() {
        return this.attachableDataList != null && !this.attachableDataList.isEmpty();
    }

    public boolean hasVideoList() {
        for(Object object0: this.writableDataInfoList) {
            if(((WritableDataInfo)object0).isVideo()) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public boolean isDragpermyn() {
        return this.dragpermyn;
    }

    public boolean isGuestOpen() {
        return this.guestOpen;
    }

    public boolean isHiddenyn() {
        return this.hiddenyn;
    }

    public boolean isMemoBoard() {
        return this.isMemoBoard;
    }

    public boolean isMustreadnoti() {
        return this.mustReadNoti;
    }

    // 去混淆评级： 低(20)
    private boolean isNotArticleTemplateImage(AttachableData attachableData0) {
        return attachableData0 instanceof AttachableImage && !((AttachableImage)attachableData0).isArticleTemplateImage();
    }

    public boolean isNotice() {
        return this.notice;
    }

    public boolean isNotitype() {
        return this.notitype;
    }

    public boolean isScrappermyn() {
        return this.scrappermyn;
    }

    public boolean isSearchOpen() {
        return this.searchOpen;
    }

    public boolean isUpdateArticle() {
        return this.isUpdateArticle;
    }

    public void setBoardtype(String s) {
        this.boardtype = s;
    }

    public void setContent(String s) {
        this.content = s;
    }

    public void setDataid(int v) {
        this.dataid = v;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setHeadCont(String s) {
        this.headCont = s;
    }

    public void setMapkeys(String s) {
        this.mapkeys = s;
    }

    public void setMemoBoard(boolean z) {
        this.isMemoBoard = z;
    }

    public void setNotice(boolean z) {
        this.notice = z;
    }

    public void setParbbsdepth(String s) {
        this.parbbsdepth = s;
    }

    public void setParid(int v) {
        this.parid = v;
    }

    public void setSearchOpen(boolean z) {
        this.searchOpen = z;
    }

    public void setSearchOpenBoard(boolean z) {
        this.maxAttachFileSize = w.getMaxAttachFileSize(z);
    }

    public void setSeq(int v) {
        this.seq = v;
    }

    public void setSubject(String s) {
        this.subject = Html.fromHtml(s.replaceAll("<", "＜")).toString();
    }

    public void setSuffix(String s) {
        this.suffix = s;
    }

    public void setTempArticleId(int v) {
        this.tempArticleId = v;
    }

    public void setUpdateArticle(boolean z) {
        this.isUpdateArticle = z;
    }

    public void setWritableDataInfoList(List list0) {
        this.writableDataInfoList.clear();
        this.writableDataInfoList.addAll(list0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            WritableDataInfo writableDataInfo0 = (WritableDataInfo)object0;
            if(writableDataInfo0.isAttachableData()) {
                arrayList0.add(((AttachableData)writableDataInfo0.getWritableData()));
            }
        }
        this.attachableDataList = arrayList0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WriteArticleEntity{isUpdateArticle=");
        stringBuilder0.append(this.isUpdateArticle);
        stringBuilder0.append(", tempArticleId=");
        stringBuilder0.append(this.tempArticleId);
        stringBuilder0.append(", dataid=");
        stringBuilder0.append(this.dataid);
        stringBuilder0.append(", scrappermyn=");
        stringBuilder0.append(this.scrappermyn);
        stringBuilder0.append(", fldid=\'");
        stringBuilder0.append(this.fldid);
        stringBuilder0.append("\', grpcode=\'");
        stringBuilder0.append(this.grpcode);
        stringBuilder0.append("\', subject=\'");
        stringBuilder0.append(this.subject);
        stringBuilder0.append("\', headCont=\'");
        stringBuilder0.append(this.headCont);
        stringBuilder0.append("\', content=\'");
        stringBuilder0.append(this.content);
        stringBuilder0.append("\', writableDataInfoList=");
        stringBuilder0.append(this.writableDataInfoList);
        stringBuilder0.append(", attachableDataList=");
        stringBuilder0.append(this.attachableDataList);
        stringBuilder0.append(", suffix=\'");
        stringBuilder0.append(this.suffix);
        stringBuilder0.append("\', dragpermyn=");
        stringBuilder0.append(this.dragpermyn);
        stringBuilder0.append(", notice=");
        stringBuilder0.append(this.notice);
        stringBuilder0.append(", notitype=");
        stringBuilder0.append(this.notitype);
        stringBuilder0.append(", mapkeys=\'");
        stringBuilder0.append(this.mapkeys);
        stringBuilder0.append("\', parid=");
        stringBuilder0.append(this.parid);
        stringBuilder0.append(", parbbsdepth=\'");
        stringBuilder0.append(this.parbbsdepth);
        stringBuilder0.append("\', hiddenyn=");
        stringBuilder0.append(this.hiddenyn);
        stringBuilder0.append(", isMemoBoard=");
        stringBuilder0.append(this.isMemoBoard);
        stringBuilder0.append(", boardtype=\'");
        stringBuilder0.append(this.boardtype);
        stringBuilder0.append("\', seq=");
        stringBuilder0.append(this.seq);
        stringBuilder0.append(", maxAttachFileSize=");
        stringBuilder0.append(this.maxAttachFileSize);
        stringBuilder0.append(", searchOpen=");
        stringBuilder0.append(this.searchOpen);
        stringBuilder0.append(", guestOpen=");
        return e.s(stringBuilder0, this.guestOpen, '}');
    }

    public void updateWriteArticleEntity(WriteArticleSettingInfo writeArticleSettingInfo0) {
        if(writeArticleSettingInfo0 == null) {
            return;
        }
        this.notice = writeArticleSettingInfo0.isNotice();
        this.notitype = writeArticleSettingInfo0.isNotitype();
        this.mustReadNoti = writeArticleSettingInfo0.isMustreadnoti();
        this.scrappermyn = writeArticleSettingInfo0.isScrappermyn();
        this.dragpermyn = writeArticleSettingInfo0.isDragpermyn();
        this.searchOpen = writeArticleSettingInfo0.isSearchOpen();
        this.guestOpen = writeArticleSettingInfo0.isGuestOpen();
        this.hiddenyn = writeArticleSettingInfo0.isHiddenyn();
    }
}

