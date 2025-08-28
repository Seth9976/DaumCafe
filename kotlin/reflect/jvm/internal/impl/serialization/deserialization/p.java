package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import m8.b;

public interface p {
    boolean getAllowUnstableDependencies();

    b getBinaryVersion();

    boolean getPreserveDeclarationsOrdering();

    boolean getReportErrorsOnPreReleaseDependencies();

    boolean getSkipMetadataVersionCheck();

    boolean getSkipPrereleaseCheck();

    boolean getTypeAliasesAllowed();
}

