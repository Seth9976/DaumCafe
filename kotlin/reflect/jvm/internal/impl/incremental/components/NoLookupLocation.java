package kotlin.reflect.jvm.internal.impl.incremental.components;

import g8.a;
import g8.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class NoLookupLocation extends Enum implements b {
    private static final NoLookupLocation[] $VALUES;
    public static final enum NoLookupLocation FOR_ALREADY_TRACKED;
    public static final enum NoLookupLocation FOR_DEFAULT_IMPORTS;
    public static final enum NoLookupLocation FOR_NON_TRACKED_SCOPE;
    public static final enum NoLookupLocation FOR_SCRIPT;
    public static final enum NoLookupLocation FROM_BACKEND;
    public static final enum NoLookupLocation FROM_BUILTINS;
    public static final enum NoLookupLocation FROM_DESERIALIZATION;
    public static final enum NoLookupLocation FROM_IDE;
    public static final enum NoLookupLocation FROM_JAVA_LOADER;
    public static final enum NoLookupLocation FROM_REFLECTION;
    public static final enum NoLookupLocation FROM_SYNTHETIC_SCOPE;
    public static final enum NoLookupLocation FROM_TEST;
    public static final enum NoLookupLocation WHEN_CHECK_DECLARATION_CONFLICTS;
    public static final enum NoLookupLocation WHEN_CHECK_OVERRIDES;
    public static final enum NoLookupLocation WHEN_FIND_BY_FQNAME;
    public static final enum NoLookupLocation WHEN_GET_ALL_DESCRIPTORS;
    public static final enum NoLookupLocation WHEN_GET_COMPANION_OBJECT;
    public static final enum NoLookupLocation WHEN_GET_DECLARATION_SCOPE;
    public static final enum NoLookupLocation WHEN_GET_LOCAL_VARIABLE;
    public static final enum NoLookupLocation WHEN_GET_SUPER_MEMBERS;
    public static final enum NoLookupLocation WHEN_RESOLVE_DECLARATION;
    public static final enum NoLookupLocation WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS;
    public static final enum NoLookupLocation WHEN_TYPING;

    private static final NoLookupLocation[] $values() [...] // Inlined contents

    static {
        NoLookupLocation.FROM_IDE = new NoLookupLocation("FROM_IDE", 0);
        NoLookupLocation.FROM_BACKEND = new NoLookupLocation("FROM_BACKEND", 1);
        NoLookupLocation.FROM_TEST = new NoLookupLocation("FROM_TEST", 2);
        NoLookupLocation.FROM_BUILTINS = new NoLookupLocation("FROM_BUILTINS", 3);
        NoLookupLocation.WHEN_CHECK_DECLARATION_CONFLICTS = new NoLookupLocation("WHEN_CHECK_DECLARATION_CONFLICTS", 4);
        NoLookupLocation.WHEN_CHECK_OVERRIDES = new NoLookupLocation("WHEN_CHECK_OVERRIDES", 5);
        NoLookupLocation.FOR_SCRIPT = new NoLookupLocation("FOR_SCRIPT", 6);
        NoLookupLocation.FROM_REFLECTION = new NoLookupLocation("FROM_REFLECTION", 7);
        NoLookupLocation.WHEN_RESOLVE_DECLARATION = new NoLookupLocation("WHEN_RESOLVE_DECLARATION", 8);
        NoLookupLocation.WHEN_GET_DECLARATION_SCOPE = new NoLookupLocation("WHEN_GET_DECLARATION_SCOPE", 9);
        NoLookupLocation.WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS = new NoLookupLocation("WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS", 10);
        NoLookupLocation.FOR_ALREADY_TRACKED = new NoLookupLocation("FOR_ALREADY_TRACKED", 11);
        NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS = new NoLookupLocation("WHEN_GET_ALL_DESCRIPTORS", 12);
        NoLookupLocation.WHEN_TYPING = new NoLookupLocation("WHEN_TYPING", 13);
        NoLookupLocation.WHEN_GET_SUPER_MEMBERS = new NoLookupLocation("WHEN_GET_SUPER_MEMBERS", 14);
        NoLookupLocation.FOR_NON_TRACKED_SCOPE = new NoLookupLocation("FOR_NON_TRACKED_SCOPE", 15);
        NoLookupLocation.FROM_SYNTHETIC_SCOPE = new NoLookupLocation("FROM_SYNTHETIC_SCOPE", 16);
        NoLookupLocation.FROM_DESERIALIZATION = new NoLookupLocation("FROM_DESERIALIZATION", 17);
        NoLookupLocation.FROM_JAVA_LOADER = new NoLookupLocation("FROM_JAVA_LOADER", 18);
        NoLookupLocation.WHEN_GET_LOCAL_VARIABLE = new NoLookupLocation("WHEN_GET_LOCAL_VARIABLE", 19);
        NoLookupLocation.WHEN_FIND_BY_FQNAME = new NoLookupLocation("WHEN_FIND_BY_FQNAME", 20);
        NoLookupLocation.WHEN_GET_COMPANION_OBJECT = new NoLookupLocation("WHEN_GET_COMPANION_OBJECT", 21);
        NoLookupLocation.FOR_DEFAULT_IMPORTS = new NoLookupLocation("FOR_DEFAULT_IMPORTS", 22);
        NoLookupLocation.$VALUES = new NoLookupLocation[]{NoLookupLocation.FROM_IDE, NoLookupLocation.FROM_BACKEND, NoLookupLocation.FROM_TEST, NoLookupLocation.FROM_BUILTINS, NoLookupLocation.WHEN_CHECK_DECLARATION_CONFLICTS, NoLookupLocation.WHEN_CHECK_OVERRIDES, NoLookupLocation.FOR_SCRIPT, NoLookupLocation.FROM_REFLECTION, NoLookupLocation.WHEN_RESOLVE_DECLARATION, NoLookupLocation.WHEN_GET_DECLARATION_SCOPE, NoLookupLocation.WHEN_RESOLVING_DEFAULT_TYPE_ARGUMENTS, NoLookupLocation.FOR_ALREADY_TRACKED, NoLookupLocation.WHEN_GET_ALL_DESCRIPTORS, NoLookupLocation.WHEN_TYPING, NoLookupLocation.WHEN_GET_SUPER_MEMBERS, NoLookupLocation.FOR_NON_TRACKED_SCOPE, NoLookupLocation.FROM_SYNTHETIC_SCOPE, NoLookupLocation.FROM_DESERIALIZATION, NoLookupLocation.FROM_JAVA_LOADER, NoLookupLocation.WHEN_GET_LOCAL_VARIABLE, NoLookupLocation.WHEN_FIND_BY_FQNAME, NoLookupLocation.WHEN_GET_COMPANION_OBJECT, NoLookupLocation.FOR_DEFAULT_IMPORTS};
    }

    private NoLookupLocation(String s, int v) {
        super(s, v);
    }

    @Override  // g8.b
    public a getLocation() {
        return null;
    }

    public static NoLookupLocation valueOf(String s) {
        return (NoLookupLocation)Enum.valueOf(NoLookupLocation.class, s);
    }

    public static NoLookupLocation[] values() {
        return (NoLookupLocation[])NoLookupLocation.$VALUES.clone();
    }
}

