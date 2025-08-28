package androidx.profileinstaller;

public final class n {
    public static final int RESULT_CODE_COMPILED_WITH_PROFILE = 1;
    public static final int RESULT_CODE_COMPILED_WITH_PROFILE_NON_MATCHING = 3;
    public static final int RESULT_CODE_ERROR_CACHE_FILE_EXISTS_BUT_CANNOT_BE_READ = 0x20000;
    public static final int RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE = 0x30000;
    public static final int RESULT_CODE_ERROR_NO_PROFILE_EMBEDDED = 0x50000;
    public static final int RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST = 0x10000;
    public static final int RESULT_CODE_ERROR_UNSUPPORTED_API_VERSION = 0x40000;
    @Deprecated
    public static final int RESULT_CODE_NO_PROFILE = 0;
    public static final int RESULT_CODE_NO_PROFILE_INSTALLED = 0;
    public static final int RESULT_CODE_PROFILE_ENQUEUED_FOR_COMPILATION = 2;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public n(boolean z, boolean z1, boolean z2, int v) {
        super();
        this.a = v;
        this.c = z1;
        this.b = z;
        this.d = z2;
    }

    public boolean appApkHasEmbeddedProfile() {
        return this.d;
    }

    public int getProfileInstallResultCode() {
        return this.a;
    }

    public boolean hasProfileEnqueuedForCompilation() {
        return this.c;
    }

    public boolean isCompiledWithProfile() {
        return this.b;
    }
}

