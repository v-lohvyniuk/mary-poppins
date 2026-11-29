package com.merrypoppins.m07_loops_arrays;

import static org.junit.jupiter.api.Assertions.fail;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Test helper (not part of the exercise). In m07 the learner writes one method header herself (countFailed),
 * so the tests can't call her methods directly: the project wouldn't compile before she writes them.
 * This finds her method by name and types and explains in plain words when the header doesn't match.
 */
final class YourMethod {

    private final Method method;

    private YourMethod(Method method) {
        this.method = method;
    }

    /** Finds  static <returns> <name>(<inputs>)  in the class, or fails with a plain-words message. */
    static YourMethod find(Class<?> inClass, String name, Class<?> returns, Class<?>... inputs) {
        String wanted = name + "(" + typeList(inputs) + ")";
        String className = inClass.getSimpleName();
        Method found;
        try {
            found = inClass.getDeclaredMethod(name, inputs);
        } catch (NoSuchMethodException e) {
            List<String> sameName = new ArrayList<>();
            List<String> similarName = new ArrayList<>();
            List<String> all = new ArrayList<>();
            for (Method m : inClass.getDeclaredMethods()) {
                if (m.isSynthetic()) {
                    continue;
                }
                String described = m.getName() + "(" + typeList(m.getParameterTypes()) + ")";
                all.add(described);
                if (m.getName().equals(name)) {
                    sameName.add(described);
                } else if (m.getName().equalsIgnoreCase(name)) {
                    similarName.add(described);
                }
            }
            if (!sameName.isEmpty()) {
                return fail(className + " has a method called " + name + ", but its inputs don't match. Yours: "
                        + String.join(", ", sameName) + ". The test needs: " + wanted
                        + ". Check the types in the brackets and their order.");
            }
            if (!similarName.isEmpty()) {
                return fail(className + " has no method " + wanted + ". Did you mean it? Yours: "
                        + String.join(", ", similarName) + ". Capitals count in names.");
            }
            return fail(className + " has no method " + wanted + " yet. Methods found in " + className + ": "
                    + (all.isEmpty() ? "none" : String.join(", ", all))
                    + ". Check the name: spelling and capitals count.");
        }
        if (!Modifier.isStatic(found.getModifiers())) {
            return fail(name + " must start with the word static (for now, every method does).");
        }
        if (found.getReturnType() != returns) {
            String yours = found.getReturnType().getSimpleName();
            if (returns == void.class) {
                return fail(name + " should be void: it PRINTS and hands nothing back. Yours is declared to hand back "
                        + yours + ".");
            }
            if (found.getReturnType() == void.class) {
                return fail(name + " should hand back a " + returns.getSimpleName()
                        + ", but yours is declared void (it hands nothing back). Printing is not handing back.");
            }
            return fail(name + " should hand back a " + returns.getSimpleName() + " (the type before the name), but yours hands back "
                    + yours + ".");
        }
        found.setAccessible(true);
        return new YourMethod(found);
    }

    /** Calls the method. If her code crashes, the crash is passed on unchanged, so the trace points at her line. */
    Object call(Object... args) {
        try {
            return method.invoke(null, args);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException runtime) {
                throw runtime;
            }
            if (cause instanceof Error error) {
                throw error;
            }
            throw new IllegalStateException(cause);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    /** Runs the call and returns what it printed, without the line break at the end. */
    String printed(Object... args) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            call(args);
        } finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8).replace("\r\n", "\n").strip();
    }

    private static String typeList(Class<?>[] types) {
        List<String> names = new ArrayList<>();
        for (Class<?> t : types) {
            names.add(t.getSimpleName());
        }
        return String.join(", ", names);
    }
}
