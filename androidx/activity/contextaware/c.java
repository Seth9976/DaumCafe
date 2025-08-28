package androidx.activity.contextaware;

import U7.l;
import android.content.Context;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.r;

public final class c implements d {
    public final r a;
    public final l b;

    public c(r r0, l l0) {
        this.a = r0;
        this.b = l0;
        super();
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        Object object0;
        A.checkNotNullParameter(context0, "context");
        try {
            object0 = Result.constructor-impl(this.b.invoke(context0));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(kotlin.r.createFailure(throwable0));
        }
        this.a.resumeWith(object0);
    }
}

