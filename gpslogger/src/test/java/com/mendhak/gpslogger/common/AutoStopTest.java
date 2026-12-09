package com.mendhak.gpslogger.common;

import org.junit.Test;

import java.util.Calendar;
import java.util.TimeZone;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;

public class AutoStopTest {

    private static final TimeZone UTC = TimeZone.getTimeZone("UTC");

    private long at(int year, int month, int day, int hour, int minute) {
        Calendar c = Calendar.getInstance(UTC);
        c.clear();
        c.set(year, month - 1, day, hour, minute, 0);
        return c.getTimeInMillis();
    }

    @Test
    public void ComputeDeadline_NothingSet_IsZero() {
        assertThat(AutoStop.computeDeadline(at(2026, 12, 9, 10, 0), 0, null, UTC), is(0L));
        assertThat(AutoStop.computeDeadline(at(2026, 12, 9, 10, 0), 0, "", UTC), is(0L));
        assertThat(AutoStop.computeDeadline(at(2026, 12, 9, 10, 0), 0, "garbage", UTC), is(0L));
    }

    @Test
    public void ComputeDeadline_DurationOnly_IsNowPlusDuration() {
        long now = at(2026, 12, 9, 10, 0);
        assertThat(AutoStop.computeDeadline(now, 180, null, UTC), is(at(2026, 12, 9, 13, 0)));
    }

    @Test
    public void ComputeDeadline_TimeOfDayLaterToday_IsToday() {
        long now = at(2026, 12, 9, 10, 0);
        assertThat(AutoStop.computeDeadline(now, 0, "17:00", UTC), is(at(2026, 12, 9, 17, 0)));
    }

    @Test
    public void ComputeDeadline_TimeOfDayAlreadyPassed_IsTomorrow() {
        long now = at(2026, 12, 9, 18, 30);
        assertThat(AutoStop.computeDeadline(now, 0, "17:00", UTC), is(at(2026, 12, 10, 17, 0)));
    }

    @Test
    public void ComputeDeadline_TimeOfDayIsExactlyNow_IsTomorrow() {
        long now = at(2026, 12, 9, 17, 0);
        assertThat(AutoStop.computeDeadline(now, 0, "17:00", UTC), is(at(2026, 12, 10, 17, 0)));
    }

    @Test
    public void ComputeDeadline_BothSet_EarlierWins() {
        long now = at(2026, 12, 9, 10, 0);
        // 1 hour is earlier than 17:00
        assertThat(AutoStop.computeDeadline(now, 60, "17:00", UTC), is(at(2026, 12, 9, 11, 0)));
        // 17:00 is earlier than 12 hours
        assertThat(AutoStop.computeDeadline(now, 720, "17:00", UTC), is(at(2026, 12, 9, 17, 0)));
    }

    @Test
    public void ComputeDeadline_AcrossMidnight_RollsOver() {
        long now = at(2026, 12, 31, 23, 0);
        assertThat(AutoStop.computeDeadline(now, 0, "01:15", UTC), is(at(2027, 1, 1, 1, 15)));
    }

    @Test
    public void NextOccurrence_UsesGivenTimeZone() {
        TimeZone taipei = TimeZone.getTimeZone("Asia/Taipei"); // UTC+8, no DST
        long now = at(2026, 12, 9, 10, 0); // 18:00 in Taipei
        // 17:00 Taipei has passed, so tomorrow 17:00 Taipei = 09:00 UTC on the 10th
        assertThat(AutoStop.nextOccurrence(now, 17, 0, taipei), is(at(2026, 12, 10, 9, 0)));
    }

    @Test
    public void ParseTimeOfDay_Valid() {
        assertThat(AutoStop.parseTimeOfDay("17:05")[0], is(17));
        assertThat(AutoStop.parseTimeOfDay("17:05")[1], is(5));
        assertThat(AutoStop.parseTimeOfDay(" 7:5 ")[0], is(7));
        assertThat(AutoStop.parseTimeOfDay("00:00")[1], is(0));
    }

    @Test
    public void ParseTimeOfDay_Invalid_IsNull() {
        assertThat(AutoStop.parseTimeOfDay(null), is(nullValue()));
        assertThat(AutoStop.parseTimeOfDay(""), is(nullValue()));
        assertThat(AutoStop.parseTimeOfDay("1700"), is(nullValue()));
        assertThat(AutoStop.parseTimeOfDay("24:00"), is(nullValue()));
        assertThat(AutoStop.parseTimeOfDay("12:60"), is(nullValue()));
        assertThat(AutoStop.parseTimeOfDay("ab:cd"), is(nullValue()));
        assertThat(AutoStop.parseTimeOfDay("-1:30"), is(nullValue()));
    }

    @Test
    public void FormatTimeOfDay_PadsWithZeros() {
        assertThat(AutoStop.formatTimeOfDay(7, 5), is("07:05"));
        assertThat(AutoStop.formatTimeOfDay(17, 30), is("17:30"));
    }

    @Test
    public void IsRequestFresh_OnlyRecentRequests() {
        assertThat(AutoStop.isRequestFresh(0, 1000), is(false));
        assertThat(AutoStop.isRequestFresh(1000, 1000), is(true));
        assertThat(AutoStop.isRequestFresh(1000, 1000 + AutoStop.REQUEST_MAX_AGE_MS), is(true));
        assertThat(AutoStop.isRequestFresh(1000, 1001 + AutoStop.REQUEST_MAX_AGE_MS), is(false));
        // A request from the future (clock changed) is not trusted
        assertThat(AutoStop.isRequestFresh(5000, 1000), is(false));
    }

    @Test
    public void IsExpired_OnlyWhenDeadlineSetAndReached() {
        assertThat(AutoStop.isExpired(0, 1000), is(false));
        assertThat(AutoStop.isExpired(2000, 1999), is(false));
        assertThat(AutoStop.isExpired(2000, 2000), is(true));
        assertThat(AutoStop.isExpired(2000, 5000), is(true));
    }
}
