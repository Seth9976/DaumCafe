package l;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

public final class p extends Handler {
    public final WeakReference a;

    public p(DialogInterface dialogInterface0) {
        super();
        this.a = new WeakReference(dialogInterface0);
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        switch(message0.what) {
            case -3: 
            case -2: 
            case -1: {
                ((DialogInterface.OnClickListener)message0.obj).onClick(((DialogInterface)this.a.get()), message0.what);
                return;
            }
            case 1: {
                ((DialogInterface)message0.obj).dismiss();
            }
        }
    }
}

