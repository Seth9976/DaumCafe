package androidx.compose.runtime;

import U7.a;
import androidx.collection.Q;
import androidx.collection.l0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public final class Pending {
    public final List a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final Q e;
    public final l f;

    public Pending(List list0, int v) {
        super();
        this.a = list0;
        this.b = v;
        if(v < 0) {
            T0.throwIllegalArgumentException("Invalid start index");
        }
        this.d = new ArrayList();
        Q q0 = new Q(0, 1, null);
        int v2 = list0.size();
        int v3 = 0;
        for(int v1 = 0; v1 < v2; ++v1) {
            o0 o00 = (o0)this.a.get(v1);
            q0.set(o00.getLocation(), new f0(v1, v3, o00.getNodes()));
            v3 += o00.getNodes();
        }
        this.e = q0;
        this.f = n.lazy(new a() {
            {
                Pending.this = pending0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return C0.box-impl(this.invoke-SAeQiB4());
            }

            public final l0 invoke-SAeQiB4() {
                l0 l00 = t.access$multiMap(Pending.this.getKeyInfos().size());
                Pending pending0 = Pending.this;
                int v = pending0.getKeyInfos().size();
                for(int v1 = 0; v1 < v; ++v1) {
                    o0 o00 = (o0)pending0.getKeyInfos().get(v1);
                    C0.put-impl(l00, t.access$getJoinedKey(o00), o00);
                }
                return l00;
            }
        });
    }

    public final int getGroupIndex() {
        return this.c;
    }

    public final List getKeyInfos() {
        return this.a;
    }

    public final l0 getKeyMap-SAeQiB4() {
        return ((C0)this.f.getValue()).unbox-impl();
    }

    public final o0 getNext(int v, Object object0) {
        if(object0 != null) {
            n0 n00 = new n0(v, object0);
            return (o0)C0.pop-impl(this.getKeyMap-SAeQiB4(), n00);
        }
        return (o0)C0.pop-impl(this.getKeyMap-SAeQiB4(), v);
    }

    public final int getStartIndex() {
        return this.b;
    }

    public final List getUsed() {
        return this.d;
    }

    public final int nodePositionOf(o0 o00) {
        f0 f00 = (f0)this.e.get(o00.getLocation());
        return f00 == null ? -1 : f00.getNodeIndex();
    }

    public final boolean recordUsed(o0 o00) {
        return this.d.add(o00);
    }

    public final void registerInsert(o0 o00, int v) {
        f0 f00 = new f0(-1, v, 0);
        this.e.set(o00.getLocation(), f00);
    }

    public final void registerMoveNode(int v, int v1, int v2) {
        Q q0 = this.e;
        if(v > v1) {
            Object[] arr_object = q0.values;
            long[] arr_v = q0.metadata;
            int v3 = arr_v.length - 2;
            if(v3 >= 0) {
                int v4 = 0;
                while(true) {
                    long v5 = arr_v[v4];
                    if((~v5 << 7 & v5 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_24;
                    }
                    int v6 = 8 - (~(v4 - v3) >>> 0x1F);
                    for(int v7 = 0; v7 < v6; ++v7) {
                        if((v5 & 0xFFL) < 0x80L) {
                            f0 f00 = (f0)arr_object[(v4 << 3) + v7];
                            int v8 = f00.getNodeIndex();
                            if(v <= v8 && v8 < v + v2) {
                                f00.setNodeIndex(v8 - v + v1);
                            }
                            else if(v1 <= v8 && v8 < v) {
                                f00.setNodeIndex(v8 + v2);
                            }
                        }
                        v5 >>= 8;
                    }
                    if(v6 == 8) {
                    label_24:
                        if(v4 != v3) {
                            ++v4;
                            continue;
                        }
                    }
                    break;
                }
            }
        }
        else if(v1 > v) {
            Object[] arr_object1 = q0.values;
            long[] arr_v1 = q0.metadata;
            int v9 = arr_v1.length - 2;
            if(v9 >= 0) {
                int v10 = 0;
                while(true) {
                    long v11 = arr_v1[v10];
                    if((~v11 << 7 & v11 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v12 = 8 - (~(v10 - v9) >>> 0x1F);
                        for(int v13 = 0; v13 < v12; ++v13) {
                            if((v11 & 0xFFL) < 0x80L) {
                                f0 f01 = (f0)arr_object1[(v10 << 3) + v13];
                                int v14 = f01.getNodeIndex();
                                if(v <= v14 && v14 < v + v2) {
                                    f01.setNodeIndex(v14 - v + v1);
                                }
                                else if(v + 1 <= v14 && v14 < v1) {
                                    f01.setNodeIndex(v14 - v2);
                                }
                            }
                            v11 >>= 8;
                        }
                        if(v12 == 8) {
                            goto label_50;
                        }
                        break;
                    }
                label_50:
                    if(v10 == v9) {
                        break;
                    }
                    ++v10;
                }
            }
        }
    }

    public final void registerMoveSlot(int v, int v1) {
        Q q0 = this.e;
        if(v > v1) {
            Object[] arr_object = q0.values;
            long[] arr_v = q0.metadata;
            int v2 = arr_v.length - 2;
            if(v2 >= 0) {
                int v3 = 0;
                while(true) {
                    long v4 = arr_v[v3];
                    if((~v4 << 7 & v4 & 0x8080808080808080L) == 0x8080808080808080L) {
                        goto label_24;
                    }
                    int v5 = 8 - (~(v3 - v2) >>> 0x1F);
                    for(int v6 = 0; v6 < v5; ++v6) {
                        if((v4 & 0xFFL) < 0x80L) {
                            f0 f00 = (f0)arr_object[(v3 << 3) + v6];
                            int v7 = f00.getSlotIndex();
                            if(v7 == v) {
                                f00.setSlotIndex(v1);
                            }
                            else if(v1 <= v7 && v7 < v) {
                                f00.setSlotIndex(v7 + 1);
                            }
                        }
                        v4 >>= 8;
                    }
                    if(v5 == 8) {
                    label_24:
                        if(v3 != v2) {
                            ++v3;
                            continue;
                        }
                    }
                    break;
                }
            }
        }
        else if(v1 > v) {
            Object[] arr_object1 = q0.values;
            long[] arr_v1 = q0.metadata;
            int v8 = arr_v1.length - 2;
            if(v8 >= 0) {
                int v9 = 0;
                while(true) {
                    long v10 = arr_v1[v9];
                    if((~v10 << 7 & v10 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v11 = 8 - (~(v9 - v8) >>> 0x1F);
                        for(int v12 = 0; v12 < v11; ++v12) {
                            if((v10 & 0xFFL) < 0x80L) {
                                f0 f01 = (f0)arr_object1[(v9 << 3) + v12];
                                int v13 = f01.getSlotIndex();
                                if(v13 == v) {
                                    f01.setSlotIndex(v1);
                                }
                                else if(v + 1 <= v13 && v13 < v1) {
                                    f01.setSlotIndex(v13 - 1);
                                }
                            }
                            v10 >>= 8;
                        }
                        if(v11 == 8) {
                            goto label_50;
                        }
                        break;
                    }
                label_50:
                    if(v9 == v8) {
                        break;
                    }
                    ++v9;
                }
            }
        }
    }

    public final void setGroupIndex(int v) {
        this.c = v;
    }

    public final int slotPositionOf(o0 o00) {
        f0 f00 = (f0)this.e.get(o00.getLocation());
        return f00 == null ? -1 : f00.getSlotIndex();
    }

    public final boolean updateNodeCount(int v, int v1) {
        Q q0 = this.e;
        f0 f00 = (f0)q0.get(v);
        if(f00 != null) {
            int v2 = f00.getNodeIndex();
            int v3 = v1 - f00.getNodeCount();
            f00.setNodeCount(v1);
            if(v3 != 0) {
                Object[] arr_object = q0.values;
                long[] arr_v = q0.metadata;
                int v4 = arr_v.length - 2;
                if(v4 >= 0) {
                    int v5 = 0;
                    while(true) {
                        long v6 = arr_v[v5];
                        if((~v6 << 7 & v6 & 0x8080808080808080L) != 0x8080808080808080L) {
                            int v7 = 8 - (~(v5 - v4) >>> 0x1F);
                            for(int v8 = 0; v8 < v7; ++v8) {
                                if((0xFFL & v6) < 0x80L) {
                                    f0 f01 = (f0)arr_object[(v5 << 3) + v8];
                                    if(f01.getNodeIndex() >= v2 && !A.areEqual(f01, f00)) {
                                        int v9 = f01.getNodeIndex() + v3;
                                        if(v9 >= 0) {
                                            f01.setNodeIndex(v9);
                                        }
                                    }
                                }
                                v6 >>= 8;
                            }
                            if(v7 == 8) {
                                goto label_27;
                            }
                            break;
                        }
                    label_27:
                        if(v5 == v4) {
                            break;
                        }
                        ++v5;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int updatedNodeCountOf(o0 o00) {
        f0 f00 = (f0)this.e.get(o00.getLocation());
        return f00 == null ? o00.getNodes() : f00.getNodeCount();
    }
}

