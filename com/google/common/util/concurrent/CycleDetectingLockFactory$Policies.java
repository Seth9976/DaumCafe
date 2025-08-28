package com.google.common.util.concurrent;

import java.util.logging.Level;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public abstract class CycleDetectingLockFactory.Policies extends Enum implements E0 {
    private static final CycleDetectingLockFactory.Policies[] $VALUES;
    public static final enum CycleDetectingLockFactory.Policies DISABLED;
    public static final enum CycleDetectingLockFactory.Policies THROW;
    public static final enum CycleDetectingLockFactory.Policies WARN;

    private static CycleDetectingLockFactory.Policies[] $values() [...] // Inlined contents

    static {
        CycleDetectingLockFactory.Policies.THROW = new CycleDetectingLockFactory.Policies("THROW", 0) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.util.concurrent.CycleDetectingLockFactory$Policies
            public void handlePotentialDeadlock(CycleDetectingLockFactory.PotentialDeadlockException cycleDetectingLockFactory$PotentialDeadlockException0) {
                throw cycleDetectingLockFactory$PotentialDeadlockException0;
            }
        };
        CycleDetectingLockFactory.Policies.WARN = new CycleDetectingLockFactory.Policies("WARN", 1) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.util.concurrent.CycleDetectingLockFactory$Policies
            public void handlePotentialDeadlock(CycleDetectingLockFactory.PotentialDeadlockException cycleDetectingLockFactory$PotentialDeadlockException0) {
                G0.c.log(Level.SEVERE, "Detected potential deadlock", cycleDetectingLockFactory$PotentialDeadlockException0);
            }
        };
        CycleDetectingLockFactory.Policies.DISABLED = new CycleDetectingLockFactory.Policies("DISABLED", 2) {
            {
                super(s, v, null);
            }

            @Override  // com.google.common.util.concurrent.CycleDetectingLockFactory$Policies
            public void handlePotentialDeadlock(CycleDetectingLockFactory.PotentialDeadlockException cycleDetectingLockFactory$PotentialDeadlockException0) {
            }
        };
        CycleDetectingLockFactory.Policies.$VALUES = new CycleDetectingLockFactory.Policies[]{CycleDetectingLockFactory.Policies.THROW, CycleDetectingLockFactory.Policies.WARN, CycleDetectingLockFactory.Policies.DISABLED};
    }

    private CycleDetectingLockFactory.Policies(String s, int v) {
        super(s, v);
    }

    public CycleDetectingLockFactory.Policies(String s, int v, B0 b00) {
        this(s, v);
    }

    @Override  // com.google.common.util.concurrent.E0
    public abstract void handlePotentialDeadlock(CycleDetectingLockFactory.PotentialDeadlockException arg1);

    public static CycleDetectingLockFactory.Policies valueOf(String s) {
        return (CycleDetectingLockFactory.Policies)Enum.valueOf(CycleDetectingLockFactory.Policies.class, s);
    }

    public static CycleDetectingLockFactory.Policies[] values() {
        return (CycleDetectingLockFactory.Policies[])CycleDetectingLockFactory.Policies.$VALUES.clone();
    }
}

