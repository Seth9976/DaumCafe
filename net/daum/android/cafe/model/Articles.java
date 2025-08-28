package net.daum.android.cafe.model;

import B.e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Articles extends BasicInfoRequestResult implements Serializable {
    private List article;
    private String firstBbsdepth;
    private String lastBbsdepth;
    private String searchCtx;
    private int totalNewSize;
    private int totalSize;

    public Articles() {
        super();
        this.article = new ArrayList();
    }

    public List getArticle() {
        this.setMemberToArticle();
        return this.article;
    }

    public String getFirstBbsdepth() {
        return this.firstBbsdepth;
    }

    public String getLastBbsdepth() {
        return this.lastBbsdepth;
    }

    public String getSearchCtx() {
        return this.searchCtx;
    }

    public int getTotalNewSize() {
        return this.totalNewSize;
    }

    public int getTotalSize() {
        return this.totalSize;
    }

    public void setArticle(List list0) {
        this.article = list0;
    }

    private void setMemberToArticle() {
        if(this.article != null && this.article.size() > 0 && ((Article)this.article.get(0)).getMember() == null && this.member != null) {
            for(Object object0: this.article) {
                ((Article)object0).setMember(this.member);
            }
        }
    }

    public void setSearchCtx(String s) {
        this.searchCtx = s;
    }

    public void setSearchQuery(String s) {
        List list0 = this.article;
        if(list0 == null) {
            return;
        }
        for(Object object0: list0) {
            ((Article)object0).setSearchQuery(s);
        }
    }

    public void setTotalSize(int v) {
        this.totalSize = v;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(" Articles{cafeInfo=");
        stringBuilder0.append(this.cafeInfo);
        stringBuilder0.append(", member=");
        stringBuilder0.append(this.member);
        stringBuilder0.append(", board=");
        stringBuilder0.append(this.board);
        stringBuilder0.append(", article=");
        stringBuilder0.append(this.article);
        stringBuilder0.append(", firstBbsdepth=\'");
        stringBuilder0.append(this.firstBbsdepth);
        stringBuilder0.append("\', lastBbsdepth=\'");
        stringBuilder0.append(this.lastBbsdepth);
        stringBuilder0.append("\', totalSize=");
        stringBuilder0.append(this.totalSize);
        stringBuilder0.append(", totalNewSize=");
        return e.r(stringBuilder0, this.totalNewSize, '}');
    }

    public void trimFolderNames() {
        List list0 = this.article;
        if(list0 == null) {
            return;
        }
        for(Object object0: list0) {
            ((Article)object0).trimFolderName();
        }
    }
}

