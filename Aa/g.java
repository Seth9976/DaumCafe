package aa;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.webbrowser.a;

public final class g implements DialogInterface.OnClickListener {
    public final int b;
    public final w c;

    public g(w w0, int v) {
        this.b = v;
        this.c = w0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                this.c.b.createCafeForm.cbPrivateDutyAccept.setChecked(true);
                dialogInterface0.dismiss();
                return;
            }
            case 1: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                this.c.b.createCafeForm.cbTermsAccept.setChecked(true);
                dialogInterface0.dismiss();
                return;
            }
            case 2: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                a.newIntentBuilder(this.c.getActivity()).startForResult(RequestCode.CREATE_ACTIVITY_CHECK_REALNAME.getCode());
                dialogInterface0.dismiss();
                return;
            }
            default: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                this.c.getActivity().finish();
            }
        }
    }
}

