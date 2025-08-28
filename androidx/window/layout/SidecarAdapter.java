package androidx.window.layout;

import U7.l;
import android.graphics.Rect;
import androidx.window.core.SpecificationComputer.VerificationMode;
import androidx.window.core.b;
import androidx.window.core.g;
import androidx.window.core.h;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

public final class SidecarAdapter {
    public static final x Companion;
    public final SpecificationComputer.VerificationMode a;
    public static final String b;

    static {
        SidecarAdapter.Companion = new x(null);
        SidecarAdapter.b = SidecarAdapter.class.getSimpleName();
    }

    public SidecarAdapter() {
        this(null, 1, null);
    }

    public SidecarAdapter(SpecificationComputer.VerificationMode specificationComputer$VerificationMode0) {
        A.checkNotNullParameter(specificationComputer$VerificationMode0, "verificationMode");
        super();
        this.a = specificationComputer$VerificationMode0;
    }

    public SidecarAdapter(SpecificationComputer.VerificationMode specificationComputer$VerificationMode0, int v, s s0) {
        if((v & 1) != 0) {
            specificationComputer$VerificationMode0 = SpecificationComputer.VerificationMode.QUIET;
        }
        this(specificationComputer$VerificationMode0);
    }

    public static boolean a(SidecarDisplayFeature sidecarDisplayFeature0, SidecarDisplayFeature sidecarDisplayFeature1) {
        if(A.areEqual(sidecarDisplayFeature0, sidecarDisplayFeature1)) {
            return true;
        }
        if(sidecarDisplayFeature0 == null) {
            return false;
        }
        if(sidecarDisplayFeature1 == null) {
            return false;
        }
        return sidecarDisplayFeature0.getType() == sidecarDisplayFeature1.getType() ? A.areEqual(sidecarDisplayFeature0.getRect(), sidecarDisplayFeature1.getRect()) : false;
    }

    public static boolean b(List list0, List list1) {
        if(list0 == list1) {
            return true;
        }
        if(list0 == null) {
            return false;
        }
        if(list1 == null) {
            return false;
        }
        if(list0.size() != list1.size()) {
            return false;
        }
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            if(!SidecarAdapter.a(((SidecarDisplayFeature)list0.get(v1)), ((SidecarDisplayFeature)list1.get(v1)))) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEqualSidecarDeviceState(SidecarDeviceState sidecarDeviceState0, SidecarDeviceState sidecarDeviceState1) {
        if(A.areEqual(sidecarDeviceState0, sidecarDeviceState1)) {
            return true;
        }
        if(sidecarDeviceState0 == null) {
            return false;
        }
        return sidecarDeviceState1 == null ? false : SidecarAdapter.Companion.getSidecarDevicePosture$window_release(sidecarDeviceState0) == SidecarAdapter.Companion.getSidecarDevicePosture$window_release(sidecarDeviceState1);
    }

    public final boolean isEqualSidecarWindowLayoutInfo(SidecarWindowLayoutInfo sidecarWindowLayoutInfo0, SidecarWindowLayoutInfo sidecarWindowLayoutInfo1) {
        if(A.areEqual(sidecarWindowLayoutInfo0, sidecarWindowLayoutInfo1)) {
            return true;
        }
        if(sidecarWindowLayoutInfo0 == null) {
            return false;
        }
        return sidecarWindowLayoutInfo1 == null ? false : SidecarAdapter.b(SidecarAdapter.Companion.getSidecarDisplayFeatures(sidecarWindowLayoutInfo0), SidecarAdapter.Companion.getSidecarDisplayFeatures(sidecarWindowLayoutInfo1));
    }

    public final N translate(SidecarWindowLayoutInfo sidecarWindowLayoutInfo0, SidecarDeviceState sidecarDeviceState0) {
        A.checkNotNullParameter(sidecarDeviceState0, "state");
        if(sidecarWindowLayoutInfo0 == null) {
            return new N(h0.emptyList());
        }
        SidecarDeviceState sidecarDeviceState1 = new SidecarDeviceState();
        int v = SidecarAdapter.Companion.getSidecarDevicePosture$window_release(sidecarDeviceState0);
        SidecarAdapter.Companion.setSidecarDevicePosture(sidecarDeviceState1, v);
        return new N(this.translate(SidecarAdapter.Companion.getSidecarDisplayFeatures(sidecarWindowLayoutInfo0), sidecarDeviceState1));
    }

    public final List translate(List list0, SidecarDeviceState sidecarDeviceState0) {
        A.checkNotNullParameter(list0, "sidecarDisplayFeatures");
        A.checkNotNullParameter(sidecarDeviceState0, "deviceState");
        List list1 = new ArrayList();
        for(Object object0: list0) {
            e e0 = this.translate$window_release(((SidecarDisplayFeature)object0), sidecarDeviceState0);
            if(e0 != null) {
                list1.add(e0);
            }
        }
        return list1;
    }

    public final e translate$window_release(SidecarDisplayFeature sidecarDisplayFeature0, SidecarDeviceState sidecarDeviceState0) {
        q q0;
        u u0;
        A.checkNotNullParameter(sidecarDisplayFeature0, "feature");
        A.checkNotNullParameter(sidecarDeviceState0, "deviceState");
        A.checkNotNullExpressionValue(SidecarAdapter.b, "TAG");
        SidecarDisplayFeature sidecarDisplayFeature1 = (SidecarDisplayFeature)g.startSpecification$default(h.Companion, sidecarDisplayFeature0, SidecarAdapter.b, this.a, null, 4, null).require("Type must be either TYPE_FOLD or TYPE_HINGE", androidx.window.layout.SidecarAdapter.translate.checkedFeature.1.INSTANCE).require("Feature bounds must not be 0", androidx.window.layout.SidecarAdapter.translate.checkedFeature.2.INSTANCE).require("TYPE_FOLD must have 0 area", androidx.window.layout.SidecarAdapter.translate.checkedFeature.3.INSTANCE).require("Feature be pinned to either left or top", androidx.window.layout.SidecarAdapter.translate.checkedFeature.4.INSTANCE).compute();
        if(sidecarDisplayFeature1 == null) {
            return null;
        }
        switch(sidecarDisplayFeature1.getType()) {
            case 1: {
                u0 = u.Companion.getFOLD();
                break;
            }
            case 2: {
                u0 = u.Companion.getHINGE();
                break;
            }
            default: {
                return null;
            }
        }
        switch(SidecarAdapter.Companion.getSidecarDevicePosture$window_release(sidecarDeviceState0)) {
            case 2: {
                q0 = q.HALF_OPENED;
                break;
            }
            case 3: {
                q0 = q.FLAT;
                break;
            }
            case 0: 
            case 1: 
            case 4: {
                return null;
            }
            default: {
                q0 = q.FLAT;
                break;
            }
        }
        Rect rect0 = sidecarDisplayFeature0.getRect();
        A.checkNotNullExpressionValue(rect0, "feature.rect");
        return new v(new b(rect0), u0, q0);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Landroidx/window/sidecar/SidecarDisplayFeature;", "invoke", "(Landroidx/window/sidecar/SidecarDisplayFeature;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class androidx.window.layout.SidecarAdapter.translate.checkedFeature.1 extends Lambda implements l {
            public static final androidx.window.layout.SidecarAdapter.translate.checkedFeature.1 INSTANCE;

            static {
                androidx.window.layout.SidecarAdapter.translate.checkedFeature.1.INSTANCE = new androidx.window.layout.SidecarAdapter.translate.checkedFeature.1();
            }

            public androidx.window.layout.SidecarAdapter.translate.checkedFeature.1() {
                super(1);
            }

            public final Boolean invoke(SidecarDisplayFeature sidecarDisplayFeature0) {
                A.checkNotNullParameter(sidecarDisplayFeature0, "$this$require");
                boolean z = true;
                switch(sidecarDisplayFeature0.getType()) {
                    case 1: 
                    case 2: {
                        break;
                    }
                    default: {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SidecarDisplayFeature)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Landroidx/window/sidecar/SidecarDisplayFeature;", "invoke", "(Landroidx/window/sidecar/SidecarDisplayFeature;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class androidx.window.layout.SidecarAdapter.translate.checkedFeature.2 extends Lambda implements l {
            public static final androidx.window.layout.SidecarAdapter.translate.checkedFeature.2 INSTANCE;

            static {
                androidx.window.layout.SidecarAdapter.translate.checkedFeature.2.INSTANCE = new androidx.window.layout.SidecarAdapter.translate.checkedFeature.2();
            }

            public androidx.window.layout.SidecarAdapter.translate.checkedFeature.2() {
                super(1);
            }

            public final Boolean invoke(SidecarDisplayFeature sidecarDisplayFeature0) {
                A.checkNotNullParameter(sidecarDisplayFeature0, "$this$require");
                return sidecarDisplayFeature0.getRect().width() != 0 || sidecarDisplayFeature0.getRect().height() != 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SidecarDisplayFeature)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Landroidx/window/sidecar/SidecarDisplayFeature;", "invoke", "(Landroidx/window/sidecar/SidecarDisplayFeature;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class androidx.window.layout.SidecarAdapter.translate.checkedFeature.3 extends Lambda implements l {
            public static final androidx.window.layout.SidecarAdapter.translate.checkedFeature.3 INSTANCE;

            static {
                androidx.window.layout.SidecarAdapter.translate.checkedFeature.3.INSTANCE = new androidx.window.layout.SidecarAdapter.translate.checkedFeature.3();
            }

            public androidx.window.layout.SidecarAdapter.translate.checkedFeature.3() {
                super(1);
            }

            public final Boolean invoke(SidecarDisplayFeature sidecarDisplayFeature0) {
                A.checkNotNullParameter(sidecarDisplayFeature0, "$this$require");
                return Boolean.valueOf(sidecarDisplayFeature0.getType() != 1 || sidecarDisplayFeature0.getRect().width() == 0 || sidecarDisplayFeature0.getRect().height() == 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SidecarDisplayFeature)object0));
            }
        }


        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "Landroidx/window/sidecar/SidecarDisplayFeature;", "invoke", "(Landroidx/window/sidecar/SidecarDisplayFeature;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class androidx.window.layout.SidecarAdapter.translate.checkedFeature.4 extends Lambda implements l {
            public static final androidx.window.layout.SidecarAdapter.translate.checkedFeature.4 INSTANCE;

            static {
                androidx.window.layout.SidecarAdapter.translate.checkedFeature.4.INSTANCE = new androidx.window.layout.SidecarAdapter.translate.checkedFeature.4();
            }

            public androidx.window.layout.SidecarAdapter.translate.checkedFeature.4() {
                super(1);
            }

            public final Boolean invoke(SidecarDisplayFeature sidecarDisplayFeature0) {
                A.checkNotNullParameter(sidecarDisplayFeature0, "$this$require");
                return sidecarDisplayFeature0.getRect().left == 0 || sidecarDisplayFeature0.getRect().top == 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((SidecarDisplayFeature)object0));
            }
        }

    }
}

