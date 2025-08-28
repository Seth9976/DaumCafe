package com.kakao.keditor.plugin.pluginspec;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000E\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
final class PluginSpec.initPluginSpec.2 extends Lambda implements l {
    public static final PluginSpec.initPluginSpec.2 INSTANCE;

    static {
        PluginSpec.initPluginSpec.2.INSTANCE = new PluginSpec.initPluginSpec.2();
    }

    public PluginSpec.initPluginSpec.2() {
        super(1);
    }

    public final CharSequence invoke(String s) {
        A.checkNotNullParameter(s, "it");
        return s;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((String)object0));
    }
}

