package com.google.common.base;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class StandardSystemProperty extends Enum {
    private static final StandardSystemProperty[] $VALUES;
    public static final enum StandardSystemProperty FILE_SEPARATOR;
    public static final enum StandardSystemProperty JAVA_CLASS_PATH;
    public static final enum StandardSystemProperty JAVA_CLASS_VERSION;
    public static final enum StandardSystemProperty JAVA_COMPILER;
    @Deprecated
    public static final enum StandardSystemProperty JAVA_EXT_DIRS;
    public static final enum StandardSystemProperty JAVA_HOME;
    public static final enum StandardSystemProperty JAVA_IO_TMPDIR;
    public static final enum StandardSystemProperty JAVA_LIBRARY_PATH;
    public static final enum StandardSystemProperty JAVA_SPECIFICATION_NAME;
    public static final enum StandardSystemProperty JAVA_SPECIFICATION_VENDOR;
    public static final enum StandardSystemProperty JAVA_SPECIFICATION_VERSION;
    public static final enum StandardSystemProperty JAVA_VENDOR;
    public static final enum StandardSystemProperty JAVA_VENDOR_URL;
    public static final enum StandardSystemProperty JAVA_VERSION;
    public static final enum StandardSystemProperty JAVA_VM_NAME;
    public static final enum StandardSystemProperty JAVA_VM_SPECIFICATION_NAME;
    public static final enum StandardSystemProperty JAVA_VM_SPECIFICATION_VENDOR;
    public static final enum StandardSystemProperty JAVA_VM_SPECIFICATION_VERSION;
    public static final enum StandardSystemProperty JAVA_VM_VENDOR;
    public static final enum StandardSystemProperty JAVA_VM_VERSION;
    public static final enum StandardSystemProperty LINE_SEPARATOR;
    public static final enum StandardSystemProperty OS_ARCH;
    public static final enum StandardSystemProperty OS_NAME;
    public static final enum StandardSystemProperty OS_VERSION;
    public static final enum StandardSystemProperty PATH_SEPARATOR;
    public static final enum StandardSystemProperty USER_DIR;
    public static final enum StandardSystemProperty USER_HOME;
    public static final enum StandardSystemProperty USER_NAME;
    private final String key;

    private static StandardSystemProperty[] $values() [...] // Inlined contents

    static {
        StandardSystemProperty.JAVA_VERSION = new StandardSystemProperty("JAVA_VERSION", 0, "java.version");
        StandardSystemProperty.JAVA_VENDOR = new StandardSystemProperty("JAVA_VENDOR", 1, "java.vendor");
        StandardSystemProperty.JAVA_VENDOR_URL = new StandardSystemProperty("JAVA_VENDOR_URL", 2, "java.vendor.url");
        StandardSystemProperty.JAVA_HOME = new StandardSystemProperty("JAVA_HOME", 3, "java.home");
        StandardSystemProperty.JAVA_VM_SPECIFICATION_VERSION = new StandardSystemProperty("JAVA_VM_SPECIFICATION_VERSION", 4, "java.vm.specification.version");
        StandardSystemProperty.JAVA_VM_SPECIFICATION_VENDOR = new StandardSystemProperty("JAVA_VM_SPECIFICATION_VENDOR", 5, "java.vm.specification.vendor");
        StandardSystemProperty.JAVA_VM_SPECIFICATION_NAME = new StandardSystemProperty("JAVA_VM_SPECIFICATION_NAME", 6, "java.vm.specification.name");
        StandardSystemProperty.JAVA_VM_VERSION = new StandardSystemProperty("JAVA_VM_VERSION", 7, "java.vm.version");
        StandardSystemProperty.JAVA_VM_VENDOR = new StandardSystemProperty("JAVA_VM_VENDOR", 8, "java.vm.vendor");
        StandardSystemProperty.JAVA_VM_NAME = new StandardSystemProperty("JAVA_VM_NAME", 9, "java.vm.name");
        StandardSystemProperty.JAVA_SPECIFICATION_VERSION = new StandardSystemProperty("JAVA_SPECIFICATION_VERSION", 10, "java.specification.version");
        StandardSystemProperty.JAVA_SPECIFICATION_VENDOR = new StandardSystemProperty("JAVA_SPECIFICATION_VENDOR", 11, "java.specification.vendor");
        StandardSystemProperty.JAVA_SPECIFICATION_NAME = new StandardSystemProperty("JAVA_SPECIFICATION_NAME", 12, "java.specification.name");
        StandardSystemProperty.JAVA_CLASS_VERSION = new StandardSystemProperty("JAVA_CLASS_VERSION", 13, "java.class.version");
        StandardSystemProperty.JAVA_CLASS_PATH = new StandardSystemProperty("JAVA_CLASS_PATH", 14, "java.class.path");
        StandardSystemProperty.JAVA_LIBRARY_PATH = new StandardSystemProperty("JAVA_LIBRARY_PATH", 15, "java.library.path");
        StandardSystemProperty.JAVA_IO_TMPDIR = new StandardSystemProperty("JAVA_IO_TMPDIR", 16, "java.io.tmpdir");
        StandardSystemProperty.JAVA_COMPILER = new StandardSystemProperty("JAVA_COMPILER", 17, "java.compiler");
        StandardSystemProperty.JAVA_EXT_DIRS = new StandardSystemProperty("JAVA_EXT_DIRS", 18, "java.ext.dirs");
        StandardSystemProperty.OS_NAME = new StandardSystemProperty("OS_NAME", 19, "os.name");
        StandardSystemProperty.OS_ARCH = new StandardSystemProperty("OS_ARCH", 20, "os.arch");
        StandardSystemProperty.OS_VERSION = new StandardSystemProperty("OS_VERSION", 21, "os.version");
        StandardSystemProperty.FILE_SEPARATOR = new StandardSystemProperty("FILE_SEPARATOR", 22, "file.separator");
        StandardSystemProperty.PATH_SEPARATOR = new StandardSystemProperty("PATH_SEPARATOR", 23, "path.separator");
        StandardSystemProperty.LINE_SEPARATOR = new StandardSystemProperty("LINE_SEPARATOR", 24, "line.separator");
        StandardSystemProperty.USER_NAME = new StandardSystemProperty("USER_NAME", 25, "user.name");
        StandardSystemProperty.USER_HOME = new StandardSystemProperty("USER_HOME", 26, "user.home");
        StandardSystemProperty.USER_DIR = new StandardSystemProperty("USER_DIR", 27, "user.dir");
        StandardSystemProperty.$VALUES = new StandardSystemProperty[]{StandardSystemProperty.JAVA_VERSION, StandardSystemProperty.JAVA_VENDOR, StandardSystemProperty.JAVA_VENDOR_URL, StandardSystemProperty.JAVA_HOME, StandardSystemProperty.JAVA_VM_SPECIFICATION_VERSION, StandardSystemProperty.JAVA_VM_SPECIFICATION_VENDOR, StandardSystemProperty.JAVA_VM_SPECIFICATION_NAME, StandardSystemProperty.JAVA_VM_VERSION, StandardSystemProperty.JAVA_VM_VENDOR, StandardSystemProperty.JAVA_VM_NAME, StandardSystemProperty.JAVA_SPECIFICATION_VERSION, StandardSystemProperty.JAVA_SPECIFICATION_VENDOR, StandardSystemProperty.JAVA_SPECIFICATION_NAME, StandardSystemProperty.JAVA_CLASS_VERSION, StandardSystemProperty.JAVA_CLASS_PATH, StandardSystemProperty.JAVA_LIBRARY_PATH, StandardSystemProperty.JAVA_IO_TMPDIR, StandardSystemProperty.JAVA_COMPILER, StandardSystemProperty.JAVA_EXT_DIRS, StandardSystemProperty.OS_NAME, StandardSystemProperty.OS_ARCH, StandardSystemProperty.OS_VERSION, StandardSystemProperty.FILE_SEPARATOR, StandardSystemProperty.PATH_SEPARATOR, StandardSystemProperty.LINE_SEPARATOR, StandardSystemProperty.USER_NAME, StandardSystemProperty.USER_HOME, StandardSystemProperty.USER_DIR};
    }

    private StandardSystemProperty(String s, int v, String s1) {
        super(s, v);
        this.key = s1;
    }

    public String key() {
        return this.key;
    }

    @Override
    public String toString() {
        return this.key() + "=" + this.value();
    }

    public String value() {
        return System.getProperty(this.key);
    }

    public static StandardSystemProperty valueOf(String s) {
        return (StandardSystemProperty)Enum.valueOf(StandardSystemProperty.class, s);
    }

    public static StandardSystemProperty[] values() {
        return (StandardSystemProperty[])StandardSystemProperty.$VALUES.clone();
    }
}

