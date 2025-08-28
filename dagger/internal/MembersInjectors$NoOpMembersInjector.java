package dagger.internal;

import h7.b;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class MembersInjectors.NoOpMembersInjector extends Enum implements b {
    private static final MembersInjectors.NoOpMembersInjector[] $VALUES;
    public static final enum MembersInjectors.NoOpMembersInjector INSTANCE;

    private static MembersInjectors.NoOpMembersInjector[] $values() [...] // Inlined contents

    static {
        MembersInjectors.NoOpMembersInjector.INSTANCE = new MembersInjectors.NoOpMembersInjector("INSTANCE", 0);
        MembersInjectors.NoOpMembersInjector.$VALUES = new MembersInjectors.NoOpMembersInjector[]{MembersInjectors.NoOpMembersInjector.INSTANCE};
    }

    private MembersInjectors.NoOpMembersInjector(String s, int v) {
        super(s, v);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        d.checkNotNull(object0, "Cannot inject members into a null reference");
    }

    public static MembersInjectors.NoOpMembersInjector valueOf(String s) {
        return (MembersInjectors.NoOpMembersInjector)Enum.valueOf(MembersInjectors.NoOpMembersInjector.class, s);
    }

    public static MembersInjectors.NoOpMembersInjector[] values() {
        return (MembersInjectors.NoOpMembersInjector[])MembersInjectors.NoOpMembersInjector.$VALUES.clone();
    }
}

