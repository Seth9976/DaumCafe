package androidx.work.impl.model;

import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo.State;

public abstract class x0 {
    public static final int[] $EnumSwitchMapping$0;
    public static final int[] $EnumSwitchMapping$1;
    public static final int[] $EnumSwitchMapping$2;
    public static final int[] $EnumSwitchMapping$3;

    static {
        int[] arr_v = new int[WorkInfo.State.values().length];
        try {
            arr_v[WorkInfo.State.ENQUEUED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WorkInfo.State.RUNNING.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WorkInfo.State.SUCCEEDED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WorkInfo.State.FAILED.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WorkInfo.State.BLOCKED.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v[WorkInfo.State.CANCELLED.ordinal()] = 6;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x0.$EnumSwitchMapping$0 = arr_v;
        int[] arr_v1 = new int[BackoffPolicy.values().length];
        try {
            arr_v1[BackoffPolicy.EXPONENTIAL.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v1[BackoffPolicy.LINEAR.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x0.$EnumSwitchMapping$1 = arr_v1;
        int[] arr_v2 = new int[NetworkType.values().length];
        try {
            arr_v2[NetworkType.NOT_REQUIRED.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[NetworkType.CONNECTED.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[NetworkType.UNMETERED.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[NetworkType.NOT_ROAMING.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v2[NetworkType.METERED.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x0.$EnumSwitchMapping$2 = arr_v2;
        int[] arr_v3 = new int[OutOfQuotaPolicy.values().length];
        try {
            arr_v3[OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            arr_v3[OutOfQuotaPolicy.DROP_WORK_REQUEST.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        x0.$EnumSwitchMapping$3 = arr_v3;
    }
}

