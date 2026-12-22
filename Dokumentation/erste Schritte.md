# Erste Schritte mit Karate DSL

In dieser Anleitung werden die grundlegenden Schritte beschrieben, um das Beispielprojekt aus der offiziellen Karate DSL Dokumentation (Quick Start) lokal einzurichten.

## Voraussetzungen

- JDK 21 oder höher installiert (Voraussetzung für Karate 2.1.5)
- Maven installiert

Überprüfe die Installation mit:

```shell
java -version
mvn -version
```

Maven muss dabei ein kompatibles JDK verwenden. Prüfe die verwendete Version
mit `mvn -version`.

## 1. Neues Maven-Projekt anlegen

Öffne ein Terminal und führe folgenden Befehl aus:

```shell
mvn archetype:generate "-DgroupId=demo.karate" "-DartifactId=karate-quickstart" "-DarchetypeArtifactId=maven-archetype-quickstart" "-DinteractiveMode=false"
cd karate-quickstart
```

## 2. Karate Dependency in pom.xml hinzufügen

Füge im Bereich `<dependencies>` der `pom.xml` folgende Abhängigkeit für Karate DSL hinzu:

```xml
<dependency>
  <groupId>io.karatelabs</groupId>
  <artifactId>karate-core</artifactId>
  <version>2.1.5</version>
  <scope>test</scope>
</dependency>
<dependency>
  <groupId>org.junit.jupiter</groupId>
  <artifactId>junit-jupiter</artifactId>
  <version>5.9.3</version>
  <scope>test</scope>
</dependency>
<dependency>
  <groupId>ch.qos.logback</groupId>
  <artifactId>logback-classic</artifactId>
  <version>1.6.8</version>
  <scope>test</scope>
</dependency>
```

`logback-classic` aktiviert die Logausgaben während der Tests.

> **Hinweis:** Prüfe ggf. die aktuelle Version auf [Maven Central](https://central.sonatype.com/artifact/io.karatelabs/karate-core).

Setze außerdem die Java-Version für die Kompilierung innerhalb von `<project>`:

```xml
<properties>
  <maven.compiler.release>21</maven.compiler.release>
</properties>
```

Damit der erzeugte JUnit-3-Beispieltest zusammen mit Karate unter JUnit 5
ausgeführt werden kann, ersetze die erzeugte JUnit-Abhängigkeit durch diese
beiden Abhängigkeiten:

```xml
<dependency>
  <groupId>junit</groupId>
  <artifactId>junit</artifactId>
  <version>4.13.2</version>
  <scope>test</scope>
</dependency>
<dependency>
  <groupId>org.junit.vintage</groupId>
  <artifactId>junit-vintage-engine</artifactId>
  <version>5.9.3</version>
  <scope>test</scope>
</dependency>
```

Die Versionen von JUnit Jupiter und Vintage müssen zueinander passen.

## 3. Beispiel Feature-File anlegen

Lege unter `src/test/java/demo/karate/hello.feature` folgende Datei an:

```gherkin
Feature: Sample Karate Test

  Scenario: Say hello
    Given url 'https://httpbin.org/get'
    When method get
    Then status 200
```

## 4. JUnit Runner anlegen

Lege unter `src/test/java/demo/karate/HelloRunner.java` folgende Datei an:

```java
package demo.karate;

import io.karatelabs.core.Runner;
import io.karatelabs.core.SuiteResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(TestFailureLogger.class)
class HelloRunner {
    @Test
    void testHello() {
        SuiteResult result = Runner.path("classpath:demo/karate/hello.feature").parallel(1);
        assertTrue(result.isPassed(), () -> String.join("\n", result.getErrors()));
    }
}
```

Lege daneben `TestFailureLogger.java` an, damit fehlgeschlagene JUnit-Tests
des Runners mit Fehlerdetails protokolliert werden:

```java
package demo.karate;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class TestFailureLogger implements TestWatcher {
    private static final Logger LOGGER = LoggerFactory.getLogger(TestFailureLogger.class);

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        LOGGER.error("Test fehlgeschlagen: {}", context.getDisplayName(), cause);
    }
}
```

Damit Maven den Runner findet und die Feature-Datei in den Test-Classpath
kopiert, füge innerhalb von `<project>` zur `pom.xml` Folgendes hinzu:

```xml
<build>
  <testResources>
    <testResource>
      <directory>src/test/resources</directory>
    </testResource>
    <testResource>
      <directory>src/test/java</directory>
      <excludes>
        <exclude>**/*.java</exclude>
      </excludes>
    </testResource>
  </testResources>
  <plugins>
    <plugin>
      <groupId>org.apache.maven.plugins</groupId>
      <artifactId>maven-surefire-plugin</artifactId>
      <version>3.2.5</version>
      <configuration>
        <includes>
          <include>**/Test*.java</include>
          <include>**/*Test.java</include>
          <include>**/*Tests.java</include>
          <include>**/*TestCase.java</include>
          <include>**/*Runner.java</include>
        </includes>
      </configuration>
    </plugin>
  </plugins>
</build>
```

## 5. Test ausführen

Starte im Projektverzeichnis:

```shell
mvn test
```

Die Ausgabe sollte "BUILD SUCCESS" melden und das Beispiel-Feature erfolgreich ausführen.

## 6. Protokolle und Testberichte

Lege `src/test/resources/logback-test.xml` mit folgendem Inhalt an:

```xml
<configuration>
  <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
    <encoder>
      <pattern>%d{yyyy-MM-dd HH:mm:ss.SSS} %-5level [%thread] %logger - %msg%n</pattern>
    </encoder>
  </appender>
  <appender name="FILE" class="ch.qos.logback.core.FileAppender">
    <file>target\logs\karate.log</file>
    <append>true</append>
    <encoder>
      <pattern>%d{yyyy-MM-dd HH:mm:ss.SSS} %-5level [%thread] %logger - %msg%n</pattern>
    </encoder>
  </appender>
  <root level="INFO">
    <appender-ref ref="CONSOLE" />
    <appender-ref ref="FILE" />
  </root>
</configuration>
```

Diese Konfiguration schreibt Karate-Logs in die Konsole und zusätzlich nach
`target/logs/karate.log`. Neue Testläufe
werden an die Datei angehängt. `TestFailureLogger` protokolliert Fehler der
JUnit-Tests, an denen er mit `@ExtendWith` registriert ist. Für andere Tests
stehen Fehler in den JUnit-Berichten. Der Karate-HTML-Bericht liegt unter
`target/karate-reports/karate-summary.html`; JUnit-Ergebnisse und Fehler stehen
unter `target/surefire-reports/`.

Die lokale Protokollierung versendet keine Alarme. `mvn clean` löscht das
`target`-Verzeichnis einschließlich Protokollen und Berichten. Ohne `clean`
wächst die Logdatei weiter. Protokolle und Berichte können sensible Daten wie
URLs oder API-Antworten enthalten und sollten nicht veröffentlicht werden.
Das Projekt schließt `target` daher über `.gitignore` aus Git aus.

---

Mit diesen Schritten ist das Karate DSL Beispielprojekt funktionsfähig und bereit für eigene Anpassungen!
<!-- t -->
