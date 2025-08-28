package net.daum.android.cafe.activity.setting;

import U7.p;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class NightModeSettingFragment.initRecyclerView.1 extends FunctionReferenceImpl implements p {
    public NightModeSettingFragment.initRecyclerView.1(Object object0) {
        super(2, object0, L.class, "onNightModeClick", "onNightModeClick(II)V", 0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
        return kotlin.L.INSTANCE;
    }

    public final void invoke(int v, int v1) {
        L.access$onNightModeClick(((L)this.receiver), v, v1);
    }
}

