# Fix incompatible types error in FitDAO constructor

The user is experiencing a compilation error in `cadastro.java` because `FitDAO` constructor is explicitly typed to expect a `CalculoNutricional` object, but it is being instantiated with `this` in `cadastro.java` (which is a `cadastro` activity).

## Proposed Changes

### [Component Name]

#### [MODIFY] [FitDAO.java](file:///C:/Users/italo59749646/AndroidStudioProjects/SenseLife/app/src/main/java/com/example/senselife/FitDAO.java)
- Change the constructor parameter type from `CalculoNutricional` to `android.content.Context`.
- Add necessary import for `android.content.Context`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:compileDebugJavaWithJavac` to ensure the project compiles successfully.
