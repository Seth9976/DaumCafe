package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class a1 implements a {
    public final LinearLayout b;
    public final LinearLayout fragmentSearchRecentKeywordEmptyView;
    public final TextView fragmentSearchRecentKeywordErrorText;
    public final RecyclerView fragmentSearchRecentKeywordRecyclerView;

    public a1(LinearLayout linearLayout0, LinearLayout linearLayout1, TextView textView0, RecyclerView recyclerView0) {
        super();
        this.b = linearLayout0;
        this.fragmentSearchRecentKeywordEmptyView = linearLayout1;
        this.fragmentSearchRecentKeywordErrorText = textView0;
        this.fragmentSearchRecentKeywordRecyclerView = recyclerView0;
    }

    public static a1 bind(View view0) {
        int v = T0.fragment_search_recent_keyword_empty_view;
        LinearLayout linearLayout0 = (LinearLayout)b.findChildViewById(view0, v);
        if(linearLayout0 != null) {
            v = T0.fragment_search_recent_keyword_error_text;
            TextView textView0 = (TextView)b.findChildViewById(view0, v);
            if(textView0 != null) {
                v = T0.fragment_search_recent_keyword_recycler_view;
                RecyclerView recyclerView0 = (RecyclerView)b.findChildViewById(view0, v);
                if(recyclerView0 != null) {
                    return new a1(((LinearLayout)view0), linearLayout0, textView0, recyclerView0);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static a1 inflate(LayoutInflater layoutInflater0) {
        return a1.inflate(layoutInflater0, null, false);
    }

    public static a1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_search_recent_keyword, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return a1.bind(view0);
    }
}

