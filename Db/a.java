package db;

import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

public final class a implements View.OnClickListener {
    public final ViewGroup b;

    public a(ViewGroup viewGroup0) {
        super();
        this.b = viewGroup0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = (int)(((Integer)view0.getTag()));
        ((ListView)this.b).performItemClick(view0, v, 0L);
    }
}

