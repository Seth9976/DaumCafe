package androidx.navigation;

import U7.l;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "key", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class NavDestination.hasRequiredArguments.missingRequiredArguments.1 extends Lambda implements l {
    final Bundle $matchingArgs;

    public NavDestination.hasRequiredArguments.missingRequiredArguments.1(Bundle bundle0) {
        this.$matchingArgs = bundle0;
        super(1);
    }

    public final Boolean invoke(String s) {
        A.checkNotNullParameter(s, "key");
        return Boolean.valueOf(!this.$matchingArgs.containsKey(s));
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((String)object0));
    }
}

