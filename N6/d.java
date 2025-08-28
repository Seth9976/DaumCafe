package n6;

import kotlin.j;

public abstract class d {
    public static String detectVersion() {
        try {
            return j.CURRENT.toString();
        }
        catch(NoClassDefFoundError unused_ex) {
            return null;
        }
    }
}

