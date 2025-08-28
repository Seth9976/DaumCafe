package g9;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailFragment;
import net.daum.android.cafe.activity.cafe.g0;
import y7.c;

public final class b implements DialogInterface.OnClickListener {
    public final int b;
    public final ApplyDetailFragment c;

    public b(ApplyDetailFragment applyDetailFragment0, int v) {
        this.b = v;
        this.c = applyDetailFragment0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            this.c.q.cafeGoAction(new g0(this.c.r.getFldId(), this.c.r.getTitle(), this.c.v, this.c.w, this.c.r.getArticleId()));
            dialogInterface0.dismiss();
            return;
        }
        ApplyDetailFragment applyDetailFragment0 = this.c;
        if(applyDetailFragment0.C == null || applyDetailFragment0.C.isDisposed()) {
            applyDetailFragment0.C = applyDetailFragment0.B.deleteApply(applyDetailFragment0.q.getGrpCode(), applyDetailFragment0.r.getFldId(), applyDetailFragment0.r.getArticleId()).observeOn(c.mainThread()).subscribe(new g9.c(applyDetailFragment0, 0), new g9.c(applyDetailFragment0, 2));
        }
        dialogInterface0.dismiss();
    }
}

