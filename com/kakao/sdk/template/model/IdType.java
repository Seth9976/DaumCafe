package com.kakao.sdk.template.model;

import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001A\u00020\u00048F¢\u0006\u0006\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/kakao/sdk/template/model/IdType;", "", "(Ljava/lang/String;I)V", "value", "", "getValue", "()Ljava/lang/String;", "EVENT", "CALENDAR", "template_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class IdType extends Enum {
    private static final IdType[] $VALUES;
    @c("calendar")
    public static final enum IdType CALENDAR;
    @c("event")
    public static final enum IdType EVENT;

    private static final IdType[] $values() [...] // Inlined contents

    static {
        IdType.EVENT = new IdType("EVENT", 0);
        IdType.CALENDAR = new IdType("CALENDAR", 1);
        IdType.$VALUES = new IdType[]{IdType.EVENT, IdType.CALENDAR};
    }

    private IdType(String s, int v) {
        super(s, v);
    }

    public final String getValue() {
        Annotation annotation0 = IdType.class.getField(this.name()).getAnnotation(c.class);
        A.checkNotNull(annotation0);
        return ((c)annotation0).value();
    }

    public static IdType valueOf(String s) {
        return (IdType)Enum.valueOf(IdType.class, s);
    }

    public static IdType[] values() {
        return (IdType[])IdType.$VALUES.clone();
    }
}

