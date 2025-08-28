package U6;

import android.os.Handler;
import android.os.Message;

public final class k extends Handler {
    public l a;

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        boolean z = true;
        l l0 = this.a;
        switch(message0.what) {
            case 2: {
                if(message0.arg1 != 1) {
                    z = false;
                }
                if(l0 != null) {
                    if(z) {
                        ((p)l0).onKeyboardShown();
                        return;
                    }
                    ((p)l0).onKeyboardHidden();
                    return;
                }
                break;
            }
            case 3: {
                if(l0 != null) {
                    ((p)l0).onKeyboardHeightChanged(message0.arg1, message0.arg2);
                    return;
                }
                break;
            }
            case 4: {
                ((p)l0).clear();
                return;
            }
            default: {
                super.handleMessage(message0);
            }
        }
    }
}

