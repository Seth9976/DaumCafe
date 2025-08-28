package A5;

import android.content.Context;
import kotlin.jvm.internal.A;

public abstract class o {
    public static final i app(c c0, String s) {
        A.checkNotNullParameter(c0, "<this>");
        A.checkNotNullParameter(s, "name");
        i i0 = i.getInstance(s);
        A.checkNotNullExpressionValue(i0, "getInstance(name)");
        return i0;
    }

    public static final i getApp(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        i i0 = i.getInstance();
        A.checkNotNullExpressionValue(i0, "getInstance()");
        return i0;
    }

    public static final p getOptions(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        p p0 = o.getApp(c.INSTANCE).getOptions();
        A.checkNotNullExpressionValue(p0, "Firebase.app.options");
        return p0;
    }

    public static final i initialize(c c0, Context context0) {
        A.checkNotNullParameter(c0, "<this>");
        A.checkNotNullParameter(context0, "context");
        return i.initializeApp(context0);
    }

    public static final i initialize(c c0, Context context0, p p0) {
        A.checkNotNullParameter(c0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "options");
        i i0 = i.initializeApp(context0, p0);
        A.checkNotNullExpressionValue(i0, "initializeApp(context, options)");
        return i0;
    }

    public static final i initialize(c c0, Context context0, p p0, String s) {
        A.checkNotNullParameter(c0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "options");
        A.checkNotNullParameter(s, "name");
        i i0 = i.initializeApp(context0, p0, s);
        A.checkNotNullExpressionValue(i0, "initializeApp(context, options, name)");
        return i0;
    }
}

