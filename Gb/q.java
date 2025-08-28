package gb;

import Ib.x1;
import Qb.m;
import Qb.z;
import android.text.Html;
import android.text.Spanned;
import androidx.recyclerview.widget.z1;
import net.daum.android.cafe.model.HotplyBoard;

public final class q extends z1 {
    public final x1 b;
    public final r c;

    public q(r r0, x1 x10) {
        this.c = r0;
        super(x10.getRoot());
        this.b = x10;
    }

    public void render(HotplyBoard hotplyBoard0) {
        Spanned spanned0 = Html.fromHtml(hotplyBoard0.getGrpname());
        this.b.tvGrpname.setText(spanned0);
        Spanned spanned1 = Html.fromHtml(hotplyBoard0.getFldname());
        this.b.tvFldname.setText(spanned1);
        this.b.tvCount.setText(String.valueOf(hotplyBoard0.getCount()));
        z z0 = z.Companion.getProfileCircleIcon();
        m.loadBitmap(this.b.ivIcon, hotplyBoard0.getIconImage(), z0);
        p p0 = new p(this, hotplyBoard0, 0);
        this.b.btnUnsubscribe.setOnClickListener(p0);
        p p1 = new p(this, hotplyBoard0, 1);
        this.b.getRoot().setOnClickListener(p1);
    }
}

