package net.daum.android.cafe.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class FavArticles extends RequestResult implements Serializable {
    private int articleCnt;
    private List articles;
    private String hour;
    private String title;

    public FavArticles() {
        super();
        this.articles = new ArrayList();
    }

    public FavArticles(String s, String s1, String s2, String s3) {
        super();
        ArrayList arrayList0 = new ArrayList();
        this.articles = arrayList0;
        arrayList0.add(this.createItem(s, s1, s2, s3));
    }

    private FavArticle createItem(String s, String s1, String s2, String s3) {
        FavArticle favArticle0 = new FavArticle();
        favArticle0.setGrpcode(s);
        favArticle0.setFldid(s1);
        favArticle0.setDataid(s2);
        favArticle0.setSearchQuery(s3);
        return favArticle0;
    }

    public List getArticles() {
        return this.articles;
    }

    public String getTitle() {
        return this.title;
    }

    public void setArticles(List list0) {
        this.articles = list0;
    }

    public void setTitle(String s) {
        this.title = s;
    }
}

