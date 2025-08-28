package i9;

import A7.g;
import net.daum.android.cafe.model.Articles;

public final class b implements g {
    public final c b;
    public final int c;
    public final g d;
    public final g e;

    public b(c c0, int v, g g0, g g1) {
        super();
        this.b = c0;
        this.c = v;
        this.d = g0;
        this.e = g1;
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        if(((Articles)object0).getArticle() != null && ((Articles)object0).getBoard() != null && ((Articles)object0).getMember() != null) {
            c c0 = this.b;
            c0.e = this.c + 1;
            String s = ((Articles)object0).getFirstBbsdepth();
            String s1 = "";
            if(s == null) {
                s = "";
            }
            c0.f = s;
            String s2 = ((Articles)object0).getLastBbsdepth();
            if(s2 != null) {
                s1 = s2;
            }
            c0.g = s1;
            this.d.accept(((Articles)object0));
            return;
        }
        this.e.accept(new NullPointerException());
    }
}

