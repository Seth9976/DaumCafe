package l;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.v;

public class c0 extends v {
    public c0() {
        super();
    }

    public c0(int v) {
        super(v);
    }

    @Override  // androidx.fragment.app.v
    public Dialog onCreateDialog(Bundle bundle0) {
        return new b0(this.getContext(), this.getTheme());
    }

    @Override  // androidx.fragment.app.v
    public void setupDialog(Dialog dialog0, int v) {
        if(dialog0 instanceof b0) {
            switch(v) {
                case 1: 
                case 2: {
                    break;
                }
                case 3: {
                    dialog0.getWindow().addFlags(24);
                    break;
                }
                default: {
                    return;
                }
            }
            ((b0)dialog0).supportRequestWindowFeature(1);
            return;
        }
        super.setupDialog(dialog0, v);
    }
}

