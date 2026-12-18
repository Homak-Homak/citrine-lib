package org.carpentry.citrine.api.util;

/**
 * Utilities for converting real-world time into game ticks.
 * <p>
 * All methods return <b>ticks</b>, assuming the standard 20 ticks per second.
 * Real time stretches if the server lags, but tick counts do not.
 * <p>
 * The {@code float} and {@code double} methods round to the nearest whole tick,
 * since Minecraft has no use for fractional ticks.
 */
public final class TimeUtils {
    private TimeUtils() {}

    /** Ticks per second. */
    public static final int TPS = 20;
    /** Ticks per minute. */
    public static final int TPM = TPS * 60;
    /** Ticks per hour. */
    public static final int TPH = TPM * 60;

    // Int

    /**
     * Converts seconds to ticks.
     * @param seconds the number of seconds
     * @return the equivalent number of ticks
     */
    public static int seconds(int seconds) {
        return seconds * TPS;
    }

    /**
     * Converts minutes to ticks.
     * @param minutes the number of minutes
     * @return the equivalent number of ticks
     */
    public static int minutes(int minutes) {
        return minutes * TPM;
    }

    /**
     * Converts hours to ticks.
     * @param hours the number of hours
     * @return the equivalent number of ticks
     */
    public static int hours(int hours) {
        return hours * TPH;
    }

    // Longs

    /**
     * Converts seconds to ticks.
     * @param seconds the number of seconds
     * @return the equivalent number of ticks
     */
    public static long seconds(long seconds) {
        return seconds * TPS;
    }

    /**
     * Converts minutes to ticks.
     * @param minutes the number of minutes
     * @return the equivalent number of ticks
     */
    public static long minutes(long minutes) {
        return minutes * TPM;
    }

    /**
     * Converts hours to ticks.
     * @param hours the number of hours
     * @return the equivalent number of ticks
     */
    public static long hours(long hours) {
        return hours * TPH;
    }

    // Floats (rounded)

    /**
     * Converts seconds to ticks, rounded to the nearest tick.
     * @param seconds the number of seconds
     * @return the equivalent number of ticks, rounded
     */
    public static int seconds(float seconds) {
        return Math.round(seconds * TPS);
    }

    /**
     * Converts minutes to ticks, rounded to the nearest tick.
     * @param minutes the number of minutes
     * @return the equivalent number of ticks, rounded
     */
    public static int minutes(float minutes) {
        return Math.round(minutes * TPM);
    }

    /**
     * Converts hours to ticks, rounded to the nearest tick.
     * @param hours the number of hours
     * @return the equivalent number of ticks, rounded
     */
    public static int hours(float hours) {
        return Math.round(hours * TPH);
    }

    // Doubles (rounded)

    /**
     * Converts seconds to ticks, rounded to the nearest tick.
     * @param seconds the number of seconds
     * @return the equivalent number of ticks, rounded
     */
    public static int seconds(double seconds) {
        return (int) Math.round(seconds * TPS);
    }

    /**
     * Converts minutes to ticks, rounded to the nearest tick.
     * @param minutes the number of minutes
     * @return the equivalent number of ticks, rounded
     */
    public static int minutes(double minutes) {
        return (int) Math.round(minutes * TPM);
    }

    /**
     * Converts hours to ticks, rounded to the nearest tick.
     * @param hours the number of hours
     * @return the equivalent number of ticks, rounded
     */
    public static int hours(double hours) {
        return (int) Math.round(hours * TPH);
    }
}