package q;

import android.widget.ListView;
import r.e1;

public final class i {
    public final p menu;
    public final int position;
    public final e1 window;

    public i(e1 e10, p p0, int v) {
        super();
        this.window = e10;
        this.menu = p0;
        this.position = v;
    }

    public ListView getListView() {
        return this.window.getListView();
    }
}

