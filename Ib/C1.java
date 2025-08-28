package Ib;

import K1.a;
import K1.b;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public final class c1 implements a {
    public final LinearLayout b;
    public final RecyclerView fragmentSearchSuggestKeywordRecyclerView;

    public c1(LinearLayout linearLayout0, RecyclerView recyclerView0) {
        super();
        this.b = linearLayout0;
        this.fragmentSearchSuggestKeywordRecyclerView = recyclerView0;
    }

    public static c1 bind(View view0) {
        int v = T0.fragment_search_suggest_keyword_recycler_view;
        RecyclerView recyclerView0 = (RecyclerView)b.findChildViewById(view0, v);
        if(recyclerView0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new c1(((LinearLayout)view0), recyclerView0);
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public LinearLayout getRoot() {
        return this.b;
    }

    public static c1 inflate(LayoutInflater layoutInflater0) {
        return c1.inflate(layoutInflater0, null, false);
    }

    public static c1 inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(V0.fragment_search_suggest_keyword, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return c1.bind(view0);
    }
}

