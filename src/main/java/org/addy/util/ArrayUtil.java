package org.addy.util;

import java.util.Objects;
import java.util.Optional;

public final class ArrayUtil {
    private ArrayUtil() {
    }

    public static <T> boolean isEmpty(T[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isEmpty(boolean[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isEmpty(char[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isEmpty(byte[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isEmpty(short[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isEmpty(int[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isEmpty(long[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isEmpty(float[] array) {
        return array == null || array.length == 0;
    }

    public static boolean isEmpty(double[] array) {
        return array == null || array.length == 0;
    }

    public static <T> boolean equals(T[] first, T[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (!Objects.equals(first[i], second[i]))
                return false;
        }
        return true;
    }

    public static boolean equals(boolean[] first, boolean[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i])
                return false;
        }
        return true;
    }

    public static boolean equals(char[] first, char[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i])
                return false;
        }
        return true;
    }

    public static boolean equals(byte[] first, byte[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i])
                return false;
        }
        return true;
    }

    public static boolean equals(short[] first, short[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i])
                return false;
        }
        return true;
    }

    public static boolean equals(int[] first, int[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i])
                return false;
        }
        return true;
    }

    public static boolean equals(long[] first, long[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i])
                return false;
        }
        return true;
    }

    public static boolean equals(float[] first, float[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i])
                return false;
        }
        return true;
    }

    public static boolean equals(double[] first, double[] second) {
        if (first == null) return second == null;
        if (second == null || first.length != second.length)
            return false;
        for (int i = 0; i < first.length; ++i) {
            if (first[i] != second[i])
                return false;
        }
        return true;
    }

    public static <T> Optional<T> first(T[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static Optional<Boolean> first(boolean[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static Optional<Character> first(char[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static Optional<Byte> first(byte[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static Optional<Short> first(short[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static Optional<Integer> first(int[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static Optional<Long> first(long[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static Optional<Float> first(float[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static Optional<Double> first(double[] array) {
        return array.length > 0 ? Optional.of(array[0]) : Optional.empty();
    }

    public static <T> Optional<T> last(T[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static Optional<Boolean> last(boolean[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static Optional<Character> last(char[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static Optional<Byte> last(byte[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static Optional<Short> last(short[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static Optional<Integer> last(int[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static Optional<Long> last(long[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static Optional<Float> last(float[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static Optional<Double> last(double[] array) {
        return array.length > 0 ? Optional.of(array[array.length - 1]) : Optional.empty();
    }

    public static <T> T requireFirst(T[] array) {
        return first(array).orElseThrow();
    }

    public static boolean requireFirst(boolean[] array) {
        return first(array).orElseThrow();
    }

    public static char requireFirst(char[] array) {
        return first(array).orElseThrow();
    }

    public static byte requireFirst(byte[] array) {
        return first(array).orElseThrow();
    }

    public static short requireFirst(short[] array) {
        return first(array).orElseThrow();
    }

    public static int requireFirst(int[] array) {
        return first(array).orElseThrow();
    }

    public static long requireFirst(long[] array) {
        return first(array).orElseThrow();
    }

    public static float requireFirst(float[] array) {
        return first(array).orElseThrow();
    }

    public static double requireFirst(double[] array) {
        return first(array).orElseThrow();
    }

    public static <T> T requireLast(T[] array) {
        return last(array).orElseThrow();
    }

    public static boolean requireLast(boolean[] array) {
        return last(array).orElseThrow();
    }

    public static char requireLast(char[] array) {
        return last(array).orElseThrow();
    }

    public static byte requireLast(byte[] array) {
        return last(array).orElseThrow();
    }

    public static short requireLast(short[] array) {
        return last(array).orElseThrow();
    }

    public static int requireLast(int[] array) {
        return last(array).orElseThrow();
    }

    public static long requireLast(long[] array) {
        return last(array).orElseThrow();
    }

    public static float requireLast(float[] array) {
        return last(array).orElseThrow();
    }

    public static double requireLast(double[] array) {
        return last(array).orElseThrow();
    }

    public static <T> T requireFirstElse(T[] array, T defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static Boolean requireFirstElse(boolean[] array, boolean defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static Character requireFirstElse(char[] array, char defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static Byte requireFirstElse(byte[] array, byte defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static Short requireFirstElse(short[] array, short defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static Integer requireFirstElse(int[] array, int defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static Long requireFirstElse(long[] array, long defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static Float requireFirstElse(float[] array, float defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static Double requireFirstElse(double[] array, double defaultValue) {
        return first(array).orElse(defaultValue);
    }

    public static <T> T requireLastElse(T[] array, T defaultValue) {
        return last(array).orElse(defaultValue);
    }

    public static Boolean requireLastElse(boolean[] array, boolean defaultValue) {
        return last(array).orElse(defaultValue);
    }

    public static Character requireLastElse(char[] array, char defaultValue) {
        return last(array).orElse(defaultValue);
    }

    public static Byte requireLastElse(byte[] array, byte defaultValue) {
        return last(array).orElse(defaultValue);
    }

    public static Short requireLastElse(short[] array, short defaultValue) {
        return last(array).orElse(defaultValue);
    }

    public static Integer requireLastElse(int[] array, int defaultValue) {
        return last(array).orElse(defaultValue);
    }

    public static Long requireLastElse(long[] array, long defaultValue) {
        return last(array).orElse(defaultValue);
    }

    public static Float requireLastElse(float[] array, float defaultValue) {
        return last(array).orElse(defaultValue);
    }

    public static Double requireLastElse(double[] array, double defaultValue) {
        return last(array).orElse(defaultValue);
    }
}
