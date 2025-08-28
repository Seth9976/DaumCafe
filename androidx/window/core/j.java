package androidx.window.core;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.T;

public final class j {
    public j(s s0) {
        super();
    }

    public final k getCURRENT() {
        return k.access$getCURRENT$cp();
    }

    public final k getUNKNOWN() {
        return k.access$getUNKNOWN$cp();
    }

    public final k getVERSION_0_1() {
        return k.access$getVERSION_0_1$cp();
    }

    public final k getVERSION_1_0() {
        return k.access$getVERSION_1_0$cp();
    }

    public final k parse(String s) {
        if(s != null && !T.isBlank(s)) {
            Matcher matcher0 = Pattern.compile("(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?").matcher(s);
            if(!matcher0.matches()) {
                return null;
            }
            String s1 = matcher0.group(1);
            Integer integer0 = s1 == null ? null : Integer.parseInt(s1);
            if(integer0 == null) {
                return null;
            }
            int v = (int)integer0;
            String s2 = matcher0.group(2);
            Integer integer1 = s2 == null ? null : Integer.parseInt(s2);
            if(integer1 == null) {
                return null;
            }
            int v1 = (int)integer1;
            String s3 = matcher0.group(3);
            Integer integer2 = s3 == null ? null : Integer.parseInt(s3);
            if(integer2 == null) {
                return null;
            }
            String s4 = matcher0.group(4) == null ? "" : matcher0.group(4);
            A.checkNotNullExpressionValue(s4, "description");
            return new k(v, v1, ((int)integer2), s4, null);
        }
        return null;
    }
}

