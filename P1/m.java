package P1;

import android.os.Handler;
import android.webkit.WebMessagePort;
import java.lang.reflect.InvocationHandler;

public abstract class m {
    public m() {
        super();
    }

    public abstract void close();

    public abstract WebMessagePort getFrameworkPort();

    public abstract InvocationHandler getInvocationHandler();

    public abstract void postMessage(k arg1);

    public abstract void setWebMessageCallback(l arg1);

    public abstract void setWebMessageCallback(Handler arg1, l arg2);
}

