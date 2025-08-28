package androidx.work.impl.model;

import android.net.Uri;
import android.os.Build.VERSION;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo.State;
import androidx.work.j;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.c;
import kotlin.jvm.internal.A;

public final class y0 {
    public static final y0 INSTANCE;

    static {
        y0.INSTANCE = new y0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final int backoffPolicyToInt(BackoffPolicy backoffPolicy0) {
        A.checkNotNullParameter(backoffPolicy0, "backoffPolicy");
        switch(x0.$EnumSwitchMapping$1[backoffPolicy0.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final Set byteArrayToSetOfTriggers(byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "bytes");
        Set set0 = new LinkedHashSet();
        if(arr_b.length == 0) {
            return set0;
        }
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b);
        try {
            try {
                ObjectInputStream objectInputStream0 = new ObjectInputStream(byteArrayInputStream0);
                try {
                    int v = objectInputStream0.readInt();
                    for(int v1 = 0; v1 < v; ++v1) {
                        Uri uri0 = Uri.parse(objectInputStream0.readUTF());
                        boolean z = objectInputStream0.readBoolean();
                        A.checkNotNullExpressionValue(uri0, "uri");
                        set0.add(new j(uri0, z));
                    }
                }
                catch(Throwable throwable1) {
                    c.closeFinally(objectInputStream0, throwable1);
                    throw throwable1;
                }
                c.closeFinally(objectInputStream0, null);
            }
            catch(IOException iOException0) {
                iOException0.printStackTrace();
            }
        }
        catch(Throwable throwable0) {
            c.closeFinally(byteArrayInputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(byteArrayInputStream0, null);
        return set0;
    }

    public static final BackoffPolicy intToBackoffPolicy(int v) {
        switch(v) {
            case 0: {
                return BackoffPolicy.EXPONENTIAL;
            }
            case 1: {
                return BackoffPolicy.LINEAR;
            }
            default: {
                throw new IllegalArgumentException("Could not convert " + v + " to BackoffPolicy");
            }
        }
    }

    public static final NetworkType intToNetworkType(int v) {
        switch(v) {
            case 0: {
                return NetworkType.NOT_REQUIRED;
            }
            case 1: {
                return NetworkType.CONNECTED;
            }
            case 2: {
                return NetworkType.UNMETERED;
            }
            case 3: {
                return NetworkType.NOT_ROAMING;
            }
            case 4: {
                return NetworkType.METERED;
            }
            default: {
                if(Build.VERSION.SDK_INT < 30 || v != 5) {
                    throw new IllegalArgumentException("Could not convert " + v + " to NetworkType");
                }
                return NetworkType.TEMPORARILY_UNMETERED;
            }
        }
    }

    public static final OutOfQuotaPolicy intToOutOfQuotaPolicy(int v) {
        switch(v) {
            case 0: {
                return OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
            }
            case 1: {
                return OutOfQuotaPolicy.DROP_WORK_REQUEST;
            }
            default: {
                throw new IllegalArgumentException("Could not convert " + v + " to OutOfQuotaPolicy");
            }
        }
    }

    public static final WorkInfo.State intToState(int v) {
        switch(v) {
            case 0: {
                return WorkInfo.State.ENQUEUED;
            }
            case 1: {
                return WorkInfo.State.RUNNING;
            }
            case 2: {
                return WorkInfo.State.SUCCEEDED;
            }
            case 3: {
                return WorkInfo.State.FAILED;
            }
            case 4: {
                return WorkInfo.State.BLOCKED;
            }
            case 5: {
                return WorkInfo.State.CANCELLED;
            }
            default: {
                throw new IllegalArgumentException("Could not convert " + v + " to State");
            }
        }
    }

    public static final int networkTypeToInt(NetworkType networkType0) {
        int v = 2;
        A.checkNotNullParameter(networkType0, "networkType");
        int v1 = x0.$EnumSwitchMapping$2[networkType0.ordinal()];
        int v2 = 1;
        switch(v1) {
            case 1: {
                return 0;
            label_7:
                if(v1 != 3) {
                    v = 4;
                    if(v1 == 4) {
                        return v2;
                    }
                    v2 = 5;
                    if(v1 != 5) {
                        if(Build.VERSION.SDK_INT < 30 || networkType0 != NetworkType.TEMPORARILY_UNMETERED) {
                            throw new IllegalArgumentException("Could not convert " + networkType0 + " to int");
                        }
                        return v2;
                    }
                }
                return v;
            }
            case 2: {
                return v2;
            }
            default: {
                goto label_7;
            }
        }
    }

    public static final int outOfQuotaPolicyToInt(OutOfQuotaPolicy outOfQuotaPolicy0) {
        A.checkNotNullParameter(outOfQuotaPolicy0, "policy");
        switch(x0.$EnumSwitchMapping$3[outOfQuotaPolicy0.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final byte[] setOfTriggersToByteArray(Set set0) {
        A.checkNotNullParameter(set0, "triggers");
        if(set0.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream0 = new ObjectOutputStream(byteArrayOutputStream0);
            try {
                objectOutputStream0.writeInt(set0.size());
                for(Object object0: set0) {
                    objectOutputStream0.writeUTF(((j)object0).getUri().toString());
                    objectOutputStream0.writeBoolean(((j)object0).isTriggeredForDescendants());
                }
            }
            catch(Throwable throwable1) {
                c.closeFinally(objectOutputStream0, throwable1);
                throw throwable1;
            }
            c.closeFinally(objectOutputStream0, null);
        }
        catch(Throwable throwable0) {
            c.closeFinally(byteArrayOutputStream0, throwable0);
            throw throwable0;
        }
        c.closeFinally(byteArrayOutputStream0, null);
        byte[] arr_b = byteArrayOutputStream0.toByteArray();
        A.checkNotNullExpressionValue(arr_b, "outputStream.toByteArray()");
        return arr_b;
    }

    public static final int stateToInt(WorkInfo.State workInfo$State0) {
        A.checkNotNullParameter(workInfo$State0, "state");
        switch(x0.$EnumSwitchMapping$0[workInfo$State0.ordinal()]) {
            case 1: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 3;
            }
            case 5: {
                return 4;
            }
            case 6: {
                return 5;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

