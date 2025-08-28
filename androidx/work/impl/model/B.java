package androidx.work.impl.model;

import java.util.List;

public interface b {
    List getDependentWorkIds(String arg1);

    List getPrerequisites(String arg1);

    boolean hasCompletedAllPrerequisites(String arg1);

    boolean hasDependents(String arg1);

    void insertDependency(a arg1);
}

