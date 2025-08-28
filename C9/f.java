package C9;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import java.util.ArrayList;

public final class f implements DialogInterface.OnClickListener {
    public final int b;
    public final i c;
    public final ArrayList d;

    public f(i i0, ArrayList arrayList0, int v) {
        this.b = v;
        this.c = i0;
        this.d = arrayList0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        if(this.b != 0) {
            this.c.s.setText(((CharSequence)this.d.get(v)));
            this.c.s.setTag(v);
            dialogInterface0.dismiss();
            return;
        }
        this.c.t.setText(((CharSequence)this.d.get(v)));
        this.c.t.setTag(v);
        dialogInterface0.dismiss();
    }
}

