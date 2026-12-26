#!/bin/bash
# JUnit classes of pure code (plans, orbits, maths) in seconds, without starting Gradle:
#   tools/junit_quick.sh de.spacers.world.ThroneHallLayoutTest [more classes ...]
# Takes JUnit and JOML from Gradle's cache, so ./gradlew :test must have run once; run that at the end too.
R=$(cd "$(dirname "$0")/.." && pwd); T=$(mktemp -d); trap 'rm -rf "$T"' EXIT; unset JAVA_TOOL_OPTIONS _JAVA_OPTIONS
CP=$(find ~/.gradle \( -name 'joml-1*.jar' -o -name 'jspecify-1*.jar' -o -name 'junit-jupiter-api-*.jar' -o -name 'junit-platform-commons-*.jar' -o -name 'opentest4j-*.jar' -o -name 'apiguardian-api-*.jar' \) ! -name '*sources*' | tr '\n' ':')
cat > "$T/Run.java" <<'J'
public class Run {
    public static void main(String[] a) throws Exception {
        for (String n : a) {
            var k = Class.forName(n).getDeclaredConstructor();
            k.setAccessible(true);
            for (var m : Class.forName(n).getDeclaredMethods()) {
                if (!m.isAnnotationPresent(org.junit.jupiter.api.Test.class)) continue;
                m.setAccessible(true);
                try { m.invoke(k.newInstance()); System.out.println("ok   " + n + "." + m.getName()); }
                catch (java.lang.reflect.InvocationTargetException e) { System.out.println("FAIL " + n + "." + m.getName() + ": " + e.getCause()); }
            }
        }
    }
}
J
F=(); for c in "$@"; do F+=("$R/src/test/java/${c//.//}.java"); done
javac -nowarn -cp "$CP" -d "$T/out" -sourcepath "$R/src/main/java:$R/src/test/java" "${F[@]}" "$T/Run.java" 2>&1 | grep -v '^Note\|^warning\|^[0-9]* warning'
java -cp "$T/out:$CP" Run "$@" | tee "$T/log"; ! grep -q '^FAIL' "$T/log"
