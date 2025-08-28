package i;

import android.os.Bundle;
import android.os.IInterface;

public interface c extends IInterface {
    public static final String DESCRIPTOR;

    static {
        c.DESCRIPTOR = "android.support.v4.os.IResultReceiver";
    }

    void send(int arg1, Bundle arg2);
}

