package androidx.compose.foundation.text.input.internal;

import K0.e;
import K0.i;
import android.os.Bundle;
import android.os.Parcelable;
import kotlin.jvm.internal.A;

public final class j0 implements e {
    public final StatelessInputConnection b;

    public j0(StatelessInputConnection statelessInputConnection0) {
        super();
        this.b = statelessInputConnection0;
    }

    @Override  // K0.e
    public boolean onCommitContent(i i0, int v, Bundle bundle0) {
        StatelessInputConnection statelessInputConnection0 = this.b;
        if((v & 1) != 0) {
            try {
                i0.requestPermission();
            }
            catch(Exception exception0) {
                StatelessInputConnection.access$logDebug(statelessInputConnection0, "Can\'t insert content from IME; requestPermission() failed, " + exception0);
                return false;
            }
            Object object0 = i0.unwrap();
            A.checkNotNull(object0, "null cannot be cast to non-null type android.os.Parcelable");
            bundle0 = bundle0 == null ? new Bundle() : new Bundle(bundle0);
            bundle0.putParcelable("EXTRA_INPUT_CONTENT_INFO", ((Parcelable)object0));
            return ((f)statelessInputConnection0.a).onCommitContent(l0.toTransferableContent(i0, bundle0));
        }
        return ((f)statelessInputConnection0.a).onCommitContent(l0.toTransferableContent(i0, bundle0));
    }
}

