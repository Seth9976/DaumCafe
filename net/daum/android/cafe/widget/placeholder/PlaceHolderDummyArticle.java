package net.daum.android.cafe.widget.placeholder;

import java.util.ArrayList;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Articles;

public class PlaceHolderDummyArticle extends Article {
    public PlaceHolderDummyArticle() {
        super();
    }

    public static boolean isPlaceHolder(Article article0) {
        return article0 instanceof PlaceHolderDummyArticle;
    }

    public static Articles makePlaceHolders(int v) {
        Articles articles0 = new Articles();
        ArrayList arrayList0 = new ArrayList();
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(new PlaceHolderDummyArticle());
        }
        articles0.setArticle(arrayList0);
        return articles0;
    }
}

