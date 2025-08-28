package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator extends Enum implements d1 {
    private static final FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator[] $VALUES;
    public static final enum FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator INSTANCE;
    private static final Set validClasses;

    private static FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator[] $values() [...] // Inlined contents

    static {
        FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE = new FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator("INSTANCE", 0);
        FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.$VALUES = new FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator[]{FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.INSTANCE};
        FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.validClasses = new CopyOnWriteArraySet();
    }

    private FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator(String s, int v) {
        super(s, v);
    }

    @Override  // com.google.common.util.concurrent.d1
    public void validateClass(Class class0) {
        for(Object object0: FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.validClasses) {
            if(class0.equals(((WeakReference)object0).get())) {
                return;
            }
            if(false) {
                break;
            }
        }
        boolean z = true;
        j0.checkArgument(!RuntimeException.class.isAssignableFrom(class0), "Futures.getChecked exception type (%s) must not be a RuntimeException", class0);
        try {
            f1.a(new Exception(), class0);
        }
        catch(Exception unused_ex) {
            z = false;
        }
        j0.checkArgument(z, "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", class0);
        Set set0 = FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.validClasses;
        if(set0.size() > 1000) {
            set0.clear();
        }
        set0.add(new WeakReference(class0));
    }

    public static FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator valueOf(String s) {
        return (FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator)Enum.valueOf(FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.class, s);
    }

    public static FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator[] values() {
        return (FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator[])FuturesGetChecked.GetCheckedTypeValidatorHolder.WeakSetValidator.$VALUES.clone();
    }
}

