package P7;

import java.lang.reflect.Method;
import java.util.List;
import java.util.regex.MatchResult;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.random.c;
import kotlin.random.g;
import kotlin.text.s;

public class b {
    public b() {
        super();
    }

    public void addSuppressed(Throwable throwable0, Throwable throwable1) {
        A.checkNotNullParameter(throwable0, "cause");
        A.checkNotNullParameter(throwable1, "exception");
        Method method0 = a.addSuppressed;
        if(method0 != null) {
            method0.invoke(throwable0, throwable1);
        }
    }

    public g defaultPlatformRandom() {
        return new c();
    }

    public s getMatchResultNamedGroup(MatchResult matchResult0, String s) {
        A.checkNotNullParameter(matchResult0, "matchResult");
        A.checkNotNullParameter(s, "name");
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }

    public List getSuppressed(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "exception");
        Method method0 = a.getSuppressed;
        if(method0 != null) {
            Object object0 = method0.invoke(throwable0, null);
            if(object0 != null) {
                List list0 = G.asList(((Throwable[])object0));
                return list0 == null ? h0.emptyList() : list0;
            }
        }
        return h0.emptyList();
    }

    public kotlin.time.c getSystemClock() {
        throw new UnsupportedOperationException("getSystemClock should not be called on the base PlatformImplementations.");
    }
}

