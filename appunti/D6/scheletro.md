# Scheletro D6 - rapporto

Vedi `codice/README.md` per mappa classi D5 -> package.

Albero: codice/{settings.gradle, build.gradle, gradle.properties, gradle/libs.versions.toml, gradle/wrapper, gradlew(.bat), .gitignore, README.md, app/{build.gradle, proguard-rules.pro, src/{main,test,androidTest}}}.

Versioni: AGP 9.5.3, Gradle 9.9.3, compileSdk/targetSdk 36, minSdk 26, Java 11, Room 2.8.5, JUnit 4.13.2, ext-junit 1.3.0, espresso 3.7.0, appcompat 1.7.1, material 1.13.0, activity 1.12.4, constraintlayout 2.2.1, osmdroid 6.1.20.
Build: `./gradlew assembleDebug testDebugUnitTest compileDebugAndroidTestJavaWithJavac` = BUILD SUCCESSFUL (JDK di Android Studio); 2 test unitari passati. androidTest solo compilato, non eseguito (nessun emulatore).
Stub: tutti i gestori, ServerCentraleStub, login. Non stub: entita'/DAO/AppDatabase v1, enum, UI di navigazione.
DA VERIFICARE: nomi delle 4 sezioni, valori di StatoMessaggio, id aggiunti a Stop/Uscita/Gruppo, Date per Time, password in Utente, osmdroid vs MapLibre, versioni librerie rispetto a AS 2026.2.
