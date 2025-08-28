package P5;

import com.kakao.adfit.g.b;
import java.io.File;
import java.io.FilenameFilter;

public final class a implements FilenameFilter {
    public final int a;

    public a(int v) {
        this.a = v;
        super();
    }

    @Override
    public final boolean accept(File file0, String s) {
        switch(this.a) {
            case 0: {
                return s.startsWith("event");
            }
            case 1: {
                return s.startsWith("event") && !s.endsWith("_");
            }
            case 2: {
                return s.startsWith("aqs.");
            }
            case 3: {
                return s.startsWith(".ae");
            }
            default: {
                return b.b(file0, s);
            }
        }
    }
}

