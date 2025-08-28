package kotlin.io.path;

import U7.p;

public interface e {
    void onPostVisitDirectory(p arg1);

    void onPreVisitDirectory(p arg1);

    void onVisitFile(p arg1);

    void onVisitFileFailed(p arg1);
}

