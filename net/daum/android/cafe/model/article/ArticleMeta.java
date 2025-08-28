package net.daum.android.cafe.model.article;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import java.util.HashMap;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleType;
import net.daum.android.cafe.util.p;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.z;

public class ArticleMeta implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private ArticleType articleType;
    private String categoryId;
    private String categoryType;
    private String currentBoardType;
    private String dataid;
    private String fldid;
    private String grpcode;
    private String navigationTitle;
    private int rownum;
    private String searchCtx;
    private String sns;

    static {
        ArticleMeta.CREATOR = new Parcelable.Creator() {
            {
                super();
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
                return this.createFromParcel(parcel0);
            }

            public ArticleMeta createFromParcel(Parcel parcel0) {
                return new ArticleMeta(parcel0);
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
                return this.newArray(v);
            }

            public ArticleMeta[] newArray(int v) {
                return new ArticleMeta[v];
            }
        };
    }

    public ArticleMeta(Parcel parcel0) {
        super();
        this.currentBoardType = "";
        this.navigationTitle = "";
        this.articleType = ArticleType.NORMAL;
        this.grpcode = parcel0.readString();
        this.fldid = parcel0.readString();
        this.dataid = parcel0.readString();
        this.categoryType = parcel0.readString();
        this.categoryId = parcel0.readString();
        this.currentBoardType = parcel0.readString();
        this.navigationTitle = parcel0.readString();
        this.rownum = parcel0.readInt();
        this.searchCtx = parcel0.readString();
        this.sns = parcel0.readString();
        int v = parcel0.readInt();
        this.articleType = v == -1 ? null : ArticleType.values()[v];
    }

    public ArticleMeta(String s, String s1, String s2) {
        super();
        this.currentBoardType = "";
        this.navigationTitle = "";
        this.articleType = ArticleType.NORMAL;
        this.grpcode = s;
        this.fldid = s1;
        this.dataid = s2;
    }

    public ArticleMeta(String s, String s1, String s2, String s3) {
        super();
        this.currentBoardType = "";
        this.navigationTitle = "";
        this.articleType = ArticleType.NORMAL;
        this.grpcode = s;
        this.fldid = s1;
        this.dataid = s2;
        this.sns = s3;
    }

    public ArticleMeta(String s, String s1, String s2, String s3, String s4) {
        super();
        this.currentBoardType = "";
        this.navigationTitle = "";
        this.articleType = ArticleType.NORMAL;
        this.grpcode = s;
        this.fldid = s1;
        this.dataid = s2;
        this.categoryType = s3;
        this.categoryId = s4;
    }

    public ArticleMeta(Article article0) {
        super();
        this.currentBoardType = "";
        this.navigationTitle = "";
        this.articleType = ArticleType.NORMAL;
        this.grpcode = article0.getGrpcode();
        this.fldid = article0.getFldid();
        this.dataid = article0.getDataidToString();
    }

    public ArticleMeta(SequenceArticleMeta sequenceArticleMeta0) {
        super();
        this.currentBoardType = "";
        this.navigationTitle = "";
        this.articleType = ArticleType.NORMAL;
        this.grpcode = sequenceArticleMeta0.getGrpcode();
        this.fldid = sequenceArticleMeta0.getFldid();
        this.dataid = sequenceArticleMeta0.getDataid();
    }

    public HashMap baseUrlParams() {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("ref", this.getArticleReference());
        hashMap0.put("installedVersion", "6.5.1");
        hashMap0.put("isSimple", (SettingManager.isContentOnlySetting() ? "true" : "false"));
        if(this.hasSns()) {
            hashMap0.put("from", this.sns);
        }
        if(this.useSearchCtx() && z.isNotEmpty(this.searchCtx)) {
            hashMap0.put("rownum", String.valueOf(this.rownum));
            hashMap0.put("searchCtx", this.searchCtx);
        }
        return hashMap0;
    }

    private String createRef(String s, String s1, String s2) {
        if(z.isNotEmpty(s2)) {
            return s + "_" + s1 + "_" + s2;
        }
        return z.isNotEmpty(s1) ? s + "_" + s1 : s;
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || this.getClass() != object0.getClass() || !this.grpcode.equals(((ArticleMeta)object0).grpcode)) {
            return false;
        }
        return this.fldid.equals(((ArticleMeta)object0).fldid) ? this.dataid.equals(((ArticleMeta)object0).dataid) : false;
    }

    public String getArticleReference() {
        if("POPULAR".equals(this.currentBoardType)) {
            return this.createRef("popular", this.categoryType, this.categoryId);
        }
        if("M".equals(this.currentBoardType)) {
            return "recent";
        }
        if("N".equals(this.currentBoardType)) {
            return "favor";
        }
        if("SEARCH".equals(this.currentBoardType)) {
            return "search";
        }
        if("PROFILE".equals(this.currentBoardType)) {
            return "profile";
        }
        if("S".equals(this.currentBoardType)) {
            return "image";
        }
        if("OPENSEARCH".equals(this.currentBoardType)) {
            return "openSearch";
        }
        return "CAFEFAVORITEARTICLE".equals(this.currentBoardType) ? this.createRef("cafefavoritearticle", "", this.categoryId) : "";
    }

    public ArticleType getArticleType() {
        return this.articleType;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getCategoryType() {
        return this.categoryType;
    }

    public String getCurrentBoardType() {
        return this.currentBoardType;
    }

    public String getDataid() {
        return this.dataid;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getNavigationTitle() {
        return this.navigationTitle;
    }

    public int getRownum() {
        return this.rownum % 20;
    }

    public String getSearchCtx() {
        return this.searchCtx;
    }

    public String getSns() {
        return this.sns;
    }

    public boolean hasSns() {
        return z.isNotEmpty(this.sns);
    }

    @Override
    public int hashCode() {
        return this.dataid.hashCode() + j0.e(this.grpcode.hashCode() * 0x1F, 0x1F, this.fldid);
    }

    public ArticleMeta setArticleType(ArticleType articleType0) {
        this.articleType = articleType0;
        return this;
    }

    public ArticleMeta setCurrentBoardType(String s) {
        this.currentBoardType = s;
        return this;
    }

    public void setDataid(String s) {
        this.dataid = s;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public ArticleMeta setNavigationTitle(String s) {
        this.navigationTitle = s;
        return this;
    }

    public ArticleMeta setSearchCtx(int v, String s) {
        this.rownum = v;
        this.searchCtx = s;
        return this;
    }

    public void setTypeInfo(String s, String s1) {
        this.categoryType = s;
        this.categoryId = s1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ArticleMeta{grpcode=\'");
        stringBuilder0.append(this.grpcode);
        stringBuilder0.append("\', fldid=\'");
        stringBuilder0.append(this.fldid);
        stringBuilder0.append("\', dataid=\'");
        stringBuilder0.append(this.dataid);
        stringBuilder0.append("\', articleType=");
        stringBuilder0.append(this.articleType);
        stringBuilder0.append(", currentBoardType=\'");
        return j0.r(stringBuilder0, this.currentBoardType, "\'}");
    }

    // 去混淆评级： 低(30)
    private boolean useSearchCtx() {
        return p.isProfile(this.currentBoardType) || p.isSearch(this.currentBoardType) || p.isOpenSearch(this.currentBoardType);
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        parcel0.writeString(this.grpcode);
        parcel0.writeString(this.fldid);
        parcel0.writeString(this.dataid);
        parcel0.writeString(this.categoryType);
        parcel0.writeString(this.categoryId);
        parcel0.writeString(this.currentBoardType);
        parcel0.writeString(this.navigationTitle);
        parcel0.writeInt(this.rownum);
        parcel0.writeString(this.searchCtx);
        parcel0.writeString(this.sns);
        parcel0.writeInt((this.articleType == null ? -1 : this.articleType.ordinal()));
    }
}

