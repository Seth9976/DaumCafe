package coil.disk;

import kotlin.f;
import okio.V;
import okio.x;

public interface d {
    void clear();

    @f
    b edit(String arg1);

    @f
    c get(String arg1);

    V getDirectory();

    static void getDirectory$annotations() {
    }

    x getFileSystem();

    static void getFileSystem$annotations() {
    }

    long getMaxSize();

    static void getMaxSize$annotations() {
    }

    long getSize();

    static void getSize$annotations() {
    }

    b openEditor(String arg1);

    c openSnapshot(String arg1);

    boolean remove(String arg1);
}

