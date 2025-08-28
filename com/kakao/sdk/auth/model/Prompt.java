package com.kakao.sdk.auth.model;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001A\u00020\u00048F¢\u0006\u0006\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000B¨\u0006\f"}, d2 = {"Lcom/kakao/sdk/auth/model/Prompt;", "", "(Ljava/lang/String;I)V", "value", "", "getValue", "()Ljava/lang/String;", "LOGIN", "CREATE", "SELECT_ACCOUNT", "CERT", "UNIFY_DAUM", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Prompt extends Enum {
    private static final Prompt[] $VALUES;
    @c("cert")
    public static final enum Prompt CERT;
    @c("create")
    public static final enum Prompt CREATE;
    @c("login")
    public static final enum Prompt LOGIN;
    @c("select_account")
    public static final enum Prompt SELECT_ACCOUNT;
    @c("unify_daum")
    public static final enum Prompt UNIFY_DAUM;

    private static final Prompt[] $values() [...] // Inlined contents

    static {
        Prompt.LOGIN = new Prompt("LOGIN", 0);
        Prompt.CREATE = new Prompt("CREATE", 1);
        Prompt.SELECT_ACCOUNT = new Prompt("SELECT_ACCOUNT", 2);
        Prompt.CERT = new Prompt("CERT", 3);
        Prompt.UNIFY_DAUM = new Prompt("UNIFY_DAUM", 4);
        Prompt.$VALUES = new Prompt[]{Prompt.LOGIN, Prompt.CREATE, Prompt.SELECT_ACCOUNT, Prompt.CERT, Prompt.UNIFY_DAUM};
    }

    private Prompt(String s, int v) {
        super(s, v);
    }

    public final String getValue() {
        Annotation annotation0 = Prompt.class.getField(this.name()).getAnnotation(c.class);
        A.checkNotNull(annotation0);
        return ((c)annotation0).value();
    }

    public static Prompt valueOf(String s) {
        return (Prompt)Enum.valueOf(Prompt.class, s);
    }

    public static Prompt[] values() {
        return (Prompt[])Prompt.$VALUES.clone();
    }
}

