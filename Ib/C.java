package ib;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import java.util.ArrayList;
import net.daum.android.cafe.model.Cafe;

public final class c implements DialogInterface.OnClickListener {
    public final ArrayList b;
    public final e c;

    public c(e e0, ArrayList arrayList0) {
        super();
        this.c = e0;
        this.b = arrayList0;
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
        dialogInterface0.dismiss();
        e e0 = this.c;
        Cafe cafe0 = e0.e.getSelectedCafe();
        ArrayList arrayList0 = this.b;
        if(cafe0 == null || !cafe0.getGrpid().equals(((Cafe)arrayList0.get(v)).getGrpid())) {
            Cafe cafe1 = (Cafe)arrayList0.get(v);
            e0.e.setSelectedCafe(cafe1);
            e0.loadInterestArticleList();
        }
        e0.e.setSelectedCafeName();
    }
}

