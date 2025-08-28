package K0;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

public abstract class d {
    public static boolean a(InputConnection inputConnection0, InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
        return inputConnection0.commitContent(inputContentInfo0, v, bundle0);
    }
}

