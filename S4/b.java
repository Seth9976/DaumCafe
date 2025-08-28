package s4;

import android.app.AlertDialog.Builder;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.os.Bundle;
import u4.s;

public final class b extends DialogFragment {
    public Dialog b;
    public DialogInterface.OnCancelListener c;
    public AlertDialog d;

    public b() {
        super();
    }

    public static b newInstance(Dialog dialog0) {
        return b.newInstance(dialog0, null);
    }

    public static b newInstance(Dialog dialog0, DialogInterface.OnCancelListener dialogInterface$OnCancelListener0) {
        b b0 = new b();
        Dialog dialog1 = (Dialog)s.checkNotNull(dialog0, "Cannot display null dialog");
        dialog1.setOnCancelListener(null);
        dialog1.setOnDismissListener(null);
        b0.b = dialog1;
        if(dialogInterface$OnCancelListener0 != null) {
            b0.c = dialogInterface$OnCancelListener0;
        }
        return b0;
    }

    @Override  // android.app.DialogFragment
    public void onCancel(DialogInterface dialogInterface0) {
        DialogInterface.OnCancelListener dialogInterface$OnCancelListener0 = this.c;
        if(dialogInterface$OnCancelListener0 != null) {
            dialogInterface$OnCancelListener0.onCancel(dialogInterface0);
        }
    }

    @Override  // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle0) {
        Dialog dialog0 = this.b;
        if(dialog0 == null) {
            this.setShowsDialog(false);
            if(this.d == null) {
                this.d = new AlertDialog.Builder(((Context)s.checkNotNull(this.getActivity()))).create();
            }
            return this.d;
        }
        return dialog0;
    }

    @Override  // android.app.DialogFragment
    public void show(FragmentManager fragmentManager0, String s) {
        super.show(fragmentManager0, s);
    }
}

