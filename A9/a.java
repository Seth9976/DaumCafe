package a9;

import java.util.List;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.util.f;

public final class a extends d9.a {
    public a() {
        super();
    }

    public void removeItem(Article article0) {
        List list0 = this.getAllItems();
        int v = list0.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            if(v1 >= v) {
                v1 = -1;
                break;
            }
            if(f.equals(((Article)list0.get(v1)), article0)) {
                break;
            }
        }
        if(v1 == -1) {
            return;
        }
        list0.remove(v1);
        this.notifyDataSetChanged();
    }

    public void updateItem(Article article0, Article article1) {
        List list0 = this.getAllItems();
        int v = list0.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            if(v1 >= v) {
                v1 = -1;
                break;
            }
            if(f.equals(((Article)list0.get(v1)), article0)) {
                break;
            }
        }
        this.replace(article1, v1);
        this.notifyDataSetChanged();
    }
}

