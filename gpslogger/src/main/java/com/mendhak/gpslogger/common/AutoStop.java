/*
 * Copyright (C) 2016 mendhak
 *
 * This file is part of GPSLogger for Android.
 *
 * GPSLogger for Android is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 2 of the License, or
 * (at your option) any later version.
 *
 * GPSLogger for Android is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with GPSLogger for Android.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.mendhak.gpslogger.common;

import java.util.Calendar;
import java.util.TimeZone;

/**
 * Pure time calculations for the automatic stop feature, kept free of Android classes so they can be unit tested.
 *
 * A deadline is an absolute point in time, in milliseconds since the epoch. 0 means "no deadline".
 */
public final class AutoStop {

    private AutoStop() {
    }

    /**
     * Works out when logging should stop automatically.
     *
     * @param nowMs           the current time
     * @param durationMinutes stop this many minutes from now; 0 or less means not set
     * @param timeOfDay       stop at this time of day, formatted HH:mm; null, empty or invalid means not set
     * @param tz              time zone used to interpret the time of day
     * @return the earliest of the configured deadlines, or 0 if neither is set
     */
    public static long computeDeadline(long nowMs, int durationMinutes, String timeOfDay, TimeZone tz) {
        long byDuration = durationMinutes > 0 ? nowMs + durationMinutes * 60L * 1000L : 0;

        long byClock = 0;
        int[] hm = parseTimeOfDay(timeOfDay);
        if (hm != null) {
            byClock = nextOccurrence(nowMs, hm[0], hm[1], tz);
        }

        if (byDuration == 0) {
            return byClock;
        }
        if (byClock == 0) {
            return byDuration;
        }
        return Math.min(byDuration, byClock);
    }

    /** A request made longer ago than this is ignored: the start it was made for did not happen. */
    public static final long REQUEST_MAX_AGE_MS = 30L * 60L * 1000L;

    /**
     * Whether a one-time stop request, made at requestedAtMs, may still be used.
     */
    public static boolean isRequestFresh(long requestedAtMs, long nowMs) {
        return requestedAtMs > 0 && nowMs >= requestedAtMs && nowMs - requestedAtMs <= REQUEST_MAX_AGE_MS;
    }

    /**
     * The next time the clock shows the given hour and minute. If that time is right now or has already
     * passed today, it is tomorrow.
     */
    public static long nextOccurrence(long nowMs, int hour, int minute, TimeZone tz) {
        Calendar c = Calendar.getInstance(tz);
        c.setTimeInMillis(nowMs);
        c.set(Calendar.HOUR_OF_DAY, hour);
        c.set(Calendar.MINUTE, minute);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);

        if (c.getTimeInMillis() <= nowMs) {
            c.add(Calendar.DAY_OF_MONTH, 1);
        }
        return c.getTimeInMillis();
    }

    /**
     * Parses HH:mm (24 hour clock).
     *
     * @return {hour, minute}, or null if the text is not a valid time
     */
    public static int[] parseTimeOfDay(String text) {
        if (text == null) {
            return null;
        }
        String[] parts = text.trim().split(":");
        if (parts.length != 2) {
            return null;
        }
        try {
            int hour = Integer.parseInt(parts[0].trim());
            int minute = Integer.parseInt(parts[1].trim());
            if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
                return null;
            }
            return new int[]{hour, minute};
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * @return HH:mm, zero padded
     */
    public static String formatTimeOfDay(int hour, int minute) {
        return (hour < 10 ? "0" : "") + hour + ":" + (minute < 10 ? "0" : "") + minute;
    }

    /**
     * @return true if there is a deadline and it has been reached
     */
    public static boolean isExpired(long deadlineMs, long nowMs) {
        return deadlineMs > 0 && nowMs >= deadlineMs;
    }
}
