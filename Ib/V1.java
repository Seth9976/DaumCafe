package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class v1 implements a {
    public final ConstraintLayout b;
    public final ImageView itemHistoryArticleImageThumbnail;
    public final TextView itemHistoryArticleSubInfo;
    public final TextView itemHistoryArticleTitle;
    public final ConstraintLayout itemHistoryArtilcleLayout;

    public v1(ImageView imageView0, TextView textView0, TextView textView1, ConstraintLayout constraintLayout0, ConstraintLayout constraintLayout1) {
        super();
        this.b = constraintLayout0;
        this.itemHistoryArticleImageThumbnail = imageView0;
        this.itemHistoryArticleSubInfo = textView0;
        this.itemHistoryArticleTitle = textView1;
        this.itemHistoryArtilcleLayout = constraintLayout1;
    }

    public static v1 bind(View view0) {
        int v = T0.item_history_article_image_thumbnail;
        View view1 = b.findChildViewById(view0, v);
        if(((ImageView)view1) != null) {
            v = T0.item_history_article_sub_info;
            View view2 = b.findChildViewById(view0, v);
            if(((TextView)view2) != null) {
                v = T0.item_history_article_title;
                View view3 = b.findChildViewById(view0, v);
                if(((TextView)view3) != null) {
                    return new v1(((ImageView)view1), ((TextView)view2), ((TextView)view3), ((ConstraintLayout)view0), ((ConstraintLayout)view0));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public ConstraintLayout getRoot() {
        return this.b;
    }

    public static v1 inflate(LayoutInflater layoutInflater0) {
        return v1.inflate(layoutInflater0, null, false);
    }

    public static v1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.item_history_article, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return v1.bind(view0);
    }
}

