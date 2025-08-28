package com.google.android.gms.internal.measurement;

public abstract class C3 {
    public static final D3 a;
    public static final D3 b;

    static {
        C3.a = new D3();  // 初始化器: Ljava/lang/Object;-><init>()V
        D3 d30 = null;
        try {
            d30 = (D3)Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        }
        catch(Exception unused_ex) {
        }
        C3.b = d30;
    }
}

