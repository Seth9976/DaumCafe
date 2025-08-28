package net.daum.mf.login.util;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.text.N;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class DaumLoginUri.Companion.matches.hosts.2 extends Lambda implements l {
    public static final DaumLoginUri.Companion.matches.hosts.2 INSTANCE;

    static {
        DaumLoginUri.Companion.matches.hosts.2.INSTANCE = new DaumLoginUri.Companion.matches.hosts.2();
    }

    public DaumLoginUri.Companion.matches.hosts.2() {
        super(1);
    }

    public final CharSequence invoke(String s) {
        A.checkNotNullParameter(s, "it");
        return N.replace$default(s, ".", "\\.", false, 4, null);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((String)object0));
    }
}

