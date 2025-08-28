package net.daum.android.cafe.v5.presentation.screen.home.create;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class m implements l {
    public final CreateGuideViewModel b;

    public m(CreateGuideViewModel createGuideViewModel0) {
        super();
        this.b = createGuideViewModel0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((OcafeProfile)object0), "it");
        net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideViewModel.checkCreateTableAndRequestUserStatus.1.1 createGuideViewModel$checkCreateTableAndRequestUserStatus$1$10 = new net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideViewModel.checkCreateTableAndRequestUserStatus.1.1(this.b, null);
        CafeStateViewModel.launch$default(this.b, null, createGuideViewModel$checkCreateTableAndRequestUserStatus$1$10, 1, null);
        return L.INSTANCE;
    }
}

