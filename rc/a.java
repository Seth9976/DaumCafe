package Rc;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import com.kakao.kphotopicker.util.PermissionUtil;

public final class a implements DialogInterface.OnClickListener {
    public final int b;
    public final U7.a c;

    public a(U7.a a0, int v) {
        this.b = v;
        this.c = a0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        switch(this.b) {
            case 0: {
                this.c.invoke();
                dialogInterface0.dismiss();
                return;
            }
            case 1: {
                this.c.invoke();
                dialogInterface0.dismiss();
                return;
            }
            case 2: {
                PermissionUtil.showPermissionDialog$lambda$6(this.c, dialogInterface0, v);
                return;
            }
            case 3: {
                this.c.invoke();
                dialogInterface0.dismiss();
                return;
            }
            default: {
                this.c.invoke();
                dialogInterface0.dismiss();
            }
        }
    }
}

