package O6;

import B6.f;
import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.emoticon.ui.widget.EmoticonPullToRefreshLayout;

public final class e implements a {
    public final EmoticonPullToRefreshLayout b;
    public final RecyclerView rvDownload;
    public final EmoticonPullToRefreshLayout swipeLayout;

    public e(EmoticonPullToRefreshLayout emoticonPullToRefreshLayout0, RecyclerView recyclerView0, EmoticonPullToRefreshLayout emoticonPullToRefreshLayout1) {
        super();
        this.b = emoticonPullToRefreshLayout0;
        this.rvDownload = recyclerView0;
        this.swipeLayout = emoticonPullToRefreshLayout1;
    }

    public static e bind(View view0) {
        int v = B6.e.rv_download;
        RecyclerView recyclerView0 = (RecyclerView)view0.findViewById(v);
        if(recyclerView0 == null) {
            throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
        }
        return new e(((EmoticonPullToRefreshLayout)view0), recyclerView0, ((EmoticonPullToRefreshLayout)view0));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public EmoticonPullToRefreshLayout getRoot() {
        return this.b;
    }

    public static e inflate(LayoutInflater layoutInflater0) {
        return e.inflate(layoutInflater0, null, false);
    }

    public static e inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(f.layout_emoticon_download, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return e.bind(view0);
    }
}

