package O6;

import B6.e;
import K1.a;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;

public final class f implements a {
    public final RelativeLayout b;
    public final Button btnDelete;
    public final LinearLayout emoticonEditEmpty;
    public final RecyclerView emoticonSetList;

    public f(RelativeLayout relativeLayout0, Button button0, LinearLayout linearLayout0, RecyclerView recyclerView0) {
        super();
        this.b = relativeLayout0;
        this.btnDelete = button0;
        this.emoticonEditEmpty = linearLayout0;
        this.emoticonSetList = recyclerView0;
    }

    public static f bind(View view0) {
        int v = e.btn_delete;
        Button button0 = (Button)view0.findViewById(v);
        if(button0 != null) {
            v = e.emoticon_edit_empty;
            LinearLayout linearLayout0 = (LinearLayout)view0.findViewById(v);
            if(linearLayout0 != null) {
                v = e.emoticon_set_list;
                RecyclerView recyclerView0 = (RecyclerView)view0.findViewById(v);
                if(recyclerView0 != null) {
                    return new f(((RelativeLayout)view0), button0, linearLayout0, recyclerView0);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: " + view0.getResources().getResourceName(v));
    }

    @Override  // K1.a
    public View getRoot() {
        return this.getRoot();
    }

    public RelativeLayout getRoot() {
        return this.b;
    }

    public static f inflate(LayoutInflater layoutInflater0) {
        return f.inflate(layoutInflater0, null, false);
    }

    public static f inflate(LayoutInflater layoutInflater0, ViewGroup viewGroup0, boolean z) {
        View view0 = layoutInflater0.inflate(B6.f.layout_emoticon_edit, viewGroup0, false);
        if(z) {
            viewGroup0.addView(view0);
        }
        return f.bind(view0);
    }
}

