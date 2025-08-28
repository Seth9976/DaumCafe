package com.kakao.keditor.plugin.pluginspec.codeblock.editor;

import U7.l;
import androidx.lifecycle.Y;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.v;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class CodeBlockEditorActivity.sam.androidx_lifecycle_Observer.0 implements Y, v {
    private final l function;

    public CodeBlockEditorActivity.sam.androidx_lifecycle_Observer.0(l l0) {
        A.checkNotNullParameter(l0, "function");
        super();
        this.function = l0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return !(object0 instanceof Y) || !(object0 instanceof v) ? false : A.areEqual(this.getFunctionDelegate(), ((v)object0).getFunctionDelegate());
    }

    @Override  // kotlin.jvm.internal.v
    public final h getFunctionDelegate() {
        return this.function;
    }

    @Override
    public final int hashCode() {
        return this.getFunctionDelegate().hashCode();
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        this.function.invoke(object0);
    }
}

