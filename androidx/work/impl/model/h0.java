package androidx.work.impl.model;

import C1.n;
import androidx.room.l;
import androidx.work.k;
import androidx.work.m;

public final class h0 extends l {
    public void bind(n n0, K k0) {
        String s = k0.id;
        if(s == null) {
            n0.bindNull(1);
        }
        else {
            n0.bindString(1, s);
        }
        n0.bindLong(2, ((long)y0.stateToInt(k0.state)));
        String s1 = k0.workerClassName;
        if(s1 == null) {
            n0.bindNull(3);
        }
        else {
            n0.bindString(3, s1);
        }
        String s2 = k0.inputMergerClassName;
        if(s2 == null) {
            n0.bindNull(4);
        }
        else {
            n0.bindString(4, s2);
        }
        byte[] arr_b = m.toByteArrayInternal(k0.input);
        if(arr_b == null) {
            n0.bindNull(5);
        }
        else {
            n0.bindBlob(5, arr_b);
        }
        byte[] arr_b1 = m.toByteArrayInternal(k0.output);
        if(arr_b1 == null) {
            n0.bindNull(6);
        }
        else {
            n0.bindBlob(6, arr_b1);
        }
        n0.bindLong(7, k0.initialDelay);
        n0.bindLong(8, k0.intervalDuration);
        n0.bindLong(9, k0.flexDuration);
        n0.bindLong(10, ((long)k0.runAttemptCount));
        n0.bindLong(11, ((long)y0.backoffPolicyToInt(k0.backoffPolicy)));
        n0.bindLong(12, k0.backoffDelayDuration);
        n0.bindLong(13, k0.lastEnqueueTime);
        n0.bindLong(14, k0.minimumRetentionDuration);
        n0.bindLong(15, k0.scheduleRequestedAt);
        n0.bindLong(16, ((long)k0.expedited));
        n0.bindLong(17, ((long)y0.outOfQuotaPolicyToInt(k0.outOfQuotaPolicy)));
        n0.bindLong(18, ((long)k0.getPeriodCount()));
        n0.bindLong(19, ((long)k0.getGeneration()));
        n0.bindLong(20, k0.getNextScheduleTimeOverride());
        n0.bindLong(21, ((long)k0.getNextScheduleTimeOverrideGeneration()));
        n0.bindLong(22, ((long)k0.getStopReason()));
        k k1 = k0.constraints;
        if(k1 == null) {
            n0.bindNull(23);
            n0.bindNull(24);
            n0.bindNull(25);
            n0.bindNull(26);
            n0.bindNull(27);
            n0.bindNull(28);
            n0.bindNull(29);
            n0.bindNull(30);
        }
        else {
            n0.bindLong(23, ((long)y0.networkTypeToInt(k1.getRequiredNetworkType())));
            n0.bindLong(24, ((long)k1.requiresCharging()));
            n0.bindLong(25, ((long)k1.requiresDeviceIdle()));
            n0.bindLong(26, ((long)k1.requiresBatteryNotLow()));
            n0.bindLong(27, ((long)k1.requiresStorageNotLow()));
            n0.bindLong(28, k1.getContentTriggerUpdateDelayMillis());
            n0.bindLong(29, k1.getContentTriggerMaxDelayMillis());
            byte[] arr_b2 = y0.setOfTriggersToByteArray(k1.getContentUriTriggers());
            if(arr_b2 == null) {
                n0.bindNull(30);
            }
            else {
                n0.bindBlob(30, arr_b2);
            }
        }
        String s3 = k0.id;
        if(s3 == null) {
            n0.bindNull(0x1F);
            return;
        }
        n0.bindString(0x1F, s3);
    }

    @Override  // androidx.room.l
    public void bind(n n0, Object object0) {
        this.bind(n0, ((K)object0));
    }

    @Override  // androidx.room.p0
    public String createQuery() {
        return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
    }
}

