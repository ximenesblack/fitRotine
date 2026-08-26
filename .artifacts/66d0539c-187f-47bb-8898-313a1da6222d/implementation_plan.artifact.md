# Fix: Incompatible types cadastro to CalculoNutricional in FitDAO constructor

The error occurs because the `FitDAO` constructor is explicitly defined to accept a `CalculoNutricional` object, while several activities (including `cadastro.java`, `Login.java`, `Historico.java`, etc.) attempt to instantiate it passing `this` (a `Context`/`Activity`).

## Proposed Changes

### [Database Layer]

#### [MODIFY] [FitDAO.java](file:///C:/Users/italo59749646/AndroidStudioProjects/SenseLife/app/src/main/java/com/example/senselife/FitDAO.java)
- Change the constructor parameter type from `CalculoNutricional` to `android.content.Context`.
- Add the necessary import for `Context`.
- Although the `Context` is not currently used (as indicated by the existing comment), changing it to a generic `Context` allows all activities to correctly instantiate the DAO using `this`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugJavaWithJavac` to ensure the project builds without the reported error.

### Manual Verification
- N/A (Compilation fix)
