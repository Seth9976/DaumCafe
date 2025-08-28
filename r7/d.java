package R7;

import Q7.b;
import Z7.q;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import kotlin.jvm.internal.A;
import kotlin.random.g;
import kotlin.text.s;
import kotlin.time.c;

public final class d extends b {
    public d() {
        super();
    }

    @Override  // P7.b
    public g defaultPlatformRandom() {
        return a.sdkVersion != null && ((int)a.sdkVersion) < 34 ? super.defaultPlatformRandom() : new Y7.a();
    }

    @Override  // P7.b
    public s getMatchResultNamedGroup(MatchResult matchResult0, String s) {
        A.checkNotNullParameter(matchResult0, "matchResult");
        A.checkNotNullParameter(s, "name");
        Matcher matcher0 = matchResult0 instanceof Matcher ? ((Matcher)matchResult0) : null;
        if(matcher0 == null) {
            throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
        }
        q q0 = new q(matcher0.start(s), matcher0.end(s) - 1);
        if(((int)q0.getStart()) >= 0) {
            String s1 = matcher0.group(s);
            A.checkNotNullExpressionValue(s1, "group(...)");
            return new s(s1, q0);
        }
        return null;
    }

    @Override  // P7.b
    public c getSystemClock() {
        return a.sdkVersion != null && ((int)a.sdkVersion) < 26 ? new R7.c() : new R7.b();  // 初始化器: Ljava/lang/Object;-><init>()V / 初始化器: Ljava/lang/Object;-><init>()V
    }
}

