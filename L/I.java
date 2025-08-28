package l;

import android.os.Message;
import android.view.View.OnClickListener;
import android.view.View;

public final class i implements View.OnClickListener {
    public final r b;

    public i(r r0) {
        super();
        this.b = r0;
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        Message message1;
        r r0 = this.b;
        if(view0 == r0.o) {
            Message message0 = r0.q;
            if(message0 != null) {
                message1 = Message.obtain(message0);
                goto label_19;
            }
            goto label_6;
        }
        else {
        label_6:
            if(view0 == r0.s) {
                Message message2 = r0.u;
                if(message2 != null) {
                    message1 = Message.obtain(message2);
                    goto label_19;
                }
                goto label_11;
            }
            else {
            label_11:
                if(view0 == r0.w) {
                    Message message3 = r0.y;
                    message1 = message3 == null ? null : Message.obtain(message3);
                }
                else {
                    message1 = null;
                }
            }
        }
    label_19:
        if(message1 != null) {
            message1.sendToTarget();
        }
        r0.R.obtainMessage(1, r0.b).sendToTarget();
    }
}

