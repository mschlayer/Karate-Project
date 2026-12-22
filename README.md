# Karate DSL API

Dieses Lernprojekt zeigt einen einfachen API-Test mit Karate DSL, Maven und
JUnit. Der Beispieltest sendet eine GET-Anfrage an `https://httpbin.org/get`
und prüft, ob der HTTP-Status `200` zurückgegeben wird.

## Voraussetzungen

- JDK 21 oder höher
- Apache Maven
- Internetzugang für Maven-Abhängigkeiten und den Beispiel-Endpunkt

Die Installation und die von Maven verwendete Java-Version prüfen:

```powershell
java -version
mvn -version
```

Das Maven-Projekt verwendet Karate 2.1.5 als Abhängigkeit. Eine separat
installierte Karate-JAR ist für die Ausführung mit Maven nicht erforderlich.

## Tests ausführen

Im Terminal vom Repository-Hauptverzeichnis aus:

```powershell
cd karate-quickstart
mvn test
```

Maven lädt beim ersten Aufruf die benötigten Abhängigkeiten herunter. Bei
erfolgreicher Ausführung endet der Lauf mit `BUILD SUCCESS`. Neben dem
Karate-Szenario wird auch der erzeugte JUnit-Beispieltest ausgeführt.

## Projektstruktur

- [`karate-quickstart/pom.xml`](./karate-quickstart/pom.xml): Maven-Konfiguration
  und Abhängigkeiten.
- [`hello.feature`](./karate-quickstart/src/test/java/demo/karate/hello.feature):
  Beispiel für einen API-Test.
- [`HelloRunner.java`](./karate-quickstart/src/test/java/demo/karate/HelloRunner.java):
  JUnit-Runner für das Beispiel-Feature.
- [`TestFailureLogger.java`](./karate-quickstart/src/test/java/demo/karate/TestFailureLogger.java):
  protokolliert Fehler der JUnit-Tests, für die er registriert ist.
- [`logback-test.xml`](./karate-quickstart/src/test/resources/logback-test.xml):
  Konfiguration der Konsolen- und Dateiprotokollierung.

## Berichte und Protokolle

Nach einem Testlauf liegen diese Dateien im Maven-Projektverzeichnis:

- `target/karate-reports/karate-summary.html`: Karate-HTML-Bericht.
- `target/surefire-reports/`: JUnit-Testergebnisse und Fehlerdetails.
- `target/logs/karate.log`: an die Konsole und eine Datei geschriebene
  Laufzeitmeldungen; weitere Testläufe werden angehängt.

Die lokale Protokollierung versendet keine Alarme. Logs und Berichte können
sensible Daten enthalten und sind über `.gitignore` von Git ausgeschlossen.
`mvn clean` löscht das gesamte `target`-Verzeichnis einschließlich dieser
Dateien. Ohne `clean` wächst die Logdatei weiter.

## Weitere Informationen

Die Anleitung [Erste Schritte](<./Dokumentation/erste Schritte.md>) beschreibt,
wie das Beispielprojekt und seine Konfiguration aufgebaut werden.

Eine Lizenzdatei ist derzeit nicht vorhanden.
