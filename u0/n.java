package u0;

import android.content.LocusId;

public abstract class n {
    public static LocusId a(String s) {
        return new LocusId(s);
    }

    public static String b(LocusId locusId0) {
        return locusId0.getId();
    }
}

