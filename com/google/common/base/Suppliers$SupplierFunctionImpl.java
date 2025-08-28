package com.google.common.base;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class Suppliers.SupplierFunctionImpl extends Enum implements G0 {
    private static final Suppliers.SupplierFunctionImpl[] $VALUES;
    public static final enum Suppliers.SupplierFunctionImpl INSTANCE;

    private static Suppliers.SupplierFunctionImpl[] $values() [...] // Inlined contents

    static {
        Suppliers.SupplierFunctionImpl.INSTANCE = new Suppliers.SupplierFunctionImpl("INSTANCE", 0);
        Suppliers.SupplierFunctionImpl.$VALUES = new Suppliers.SupplierFunctionImpl[]{Suppliers.SupplierFunctionImpl.INSTANCE};
    }

    private Suppliers.SupplierFunctionImpl(String s, int v) {
        super(s, v);
    }

    public Object apply(E0 e00) {
        return e00.get();
    }

    @Override  // com.google.common.base.G0
    public Object apply(Object object0) {
        return this.apply(((E0)object0));
    }

    @Override
    public String toString() {
        return "Suppliers.supplierFunction()";
    }

    public static Suppliers.SupplierFunctionImpl valueOf(String s) {
        return (Suppliers.SupplierFunctionImpl)Enum.valueOf(Suppliers.SupplierFunctionImpl.class, s);
    }

    public static Suppliers.SupplierFunctionImpl[] values() {
        return (Suppliers.SupplierFunctionImpl[])Suppliers.SupplierFunctionImpl.$VALUES.clone();
    }
}

