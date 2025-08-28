package com.google.gson;

public interface t {
    public static final t BLOCK_ALL_ANDROID;
    public static final t BLOCK_ALL_JAVA;
    public static final t BLOCK_ALL_PLATFORM;
    public static final t BLOCK_INACCESSIBLE_JAVA;

    static {
        t.BLOCK_INACCESSIBLE_JAVA = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
        t.BLOCK_ALL_JAVA = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
        t.BLOCK_ALL_ANDROID = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        t.BLOCK_ALL_PLATFORM = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    ReflectionAccessFilter.FilterResult check(Class arg1);
}

