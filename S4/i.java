package s4;

import android.app.AlertDialog.Builder;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.A0;
import androidx.fragment.app.v;
import u4.s;

public class i extends v {
    public Dialog b;
    public DialogInterface.OnCancelListener c;
    public AlertDialog d;

    public i() {
        super();
    }

    public static i newInstance(Dialog dialog0) {
        return i.newInstance(dialog0, null);
    }

    public static i newInstance(Dialog dialog0, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        i i0 = new i();
        Dialog dialog1 = (Dialog)s.checkNotNull(dialog0, "Cannot display null dialog");
        dialog1.setOnCancelListener(null);
        dialog1.setOnDismissListener(null);
        i0.b = dialog1;
        if(dialogInterface$OnCancelListener0 != null) {
            i0.c = dialogInterface$OnCancelListener0;
        }
        return i0;
    }

    @Override  // androidx.fragment.app.v
    public void onCancel(DialogInterface dialogInterface0) {
        DialogInterface.OnCancelListener dialogInterface$OnCancelListener0 = this.c;
        if(dialogInterface$OnCancelListener0 != null) {
            dialogInterface$OnCancelListener0.onCancel(dialogInterface0);
        }
    }

    @Override  // androidx.fragment.app.v
    public Dialog onCreateDialog(Bundle bundle0) {
        Dialog dialog0 = this.b;
        if(dialog0 == null) {
            this.setShowsDialog(false);
            if(this.d == null) {
                this.d = new AlertDialog.Builder(((Context)s.checkNotNull(this.getContext()))).create();
            }
            return this.d;
        }
        return dialog0;
    }

    @Override  // androidx.fragment.app.v
    public void show(A0 a00, String s) {
        super.show(a00, s);
    }
}

