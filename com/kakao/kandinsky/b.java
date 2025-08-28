package com.kakao.kandinsky;

import a.a2;
import a.b2;
import a.c2;
import a.d2;
import a.e2;
import a.f2;
import a.g2;
import a.h2;
import a.j2;
import a.k2;
import a.r1;
import a.u1;
import a.v1;
import a.w1;
import a.x1;
import a.y1;
import a.z1;
import a2.a;
import a2.c;
import a2.e;
import a2.f;
import a2.g;
import a2.h;
import a2.i;
import a2.j;
import a2.k;
import a2.m;
import a2.o;
import a2.p;
import a2.q;
import androidx.lifecycle.E0;
import b.s;
import com.kakao.kandinsky.base.KDMviViewModel;
import com.kakao.kandinsky.base.contract.DialogUiState;
import com.kakao.kandinsky.bitmap.usecase.GetBitmapSizeUseCase;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.designsystem.util.SizeExtensionKt;
import com.kakao.kandinsky.history.KPhotoKey;
import com.kakao.kandinsky.home.contract.HomeMenu;
import com.kakao.kandinsky.launcher.KandinskyMenu;
import d.u;
import g0.B;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.F0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.l;
import t7.n;

public final class b extends KDMviViewModel {
    public final u7.b a;
    public final GetBitmapSizeUseCase b;
    public final n c;
    public static final int d;

    public b(u7.b b0, GetBitmapSizeUseCase getBitmapSizeUseCase0, n n0) {
        A.checkNotNullParameter(b0, "saveImageUseCase");
        A.checkNotNullParameter(getBitmapSizeUseCase0, "getBitmapSizeUseCase");
        A.checkNotNullParameter(n0, "historyRepository");
        super(new a2.b());
        this.a = b0;
        this.b = getBitmapSizeUseCase0;
        this.c = n0;
        l.launch$default(E0.getViewModelScope(this), null, null, new r1(this, null), 3, null);
    }

    @Override  // com.kakao.kandinsky.base.KDMviViewModel
    public final Object handleIntent(Object object0, Object object1) {
        boolean z2;
        boolean z1;
        long v4;
        List list1;
        Object object2 = (a2.b)object0;
        q q0 = (q)object1;
        A.checkNotNullParameter(object2, "current");
        A.checkNotNullParameter(q0, "intent");
        if(q0 instanceof i) {
            boolean z = ((i)q0).a.getAllowGenerateBitmap();
            Map map0 = ((i)q0).a.getSelectedItems();
            int v = ((i)q0).a.getIndex();
            int v1 = map0.size();
            List list0 = ((i)q0).a.getMenu();
            if(list0.isEmpty()) {
                list1 = u.a;
            }
            else {
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object3: list0) {
                    arrayList0.add(HomeMenu.valueOf(((KandinskyMenu)object3).name()));
                }
                list1 = s0.plus(arrayList0, HomeMenu.Reset);
            }
            if(((i)q0).b) {
                z2 = z;
            }
            else {
                LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                for(Object object4: map0.entrySet()) {
                    Map.Entry map$Entry0 = (Map.Entry)object4;
                    if(((KPhotoKey)map$Entry0.getValue()) == null) {
                        linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
                    }
                }
                List list2 = s0.toList(linkedHashMap0.keySet());
                l.launch$default(E0.getViewModelScope(this), null, null, new v1(this, list2, null), 3, null);
                ArrayList arrayList1 = new ArrayList(map0.size());
                for(Object object5: map0.entrySet()) {
                    Object object6 = ((Map.Entry)object5).getKey();
                    KPhotoKey kPhotoKey0 = (KPhotoKey)((Map.Entry)object5).getValue();
                    long v2 = SizeExtensionKt.toComposeIntSize(this.b.invoke(((String)object6)));
                    long v3 = SizeExtensionKt.correctionMax-viCIZxY(v2, 3000);
                    if(kPhotoKey0 == null) {
                        z1 = z;
                        long v5 = this.c.b;
                        this.c.b = v5 + 1L;
                        v4 = v5;
                    }
                    else {
                        Long long0 = kPhotoKey0.getId();
                        if(long0 != null) {
                            v4 = (long)long0;
                            z1 = z;
                        }
                    }
                    arrayList1.add(new KDPhoto(v4, 0, ((String)object6), v3, !g0.A.equals-impl0(v2, v3), 0, null, B.toSize-ozmzZPI(v3), null, 0.0f, null, null, null, null, 0x3F62, null));
                    z = z1;
                }
                z2 = z;
                l.launch$default(E0.getViewModelScope(this), null, null, new h2(this, arrayList1, null), 3, null);
            }
            y1 y10 = new y1(this);
            z1 z10 = new z1(this);
            a2 a20 = new a2(this);
            b2 b20 = new b2(this);
            c2 c20 = new c2(this);
            d2 d20 = new d2(this);
            e2 e20 = new e2(this, z2);
            f2 f20 = new f2(this);
            return a2.b.a(((a2.b)object2), s.d, list1, null, y10, false, null, v % v1, z10, a20, b20, c20, d20, e20, f20, 52);
        }
        if(q0 instanceof k) {
            return a2.b.a(((a2.b)object2), ((k)q0).a, null, null, null, false, null, ((k)q0).b, null, null, null, null, null, null, null, 0x3FBE);
        }
        if(q0 instanceof h) {
            return a2.b.a(((a2.b)object2), null, null, null, null, false, ((h)q0).a, 0, null, null, null, null, null, null, null, 0x3FDF);
        }
        if(q0 instanceof e) {
            return a2.b.a(((a2.b)object2), ((e)q0).a, null, null, null, false, null, 0, null, null, null, null, null, null, null, 0x3FFE);
        }
        if(q0 instanceof a2.n) {
            return a2.b.a(((a2.b)object2), null, null, ((a2.n)q0).a, null, false, null, 0, null, null, null, null, null, null, null, 0x3FFB);
        }
        if(q0 instanceof m) {
            return a2.b.a(((a2.b)object2), null, null, null, null, false, null, ((m)q0).a, null, null, null, null, null, null, null, 0x3FBF);
        }
        if(q0 instanceof p) {
            int v6 = 0;
            Iterator iterator3 = object2.f.iterator();
            while(true) {
                if(!iterator3.hasNext()) {
                    v6 = -1;
                    break;
                }
                Object object7 = iterator3.next();
                if(A.areEqual(((KDPhoto)object7).getOriginalUri(), ((p)q0).a.getOriginalUri())) {
                    break;
                }
                ++v6;
            }
            if(v6 == -1 || A.areEqual(s0.getOrNull(object2.f, v6), ((p)q0).a)) {
                return object2;
            }
            KDPhoto kDPhoto0 = KDPhoto.copy-2Ycw6ww$default(((p)q0).a, null, ((p)q0).a.getStep() + 1, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x3FFD, null);
            l.launch$default(E0.getViewModelScope(this), null, null, new g2(this, kDPhoto0, null), 3, null);
            List list3 = s0.toMutableList(object2.f);
            list3.set(v6, kDPhoto0);
            return a2.b.a(((a2.b)object2), null, null, null, null, false, list3, 0, null, null, null, null, null, null, null, 0x3FDF);
        }
        if(q0 instanceof o) {
            LinkedHashMap linkedHashMap1 = new LinkedHashMap(Z7.B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(object2.f, 10)), 16));
            for(Object object8: object2.f) {
                linkedHashMap1.put(((KDPhoto)object8).getOriginalUri(), object8);
            }
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(((o)q0).a, 10));
            for(Object object9: ((o)q0).a) {
                KDPhoto kDPhoto1 = (KDPhoto)object9;
                if(!A.areEqual(linkedHashMap1.get(kDPhoto1.getOriginalUri()), kDPhoto1)) {
                    kDPhoto1 = KDPhoto.copy-2Ycw6ww$default(kDPhoto1, null, kDPhoto1.getStep() + 1, null, 0L, false, 0, null, 0L, null, 0.0f, null, null, null, null, 0x3FFD, null);
                }
                arrayList2.add(kDPhoto1);
            }
            l.launch$default(E0.getViewModelScope(this), null, null, new k2(this, arrayList2, null), 3, null);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(Z7.B.coerceAtLeast(F0.mapCapacity(i0.collectionSizeOrDefault(arrayList2, 10)), 16));
            for(Object object10: arrayList2) {
                linkedHashMap2.put(((KDPhoto)object10).getOriginalUri(), object10);
            }
            ArrayList arrayList3 = new ArrayList(i0.collectionSizeOrDefault(object2.f, 10));
            for(Object object11: object2.f) {
                KDPhoto kDPhoto2 = (KDPhoto)object11;
                KDPhoto kDPhoto3 = (KDPhoto)linkedHashMap2.get(kDPhoto2.getOriginalUri());
                if(kDPhoto3 != null) {
                    kDPhoto2 = kDPhoto3;
                }
                arrayList3.add(kDPhoto2);
            }
            return a2.b.a(((a2.b)object2), null, null, null, null, false, arrayList3, 0, null, null, null, null, null, null, null, 0x3FDF);
        }
        if(q0 instanceof j) {
            if(object2.o.isEdited()) {
                w1 w10 = new w1(this, ((a2.b)object2));
                this.sendEvent(new c(new DialogUiState(string.reset_dialog_title, string.reset_dialog_message, w10)));
                return object2;
            }
            return object2;
        }
        if(q0 instanceof f) {
            List list4 = object2.f;
            if(!(list4 instanceof Collection) || !list4.isEmpty()) {
                for(Object object12: list4) {
                    if(((KDPhoto)object12).isEdited()) {
                        this.sendEvent(new c(new DialogUiState(0, 0, new x1(this, ((a2.b)object2)), 3, null)));
                        return object2;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            l.launch$default(E0.getViewModelScope(this), null, null, new u1(this, object2.f, null), 3, null);
            this.sendEvent(new a(null));
            return object2;
        }
        if(q0 instanceof a2.l) {
            l.launch$default(E0.getViewModelScope(this), null, null, new j2(object2.f, this, ((a2.l)q0).a, null), 3, null);
            return a2.b.a(((a2.b)object2), null, null, null, null, true, null, 0, null, null, null, null, null, null, null, 0x3FEF);
        }
        if(!(q0 instanceof g)) {
            throw new NoWhenBranchMatchedException();
        }
        this.sendEvent(new a(((g)q0).a));
        return a2.b.a(((a2.b)object2), null, null, null, null, false, null, 0, null, null, null, null, null, null, null, 0x3FEF);
    }
}

