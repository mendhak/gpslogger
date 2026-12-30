package com.mendhak.gpslogger.common;

import androidx.test.filters.SmallTest;
import org.junit.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

@SmallTest
public class MathsTest {

    @Test
    public void isImplausibleJump_LargeJumpLessThanOneSecondApart_IsDiscarded() {
        // 1 km in 500 ms is 2000 m/s
        assertThat(Maths.isImplausibleJump(1000, 1_000_000L, 1_000_500L), is(true));
    }

    @Test
    public void isImplausibleJump_NormalMovementLessThanOneSecondApart_IsKept() {
        // 10 m in 500 ms is 20 m/s
        assertThat(Maths.isImplausibleJump(10, 1_000_000L, 1_000_500L), is(false));
    }

    @Test
    public void isImplausibleJump_FixesMoreThan25DaysApart_StillChecked() {
        long twentyFiveDays = 25L * 24 * 60 * 60 * 1000;
        // 1000 km in 25 days is well under the limit
        assertThat(Maths.isImplausibleJump(1_000_000, 0L, twentyFiveDays), is(false));
        // 1e12 m in 25 days is far over it
        assertThat(Maths.isImplausibleJump(1e12, 0L, twentyFiveDays), is(true));
    }

    @Test
    public void isImplausibleJump_OrderOfTimesDoesNotMatter() {
        assertThat(Maths.isImplausibleJump(1000, 1_000_500L, 1_000_000L), is(true));
    }

    @Test
    public void isImplausibleJump_SameTime_NotChecked() {
        assertThat(Maths.isImplausibleJump(1000, 1_000_000L, 1_000_000L), is(false));
    }

    @Test
    public void isImplausibleJump_JustUnderAndOverTheLimit() {
        assertThat(Maths.isImplausibleJump(356, 0L, 1000L), is(false));
        assertThat(Maths.isImplausibleJump(358, 0L, 1000L), is(true));
    }

    @Test(expected = IllegalArgumentException.class)
    public void calculateDistance_OutOfRangeCoordinates_ThrowsIllegalArgumentException() {
        Maths.calculateDistance(-100, -200, -95, -190);
    }

    @Test
    public void calculateDistance_ValidCoordinates_ReturnsExpectedDistance() {
        // Same point
        assertThat(Maths.calculateDistance(51.5, -0.1, 51.5, -0.1), is(0.0));
        // Boundary values are accepted
        assertThat(Maths.calculateDistance(-90, -180, 90, 180) > 0, is(true));
    }
}
