package P8;

import U8.m;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import net.daum.android.cafe.model.Comment;

public final class f implements DialogInterface.OnClickListener {
    public final int b;
    public final m c;
    public final Comment d;

    public f(m m0, Comment comment0, int v) {
        this.b = v;
        this.c = m0;
        this.d = comment0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            this.c.onClickSpam(this.d);
            dialogInterface0.dismiss();
            return;
        }
        this.c.onClickDelete(this.d);
        dialogInterface0.dismiss();
    }
}

